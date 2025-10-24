public class FridgeOn implements ICommand{
    Fridge fridge;
    public FridgeOn(Fridge fridge) {
        this.fridge = fridge;
    }
    @Override
    public void execute() {
        fridge.oned = false;
        System.out.println("Statment of fridge " + fridge.oned);
    }
}