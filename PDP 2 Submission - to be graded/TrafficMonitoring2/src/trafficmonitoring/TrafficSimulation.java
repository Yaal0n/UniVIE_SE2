package trafficmonitoring;

import simulationStrategies.SimulationStrategy;

public class TrafficSimulation {
	private SimulationStrategy simulationStrategy;
	
	public TrafficSimulation(SimulationStrategy strategy) {
		simulationStrategy = strategy;
	}
	
	public void setSimulationStrategy(SimulationStrategy newStrategy) {
		simulationStrategy = newStrategy;
	}
	
	public void runSimulation(int steps) {
		simulationStrategy.simulate(steps);
	}
}
