interface Chair {
    void sitOn();
}

interface Table {
    void use();
}

class ModernChair implements Chair {
    @Override
    public void sitOn() {
        System.out.println("Sitting on a modern chair!");
    }
}

class ModernTable implements Table {
    @Override
    public void use() {
        System.out.println("Sitting on a modern table!");
    }
}

class VictorianChair implements Chair {
    @Override
    public void sitOn() {
        System.out.println("Sitting on a victoria chair!");
    }
}

class VictorianTable implements Table {
    @Override
    public void use() {
        System.out.println("Sitting on a victoria table!");
    }
}


interface FurnitureFactory {
    Chair createChair();

    Table createTable();
}

class ModernFurnitureFactory implements FurnitureFactory {
    @Override
    public Chair createChair() {
        return new ModernChair();
    }

    @Override
    public Table createTable() {
        return new ModernTable();
    }
}

class VictorianFurnitureFactory implements FurnitureFactory {
    @Override
    public Chair createChair() {
        return new VictorianChair();
    }

    @Override
    public Table createTable() {
        return new VictorianTable();
    }
}

public class AbstractFactoryMain {
    public static void main(String[] args) {
        FurnitureFactory modernFurnitureFactory = new ModernFurnitureFactory();
        Chair modernChair = modernFurnitureFactory.createChair();
        Table modernTable = modernFurnitureFactory.createTable();
        modernChair.sitOn();
        modernTable.use();
    }
}
