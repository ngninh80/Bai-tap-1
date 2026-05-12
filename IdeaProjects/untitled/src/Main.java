public class Main {
    public static void main(String[] args) {
        Car xe = new Car("51A-123.45", "đỏ");
        xe.showInfo();
        xe.accelerate(60);
        xe.brake(20);
        xe.showInfo();
    }
}

class Car {
    private String licensePlate;
    private String color;
    private int speed;

    public Car(String licensePlate, String color) {
        this.licensePlate = licensePlate;
        this.color = color;
        this.speed = 0;
    }

    public void accelerate(int delta) {
        speed += delta;
        System.out.println(licensePlate + " tăng tốc lên " + speed + " km/h");
    }

    public void brake(int delta) {
        speed = Math.max(0, speed - delta);
        System.out.println(licensePlate + " giảm còn " + speed + " km/h");
    }

    public void showInfo() {
        System.out.println("Xe " + licensePlate + " màu " + color
                + " - tốc độ: " + speed + " km/h");
    }
}