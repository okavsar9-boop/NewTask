public class Main {
    public static void main(String[] args) {
        Simulation simulator = new Simulation();

        for (int i = 0; i < 6; i++) {
            System.out.println(simulator);
            simulator.changeColor(simulator.getCurrentLight());
        }
    }
}