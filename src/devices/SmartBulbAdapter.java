package devices;

import thirdparty.ThirdPartyBulb;

public class SmartBulbAdapter implements SmartDevice {

    private final ThirdPartyBulb bulb;

    public SmartBulbAdapter(ThirdPartyBulb bulb) {
        this.bulb = bulb;
    }

    @Override
    public void turnOn() {
        bulb.switchOn();
    }

    @Override
    public void turnOff() {
        bulb.switchOff();
    }

    @Override
    public String getStatus() {
        return bulb.checkPower() ? "ON." : "OFF.";
    }
}
