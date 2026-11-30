package decorator;

import devices.SmartDevice;

public class NotificationDecorator extends SmartDeviceDecorator {

    public NotificationDecorator(SmartDevice smartDevice) {
        super(smartDevice);
    }

    @Override
    public void turnOn() {
        super.turnOn();
        System.out.println("Notification: Device turned ON.");
    }

    @Override
    public void turnOff() {
        super.turnOff();
        System.out.println("Notification: Device turned OFF.");
    }
}
