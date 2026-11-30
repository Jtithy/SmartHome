package decorator;

import devices.SmartDevice;

//Concrete decorator class that adds energy monitoring functionality to a smart device
public class EnergyMonitoringDecorator extends SmartDeviceDecorator {

    public EnergyMonitoringDecorator(SmartDevice device) {
        super(device);
    }

    @Override
    public void turnOn() {
        super.turnOn();
        System.out.println("Energy monitoring enabled.");
    }

    @Override
    public void turnOff() {
        super.turnOff();
        System.out.println("Energy monitoring disabled.");
    }

}
