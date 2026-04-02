package greeter;

public class Greeter {
    String formality;
    GreeterFactory greeterFactory = new GreeterFactory();

    public String greet() {
        return greeterFactory.createGreeter(formality).greet();
    }

    public void setFormality(String formality) {
        this.formality = formality;
    }
}