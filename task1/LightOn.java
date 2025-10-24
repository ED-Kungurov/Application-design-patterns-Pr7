public class LightOn implements ICommand{
    Light fridge;
    public LightOn(Light fridge) {
        this.fridge = fridge;
    }
    @Override
    public void execute() {
        fridge.oned = false;
        System.out.println("Statment of light " + fridge.oned);
    }
}
