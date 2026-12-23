package lab2;

/**
 *
 * @author Winnux Ocampo
 */
public class ProceduralAbstraction {
    
    //Procedure to get the reverse factorial
    public static int reverseFactorial(int x) {
        //Instance Variables
        int fact = 1;
        int compare = 1;
    
        //Checks if integer is less than zero
        if (x < 0){
        throw new IllegalArgumentException("Integer must be positive");
        }
    
        //Checks if integer is equal to zero
        if (x == 0){
        throw new IllegalArgumentException("Cannot compute value.");
        }
    
        //Checks if integer is greater than one or equal to one
        if (x > 1){
            while (compare < x){
                fact++;
                compare *= fact;
            }
            if (compare == x){
            return fact;
            } else if (compare > x){
            return fact;
            }
        } else if (x == 1) {
        System.out.println("Answer is 0 or 1. Otherwise, default return is:");
        }
    
    return 1;
    }

    //Procedure to indicate if matrix is nice
    public static boolean isMatrixNice(int[][] arr) {
        //Instance Variables
        int col, row;
        int sumD1 = 0;
        int sumD2 = 0;
        int colSum = 0;
        int rowSum = 0;
    
        //Loop to check if matrix is square
        for (col = 0; col < arr.length; ++col) {
        for(row = 0; row < arr[col].length; ++row) {
            if (arr[col].length != arr.length){
                return false;
            }
        }
        }
    
        //Loop to add both diagonals
        for (col = 0; col < arr.length; col++) {
        for (row = 0; row < arr.length; row++) {
                    
            if (col == row) {
            sumD1 += arr[col][row];
            }
            if ((col + row) == (arr.length - 1)) {
            sumD2 += arr[col][row];
            }
        }
        }
        
        //Loop to add each column and each row
        for (row = 0; row < arr.length; row++) {
            colSum += arr[row][0];
            rowSum += arr[0][row];
            
            //Check if all column, row, and diagonal are the same
            if (colSum != rowSum && colSum != sumD1 && colSum != sumD2 && rowSum != sumD1 && rowSum != sumD2 && sumD1 != sumD2){
            return false;
            }
        }
        
    //Print out sum
    System.out.println("Sum: " + colSum);
    return true;
    }

	public static void main(String[] args) {
            //Sample matrix'
	    int nice[][] = { { 2, 7, 6, }, { 9, 5, 1 }, { 4, 3, 8 } };
	    int notNice[][] = { { -3, 1, 0, }, { 4, -3, 4 }, { 7, -9, 0 } };
            
            //Sample to call procedures to test
	    System.out.println(reverseFactorial(24));
	    System.out.println(reverseFactorial(119));
	    System.out.println();
	    System.out.println(isMatrixNice(nice));
	    System.out.println(isMatrixNice(notNice));
	}
}
