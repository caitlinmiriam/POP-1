**Reverse Only Letters and Digits in a String
📌 Problem Statement**

Given a string containing letters, digits, and special characters, reverse only the letters and digits while keeping all special characters in their original positions.

The reversal should be performed in-place using a two-pointer approach.

**Tasks**

Read a string as input.
Convert the string into a character array.
Use two pointers: start and end.
Check whether the characters at both pointers are letters or digits.
If both are alphanumeric, swap them.
If the character at the end pointer is a special character, move the end pointer backward.
If the character at the start pointer is a special character, move the start pointer forward.
Keep all special characters in their original positions.
Print the modified string.

**📥 Input Format**

A single line containing a string with letters, digits, and special characters.

**📤 Output Format**

Print the modified string after reversing only the letters and digits.

**⚙️ Constraints**

The input can contain uppercase letters, lowercase letters, digits, and special characters.
Special characters must remain in their original positions.
The reversal must be performed using two pointers.

**🧪 Test Cases
Test Case 1 – Mixed Characters**

Input:

a-bC-dEf-ghIj

Output:

j-Ih-gfE-dCba

**Test Case 2 – Letters and Special Characters**

Input:

a@b#c$d

Output:

d@c#b$a

**Test Case 3 – Numbers and Letters**

Input:

abc123

Output:

321cba

**Test Case 4 – Only Special Characters**

Input:

@#$%&

Output:

@#$%&

**Test Case 5 – Single Character**

Input:

A

Output:

A

**💡 Concepts Practiced**

Strings
Character arrays
Two-pointer technique
Character handling using Character.isLetterOrDigit()
Conditional statements
Swapping characters
In-place modification
Time and space complexity
