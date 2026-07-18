// Arrays
// how to define array in java -> array ia also considered as object in java , so we use "new" keyword and size should be specified
//  int[] arr = new arr[5] ; 
// here , arr is just reference variable , not actual array
// new arr[5] will creates actual array in the Heap Memory  as a array object


public class Day3 {

    public static void main(String[] args) {
        
        int[] arr = new int[5];
        int[] arr1 = { 1 , 2 , 3 , 4 , 5};  // you can directly initialize

        for(int i = 0 ; i < arr.length ; i++){

            System.out.print(arr[i] + " "); // {0 , 0 , 0 , 0 , 0}

        }

        System.out.println();

        for(int i = 0 ; i < arr1.length ; i++){

            System.out.print(arr1[i] + " "); // { 1 , 2 , 3 , 4 ,5}

        }

        // Now , What happens if we do arr1 = arr , this will not copy the arr into arr1 
        // instead now both reference variables arr , aar1 will points to array object in heap memory
        // and object array1 will become garbage as it is not pointing with any reference variable

        arr1 = arr ;
        arr[0] = 100 ;

        System.out.println();
        System.err.println(arr1[0]); // prints 100 , not 1

        System.out.println();
        System.out.println();

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        // Now lets move on to 2D arrays 
        //  int arr[][] = new int[3][3];

        int arr2D[][] = new int[3][4];

        // Now to initialze this 2d array we can use something called Math.random() inbuilt function 
        // This will return a double value  line 1.0
        // so we type cast it with (int) to get interger val , amd mul with 100 to get 2 digit val

            int n = arr2D.length; 
           // int m = arr2D[0].length ; // length of 1 row is size of col
            // for safty 
            int m =  (n > 0) ? arr2D[0].length : 0 ; // cause we can have 2d array of 0 size 

            for(int i = 0 ; i < n ;i++){
                for (int j = 0 ; j < m ; j++){

                    arr2D[i][j] = (int) (Math.random()*100);

                    // print values of array
                    System.out.print(arr2D[i][j] + " ");

                }

                System.out.println();
            }

            System.out.println();


            // we can also use enhanced for loop for printing array elements

            for(int[] row : arr2D){
                 for(int element : row ){

                    System.out.print(element + " ");
                 }

                 System.out.println();

            }

            System.out.println();
            System.out.println();

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/// 
///  Jagged array
/// it is a array which we want to specify number of rows , but no need to mention number of cols while defining 2D array
/// But after defining we need to explicity mention number of coloums
/// 
/// 

  int jarr[][] = new int[3][]; // mentioned only Row

  // now mention col
  // how.....??

   jarr[0] = new int[2];
   jarr[1] = new int[3];
   jarr[2] = new int[5];

   // observe : all the col lenght are different , this is allowed in java this we call jagged array

            for(int i = 0 ; i < jarr.length ; i++){
                for(int j = 0 ; j < jarr[i].length ; j++){

                    jarr[i][j] = (int) (Math.random() * 100) ;
                    System.out.print(jarr[i][j] + " ");
                }

                System.out.println();
            }


            
            


    }
    
}
