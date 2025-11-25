import java.util.Date;

public class DataTypes {
    public static void main(String[] args) {
        // Primitive Data Types
        int age = 30; //can be changed in next line
        long viewsCount = 3_321_456_789L;
        float price = 10.99F;
        char letter = 'A';
        boolean canVote = false;
        //System.out.println(age);

        // Reference Data Types
        Date now = new Date();
        System.out.println(now);
        //These types don’t store the actual objects in memory.
        // They store the reference (or the address of) an object in memory.
    }
}
