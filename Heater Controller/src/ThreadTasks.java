// Heating Task
class HeatingTask implements Runnable {
    private Heater heater;

    public HeatingTask(Heater heater) {
        this.heater = heater;
    }

    @Override

    public void run() {
        int wattage = heater.getHeatingElement().getWattage(); // Get wattage from element
        int delay = 2000 - Math.min(wattage, 1500); // Calculate delay inversely proportional to wattage
        if (delay < 300) delay = 300; // Minimum delay to prevent going too fast
        heater.getBattery().drain(2); // drain 2% per cycle

        if (heater.getBattery().isLow()) {
            heater.log("Battery low! Heater may shut down soon.");
        }

        while (heater.isPowerOn() && heater.getCurrentTemperature() < heater.getTargetTemperature()) {
            try {
                Thread.sleep(delay);
                heater.incrementTemperature();
                heater.log("Heating... Current temp: " + heater.getCurrentTemperature());
            } catch (InterruptedException e) {
                heater.log("Heating interrupted");
            }
        }

        if (heater.getCurrentTemperature() >= heater.getTargetTemperature()) {
            System.out.println("✅ Target temperature reached.");
        }

        heater.log("Target temperature reached or heater turned off.");
    }
}

// Monitor Task
class MonitorTask implements Runnable {
    private Heater heater;

    public MonitorTask(Heater heater) {
        this.heater = heater;
    }

    @Override
    public void run() {
        while (heater.isPowerOn() && heater.getCurrentTemperature() < heater.getTargetTemperature()) {
            try {
                Thread.sleep(4000);
                System.out.println("[Monitor] Temp: " + heater.getCurrentTemperature() + "°C");
            } catch (InterruptedException e) {
                heater.log("Monitor interrupted");
            }
        }
        String endMessage = "Target temperature reached or heater turned off.";
        System.out.println("\n[Heater] " + endMessage);
        heater.log(endMessage);
    }
}
