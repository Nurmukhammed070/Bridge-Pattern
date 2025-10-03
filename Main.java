public class Main {
    public static void main(String[] args) {
        Device tv = new TV();
        Device light = new Light();

        RemoteControl basicRemote = new BasicRemote(tv);
        RemoteControl advancedRemote = new AdvancedRemote(light);

        basicRemote.control();

        System.out.println();
        advancedRemote.control();
    }
}
