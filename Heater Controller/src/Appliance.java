import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

// Base class
abstract class Appliance {
    protected boolean powerStatus;
    protected String name;

    public Appliance(String name) {
        this.name = name;
        this.powerStatus = false;
    }
//trun on the appliance
    public void turnOn() {
        powerStatus = true;
        log("Appliance turned ON");
    }


//turn off the appliance
    public void turnOff() {
        powerStatus = false;
        log("Appliance turned OFF");
    }

//status update
    public void showStatus() {
        System.out.println("Status: " + (powerStatus ? "ON" : "OFF"));
    }


    //abstract function will use in other class(showing polymorphism)
    public abstract void operate();

    //saving all the details to log file
    public void log(String message) {
        try (FileWriter fw = new FileWriter("heater_log.txt", true)) {
            // Get current timestamp
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String timestamp = now.format(formatter);

            // Write timestamped message to log file
            fw.write("[" + timestamp + "] " + message + "\n");
        } catch (IOException e) {
            System.out.println("Logging error: " + e.getMessage());
        }
    }
}