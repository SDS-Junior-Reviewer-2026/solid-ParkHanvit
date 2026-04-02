package greeter;

public class GreeterFactory {
    public GreeterFactory(){
    }

    public GreeterInterface createGreeter(String formality){
        if (formality == "formal") {
            return new FormalGreeter();
        }

        if (formality == "casual") {
            return new CasualGreeter();
        }

        if (formality == "intimate") {
            return new IntimateGreeter();
        }

        return new DefaultGreeter();
    }
}
