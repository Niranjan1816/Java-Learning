public class day1 {

    public static void main(String args[]){

        System.out.println("Hello Niranjan");
        System.out.println(3 + 4);
        System.out.println(5 * 2);
        int num1 = 3 ;
        int num2 = 33 ;

        System.out.println(num1);
        System.out.println(num2);
        
        int result = num1 + num2;
        System.out.println(result);

        double marks = 2.2 ;  // double is default in java
        System.out.println(marks);

        float nums3 = 2.3f ; // for float we should explicitly mention f 
        System.out.println(nums3);

        char ch = 'a';
        System.out.println(ch);  // in java char is 2 byte 

        boolean b = true ;
        System.out.println(b); // it accepts only true or false

        byte by = 127 ;  // 1 byte = 8 bits , so max value is 127
        System.out.println(by);

        short s = 555 ;
        System.out.println(s);

        long l = 1234l ;
        System.out.println(l);

        int num4 = 0b001 ; // binar format

        int num5 =  0X7E ; // HEXA format

        System.out.println(num5);
        System.out.println(num4);

        // java allows underscore between 0s

        int num6 = 100_00_00_000;
        System.out.println(num6); // 1000000000

        char c = 'a';
        c++ ;
        System.out.println(c); // b

        byte k = 126 ;
        int j = 256 ;
        
        j = k ; // implicit conversion
        System.out.println(j);
        
        k = (byte) j ; // explicit  conversion -> type casting
        System.out.println(k);

        int n = 7 ;

        n += 7 ;
        System.out.println(n);
        n++ ;
        System.out.println(n);
        n-- ;
        System.out.println(n);
         ++n ;
        System.out.println(n);
        --n ;
        System.out.println(n);

        int val = 10;

        int res = val++; // res = 10 , val = 11
        System.out.println("post_increment " + res);

        int result1 = ++val; // result1 = 12 
        System.out.println("pre_increment " + result1);
        //or
        System.out.printf("pre_increment %d%n", result1); // 12


        int x = 10 ;
        int y = 12 ;

        boolean comp = x < y ; // return ture or false

        System.out.println(comp);

        boolean input = true ; 
        boolean output = false ;
        // condtion must be boolean
        if(input){
            System.out.println("Hello");
        }
        else if (output){
            System.out.println("world");
        }
        else{
            System.out.println("no no");
        }

        int day = 3 ;
        // in modren java , there is no need for break statement after switch staement , it  is optional
        switch(day){
            case 1 : System.out.println("Monday"); break ;
            case 2 : System.out.println("Tuesday"); break ;
            case 3 : System.out.println("wednesday");
        }
        

        int age  = 20 ;

        String  eligible = (age >= 18) ? "minor" : "major" ;

        System.out.println(eligible);


    }
    
}
 