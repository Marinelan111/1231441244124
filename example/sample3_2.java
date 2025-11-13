

public class sample3_2
{
    public static void main(String[] args)
    {
        Vehicle car1;
        car1 = new Vehicle();

        car1.num = 1234;
        car1.gas = 20.5;

        System.out.println("車號是" + car1.num + "\n汽油量是" + car1.gas);
    }
}


class Vehicle
{
    int num;
    double gas;
}


