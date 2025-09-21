package Task4;

public class Weather {
    String cityName;
    double temperature;

    public Weather(String cityName ,double temperature) {
        this.cityName = cityName;
        this.temperature = temperature;
    }

    public boolean isHot() {
        System.out.println("30 dereceden yukseksdirmi?");
        System.out.println("Havanin  temperaturu " + cityName + " şeherinde " + temperature );
        return temperature >30;
    }

    @Override
    public String toString() {
        return "Weather " +
                "cityName=" + cityName +
                ", temperature=" + temperature;
    }

}
