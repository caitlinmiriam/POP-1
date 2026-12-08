**Binary Matrix Analysis – Count Uniform Rows, Columns & Diagonals
📌 Problem Statement**

Given an N × N binary matrix containing only 0s and 1s, count the number of rows, columns, and diagonals that contain exclusively 0s or exclusively 1s.

**Tasks**
Count vertical columns containing only 1s.
Count horizontal rows containing only 1s.
Count vertical columns containing only 0s.
Count horizontal rows containing only 0s.
Check whether the left diagonal contains only 1s or 0s.
Check whether the right diagonal contains only 1s or 0s.
Diagonal Definitions
Left Diagonal: Top-left to bottom-right.
Right Diagonal: Top-right to bottom-left.

**📥 Input Format**

The first line contains an integer N, representing the size of the square matrix.

The next N lines contain N space-separated binary integers (0 or 1).

**📤 Output Format**

Print the following eight counts:

Vertical all 1's: X
Horizontal all 1's: X
Vertical all 0's: X
Horizontal all 0's: X
Left Diagonal all 1's: X
Right Diagonal all 1's: X
Left Diagonal all 0's: X
Right Diagonal all 0's: X

**⚙️ Constraints**
1 ≤ N ≤ 1000
matrix[i][j] ∈ {0, 1}

**🧪 Test Cases**
**Test Case 1 – Mixed Matrix**

Input:

text
3
1 1 1
0 0 0
1 0 1


Output:

text
Vertical all 1's: 0
Horizontal all 1's: 1
Vertical all 0's: 0
Horizontal all 0's: 1
Left Diagonal all 1's: 0
Right Diagonal all 1's: 0
Left Diagonal all 0's: 0
Right Diagonal all 0's: 0

**Test Case 2 – All Ones**

Input:

text
3
1 1 1
1 1 1
1 1 1


Output:

text
Vertical all 1's: 3
Horizontal all 1's: 3
Vertical all 0's: 0
Horizontal all 0's: 0
Left Diagonal all 1's: 1
Right Diagonal all 1's: 1
Left Diagonal all 0's: 0
Right Diagonal all 0's: 0

**Test Case 3 – All Zeros**

Input:

text
2
0 0
0 0


Output:

text
Vertical all 1's: 0
Horizontal all 1's: 0
Vertical all 0's: 2
Horizontal all 0's: 2
Left Diagonal all 1's: 0
Right Diagonal all 1's: 0
Left Diagonal all 0's: 1
Right Diagonal all 0's: 1

**Test Case 4 – Identity Matrix**

Input:

text
3
1 0 0
0 1 0
0 0 1


Output:

text
Vertical all 1's: 0
Horizontal all 1's: 0
Vertical all 0's: 0
Horizontal all 0's: 0
Left Diagonal all 1's: 1
Right Diagonal all 1's: 0
Left Diagonal all 0's: 0
Right Diagonal all 0's: 1

**Test Case 5 – Single Element Matrix**

Input:

text
1
1


Output:

text
Vertical all 1's: 1
Horizontal all 1's: 1
Vertical all 0's: 0
Horizontal all 0's: 0
Left Diagonal all 1's: 1
Right Diagonal all 1's: 1
Left Diagonal all 0's: 0
Right Diagonal all 0's: 0

**💡 Concepts Practiced**

Two-dimensional arrays
Nested loops
Boolean flags
Row and column traversal
Diagonal traversal
Time and space complexity
Loop optimization
