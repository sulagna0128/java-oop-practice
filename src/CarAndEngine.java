public class CarAndEngine {
    static class Car {
        private final String model;
        private final Engine engine;

        // Engine is owned by the car, created internally and not exposed.
        private static class Engine {
            private boolean running;
            void start() { running = true; }
            void stop() { running = false; }
        }

        Car(String model) {
            this.model = model;
            this.engine = new Engine();
        }
        void start() { engine.start(); }
        void stop() { engine.stop(); }
        void status() {
            System.out.println(model + ": " + (engine.running ? "Running" : "Stopped"));
        }
    }

    public static void main(String[] args) {
        Car car = new Car("City Car");
        car.start();
        car.status();
        car.stop();
        car.status();
    }
}
