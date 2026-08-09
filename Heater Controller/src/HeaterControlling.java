import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

//Main class
public class HeaterControlling {
    public static void main(String[] args) {

        //object creation representing composition and aggregation
        HeatingElement element = new HeatingElement(1500); //composition
        Battery battery = new Battery(100);              //Aggregation
        Heater heater = new Heater("Room Heater", element, battery); //creating heater object

        Scanner scanner = new Scanner(System.in);
        int choice;  //variable to enter choice

        //loop for displaying the menu
        do {
            System.out.println("\n--- Heater Menu ---");
            System.out.println("1. Turn ON Heater");
            System.out.println("2. Set Target Temperature");
            System.out.println("3. Show Status");
            System.out.println("4. Charge Battery");
            System.out.println("5. Turn OFF Heater");
            System.out.println("6. Clear Log File");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = scanner.nextInt(); //input choice


        //Sewitch case to operate on heater according to choice
            switch (choice) {
                case 1:
                    heater.turnOn(); //turns on the heater

                    //if statment that checks if the temp is not set then prompt to set temp
                    if (heater.getTargetTemperature() == 0) {
                        System.out.print("Enter target temperature (°C): ");
                        int temp = scanner.nextInt();
                        heater.setTargetTemperature(temp); //set the target temp to function
                    }
                    heater.operate(); //starts the heating and monitoring thread
                    break;
                case 2:
                    //setting temp manually
                    System.out.print("Enter target temperature (°C): ");
                    int temp = scanner.nextInt();
                    heater.setTargetTemperature(temp);
                    break;
                case 3:
                    //showing the status of heater(on/off) ,battery level,current temp
                    heater.showStatus();
                    System.out.println("Current Temp: " + heater.getCurrentTemperature() + "°C");
                    System.out.println("Battery Level: " + battery.getChargeLevel() + "%");
                    break;
                case 4:
                    //this will ask user to charge battery and how much to charge when its low
                    System.out.print("Enter charge amount (%): ");
                    int per = scanner.nextInt();
                    battery.charge(per);
                    System.out.println("Battery charged to: " + battery.getChargeLevel() + "%");
                    break;
                case 5:
                    //will trun off the heater and threads
                    heater.turnOff();
                    break;
                case 6:
                    //this will clear the log file
                    try (FileWriter fw = new FileWriter("heater_log.txt", false)) {
                        fw.write("");
                        System.out.println("Log file cleared.");
                    } catch (IOException e) {
                        System.out.println("Error clearing log file: " + e.getMessage());
                    }
                    break;

                case 7:
                    //this will exit the program first checks
                    if (heater.isPowerOn()) {
                        heater.turnOff();  // Only turn off if it's still ON
                    }
                    System.out.println("Exiting...");
                    break;


                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        scanner.close();
    }
}