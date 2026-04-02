package weather;

public class NotifierFactory {

    public Notifier createNotifier(String notifierType) {
        if(notifierType == "Phone") return new Phone();
        if(notifierType == "Email")  return new Email();
        return null;
    }
}
