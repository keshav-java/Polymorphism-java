import java.util.SortedMap;

public class Car extends Vechile{
    @Override
    public void service() {
        super.service();
        System.out.println("car is serviced");
    }
}
