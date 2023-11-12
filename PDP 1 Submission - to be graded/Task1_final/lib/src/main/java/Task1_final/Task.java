package Task1_final;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

import Exceptions.InvalidTaskParameterException;

public class Task {
	String taskID;
	String taskName;
	String description;
	LocalDate dueDate;
	boolean isCompleted;
	
	public Task(String taskName, String description, LocalDate dueDate) throws InvalidTaskParameterException {
		taskID = UUID.randomUUID().toString();
		
		if(taskName == null || taskName.isBlank()) {
			throw new InvalidTaskParameterException("Given task name is invalid!");
		}
		if(description == null || description.isBlank()) {
			throw new InvalidTaskParameterException("Given task description is invalid!");
		}
		if(dueDate == null) {
			throw new InvalidTaskParameterException("Given task due date is invalid!");
		}
		
		this.taskName = taskName;
		this.description = description;
		this.dueDate = dueDate;
		isCompleted = false;
	}
	
	@Override
	public String toString() {
		return "Task [taskID=" + taskID + ", taskName=" + taskName + ", description=" + description + ", dueDate="
				+ dueDate + ", isCompleted=" + isCompleted + "]";
	}

	public String getTaskID() {
		return taskID;
	}

	public String getTaskName() {
		return taskName;
	}

	public String getDescription() {
		return description;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public boolean isCompleted() {
		return isCompleted;
	}

	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public void setCompleted(boolean isCompleted) {
		this.isCompleted = isCompleted;
	}

	@Override
	public int hashCode() {
		return Objects.hash(taskID);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Task other = (Task) obj;
		return Objects.equals(taskID, other.taskID);
	}
	
	

}
