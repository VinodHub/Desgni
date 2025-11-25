import java.util.ArrayList;
import java.util.List;

interface Area{
    double area();
}

class Rect implements Area{
    double length;
    double width;
    public Rect(double length, double width){
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }
}
class Sqr implements Area{
    double length;

    public Sqr(double length){
        this.length = length;
    }

    @Override
    public double area() {
        return length * length;
    }
}
public class OpenCloseMain {

    public static void main(String[] args) {
        List<Area> areas = new ArrayList<>();
        areas.add(new Rect(2.0, 3.0));
        areas.add(new Sqr(4.0));
        areas.forEach(a -> System.out.println(a.area()));
    }
}
