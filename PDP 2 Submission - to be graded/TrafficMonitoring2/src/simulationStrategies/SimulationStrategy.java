package simulationStrategies;

import helpers.DeviceFactory;

public abstract class SimulationStrategy {
	private DeviceFactory deviceFactory = new DeviceFactory();
	
	public abstract void simulate(int steps);
	
	public DeviceFactory getDeviceFactory() {
		return deviceFactory;
	}
}
