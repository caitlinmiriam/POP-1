import java.util.*;

public class BinaryMatrixAnalysis {
   
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int N = sc.nextInt();
      int[][] arr = new int[N][N];
      for (int i = 0; i < N; i++) {
        for (int j = 0; j < N; j++) {
          arr[i][j] = sc.nextInt();
        }
      }
      int v1 = 0;
      int h1 = 0;
      int v0 = 0;
      int h0 = 0;
      int ld1 = 0;
      int rd1 = 0;
      int ld0 = 0;
      int rd0 = 0;

      for (int i = 0; i < N; i++) {
        boolean all1 = true;
        boolean all0 = true;
        for (int j = 0; j < N; j++) {
          if (arr[i][j] != 1) all1 = false;
          if (arr[i][j] != 0) all0 = false;
        }
        if (all1) h1++;
        if (all0) h0++;
      }
      for (int i = 0; i < N; i++) {
        boolean all1 = true;
        boolean all0 = true;
        for (int j = 0; j < N; j++) {
          if (arr[j][i] != 1) all1 = false;
          if (arr[j][i] != 0) all0 = false;
        }
        if (all1) v1++;
        if (all0) v0++;
      }
      boolean allld1 = true, allld0 = true;
      for (int i = 0; i < N; i++) {
        if (arr[i][i] != 1) allld1 = false;
        if (arr[i][i] != 0) allld0 = false; 
      }
      if (allld1) ld1++;
      if (allld0) ld0++;
      boolean allrd1 = true, allrd0 = true;
      for (int i = 0; i < N; i++) {
        if (arr[N - i - 1][i] != 1) allrd1 = false;
        if (arr[N - i - 1][i] != 0) allrd0 = false;
      }
      if (allrd1) rd1++;
      if (allrd0) rd0++;
      System.out.println("Vertical all 1's: "+ v1);
      System.out.println("Horizontal all 1's: "+ h1);
      System.out.println("Vertical all 0's: "+ v0);
      System.out.println("Horizontal all 0's: "+ h0);
      System.out.println("Left Diagonal all 1's: "+ ld1);
      System.out.println("Right Diagonal all 1's: "+ rd1);
      System.out.println("Left Diagonal all 0's: "+ ld0);
      System.out.println("Right Diagonal all 0's: "+ rd0);
    }
}
