import java.util.Arrays;
public class array {
    public static void main(String[] args) {
        //old way to initialize
        //int[] numbers = new int[5];
        //numbers[0]=1;
        //numbers[1]=2;
        //numbers[2]=3;

        // new way to initialize
        int[] numbers = {3,4,6,2,1};
        Arrays.sort(numbers);// arrays have a fixed length
        // System.out.println(numbers);   "You can't directly print array like this"
        //You have to convert array in string

        System.out.println(Arrays.toString(numbers));

        //multi dimensional array
        int[] [] num = {{3,4,6},{1,5,8}};
        System.out.println(Arrays.deepToString(num));
        //for multi dimensional array we use Arrays.deepToString()
    }
}