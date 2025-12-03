package prac_Inheritance2;

public class Main {
    public static void main (String[] args) throws Exception {
        Vehicle v1 = new Car("Honda", 180, 4);
        Vehicle v2 = new Motorcycle("Yamaha", 160, 400);
        Car c1 = new Car("BMW", 250, 4);

        v1.describe();
        v2.describe();
        System.out.println(c1.honk());
        //System.out.println(v1.honk()); error เพราะไม่ได้สร้างด้วย Car เลยใช้ Method Car ไม่ได้

        if (v1.getPowerScore() > v2.getPowerScore()) {
            if (v1.getPowerScore() > c1.getPowerScore()) {
                System.out.println(String.format("Fastest is: %s",v1.getBrand()));
            }
         
        }
        else if (v2.getPowerScore() > v1.getPowerScore()) {
            if (v2.getPowerScore() > c1.getPowerScore()) {
                System.out.println(String.format("Fastest is: %s",v2.getBrand()));
            }
        }
        else {
            System.out.println(String.format("Fastest is: %s",c1.getBrand()));
        }
    }
}
