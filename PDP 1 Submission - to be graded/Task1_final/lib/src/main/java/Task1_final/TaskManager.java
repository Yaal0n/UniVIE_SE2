package Task1_final;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Exceptions.InvalidAttributeException;
import Exceptions.NoAttributesToUpdateException;
import Exceptions.NoTasksException;
import Exceptions.TaskNotFoundException;

public class TaskManager {
	private Map<String, Task> tasks;
	private static Logger logger = LoggerFactory.getLogger(TaskManager.class);
	
	public TaskManager() {
		tasks = new HashMap<String, Task>();
	}
	
	public void addTask(Task newTask) {
		logger.debug("Tasks size before adding: " + tasks.size());
		tasks.put(newTask.getTaskID(), newTask);
		logger.debug("Tasks size after adding: " + tasks.size());
		
		if(tasks.containsKey(newTask.getTaskID())) {
			logger.info("New task was added!");
		}
	}
	
	public void updateTask(String taskID, TaskUpdater taskUpdater) throws NoAttributesToUpdateException, TaskNotFoundException, InvalidAttributeException {
		List<ETaskAttributes> attributesToUpdate;
		Task taskToUpdate;
		
		try {
			attributesToUpdate = taskUpdater.getAttributesToUpdate();
			taskToUpdate = searchTask(taskID);
			logger.debug("Task before updating: " + taskToUpdate.toString());
			
			for(ETaskAttributes attribute:attributesToUpdate) {
				logger.debug("Attribute that gets updated: " + attribute.toString());
				switch (attribute) {
				case Name:
					taskToUpdate.setTaskName(taskUpdater.getName());
					break;
				case Description:
					taskToUpdate.setDescription(taskUpdater.getDescription());
					break;
				case DueDate:
					taskToUpdate.setDueDate(taskUpdater.getDueDate());
					break;
				case CompletedStatus:
					taskToUpdate.setCompleted(taskUpdater.getIsCompleted());
					break;
				default:
					throw new InvalidAttributeException("Given ETaskAttribute to update is invalid!");
				}
			}
			
			logger.debug("Task after updating: " + taskToUpdate.toString());
		} catch (NoAttributesToUpdateException e) {
			logger.error("updateTask() caused NoAttributesToUpdateException: " + e.getMessage(), e);
			throw e;
		} catch (TaskNotFoundException e) {
			logger.error("updateTask() caused TaskNotFoundException: " + e.getMessage(), e);
			throw e;
		} catch (InvalidAttributeException e) {
			logger.error("updateTask() caused InvalidAttributeException: " + e.getMessage(), e);
			throw e;
		}
	}
	
	public Task searchTask(String taskIDToSearch) throws TaskNotFoundException {
		if(tasks.get(taskIDToSearch) == null) {
			TaskNotFoundException taskNotFoundException = new TaskNotFoundException("Given task could not be found in tasks from TaskManager!");
			logger.error("searchTask() caused TaskNotFoundException: " + taskNotFoundException.getMessage(), taskNotFoundException);
			throw taskNotFoundException;
		} else {
			Task foundTask = tasks.get(taskIDToSearch);
			return foundTask;
		}
	}
	
	public void displayTasks() throws NoTasksException{
		if(tasks.isEmpty()) {
			NoTasksException noTasksException = new NoTasksException("There are no tasks in TaskManager to display!");
			logger.error("displaTasks() in TaskManager caused NoTasksException: " + noTasksException.getMessage(), noTasksException);
			throw noTasksException;
		}
		
		for(Map.Entry<String, Task> task:tasks.entrySet()) {
			System.out.println(task.getValue() + "\n");
		}
	}
	
	public Map<String, Task> getTasks() {
		return tasks;
	}
}
