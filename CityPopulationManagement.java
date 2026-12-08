import java.util.TreeMap;
import java.util.Map;

public class CityPopulationManagement {
    public static void main(String[] args) {

        TreeMap<String, Integer> cities = new TreeMap<>();

        cities.put("Mumbai", 20400000);
        cities.put("Delhi", 16700000);
        cities.put("Hyderabad", 10500000);
        cities.put("Chennai", 7200000);
        cities.put("Bangalore", 13000000);

        cities.put("Chennai", 8000000);

        System.out.println("Cities in Alphabetical Order:");
        for (Map.Entry<String, Integer> city : cities.entrySet()) {
            System.out.println(city.getKey() + " : " + city.getValue());
        }

        String highestCity = "";
        int highestPopulation = 0;

        for (Map.Entry<String, Integer> city : cities.entrySet()) {
            if (city.getValue() > highestPopulation) {
                highestPopulation = city.getValue();
                highestCity = city.getKey();
            }
        }

        System.out.println("\nCity with Highest Population:");
        System.out.println(highestCity + " : " + highestPopulation);

        System.out.println("\nCities with Population Above 10 Lakh:");
        for (Map.Entry<String, Integer> city : cities.entrySet()) {
            if (city.getValue() > 1000000) {
                System.out.println(city.getKey() + " : " + city.getValue());
            }
        }
    }
}