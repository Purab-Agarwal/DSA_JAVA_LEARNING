package Multi_Dimensional_Array;

public class Print_2D_Array_Column_Wise {
    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3, 10000}, {1, 2, 3, 8}, {1, 2, 3, 9}};
        int n = arr.length;
        int m = arr[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
    }
}