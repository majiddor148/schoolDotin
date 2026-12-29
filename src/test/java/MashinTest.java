import org.junit.jupiter.api.Test;

public class MashinTest {
    @Test
    void main() {
        Mashin myMashin=new Mashin();
        Mashin myMashin2=new Mashin();
        myMashin.brand="BMW";
        myMashin.speed=120;

        myMashin2.brand="ford";
        myMashin2.speed=140;

        myMashin.displayDetails();
//        System.out.println(" mashin brand : "+myMashin.brand);
//        System.out.println(" mashin speed :"+myMashin.speed);
        myMashin2.displayDetails();
//        System.out.println("mashin brand 2 :"+myMashin2.brand);
//        System.out.println("mashin brand 2 :"+myMashin2.speed);


    }

    class Mashin{
        
    String brand;
    int speed;

    void displayDetails(){
        System.out.println(" brand :"+brand + "speed :"+speed);
    }
    }
}
