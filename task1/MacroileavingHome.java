public class MacroileavingHome implements ICommand{
    TV fridge;
    Light light;
    public MacroileavingHome(TV fridge, Light light) {
        this.fridge = fridge;
        this.light = light;
    }
    @Override
    public void execute() {
        fridge.oned = false;
        light.oned = false;
        System.out.println("Statment of tv " + fridge.oned + " Statment of light " + light.oned);
    }
}

