interface Pizza {
    int price();
}
class ChePizza implements Pizza{

    @Override
    public int price() {
        return 100;
    }
}

class NullPizza implements Pizza{
    @Override
    public int price() {
        return 0;
    }
}

class PizzaFactory{

   static Pizza getPizza(String type){
        if("Chesse".equalsIgnoreCase(type)){
            return new ChePizza();
        }
        return new NullPizza();
    }
}

public class NullObjectMain {
    public static void main(String[] args) {
        //Pizza pizza = new NullPizza();
        Pizza pizza = PizzaFactory.getPizza("Cheese");
        System.out.println(pizza.price());
    }
}
