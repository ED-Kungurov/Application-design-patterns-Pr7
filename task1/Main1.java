public class Main1 {
    public static void main(String[] args) {
        Fridge fridge = new Fridge();
        Light light = new Light();
        TV tv = new TV();
        FridgeOff fridgeOff = new FridgeOff(fridge);
        LightOff lightOff = new LightOff(light);
        TVoff tvoff = new TVoff(tv);
        FridgeOn fridgeOn = new FridgeOn(fridge);
        LightOn lightOn = new LightOn(light);
        TVon tvOn = new TVon(tv);
        LoverTemperature loverTemperature = new LoverTemperature(fridge);
        UpTemperature upTemperature = new UpTemperature(fridge);
        MacroIenteringHome enter = new MacroIenteringHome(tv, light);
        MacroileavingHome leave = new MacroileavingHome(tv, light);
        RemoteControl control = new RemoteControl();
        control.doCommand(fridgeOn);
        control.doCommand(lightOn);
        control.doCommand(tvOn);
        control.doCommand(loverTemperature);
        control.doCommand(upTemperature);
        control.doCommand(lightOff);
        control.doCommand(tvoff);
        control.doCommand(fridgeOff);
        control.doCommand(tvoff);
        control.doCommand(enter);
        control.doCommand(leave);
        control.toNotDoCommand();
        control.allCommands();
    }
}
