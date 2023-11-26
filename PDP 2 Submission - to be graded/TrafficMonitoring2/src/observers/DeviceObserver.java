package observers;

import sensors.Device;

public interface DeviceObserver {
	public void update(Device device);
	public void display();
}
