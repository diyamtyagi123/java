public class casting {
    public static void main(String[] args) {

        // Implicit: happens automatically when we store a value in a larger or more precise data type.
        // byte >> short >> int >> long >> float >> double
        short x=1;
        int y = x+2;
        System.out.println(y);

        // Explicit: we do it manually.
        double a=1;
        int b = (int)a + 3 ;
        System.out.println(b);

        // string to number
        String c ="1";
        int d = Integer.parseInt(c) + 4;
        System.out.println(d);
    }
}


//To convert a string to a number, we use one of the following methods:
// • Byte.parseByte(“1”)
// • Short.parseShort(“1”)
// • Integer.parseInt(“1”)
// • Long.parseLong(“1”)
// • Float.parseFloat(“1.1”)
// • Double.parseDouble(“1.1”)