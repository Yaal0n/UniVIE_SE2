package Task1_final;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import Exceptions.InvalidTaskParameterException;

public class TaskTests {

	@Test
	public void giveWhitespaceTaskNameAndDescription_createTask_expectInvalidTaskParameterException() {
		Executable createInvalidTask = () -> {
			Task invalidTask = new Task("", "", LocalDate.now());
		};
		
		assertThrows(InvalidTaskParameterException.class, createInvalidTask);
	}
	
	
}
