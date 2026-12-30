import org.junit.jupiter.api.Test;

public class tamrinObjectOrianted {

    @Test
    void tamrin_1() {
        Book book1 = new Book();
        book1.title = "JAVA";
        book1.author = "james";
        book1.price = 23.5;

        book1.displayinfo();
    }

    class Book {
        String title;
        String author;
        double price;

        void displayinfo() {
            System.out.println("title : " + title);
            System.out.println("author : " + author);
            System.out.println("price : " + price);
        }
    }

    @Test
    void tamrin_2() {
        Student myStudent=new Student();
        myStudent.name="majid";
        myStudent.grade=75;

        myStudent.disPlayDetails();
        if (myStudent.isPaseed()){
            System.out.println(myStudent.name + " :has paseed");
        }else {
            System.out.println(myStudent.name + " :has filed");
        }
    }

    class Student {
        String name;
        int grade;

        void disPlayDetails() {
            System.out.println("name : " + name);
            System.out.println("grade :" + grade);
        }

        boolean isPaseed() {
            return grade >= 60;
        }
    }
}
