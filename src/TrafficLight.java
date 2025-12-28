public enum TrafficLight {
    RED, YELLOW, GREEN;

    @Override
    public String toString() {
        return "The light is now: " + this.name();
    }
}
