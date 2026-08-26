public class FanOnCommand implements Command {

    private Fan fan;

    public FanOnCommand(Fan fan) {

        this.fan = fan;
    }

    @Override
    public void execute() {

        System.out.println("Fan ON");
        fan.turnOn();
    }
}