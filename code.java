//Reverse Integer with Overflow Handling
/*class Solution{
    public static void main(String[] args) {
        int n = 123;  
        int rev = 0;
        while (n != 0) {
            int lastdigit = n % 10;   
            n = n / 10;           
            if (rev > 214748364 || (rev == 214748364 && lastdigit > 7)) {
                System.out.print("0");
            }
            if (rev < -214748364 || (rev == -214748364 && lastdigit < -8)) {
                System.out.print("0");
            }

            rev = rev * 10 + lastdigit; 
        }

        System.out.print(rev);
    }
}
*/
//Armstrong Number
/*class Solution{
    public static void main(String[] args) {
        int n = 153;  
        int backup = n; 
        int sum = 0;
        while (n != 0) {
            int lastdigit = n % 10;   
            n = n / 10;           
            sum = sum + lastdigit * lastdigit * lastdigit; 
        }
        if (sum == backup) {
            System.out.print("Armstrong Number");
        } else {
            System.out.print("Not an Armstrong Number");
        }
    }
}   
*/
//Strong number
/*class Solution{
    public static void main(String[] args) {
        int n = 145;  
        int backup = n; 
        int sum = 0;
        while (n != 0) {
            int lastdigit = n % 10;   
            n = n / 10;           
            int fact = 1;
            for (int i = 1; i <= lastdigit; i++) {
                fact = fact * i;
            }
            sum = sum + fact; 
        }
        if (sum == backup) {
            System.out.print("Strong Number");
        } else {
            System.out.print("Not a Strong Number");
        }
    }
}   
*/
//Prime in Range with Count
/*class Solution {
    public static void main(String[] args) {
        int N = 20;
        int count = 0;
        for (int i = 2; i <= N; i++) {
            if (i%N==0) {
                System.out.print(i + " ");
                count++;
            }
        }

        System.out.println();
        System.out.println("Count = " + count);
    }
}
*/
//GCD and LCM
/*class Solution{
    public static void main(String[] args){
        int a = 12, b = 18;
        int gcd = 1;
        for (int i = 1; i <= a && i <= b; i++) {
            if (a % i == 0 && b % i == 0) {
                gcd = i;
            }
        }
        int lcm = (a * b) / gcd;

        System.out.println("GCD = " + gcd);
        System.out.println("LCM = " + lcm);
    }
}
*/
//Perfect Number
/*class Solution {
    public static void main(String[] args) {
        int n = 6;
        int sum = 0;

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum = sum + i;
            }
        }

        if (sum == n)
            System.out.println("Perfect");
        else
            System.out.println("Not Perfect");
    }
}
*/
//Move zeros to end
/*class Solution {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        int n = arr.length;
        int count = 0; 

        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[count] = arr[i];
                count++;
            }
        }

        while (count < n) {
            arr[count] = 0;
            count++;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
*/
//Find Duplicate Element
/*class Solution {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2};
        int n = arr.length;
        int duplicate = -1;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    duplicate = arr[i];
                    break;
                }
            }
            if (duplicate != -1) {
                break;
            }
        }

        if (duplicate != -1) {
            System.out.println("Duplicate element: " + duplicate);
        } else {
            System.out.println("No duplicate element found.");
        }
    }
}
*/
//Leaders in array
/*class Solution {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            boolean isLeader = true;
            for (int j = i + 1; j < n; j++) {
                if (arr[i] <= arr[j]) {
                    isLeader = false;
                    break;
                }
            }
            if (isLeader) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
*/
//Left Rotate Array by K Steps
/*class Solution {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;
        int k = 2;

        k = k % n; 

        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}   
*/
//Subarray with Given Sum
/*class Solution{
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 7, 5};
        int n = arr.length;
        int sum = 12;

        for (int i = 0; i < n; i++) {
            int currentSum = arr[i];
            for (int j = i + 1; j < n; j++) {
                currentSum += arr[j];
                if (currentSum == sum) {
                    System.out.println("Subarray found from index " + i + " to " + j);
                    return;
                }
            }
        }

        System.out.println("No subarray with the given sum found.");
    }   
}
*/
//Longest Substring Without Repeating Characters 
/*class Solution {
    public static void main(String[] args) {
        String s = "abcabcbb";
        int n = s.length();
        int maxLength = 0;

        for (int i = 0; i < n; i++) {
            boolean[] visited = new boolean[256]; 
            for (int j = i; j < n; j++) {
                char currentChar = s.charAt(j);
                if (visited[currentChar]) {
                    break;
                } else {
                    visited[currentChar] = true;
                    maxLength = Math.max(maxLength, j - i + 1);
                }
            }
        }

        System.out.println("Length of the longest substring without repeating characters: " + maxLength);
    }
}
*/  
//String Compression
/*class Solution {
    public static void main(String[] args) {
        String s = "aaabbcaaa";
        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        compressed.append(s.charAt(s.length() - 1)).append(count);

        System.out.println("Compressed string: " + compressed.toString());
    }
}
*/
//Hollow Pyramid Pattern
/*class Solution {  
    public static void main(String[] args) {
        int n = 5; 
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                if (k == 1 || k == 2 * i - 1 || i == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
*/
//Frequency of Elements in Array without Map
/*class Solution {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 3};
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] != Integer.MIN_VALUE) {
                int count = 1;
                for (int j = i + 1; j < n; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                        arr[j] = Integer.MIN_VALUE; 
                    }
                }
                System.out.println("Element: " + arr[i] + ", Frequency: " + count);
            }
        }
    }
}
*/