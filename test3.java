import java.util.Scanner;
//MINH TRAN
//Module-1-Programming-Assignment-3-

public class test3 {
    

    public static boolean equals(int[][] m1, int[][] m2) 
    {
        //if arrays are null
        if (m1 == null && m2 == null) 
        {
            return true;
        }
        if (m1 == null || m2 == null) {
            return false;
        }
        
        // if arrays have same number of rows
        if (m1.length != m2.length) 
        {
            return false;
        }
        
        // Check each row
        for (int i = 0; i < m1.length; i++) 
        {
            // Check if rows are null
            if (m1[i] == null && m2[i] == null) 
            {
                continue;
            }
            if (m1[i] == null || m2[i] == null) 
            {
                return false;
            }
            
            //  if rows have same length
            if (m1[i].length != m2[i].length) 
            {
                return false;
            }
            
            // Check each element in the row
            for (int j = 0; j < m1[i].length; j++) 
            {
                if (m1[i][j] != m2[i][j]) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    //Creates a 3x3 array.
    public static int[][] Array(Scanner scanner, String arrayName) 
    {
        System.out.print("Enter " + arrayName + ": ");
        int[][] array = new int[3][3];
        
        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 3; j++) {
                array[i][j] = scanner.nextInt();
            }
        }
        
        return array;
    }
    
   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Read the first 3x3 array
        int[][] list1 = Array(input, "list1");
        
        // Read the second 3x3 array
        int[][] list2 = Array(input, "list2");
        
        if (equals(list1, list2)) {
            System.out.println("The two arrays are identical");
        } else {
            System.out.println("The two arrays are not identical");
        }

        input.close();
    }
}