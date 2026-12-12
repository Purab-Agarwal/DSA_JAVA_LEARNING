package Multi_Dimensional_Array;

public class Output_In_2D_Array {
    public static void main(String[] args){
       //int[][] arr = new int[5][5];
       int[][] arr = {{1,2,3,10000},{1,2,3,8},{1,2,3,9}};
       int n = arr.length;
       int m = arr[0].length;
       int maxs = 0;
       int row = -1;
       for(int i = 0 ;i<m;i++){
           int sum = 0;
           for(int j = 0 ;j<n;j++){
               System.out.print(arr[i][j]+" ");
               sum = sum + arr[i][j];
           }
           if(maxs<sum){
               maxs = sum;
               row = i;
           }
           System.out.println();
       }
       System.out.print(maxs + " " + row);
    }
}
