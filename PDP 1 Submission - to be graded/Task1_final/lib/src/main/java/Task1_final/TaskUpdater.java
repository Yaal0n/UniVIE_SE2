package Task1_final;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import Exceptions.NoAttributesToUpdateException;

public class TaskUpdater {
	private Optional<String> name;
	private Optional<String> description;
	private Optional<LocalDate> dueDate;
	private Optional<Boolean> isCompleted;
	
	public TaskUpdater() {
		name = Optional.empty();
		description = Optional.empty();
		dueDate = Optional.empty();
		isCompleted = Optional.empty();
	}
	
	public List<ETaskAttributes> getAttributesToUpdate() throws NoAttributesToUpdateException{
		List<ETaskAttributes> attributesNeededToUpdate = new ArrayList<>();
		
		if(name.isPresent()) {
			attributesNeededToUpdate.add(ETaskAttributes.Name);
		}

		if(description.isPresent()) {
			attributesNeededToUpdate.add(ETaskAttributes.Description);
		}
		
		if(dueDate.isPresent()) {
			attributesNeededToUpdate.add(ETaskAttributes.DueDate);
		}
		
		if(isCompleted.isPresent()) {
			attributesNeededToUpdate.add(ETaskAttributes.CompletedStatus);	
		}
		
		if(attributesNeededToUpdate.isEmpty()) {
			throw new NoAttributesToUpdateException("There were no attributes to update found in TaskUpdater!");
		}
		
		return attributesNeededToUpdate;
	}
	
	public String getName() {
		return name.get();
	}
	
	public String getDescription() {
		return description.get();
	}
	
	public LocalDate getDueDate() {
		return dueDate.get();
	}
	
	public boolean getIsCompleted() {
		return isCompleted.get();
	}
			
	public void setName(String name) {
		this.name = Optional.of(name);
	}
	
	public void setDescription(String description) {
		this.description = Optional.of(description);
	}
	
	public void setDueDate(LocalDate dueDate) {
		this.dueDate = Optional.of(dueDate);
	}
	
	public void setIsCompleted(boolean completed) {
		isCompleted = Optional.of(completed);
	}
	
	
	
	

}
