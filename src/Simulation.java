public class Simulation {
    private TrafficLight currentLight;

    public Simulation() {
        this.currentLight = TrafficLight.RED;
    }

    public void changeColor(TrafficLight light) {
        switch (light) {
            case RED:
                currentLight = TrafficLight.GREEN;
                break;
            case GREEN:
                currentLight = TrafficLight.YELLOW;
                break;
            case YELLOW:
                currentLight = TrafficLight.RED;
                break;
        }
    }

    public TrafficLight getCurrentLight() {
        return currentLight;
    }
    @Override
    public String toString() {
        return "Simulation Status: " + currentLight.toString();
    }
}