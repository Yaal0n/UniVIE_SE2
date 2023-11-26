package sensors;

import java.util.List;

import observers.DeviceObserver;

import java.util.ArrayList;

public abstract class Device implements Subject{
    private String name;
    private List<DeviceObserver> observers;
    protected int stateID = 0;

    public Device(String name) {
    	this.name = name; 
        observers = new ArrayList<DeviceObserver>();
    }
    
    public Device(Device device) {
    	this.name = device.getName();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        stateID++;
        notifyObserver();
    }
    
    public void addObserver(DeviceObserver observer) {
    	observers.add(observer);
    }
    
    public void removeObserver(DeviceObserver observer) {
    	observers.remove(observer);
    }
    
    public void notifyObserver() {
    	for(DeviceObserver observer:observers) {
    		observer.update(this);
    	}
    }
    
	public int getStateID() {
		return stateID;
	}
}
