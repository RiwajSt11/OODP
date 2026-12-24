package workshop5;

class Duck {
    public void swim() {
        System.out.println("Duck is swimming");
    }
}

interface Quackable {
    void quack();
}

class RealDuck extends Duck implements Quackable {
    public void quack() {
        System.out.println("Duck is quacking");
    }
}

class WoodenDuck extends Duck {
    // Wooden duck cannot quack
}

public class Task7 {
    public static void main(String[] args) {

        RealDuck realDuck = new RealDuck();
        realDuck.swim();
        realDuck.quack();

        WoodenDuck woodenDuck = new WoodenDuck();
        woodenDuck.swim();
    }
}
