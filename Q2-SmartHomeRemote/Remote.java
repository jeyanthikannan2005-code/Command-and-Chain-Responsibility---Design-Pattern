public class Remote {

    private Command command;

    public Remote(Command command) {

        this.command = command;
    }

    public void pressBtn() {

        System.out.println("Remote Button Pressed");
        command.execute();
        System.out.println();
    }
}