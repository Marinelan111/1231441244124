
public class sample3_4
{
    public static void main(String[] args)
    {
    Car1 car1;
    car1 = new Car1();

    car1.num = 1234;
    car1.gas = 20.5;
    }
}

/*class Car1{
    int num;
    double gas;

    void show()
    {
        System.out.println("車號是" + num + "\n汽油量是" + gas);
    }
}*/
class Car1{
    int num;
    double gas;

    void show(){
        System.out.println("車號是" + this.num + "\n汽油量是" + this.gas);
    }
}

