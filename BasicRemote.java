class BasicRemote extends RemoteControl {
    public BasicRemote(Device device) {
        super(device);
    }

    @Override
    public void control() {
        System.out.println("Basic Remote in use...");
        togglePower();
    }
}