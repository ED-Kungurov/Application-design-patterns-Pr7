public class TVon implements ICommand{
        TV fridge;
    public TVon(TV fridge) {
            this.fridge = fridge;
        }
        @Override
        public void execute() {
            fridge.oned = false;
            System.out.println("Statment of TV " + fridge.oned);
        }
    }

