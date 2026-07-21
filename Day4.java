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
    // String is not a data type , it is a class
    // so when we need to use string , we need to create a string object 

    // String name = new String();
    // Instead this we can dirctly use   String name = "Niranjan" ;  like c++
    // Object creation will happen in background automatically
    // printing empty string will print empty line
    // strings are Immutable -> thay cant be change once they create.
    





    } 

    
}
