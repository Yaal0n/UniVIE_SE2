package Task1_final;

import static org.junit.Assert.assertThat;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import Exceptions.NoAttributesToUpdateException;

public class TaskUpdaterTests {
	
	@Test
	public void giveTaskUpdaterWithNameAndDescription_getAttributesToUpdate_NameAndDescriptionInAttributesList() {
		TaskUpdater taskUpdater= new TaskUpdater();
		taskUpdater.setName("NewName");
		taskUpdater.setDescription("NewTestDescription");
		taskUpdater.setIsCompleted(true);
		List<ETaskAttributes> attributesToUpdate = null;
		
		try {
			attributesToUpdate = taskUpdater.getAttributesToUpdate();
		} catch (NoAttributesToUpdateException e) {
			fail("Executing TaskUpdaterTests failed: " + e.getMessage());
		}
		
		assertTrue(attributesToUpdate.contains(ETaskAttributes.Name));
		assertTrue(attributesToUpdate.contains(ETaskAttributes.Description));
	}

	@Test
	public void giveEmptyTaskUpdater_getAttributesToUpdate_expectNoAttributesToUpdateException() {
		TaskUpdater taskUpdater = new TaskUpdater();
		Executable getAttributesToUpdate = () -> {
			taskUpdater.getAttributesToUpdate();
		};
		
		assertThrows(NoAttributesToUpdateException.class, getAttributesToUpdate);
	}
}
