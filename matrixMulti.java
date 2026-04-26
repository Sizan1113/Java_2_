public class matrixMulti {
    

    public static void main(String[] args) {
        int[][] A = { { 1, 1, 1 }, { 2, 2, 2 }, };
        int[][] B = { { 1, 1 }, { 2, 2 }, { 3, 3 } };

        int row1 = A.length ;
        int col1 = A[0].length;
        int row2 = B.length;
        int col2 = B[0].length;

        if (col1 != row2){
            System.out.println("Multiplication not possible");
        }

        int [][]result = new int[row1][col2];


        for (int i = 0 ; i <  row1; i++){
            for(int j=0;j < col2;j++ ){
                for(int k=0 ; k < col1;k++){
                    result[i][j] +=  A[i][k] * B[k][j];
                }
            }
        }
        // Printing Result
        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col2; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}

