import java.util.ArrayList;
import java.util.List;

public class GenericsContainer <T>{
    private List<T> items;

    //constructor
    public GenericsContainer() {
        items = new ArrayList<>();
    }

    public void add(T item){
        items.add(item);
    }

    @Override
    public String toString() {
        return "Container contents: " + items;
    }
}
