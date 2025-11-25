abstract class BasePizza {
    abstract int cost();
}

class FarmHousePizza extends BasePizza {
    @Override
    int cost() {
        return 100;
    }
}

class PaneerPizza extends BasePizza {

    @Override
    int cost() {
        return 200;
    }
}

class CheesePizza extends BasePizza {

    @Override
    int cost() {
        return 300;
    }
}

abstract class ToppingDecorator extends BasePizza {

}

class ExtrachessePizzaDecorator extends ToppingDecorator {

    BasePizza basePizza;

    public ExtrachessePizzaDecorator(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    int cost() {
        return basePizza.cost() * 10;
    }
}

class ExtraPannerPizzaDecorator extends ToppingDecorator {
    BasePizza basePizza;

    public ExtraPannerPizzaDecorator(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    int cost() {
        return basePizza.cost() * 20;
    }
}


public class DecoratorMain {
    public static void main(String[] args) {
      BasePizza pizza = new PaneerPizza();
      System.out.println(pizza.cost());
      BasePizza pizza1 = new ExtrachessePizzaDecorator(pizza);
      System.out.println(pizza1.cost());
      BasePizza pizza2 = new ExtrachessePizzaDecorator(pizza1);
      System.out.println(pizza2.cost());
    }
}
