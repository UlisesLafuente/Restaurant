import java.util.Comparator;
import java.util.Objects;

public class Restaurant implements Comparator<Restaurant> {

    private final String name;
    private final int score;

    public Restaurant(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public int compare(Restaurant r1, Restaurant r2) {
            return r1.getName().compareTo(r2.getName());
    }

    public String getName() {
        return this.name;
    }
    public int getScore() {
        return this.score;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (getClass() != o.getClass()) {
            return false;
        }
        Restaurant other = (Restaurant) o;
        return this.name.equals(other.name) && Objects.equals(this.score, other.score);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, score);
    }
}
