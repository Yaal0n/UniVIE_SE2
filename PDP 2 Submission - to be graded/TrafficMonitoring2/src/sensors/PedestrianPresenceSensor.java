package sensors;

public class PedestrianPresenceSensor extends Device{
    private boolean pedestrianPresent = false;

    public PedestrianPresenceSensor(String name) {
        super(name);
    }

    public PedestrianPresenceSensor(PedestrianPresenceSensor sensor) {
    	super(sensor.getName());
    	this.pedestrianPresent = sensor.isPedestrianPresent();
    	stateID = sensor.getStateID();
    }
    
    public void setPedestrianPresent(boolean presence) {
        pedestrianPresent = presence;
        stateID++;
        notifyObserver();
    }

    public boolean isPedestrianPresent() {
        return pedestrianPresent;
    }

	@Override
	public String toString() {
		return "PedestrianPresenceSensor [name=" + getName() + ", pedestrianPresent=" + pedestrianPresent + ", stateID=" + stateID + "]";
	}
	
    
    
}
