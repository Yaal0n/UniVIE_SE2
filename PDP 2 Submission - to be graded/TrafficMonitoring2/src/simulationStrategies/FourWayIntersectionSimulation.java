package simulationStrategies;
import sensors.*;


import helpers.LightStatus;
import observers.*;

public class FourWayIntersectionSimulation extends SimulationStrategy {
    static final int NORTH = 0;
    static final int EAST = 1;
    static final int SOUTH = 2;
    static final int WEST = 3;

    int currentDirection = NORTH;

    String[] directionNames = {"North", "East", "South", "West"};

    TrafficLightSensorActuator[] trafficLights = new TrafficLightSensorActuator[4];
    VehiclePresenceSensor[] vehicleSensors = new VehiclePresenceSensor[4];
    PedestrianPresenceSensor[] pedestrianSensors = new PedestrianPresenceSensor[4];

    public FourWayIntersectionSimulation() {
        for (int i = 0; i < 4; i++) {
            trafficLights[i] = getDeviceFactory().createDevice(TrafficLightSensorActuator.class, "Traffic Light " + directionNames[i]);
            vehicleSensors[i] = getDeviceFactory().createDevice(VehiclePresenceSensor.class, "Vehicle Sensor " + directionNames[i]);
            pedestrianSensors[i] = getDeviceFactory().createDevice(PedestrianPresenceSensor.class, "Pedestrian Sensor " + directionNames[i]);
        }
    }

    private void switchTrafficLights(int activeDirection) {
        for (int i = 0; i < 4; i++) {
            if (i == activeDirection) {
                trafficLights[i].setLightStatus(LightStatus.GREEN);
            } else {
                trafficLights[i].setLightStatus(LightStatus.RED);
            }
        }
    }

    @Override
    public void simulate(int steps) {
    	System.out.println("====== SIMULATING FOURWAY INTERSECTION ======");
    	DeviceObserver trafficConsoleOutputObserver = new ConsoleOutput(); 
    	trafficLights[0].addObserver(trafficConsoleOutputObserver);
    	
    	DeviceObserver vehicleSensorsHistoryObserver = new HistoryObserver();
    	vehicleSensors[0].addObserver(vehicleSensorsHistoryObserver);
    	
        for (int i = 0; i < steps; i++) {
            System.out.println("STEP: " + i + " (Active Direction: " + directionNames[currentDirection] + ")");

            boolean vehiclePresent = vehicleSensors[currentDirection].isVehiclePresent();
            boolean pedestrianPresent = pedestrianSensors[currentDirection].isPedestrianPresent();

            if (vehiclePresent || pedestrianPresent) {
                switchTrafficLights(currentDirection);
            } else {
                currentDirection = (currentDirection + 1) % 4;
                switchTrafficLights(currentDirection);
            }
        }
    }
}

