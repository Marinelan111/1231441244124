
public class sample3_5
{
 public static void main(String [] args)
 {
     Car3 car1;
     car1 = new Car3();

     car1.num=1234;
     car1.gas=20.5;

     car1.showCar3();
 }
}

class Car3
{
    int num;
    double gas;

    void show() {
        System.out.println("車號是" + this.num + "\n汽油量是" + this.gas);
    }

    void showCar3()
    {
        System.out.println("開始顯示車子資料");
        show();
    }
}