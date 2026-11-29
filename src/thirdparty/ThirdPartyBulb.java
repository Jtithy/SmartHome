// A simple third-party bulb implementation. 
package thirdparty;

public class ThirdPartyBulb {

    private boolean powerOn = false;

    public void switchOn() {
        powerOn = true;
        System.out.println("Third-party bulb is switched on.");
    }

    public void switchOff() {
        powerOn = false;
        System.out.println("Third-party bulb is switched off.");
    }

    public boolean checkPower() {
        return powerOn;
    }
}
