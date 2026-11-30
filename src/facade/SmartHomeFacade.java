package facade;

import config.ConfigurationManager;
import decorator.*;
import devices.*;
import factory.DeviceFactory;
import thirdparty.ThirdPartyBulb;

public class SmartHomeFacade {

    private final SmartDevice light;
    private final SmartDevice fan;
    private final SmartDevice ac;
    private final SmartDevice smartBulb;
    private final ConfigurationManager config;

    //Constructor
    public SmartHomeFacade() {
        config = ConfigurationManager.getInstance();

        light = new NotificationDecorator(
                new EnergyMonitoringDecorator(
                        DeviceFactory.createDevice("Light")
                )
        );

        fan = DeviceFactory.createDevice("Fan");

        ac = DeviceFactory.createDevice("AC");

        smartBulb = new SmartBulbAdapter(
                new ThirdPartyBulb()
        );
    }

    public void configureHome(String homeName) {
        config.setHomeName(homeName);
    }

    public void startHome() {

        System.out.println("Welcome to " + config.getHomeName());

        light.turnOn();
        fan.turnOn();
        ac.turnOn();
        smartBulb.turnOn();
    }

    public void shutdownHome() {

        System.out.println("Shutting down " + config.getHomeName());

        light.turnOff();
        fan.turnOff();
        ac.turnOff();
        smartBulb.turnOff();
    }

    public void showDeviceStatuses() {

        System.out.println("Light Status: " + light.getStatus());
        System.out.println("Fan Status: " + fan.getStatus());
        System.out.println("AC Status: " + ac.getStatus());
        System.out.println("Smart Bulb Status: " + smartBulb.getStatus());
    }
}
