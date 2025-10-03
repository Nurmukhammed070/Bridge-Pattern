abstract class RemoteControl {
    protected Device device;

    protected RemoteControl(Device device) {
        this.device = device;
    }

    public void togglePower() {
        if (device.isEnabled()) {
            device.powerOff();
        } else {
            device.powerOn();
        }
    }

    public abstract void control();
}