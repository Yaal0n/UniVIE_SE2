package trafficmonitoring;

import simulationStrategies.*;

public class Main {
    public static void main(String[] args) {
    	SimulationStrategy singleTrafficLight = new SingleTrafficLightSimulation();
    	TrafficSimulation trafficSimulation = new TrafficSimulation(singleTrafficLight);
     
        int simulationSteps = 10;

        trafficSimulation.runSimulation(simulationSteps);
        
        SimulationStrategy fourWayIntersection = new FourWayIntersectionSimulation();
        trafficSimulation.setSimulationStrategy(fourWayIntersection);
        
        trafficSimulation.runSimulation(simulationSteps);

        System.out.println("Simulation completed.\n\n");
    }
}
