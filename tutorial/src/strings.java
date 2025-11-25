public class strings {
    public static void main(String[] args) {
        String message = "Hello Diyam";

        //Strings in java are immutable , cannot be changed
        //The String class in Java provides a number of useful methods:
        // startsWith(“a”)
        // endsWith(“a”)
        // length()
        // indexOf(“a”)
        // replace(“a”, “b”)
        // toUpperCase()
        // toLowerCase()
        // trim()

        System.out.println(message.endsWith("m"));
        System.out.println(message.indexOf("m"));
        System.out.println(message.toUpperCase());


        //Escape Sequences
        //If you need to use a backslash or a double quotation mark in a string,
        // you need to prefix it with a backslash. This is called escaping.

        String msg = "Hello \"Diyam\"";
        System.out.println(msg);

        //Common escape sequences:
        // • \\
        // • \”
        // • \n (new line)
        // • \t (tab)

    }
}
