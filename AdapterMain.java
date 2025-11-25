//convert weight from pound to kg

interface WeightCalculator{
    int calculate();
}

class PoundWeight implements WeightCalculator{


    @Override
    public int calculate() {
        return 10;
    }
}

interface Adapter{
    void request();
}

class ConcreateAdapter implements Adapter{

    WeightCalculator weightCalculator;
    public ConcreateAdapter(WeightCalculator weightCalculator){
        this.weightCalculator = weightCalculator;
    }
    @Override
    public void request() {
           int temp = weightCalculator.calculate();
           int result = temp * 50;
    }
}


public class AdapterMain {
}
