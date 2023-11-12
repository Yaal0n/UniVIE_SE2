package Task1_final;

import static org.junit.Assert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import org.mockito.Mock;
import org.mockito.Mockito;

import Exceptions.InvalidAttributeException;
import Exceptions.InvalidTaskParameterException;
import Exceptions.NoAttributesToUpdateException;
import Exceptions.NoTasksException;
import Exceptions.TaskNotFoundException;

import org.junit.jupiter.api.function.Executable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskManagerTests {
	private TaskManager taskManager;
	private Task testTask;
	
	
	@BeforeEach
	public void setUpTaskManagerTests() {
		taskManager = new TaskManager();
		
		String name = "Dishes";
		String description = "Do the dishes";
		int year = 2023;
		int month = 11;
		int day = 12;
		LocalDate dueDate = LocalDate.of(year, month, day);
		
		try {
			testTask = new Task(name, description, dueDate);
		} catch (InvalidTaskParameterException e) {
			fail("Setting up TaskManagerTests failed: " + e.getMessage());
		}
	}
	
	@Test
	public void giveTask_addTask_correctTasksSize() {
		Task firstTask = Mockito.mock(Task.class);
		Task secondTask = Mockito.mock(Task.class);
		Task thirdTask = Mockito.mock(Task.class);

		Mockito.when(firstTask.getTaskID()).thenReturn(UUID.randomUUID().toString());
		Mockito.when(secondTask.getTaskID()).thenReturn(UUID.randomUUID().toString());
		Mockito.when(thirdTask.getTaskID()).thenReturn(UUID.randomUUID().toString());
		
		List<Task> tasksToAdd = new ArrayList<Task>();
		tasksToAdd.add(firstTask);
		tasksToAdd.add(secondTask);
		tasksToAdd.add(thirdTask);
		int amountTasksToBeAdded = tasksToAdd.size();
		
		Map<String, Task> tasksBeforeAdding = taskManager.getTasks();
		int previousTasksSize = tasksBeforeAdding.size();
		
		for(Task task:tasksToAdd) {
			taskManager.addTask(task);
		}
		
		Map<String, Task> tasksAfterAdding = taskManager.getTasks();
		int afterAddingTasksSize = tasksAfterAdding.size();
		
		assertNotEquals(previousTasksSize, afterAddingTasksSize);
		assertEquals(afterAddingTasksSize, previousTasksSize + amountTasksToBeAdded);
	}
	
	@Test
	public void giveExistingTaskID_searchTaskWithTaskID_TaskWithCorrectTaskID() {
		taskManager.addTask(testTask);
		String taskID = testTask.getTaskID();
		Task foundTask = null;
		
		try {
			foundTask = taskManager.searchTask(taskID);
		} catch (TaskNotFoundException e) {
			fail("Executing taskManagerTest failed: " + e.getMessage());
		}
		
		assertEquals(testTask, foundTask);
	}
	
	@Test
	public void giveExistingTaskIDAndTaskUpdater_updateTask_taskUpdatedCorrectly() {
		taskManager.addTask(testTask);
		String taskID = testTask.getTaskID();
		String nameBeforeUpdate = testTask.getTaskName();
		String descriptionBeforeUpdate = testTask.getDescription();
		LocalDate dueDateBeforeUpdate = testTask.getDueDate();
		
		String newName = "Laundry";
		String newDescription = "Do the white laundry";
		LocalDate newDueDate = LocalDate.now().plusDays(2);
		
		TaskUpdater taskUpdater = new TaskUpdater();
		taskUpdater.setName(newName);
		taskUpdater.setDescription(newDescription);
		taskUpdater.setDueDate(newDueDate);
		
		
		Task updatedTask = null;
		
		try {
			taskManager.updateTask(taskID, taskUpdater);
			updatedTask = taskManager.searchTask(taskID);
		} catch (TaskNotFoundException e) {
			fail("Executing taskManagerTest failed: " + e.getMessage());
		} catch (NoAttributesToUpdateException e) {
			fail("Executing taskManagerTest failed: " + e.getMessage());
		} catch (InvalidAttributeException e) {
			fail("Executing taskManagerTest failed: " + e.getMessage());
		}
		
		String nameAfterUpdate = updatedTask.getTaskName();
		String descriptionAfterUpdate = updatedTask.getDescription();
		LocalDate dueDateAfterUpdate = updatedTask.getDueDate();
		
		assertNotEquals(nameBeforeUpdate, nameAfterUpdate);
		assertNotEquals(descriptionBeforeUpdate, descriptionAfterUpdate);
		assertNotEquals(dueDateBeforeUpdate, dueDateAfterUpdate);
	}
	
	@Test
	public void giveEmptyTaskUpdater_updateTask_expectNoAttributesToUpdateException() {
		taskManager.addTask(testTask);
		String taskID = testTask.getTaskID();
		TaskUpdater taskUpdater = new TaskUpdater();
		
		
		
		Executable updateTask = () -> {
			taskManager.updateTask(taskID, taskUpdater);	
		};
		
		assertThrows(NoAttributesToUpdateException.class, updateTask);
		
	}
	
	@Test
	public void giveInvalidTaskIDandTaskUpdater_updateTask_expectTaskNotFoundException() {
		taskManager.addTask(testTask);
		String invalidTaskID = "1234";
		
		TaskUpdater taskUpdater = new TaskUpdater();
		taskUpdater.setName("NewTestName");
		taskUpdater.setDescription("NewTestDescription");
		
		
		Executable updateTask = () -> {
			taskManager.updateTask(invalidTaskID, taskUpdater);	
		};
		
		assertThrows(TaskNotFoundException.class, updateTask);
	}
	
	@Test
	public void giveExistingTaskIDandTaskUpdaterWithInvalidAttributeToUpdate_updateTask_expectInvalidAttributeException() {
		taskManager.addTask(testTask);
		String taskID = testTask.getTaskID();
		
		TaskUpdater taskUpdater = Mockito.mock(TaskUpdater.class);
		ArrayList<ETaskAttributes> invalidAttributesList = new ArrayList<ETaskAttributes>();
		ETaskAttributes invalidAttribute = ETaskAttributes.Invalid;
		invalidAttributesList.add(invalidAttribute);
		
		try {
			Mockito.when(taskUpdater.getAttributesToUpdate()).thenReturn(invalidAttributesList);
		} catch (NoAttributesToUpdateException e) {
			fail("Executing taskManagerTest failed: " + e.getMessage());
		}
		taskUpdater.setName("NewTestName");
		taskUpdater.setDescription("NewTestDescription");
		
		
		Executable updateTask = () -> {
			taskManager.updateTask(taskID, taskUpdater);	
		};
		
		assertThrows(InvalidAttributeException.class, updateTask);
	}
	
	@Test
	public void TaskManagerWithEmptyTasksList_displayTasks_ExpectNoTasksException() {
		Executable displayTask = () -> {
			taskManager.displayTasks();	
		};
		
		assertThrows(NoTasksException.class, displayTask);
	}
}
