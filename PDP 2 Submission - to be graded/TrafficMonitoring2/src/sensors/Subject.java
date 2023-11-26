package sensors;

import observers.DeviceObserver;

public interface Subject {
	public void addObserver(DeviceObserver observer);
	public void removeObserver(DeviceObserver observer);
	public void notifyObserver();
}
