package observers;

import sensors.Device;

public class ConsoleOutput implements DeviceObserver{
	private Device device;
	
	public void update(Device device) {
		this.device = device;
		display();
	}
	

	public void display() {
		System.out.println("=== ConsoleOutput " + device + " ===");
	}

	
}
