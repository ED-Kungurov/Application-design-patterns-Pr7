public class TVoff implements ICommand{
    TV fridge;
    public TVoff(TV fridge) {
        this.fridge = fridge;
    }
    @Override
    public void execute() {
        fridge.oned = false;
        System.out.println("Statment of fridge " + fridge.oned);
    }
}
