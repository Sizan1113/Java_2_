public class transposeMatrix {
    public static void main(String[] args) {
        
    
    int [][]matrix = {{1,1,},{2,2}};
   
    
    int rows = matrix.length;
    int cols = matrix[0].length;

    
    int[][] temp = new int[cols][rows];

    
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            temp[j][i] = matrix[i][j];
        }
    }
    
    System.out.println("Transposed Matrix");
     for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(temp[i][j] + " ");
            }
            System.out.println();
}
}}