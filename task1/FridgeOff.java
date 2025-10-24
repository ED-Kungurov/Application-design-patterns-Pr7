public class FridgeOff implements ICommand{
    Fridge fridge;
    public FridgeOff(Fridge fridge) {
        this.fridge = fridge;
    }
    @Override
    public void execute() {
        fridge.oned = false;
        System.out.println("Statment of fridge " + fridge.oned);
    }
}
