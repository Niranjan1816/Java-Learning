 // Array of objects.

    class Student {

    int id;
    String name;

    }


public class Day4 {

    public static void main(String[] args){

        // now create a array of object

        Student students[] = new Student[3];
        // now we just create one students array object , and  space for 3 references in heap.
        // still 0 student objects are created.

        //when you do
        //students[0] = new Student();
        // now student 0 object is created .

        // we can use loop to do this

        for(int i = 0 ; i < students.length ; i++){
            students[i] = new Student();
        }

        students[0].id = 101;
        students[0].name = "Ram";

        students[1].id = 102;
        students[1].name = "Shyam";

        students[2].id = 103;
        students[2].name = "Krishna";

        // to access them , if you print 
        System.out.println(students[0].name); // prints name 

        // you can do this in loop once again

        for(int i = 0 ; i<students.length ; i++){

            System.out.println( students[i].name + " -> " + students[i].id);

        }

        // By enhanced For loop 

        for(Student s : students){

            System.out.println(s.name + " -> " + s.id);

        }
//////////////////////////////////////////////////////////////////
        // Strings
//////////////////////////////////////////////////////////////////

    // Character is a Primitive data type
    // String is not a  Primitive data type , it is a class
    // so when we need to use string , we need to create a string object 

    // String name = new String();
    // Instead this we can dirctly use   String name = "Niranjan" ;  like c++
    // Object creation will happen in background automatically
    // printing empty string will print empty line
    // strings are Immutable -> thay cant be change once they create.
    //String name; ->> is actually a reference variable.

    String name = "Niranjan";

    System.out.println(name.length()); // 8
    // Because string is a class and classes have methods , we can call methods with string name
    // that is going to br reference variable

    // Similarly , Class String contains some methods like charAt() , substring() , toUpperCase()

    System.out.println(name.toLowerCase());
    System.out.println(name.substring(2,5 ));
    System.out.println(name.toUpperCase());
    System.out.println(name.charAt(5));
    System.out.println(name.length());
    System.out.println(name.substring(0));

    // this remind us that , it is similar to access the class members
    // to access string members is similar to accessing class members

    //Jawa Will let us to use both
    String str = new String("Niru");  
    System.out.println(str);

    String strr = "Prakruthi";
    System.out.println(strr);

    // but most programmers use String strr = "Prakruthi" , why ..??
    // cause of something called as String Pool.

    // When we do String s ; 
    String S ; // this is valid , similar to -->> car c1;
    // we declared a reference variable , but object is not created yet

    // System.out.println(S); ---> gives compliation error " variable S might not have been initialized"
    // cause we created a reference var , but that is pointing to no where 
    // S ----->> ???? , since no object created in heap and no initialization done

      String s = new String();
      System.out.println(s); // prints empty string -> empty line
      //cause object is created in heap , so s--->string object in heap
      // but string is initialized to "" , so it prints null -> empty line. not error


    S = "My Name is Niranjan"; // now object also created

    System.out.println(S);

    String s1 = new String("");
    System.out.println(s1);
    String s2 = new String(); 
    System.out.println(s2);
    // Here both s1 and s2 are initialized with empty string 
    // () and ("") , both are same



    /*
    
    ⭐ One thing to remember forever

        There are three different states:

        String a;

        ➡️ Uninitialized local reference (Compilation Error if used)

        String b = null;

        ➡️ Reference initialized to null (No object)

        String c = "";

        ➡️ Empty String object (Length = 0)

        These three are not the same,

    
    */











    } 

    
}
