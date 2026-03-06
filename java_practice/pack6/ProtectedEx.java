package pack6;
import pack5.display;
public class ProtectedEx {

    public static void main(String[] args) {

        ProtectedExample obj = new ProtectedExample();

        System.out.println("Accessing protected variable: " + obj.x);
        obj.display();

    }

}
