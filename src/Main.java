//Import devices

import facade.SmartHomeFacade;

public class Main {

    public static void main(String[] args) {

        SmartHomeFacade home = new SmartHomeFacade();

        home.configureHome("My Smart Home");

        System.out.println("========== SMART HOME SYSTEM ==========");

        System.out.println("\n--- Starting Smart Home ---");
        home.startHome();

        System.out.println("\n--- Device Status ---");
        home.showDeviceStatuses();

        System.out.println("\n--- Shutting Down Smart Home ---");
        home.shutdownHome();

        System.out.println("\n--- Final Device Status ---");
        home.showDeviceStatuses();

        System.out.println("\n========== SYSTEM SHUTDOWN ==========");
    }
}
