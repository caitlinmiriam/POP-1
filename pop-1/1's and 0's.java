// Binary Matrix Analysis – Count Uniform Rows, Columns & Diagonals
// 📌 Problem Statement

// Given an N × N binary matrix containing only 0s and 1s, count the number of rows, columns, and diagonals that contain exclusively 0s or exclusively 1s.

// Tasks
// Count vertical columns containing only 1s.
// Count horizontal rows containing only 1s.
// Count vertical columns containing only 0s.
// Count horizontal rows containing only 0s.
// Check whether the left diagonal contains only 1s or 0s.
// Check whether the right diagonal contains only 1s or 0s.

// Diagonal Definitions:

// Left Diagonal: Top-left to bottom-right.
// Right Diagonal: Top-right to bottom-left.
// 📥 Input Format
// The first line contains an integer N, representing the size of the square matrix.
// The next N lines contain N space-separated binary integers (0 or 1).
// 📤 Output Format

// Print the following eight counts:

// text
// Vertical all 1's: X
// Horizontal all 1's: X
// Vertical all 0's: X
// Horizontal all 0's: X
// Left Diagonal all 1's: X
// Right Diagonal all 1's: X
// Left Diagonal all 0's: X
// Right Diagonal all 0's: X

// ⚙️ Constraints
// 1 ≤ N ≤ 1000
// matrix[i][j] ∈ {0, 1}
// 🧪 Test Cases
// Test Case 1 – Mixed Matrix

// Input:

// text
// 3
// 1 1 1
// 0 0 0
// 1 0 1


// Output:

// text
// Vertical all 1's: 0
// Horizontal all 1's: 1
// Vertical all 0's: 0
// Horizontal all 0's: 1
// Left Diagonal all 1's: 0
// Right Diagonal all 1's: 0
// Left Diagonal all 0's: 0
// Right Diagonal all 0's: 0

// Test Case 2 – All Ones

// Input:

// text
// 3
// 1 1 1
// 1 1 1
// 1 1 1


// Output:

// text
// Vertical all 1's: 3
// Horizontal all 1's: 3
// Vertical all 0's: 0
// Horizontal all 0's: 0
// Left Diagonal all 1's: 1
// Right Diagonal all 1's: 1
// Left Diagonal all 0's: 0
// Right Diagonal all 0's: 0

// Test Case 3 – All Zeros

// Input:

// text
// 2
// 0 0
// 0 0


// Output:

// text
// Vertical all 1's: 0
// Horizontal all 1's: 0
// Vertical all 0's: 2
// Horizontal all 0's: 2
// Left Diagonal all 1's: 0
// Right Diagonal all 1's: 0
// Left Diagonal all 0's: 1
// Right Diagonal all 0's: 1

// Test Case 4 – Identity Matrix

// Input:

// text
// 3
// 1 0 0
// 0 1 0
// 0 0 1


// Output:

// text
// Vertical all 1's: 0
// Horizontal all 1's: 0
// Vertical all 0's: 0
// Horizontal all 0's: 0
// Left Diagonal all 1's: 1
// Right Diagonal all 1's: 0
// Left Diagonal all 0's: 0
// Right Diagonal all 0's: 1

// Test Case 5 – Single Element Matrix

// Input:

// text
// 1
// 1


// Output:

// text
// Vertical all 1's: 1
// Horizontal all 1's: 1
// Vertical all 0's: 0
// Horizontal all 0's: 0
// Left Diagonal all 1's: 1
// Right Diagonal all 1's: 1
// Left Diagonal all 0's: 0
// Right Diagonal all 0's: 0

// 🚀 Optimization Challenge

// Try solving this problem with the following requirements:

// Use only one nested loop to process the matrix.
// Do not use additional 2D arrays.
// Achieve O(N²) time complexity.
// Minimize auxiliary space.
// 📊 Expected Complexity
// Complexity	Requirement
// Time	O(N²)
// Auxiliary Space	O(N) or better
// 💡 Concepts Practiced
// Two-dimensional arrays
// Nested loops
// Boolean flags
// Row and column traversal
// Diagonal traversal
// Time and space complexity
// Loop optimization

// Language: Java

// Difficulty: Easy–Medium

// Topic: Matrix / 2D Arrays / Optimization


CODE:

import java.util.*;

public class Main {
   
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
