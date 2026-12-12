package Multi_Dimensional_Array;

public class Snake_Print_Column_Wise {
    public static void main(String[] args){
        int[][] arr = {{2,7,5,3}, {8,2,5,4}, {4,6,1,2},{7,3,4,6}};
        int n = arr.length;
        int m = arr[0].length;
        for(int i = 0;i<m;i++){
            if(i%2==0){
                for(int j = 0;j<n;j++){
                    System.out.print(arr[j][i]+" ");
                }
            }
            else{
                for(int j = n-1;j>=0;j--){
                    System.out.print(arr[j][i]+" ");
                }
            }
            System.out.println();
        }
    }
}
