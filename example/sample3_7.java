
public class sample3_7
{
    public static void main(String[] args)
    {
        Car5 car1;
        car1 = new Car5();

        int number = 1234;
        double gasoline = 20.5;

        car1.setNumGas(number, gasoline);
    }
}


class Car5
{
    int num;
    double gas;

    void  setNumGas(int n, double g)
    {
        System.out.println("將車號設為" + n + "，汽油量設為" + g);
    }

    void show()
    {
        System.out.println("車號是" + num + "\n汽油量是" + gas);
    }
}