package observers;

import java.util.ArrayList;
import java.util.List;

import sensors.Device;
import sensors.PedestrianPresenceSensor;
import sensors.TrafficLightSensorActuator;
import sensors.VehiclePresenceSensor;

public class HistoryObserver implements DeviceObserver{
	private List<Device> deviceHistory = new ArrayList<Device>();

	@Override
	public void update(Device device) {
		Device copy = null;
		
		if(device instanceof PedestrianPresenceSensor) {
			copy = new PedestrianPresenceSensor((PedestrianPresenceSensor) device);
		}
		
		if(device instanceof TrafficLightSensorActuator) {
			copy = new TrafficLightSensorActuator((TrafficLightSensorActuator) device);
		}
		
		if(device instanceof VehiclePresenceSensor) {
			copy = new VehiclePresenceSensor((VehiclePresenceSensor) device);
		}
		
		deviceHistory.add(copy);
		display();
	}

	@Override
	public void display() {
		System.out.println("=== HistoryObserver BEGIN ===");
		for(Device device:deviceHistory) {
			System.out.println(device);
		}
		System.out.println("=== HistoryObserver END ===");
	}

}
