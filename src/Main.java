//Import devices

import config.ConfigurationManager;
import decorator.EnergyMonitoringDecorator;
import decorator.NotificationDecorator;
import devices.*;
import factory.DeviceFactory;
import thirdparty.ThirdPartyBulb;

public class Main {

    public static void main(String[] args) {

        //Smart Device instances
        SmartDevice light = new Light();
        SmartDevice fan = new Fan();
        SmartDevice ac = new AC();

        light.turnOn();
        fan.turnOn();
        ac.turnOn();
        System.out.println("Light status: " + light.getStatus());
        System.out.println("Fan status: " + fan.getStatus());
        System.out.println("AC status: " + ac.getStatus());
        System.out.println();

        light.turnOff();
        fan.turnOff();
        ac.turnOff();
        System.out.println();

        //Configuration Manager instance
        ConfigurationManager config1
                = ConfigurationManager.getInstance();

        config1.setHomeName("SmartHome");

        ConfigurationManager config2
                = ConfigurationManager.getInstance();

        System.out.println("Home Name: " + config2.getHomeName());

        System.out.println(config1 == config2);

        //Device Factory usage
        SmartDevice factoryLight = DeviceFactory.createDevice("Light");
        SmartDevice factoryFan = DeviceFactory.createDevice("Fan");
        SmartDevice factoryAC = DeviceFactory.createDevice("AC");

        System.out.println("Factory Light status: " + factoryLight.getStatus());
        System.out.println("Factory Fan status: " + factoryFan.getStatus());
        System.out.println("Factory AC status: " + factoryAC.getStatus());
        System.out.println();

        factoryLight.turnOn();
        factoryFan.turnOn();
        factoryAC.turnOn();
        System.out.println();

        //Third-party device integration using Adapter pattern
        ThirdPartyBulb thirdPartyBulb = new ThirdPartyBulb();
        SmartDevice adaptedBulb = new SmartBulbAdapter(thirdPartyBulb);
        adaptedBulb.turnOn();
        System.out.println("Adapter Bulb Status: " + adaptedBulb.getStatus());

        adaptedBulb.turnOff();
        System.out.println("Adapter Bulb Status: " + adaptedBulb.getStatus());

        // Decorator Pattern
        SmartDevice monitoredLight = new EnergyMonitoringDecorator(new Light());

        monitoredLight.turnOn();

        System.out.println("Monitored Light Status: " + monitoredLight.getStatus());

        monitoredLight.turnOff();

        // Multiple Decorators
        SmartDevice decoratedLight
                = new NotificationDecorator(
                        new EnergyMonitoringDecorator(
                                new Light()
                        )
                );

        decoratedLight.turnOn();

        System.out.println("Decorated Light Status: " + decoratedLight.getStatus());

        decoratedLight.turnOff();
    }
}
