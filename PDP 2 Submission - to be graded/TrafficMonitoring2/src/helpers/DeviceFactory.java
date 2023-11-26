package helpers;


import sensors.*;

public class DeviceFactory {
	public <T extends Device> T createDevice(Class<T> deviceClass, String name) {
		try {
            if (deviceClass.equals(PedestrianPresenceSensor.class) ||
                deviceClass.equals(TrafficLightSensorActuator.class) ||
                deviceClass.equals(VehiclePresenceSensor.class)) {

                return deviceClass.getConstructor(String.class).newInstance(name);
            } else {
                throw new IllegalArgumentException("Unsupported device type: " + deviceClass.getName());
            }
        } catch (Exception e) {
            throw new RuntimeException("Error creating device instance", e);
        }
	}
}
