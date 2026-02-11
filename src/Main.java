import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {

        ArrayList<Restaurant> restaurants = new ArrayList<>();
        restaurants.add(new Restaurant("New York", 10));
        restaurants.add(new Restaurant("Casa Paco", 10));
        restaurants.add(new Restaurant("Ginos", 5));
        restaurants.add(new Restaurant("Albatros", 7));

        Collections.sort(restaurants, (r1, r2) -> r1.compare(r1,r2));

        Restaurant duplicated = new Restaurant("New York", 10);
        Restaurant notDuplicated = new Restaurant("Fermoso", 10);

        addNewRestaurant(restaurants, duplicated);
        addNewRestaurant(restaurants, notDuplicated);

        for (Restaurant restaurant : restaurants) {
            System.out.println(restaurant.getName() + " :: Score: " + restaurant.getScore());
        }
    }

    private static void addNewRestaurant(ArrayList<Restaurant> restaurants, Restaurant r) {
        if (restaurants.contains(r)) {
            System.err.println("¡El restaurante está duplicado!");
        } else {
            restaurants.add(r);
            System.out.println("Restaurante añadido.");
        }
    }
}