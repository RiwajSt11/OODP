package workshop5;

class Engine {
    void start() {
        System.out.println("Engine is running");
    }
}

class Car {
    private Engine engine;

    Car(Engine engine) {
        this.engine = engine;
    }

    void startCar() {
        engine.start();
        System.out.println("Car is running");
    }
}

public class Task12 {
    public static void main(String[] args) {

        Engine engine = new Engine();

        Car car = new Car(engine);

        car.startCar();

        car = null;

        System.out.println("Car is removed.");

        // Engine still exists independently
        engine.start();
    }
}

