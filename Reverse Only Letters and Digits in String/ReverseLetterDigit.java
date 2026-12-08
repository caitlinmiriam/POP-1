import java.util.*;

public class ReverseLetterDigit {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String str = sc.nextLine();
      char[] arr = str.toCharArray();
      int start = 0;
      int end = arr.length - 1;
      while (start < end) {
        if (Character.isLetterOrDigit(arr[start]) && Character.isLetterOrDigit(arr[end])) {
          char temp = arr[start];
          arr[start] = arr[end];
          arr[end] = temp;
          start++;
          end--;
        }
        else if (Character.isLetterOrDigit(arr[start]) && ! Character.isLetterOrDigit(arr[end])) {
          end--;
        }
        else if (!Character.isLetterOrDigit(arr[start]) && Character.isLetterOrDigit(arr[end])) {
          start++;
        }
        else {
          start++;
          end--;
        }
      }
      System.out.println(new String(arr));
    }
}

// Optimization:

// while (start < end) {
//     if (!Character.isLetter(arr[start])) {
//         start++;
//     }
//     else if (!Character.isLetter(arr[end])) {
//         end--;
//     }
//     else {
//         char temp = arr[start];
//         arr[start] = arr[end];
//         arr[end] = temp;

//         start++;
//         end--;
//     }
// }
