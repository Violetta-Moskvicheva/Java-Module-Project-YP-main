import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.println("Hello world!");

    Scanner scanner = new Scanner(System.in);
    Race race = new Race();

        for (int i = 1; i <= 3; i++) {
        System.out.println("Введите название машины №" + i + ":");
        String name = scanner.next();

        int speed;
        while (true) {
            System.out.println("Введите скорость машины №" + i + " (от 1 до 250):");
            if (scanner.hasNextInt()) {
                speed = scanner.nextInt();
                if (speed > 0 && speed < 250) {
                    break;
                } else {
                    System.out.println("Ошибка. Введите число от 1 до 250.");
                }
            } else {
                System.out.println("Ошибка. Введите целое число.");
                scanner.next();
            }
        }
        Car car = new Car(name, speed);
        race.checkNewCar(car);
    }

        System.out.println("Самая быстрая машина: " + race.getLeaderName());
        scanner.close();
    }


}

class Car {
    String name;
    int speed;

    public Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }
}

class Race {
    private String leaderName = "";
    private int leaderDistance = 0;

    void checkNewCar(Car car) {
        int distance = 24 * car.getSpeed();
        if (distance > leaderDistance) {
            leaderDistance = distance;
            leaderName = car.getName();
        }
    }

    String getLeaderName() {
        return leaderName;
    }
}
