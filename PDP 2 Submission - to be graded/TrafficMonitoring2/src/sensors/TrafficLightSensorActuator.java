package sensors;

import helpers.LightStatus;

public class TrafficLightSensorActuator extends Device {
    private LightStatus lightStatus = LightStatus.RED;

    public TrafficLightSensorActuator(String name) {
        super(name);
    }
    
    public TrafficLightSensorActuator(TrafficLightSensorActuator sensor) {
    	super(sensor.getName());
    	this.lightStatus = sensor.getLightStatus();
    	stateID = sensor.getStateID();
    }

    public void setLightStatus(LightStatus status) {
        lightStatus = status;
        stateID++;
        notifyObserver();
    }

    public LightStatus getLightStatus() {
        return lightStatus;
    }

	@Override
	public String toString() {
		return "TrafficLightSensorActuator " + getName() + " [lightStatus=" + lightStatus + ", stateID=" + stateID + "]";
	}
    
    
}
