package weather;

public class WeatherTracker {
    String currentConditions;
    NotifierFactory notifierFactory = new NotifierFactory();

//    public WeatherTracker() {
//        phone = new Phone();
//        email = new Email();
//    }

    public void setCurrentConditions(String weatherDescription) {
        this.currentConditions = weatherDescription;
        if (weatherDescription == "rainy") {
            String alert = notifierFactory.createNotifier("Phone").generateWeatherAlert(weatherDescription);
            System.out.print(alert);
        }
        if (weatherDescription == "sunny") {
            String alert = notifierFactory.createNotifier("Email").generateWeatherAlert(weatherDescription);
            System.out.print(alert);
        }
    }
}