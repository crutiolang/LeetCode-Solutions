class Solution {
    public void setZeroes(int[][] matrix) {
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==0){
                    row(matrix,i);
                    column(matrix,j);
                }
            }
        }
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==1000){
                    matrix[i][j]=0;
                }
            }
        }
    }
    public void row(int[][] matrix, int i){
        for(int j=0;j<matrix[0].length;j++){
            if(matrix[i][j]!=0){
                matrix[i][j]=1000;
            }
        }
    }
    public void column(int[][] matrix, int j){
        for(int i=0;i<matrix.length;i++){
            if(matrix[i][j]!=0){
                matrix[i][j]=1000;
            }
        }
    }
}