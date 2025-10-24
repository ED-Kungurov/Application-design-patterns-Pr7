public class UpTemperature implements ICommand{
    Fridge fridge;
    public UpTemperature(Fridge fridge) {
        this.fridge = fridge;
    }
    @Override
    public void execute() {
        fridge.fridgeTemper = fridge.fridgeTemper + 1;
        System.out.println("current temperature " + fridge.fridgeTemper);
    }
}