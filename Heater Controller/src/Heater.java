
//heater class extening the abstract class appliance

class Heater extends Appliance {
    private int targetTemperature;  //for asking targettemperature of heater
    private int currentTemperature;  //for implementing current temperature
    private HeatingElement element;  //composition
    private Battery battery;          //aggregation

    public Heater(String name, HeatingElement element, Battery battery) {
        super(name);
        this.element = element;
        this.battery = battery;
        this.currentTemperature = 20; // default room temp
    }

    public int getTargetTemperature() {
        return targetTemperature;
    }

    public void setTargetTemperature(int temp) {
        this.targetTemperature = temp;
        log("Target temperature set to: " + temp);
    }

    //overriden class to turn on after checking battery
    public void turnOn() {
        if (battery.getChargeLevel() < 5) {
            System.out.println("Battery too low to turn on heater.");
            log("Attempted to turn on heater with low battery.");
            return;
        }
        powerStatus = true;
        log("Appliance turned ON");
    }
    public HeatingElement getHeatingElement() {
        return element;
    }
    public synchronized int getCurrentTemperature() {
        return currentTemperature;
    }
    public Battery getBattery() {
        return battery;
    }

    public boolean isPowerOn() {
        return powerStatus;
    }

    public synchronized void incrementTemperature() {
        currentTemperature++;
        battery.drain(1); // Drain 1% per cycle
        if (battery.isLow()) {
            System.out.println("Warning: Battery low (" + battery.getChargeLevel() + "%)");
            log("Battery low: " + battery.getChargeLevel() + "%");
        }
    }
//function to start threads
        public void operate() {
        Thread heaterThread = new Thread(new HeatingTask(this));
        Thread monitorThread = new Thread(new MonitorTask(this));

        heaterThread.start();
        monitorThread.start();
    }
}