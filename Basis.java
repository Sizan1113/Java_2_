import java.util.Arrays;
import java.util.Scanner;


public class Basis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] arr = {{1,2,1},{3,4,1}};
        int [][] arr1 ={{5,6},{7,1},{1,1}};
        
    
        
              
        int rows = arr.length;
        int columns = arr[0].length;
        int[][] sum = new int[rows][columns];
        
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                sum[i][j] = arr[i][j] + arr1[i][j];
                System.out.print(sum[i][j] + " ");
            }
            System.out.println(); 
        }
    }
}
     
  

