public class SmartHomeDevices {
    interface Switchable {
        void turnOn();
        void turnOff();
    }

    interface Adjustable {
        void setLevel(int level);
    }

    static class SmartLight implements Switchable, Adjustable {
        private boolean on;
        private int brightness = 50;

        @Override public void turnOn() { on = true; }
        @Override public void turnOff() { on = false; }
        @Override public void setLevel(int level) {
            if (level < 0 || level > 100) throw new IllegalArgumentException("Level must be 0-100");
            brightness = level;
        }
        void status() {
            System.out.println(on ? "Light on at " + brightness + "%" : "Light off");
        }
    }

    public static void main(String[] args) {
        SmartLight light = new SmartLight();
        Switchable power = light;
        Adjustable dimmer = light;
        power.turnOn();
        dimmer.setLevel(75);
        light.status();
        power.turnOff();
        light.status();
    }
}
