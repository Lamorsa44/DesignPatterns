package behavioral.mediator;

public class Mediator {

    private final PedestrianCrossingLight pedestrianCrossingLight;
    private final TrafficLight trafficLight;

    public Mediator(PedestrianCrossingLight pedestrianCrossingLight, TrafficLight trafficLight) {
        this.pedestrianCrossingLight = pedestrianCrossingLight;
        this.trafficLight = trafficLight;
    }

    public void changeTrafficToGreen() {
        pedestrianCrossingLight.changeToRed();
        trafficLight.changeToGreen();
    }

    public void changeToAmber() {
        trafficLight.changeToAmber();
    }

    public void changeTrafficToRed() {
        trafficLight.changeToRed();
        pedestrianCrossingLight.changeToGreen();
    }
}
