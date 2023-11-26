package sensors;

public class VehiclePresenceSensor extends Device {
    private boolean vehiclePresent = false;

    public VehiclePresenceSensor(String name) {
        super(name);
    }
    
    public VehiclePresenceSensor(VehiclePresenceSensor sensor) {
    	super(sensor.getName());
    	this.vehiclePresent = sensor.isVehiclePresent();
    	stateID = sensor.getStateID();
    }

    public boolean isVehiclePresent() {
        return vehiclePresent;
    }

    public void setVehiclePresent(boolean presence) {
        vehiclePresent = presence;
        stateID++;
        notifyObserver();
    }

	@Override
	public String toString() {
		return "VehiclePresenceSensor " + getName() + " [vehiclePresent=" + vehiclePresent + ", stateID=" + stateID + "]";
	}
    
    
}
