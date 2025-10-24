public class MacroIenteringHome implements ICommand{
    TV fridge;
    Light light;
    public MacroIenteringHome(TV fridge, Light light) {
        this.fridge = fridge;
        this.light = light;
    }
    @Override
    public void execute() {
        fridge.oned = true;
        light.oned = true;
        System.out.println("Statment of tv " + fridge.oned + " Statment of light " + light.oned);
    }
}

