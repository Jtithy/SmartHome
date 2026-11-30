package decorator;

import devices.SmartDevice;

public abstract class SmartDeviceDecorator implements SmartDevice {

    SmartDevice smartDevice;

    public SmartDeviceDecorator(SmartDevice smartDevice) {
        this.smartDevice = smartDevice;
    }

    @Override
    public void turnOn() {
        smartDevice.turnOn();
    }

    @Override
    public void turnOff() {
        smartDevice.turnOff();
    }

    @Override
    public String getStatus() {
        return smartDevice.getStatus();
    }

}
