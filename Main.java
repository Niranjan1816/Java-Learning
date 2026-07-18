public class Main {
            // public is access modifier 
            // class key word
            // Main is class name
            // class name == file name 


            // main() is the entry point for the program 
            // JVM starts execution from here
            // void means this method does not return any value.
            // why static ...??
            // -> wkt main() is the method inside class , also wkt program starts here after calling main
            // to call member function / method first we need to create a object obj , then  main obj = new main(); // obj creation
            // who is going to do that , JVM doesnt know
            // Because it is "static Method", it belongs to the class, not to an object.
            // so JVM directly call main fun like -->> Main.main(args)  instaed of creating obj.
    public static void main(String[] args) {

        System.out.println("Hello Niranjan!");

    }

}

/*
Q: Why is main() declared static?
Answer:Because the JVM must be able to invoke main() without creating an object of the class.

--->>> String[] args
Stores command-line arguments.

if you run like this ,  java Main Niranjan Ece 179

args[0] = "Niranjan"
args[2] = "Ece"
.........etc

*/