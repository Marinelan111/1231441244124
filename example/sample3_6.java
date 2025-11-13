
public class sample3_6
{
    public static void main(String[] args)
    {
        Car4 car1;
        car1 = new Car4();

        car1.setNum(1234);
        car1.setGas(20.5);
    }
}

class Car4
{
    int num;
    double gas;

    void setNum(int n)
    {
        System.out.println("將車號設為" + n);
    }

    void setGas(double g)
    {
        System.out.println("將汽油量設為" + g);
    }
}
