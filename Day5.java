// Memory pool -> a location in a heap for string literals

public class Day5 {

    public static void main(String[] args) {

        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");
        String s4 = new String("Java");
        String s5 = "Python";
        String s6 = "Python";

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s3 == s4);
        System.out.println(s5 == s6);
    }
    
}


/*

Memory diagram 


                    STACK
------------------------------------------------

s1 --------------------\
                        \
s2 ---------------------->  "Java"
                        /
                       /
                      /

s3 ----------------------> Heap Object ("Java")

s4 ----------------------> Heap Object ("Java")

s5 --------------------\
                        \
s6 ----------------------> "Python"

------------------------------------------------

                    HEAP

        -------------------------
             STRING POOL
        -------------------------

        "Java"

        "Python"

        -------------------------

        Normal Heap

        String Object ("Java")   <-- s3

        String Object ("Java")   <-- s4






*/
