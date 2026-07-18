// Day2 - Class & Object in Java

// Here we learn obj creation 
// in java everything should be inside class , so if you write helper class or global functions 
// like in c++ , they will give error.
// so that helper function also should be inside another class or in same class
// in real world projects we use another saparate class , for learning we can write in same class


// Wkt , if method is static , no need to create obj , we can methods directly like   " class_name.method_name(); "
// And if methods are not static , we must and should need to create obj for invoking methods.


// Non static method and static method  example.
// do operations on 2 numbers.

//Rule to remember :
// 1. for one ,java file only 1 public class is allowed
// 2. You cam run , as many methods of a class by creating single object of that class 
// 3. According to java conventions , If we start name of class with  capital letter is good practice 


class calculator1{

    public int add(int a , int b){
        return a+b;
    }

    public int mul(int a , int b){
        return a*b;
    }
}

class calculator2{

    public static int add2(int a , int b){
        return a+b;
    }

    public static int mul2(int a , int b){
        return a*b;
    }
}


public class day2 {

    public static void main(String[] args){

        // as calculator1 having methods are not static
        // create object

        calculator1 obj1 = new calculator1();

        System.out.println(obj1.add(1 , 2));
        System.out.println(obj1.mul(1 , 2));

        // as calculator2  having  static methods 
        // No need to  create object
        // call using class.method();

        int result1 = calculator2.add2(1 , 3);
         System.out.println(result1);

        int result2 = calculator2.mul2(3 , 5);
         System.out.println(result2);



    }

    

    
}
