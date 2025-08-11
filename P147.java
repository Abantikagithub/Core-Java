import java.util.*;

// import java.util.Arrays;
// import java.util.Collections;
// import java.util.ArrayList;
// import java.util.Scanner;
// import java.util.Stack;

public class P147 {

    // public static void invertedHalfPyramid2(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();

    //     // int n = 5;

    //     for (int i = n - 1; i >= 0; i--) {
    //         for (int j = 0; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void invertedHalfPyramid(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();

    //     // int n = 5;

    //     for (int i = 0; i < n; i++) {
    //         for (int j = 0; j < n - i; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void halfPyramid(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();

    //     // int n = 6;

    //     for (int i = 0; i < n; i++) {
    //         for (int j = 0; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void numberedHalfPyramid(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();

    //     // int n = 6;

    //     for (int i = 1; i <= n; i++) {
    //         for (int j = 1; j <= i; j++) {
    //             System.out.print(j + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void characterHalfPyramid(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();
    //     char character = 'A';
    //     // int n = 6;

    //     for (int i = 1; i <= n; i++) {
    //         for (int j = 1; j <= i; j++) {
    //             System.out.print(character++ + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static long factorial(int n) {
    //     long fact = 1;
    //     while (n > 1) {
    //         fact = n * fact;
    //         n--;
    //     }
    //     return fact;
    // }

    // public static int reverseOfNumber(int n) {
    //     int newN = 0;
    //     while (n != 0) {
    //         newN *= 10;
    //         newN += n % 10;
    //         n /= 10;
    //     }
    //     return newN;
    // }
    // public static void printReverseOfNumber(int n) {
    //     System.out.print("Reversed Number : ");
    //     while (n != 0) {
    //         System.out.print(n % 10);
    //         n /= 10;
    //     }
    //     System.out.println();
    // }
    // public static void printArray(int array[]) {
    //     System.out.print("The array is : ");
    //     int n = array.length;
    //     for(int i = 0; i < n; i++) {
    //         System.out.print(array[i] + " ");
    //     }
    //     System.out.println();
    // }
    // public static void reverseArray(int array[]) {
    //     int n = array.length;
    //     for(int i = 0; i < n / 2; i++) {
    //         array[i] = array[i] ^ array[n - i - 1];
    //         array[n - i - 1] = array[i] ^ array[n - i - 1];
    //         array[i] = array[i] ^ array[n - i - 1];
    //     }
    //     printArray(array);
    // }

    // public static int fastPow(int x, int n) {
    //     int power = 1;
    //     while(n > 0) {
    //         if((n & 1) == 1) {
    //             power *= x;
    //         }
    //         x *= x;
    //         n >>= 1;
    //     }
    //     return power;
    // }
    
    // public static int count_set_bits(int n) {
    //     int i = 0;
    //     while(n > 0) {
    //         if((n & 1) == 1) i++;
    //         n >>= 1;
    //     }
    //     return i;
    // }
    
    // public static boolean isPowerOf2(int n) {
    //     return (n & (n - 1)) == 0;
    // }
    
    // public static int clr_range_of_bits(int n, int i, int j) {
    //     int x = (1 << i) - 1, y = ~0 << (j + 1);
    //     return n & (y | x);
    // }

    // public static int clr_range_of_bits(int n, int i, int j) {
    //     int x = ~(~0 << i), y = ~0 << (j + 1);
    //     return n & (y | x);
    // }

    // public static int clr_last_i_bit(int n, int i) {
    //     return n & (~0 << 2); 
    // }

    // public static int clr_last_i_bit(int n, int i) {
    //     for(int j = 0; j < i; j++) {
    //         n = clr_ith_bit(n, j);
    //     }
    //     return n;
    // }

    // public static int update_ith_bit(int n, int i, int val) {
    //     return (val == 0) ? clr_ith_bit(n, i) : set_ith_bit(n, i);
    // }

    // public static int clr_ith_bit(int n, int i) {
    //     return n & ~(1 << i);
    // }

    // public static int set_ith_bit(int n, int i) {
    //     return n | (1 << i);
    // }

    // public static int get_ith_bit(int n, int i) {
    //     int x = n & (1 << i);
    //     return x >> i;
    // }

    // public static boolean evenOrNot(int n) {
    //     return (n & 1) == 0;
    // }

    // public static boolean oddOrNot(int n) {
    //     return (n & 1) == 1;
    // }

    // public static boolean anagramOrNot(String str1, String str2) {
    //     str1 = str1.toLowerCase();
    //     str2 = str2.toLowerCase();

    //     if(str1.length() == str2.length()) {
    //         char arr1[] = str1.toCharArray();
    //         char arr2[] = str2.toCharArray();

    //         Arrays.sort(arr1);
    //         Arrays.sort(arr2);

    //         return Arrays.equals(arr1, arr2);
    //     } else {
    //         return false;
    //     }
    // }

    // public static String strCompress(String str) {
    //     StringBuilder sb = new StringBuilder("");
    //     int n = str.length();

    //     for(int i = 0; i < n; i++) {
    //         Integer count = 1;
    //         while(i < n - 1 && str.charAt(i) == str.charAt(i + 1)) {
    //             count++;
    //             i++;
    //         }
    //         sb.append(str.charAt(i));
    //         if(count > 1) sb.append(count);
    //     }
    //     return sb.toString();
    // }

    // public static String strCompress(String str) {
    //     StringBuilder sb = new StringBuilder("");
    //     int n = str.length();
    //     char ch = ' ';
    //     int count = 0;

    //     for(int i = 0; i < n; i++) {
    //         if(ch == str.charAt(i)) {
    //             count++;
    //         } else {
    //             ch = str.charAt(i);
    //             if(count > 1) sb.append(count);
    //             sb.append(ch);
    //             count = 1;
    //         }
    //     }
    //     return sb.toString();
    // }

    // public static String convEach1stLetterToUppercase(String str) {
    //     StringBuilder sb = new StringBuilder("");
    //     int n = str.length();

    //     sb.append(Character.toUpperCase(str.charAt(0)));

    //     for(int i = 1; i < n; i++) {
    //         if(sb.charAt(i - 1) == ' ') {
    //             sb.append(Character.toUpperCase(str.charAt(i)));
    //         } else {
    //             sb.append(str.charAt(i));
    //         }
    //     }

    //     return sb.toString();
    // }

    // public static String maxStr(String arr[]) {
    //     String maxStr = arr[0];
    //     int n = arr.length;

    //     for(int i = 1; i < n; i++) {
    //         maxStr = (maxStr.compareToIgnoreCase(arr[i]) > 0) ? maxStr : arr[i];
    //     }
    //     return maxStr;
    // }

    // public static String substring(String str, int sIdx, int eIdx) {
    //     String newStr = "";
    //     for(int i = sIdx; i < eIdx; i++) {
    //         newStr += str.charAt(i);
    //     }
    //     return newStr;
    // }

    // public static float shortestPath(String str) {
    //     int x = 0, y = 0, n = str.length();

    //     for(int i = 0; i < n; i++) {
    //         char ch = str.charAt(i);
    //         if(ch == 'N') y++;
    //         else if(ch == 'S') y--;
    //         else if(ch == 'E') x++;
    //         else x--;
    //     }

    //     return (float)Math.sqrt(x * x + y * y);
    // }

    // public static String shortestPath(String str) {
    //     int x = 0, y = 0, n = str.length();
    //     String shortest = "";

    //     for(int i = 0; i < n; i++) {
    //         char ch = str.charAt(i);
    //         if(ch == 'N') y++;
    //         else if(ch == 'S') y--;
    //         else if(ch == 'E') x++;
    //         else x--;
    //     }

    //     if(x < 0) {
    //         while(x < 0) {
    //             shortest += 'W';
    //             x++;
    //         }
    //     } else {
    //         while(x > 0) {
    //             shortest += 'E';
    //             x--;
    //         }
    //     }
        
    //     if(y < 0) {
    //         while(y < 0) {
    //             shortest += 'S';
    //             y++;
    //         }
    //     } else {
    //         while(y > 0) {
    //             shortest += 'N';
    //             y--;
    //         }
    //     }
    //     return shortest;
    // }

    // public static boolean isPalindrome(String str) {
    //     int l = 0, r = str.length() - 1;

    //     while(l < r) {
    //         if(str.charAt(l++) != str.charAt(r--)) {
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    // public static void printLetters(String str) {
    //     int n = str.length();

    //     for(int i = 0; i < n; i++) {
    //         System.out.print(str.charAt(i) + " ");
    //     }
    //     System.out.println();
    // }

    public static void printMat(int mat[][]) {
        int n = mat.length, m = mat[0].length;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printMat(char mat[][]) {
        int n = mat.length, m = mat[0].length;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printMat(boolean mat[][]) {
        int n = mat.length, m = mat[0].length;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    // public static int [][]transpose(int mat[][]) {
    //     int n = mat.length, m = mat[0].length,
    //     trans[][] = new int[m][n];

    //     for(int i = 0; i < m; i++) {
    //         for(int j = 0; j < n; j++) {
    //             trans[i][j] = mat[j][i];
    //         }
    //     }
    //     return trans;
    // }

    // public static int sumOfRow(int mat[][], int targetRow) {
    //     int sum = 0, n = mat.length, m = mat[0].length;

    //     if(targetRow > n) {
    //         System.out.println("Row Not Found, Operation not possible");
    //         return -1;
    //     }

    //     for(int i = 0; i < m; i++) {
    //         sum += mat[targetRow - 1][i];
    //     }
    //     return sum;
    // }

    // public static int freqOfTarget(int mat[][], int target) {
    //     int freq = 0, n = mat.length, m = mat[0].length;

    //     for(int i = 0; i < n; i++) {
    //         for(int j = 0; j < m; j++) {
    //             if(mat[i][j] == target) freq++;
    //         }
    //     }
    //     return freq;
    // }
    
    // public static void searchInMat(int mat[][], int key) {
    //     int n = mat.length, m = mat[0].length,
    //     i = n - 1, j = 0;

    //     while(i >= 0 && j < m) {
    //         if(key == mat[i][j]) {
    //             System.out.println("i = " + i + " | j = " + j);
    //             return;
    //         }
    //         if(key < mat[i][j]) {
    //             i--;
    //         } else {
    //             j++;
    //         }
    //     }
    //     System.out.println("Key Not Found");
    // }

    // public static void searchInMat(int mat[][], int key) {
    //     int n = mat.length, m = mat[0].length,
    //     i = 0, j = m - 1;

    //     while(i < n && j >= 0) {
    //         if(key == mat[i][j]) {
    //             System.out.println("i = " + i + " | j = " + j);
    //             return;
    //         }
    //         if(key < mat[i][j]) {
    //             j--;
    //         } else {
    //             i++;
    //         }
    //     }
    //     System.out.println("Key Not Found");
    // }

    // public static void searchInMat(int mat[][], int key) {
    //     int n = mat.length, m = mat[0].length,
    //     i = 0, j = m - 1;

    //     boolean boolMat[][] = new boolean[n][m];

    //     while(!boolMat[i][j]) {
    //         boolMat[i][j] = true;
    //         if(mat[i][j] == key) {
    //             System.out.println("i = " + i + " | j = " + j);
    //             break;
    //         }
    //         if(key < mat[i][j]) {
    //             if(i - 1 >= 0 && !boolMat[i - 1][j]) {
    //                 i--;
    //             } else {
    //                 j--;
    //             }
    //         } else {
    //             if(i + 1 < n && !boolMat[i + 1][j]) {
    //                 i++;
    //             } else {
    //                 j++;
    //             }
    //         }
    //     }
    // }

    // public static int diagonalSum(int mat[][]) {
    //     int sum = 0, n = mat.length;

    //     for(int i = 0; i < n; i++) {
    //         sum += mat[i][i] + mat[i][n - i - 1];
    //     }
    //     if(n % 2 == 0) return sum;
    //     else return sum - mat[n / 2][n / 2];
    // }

    // public static void spiralMat(int mat[][]) {
    //     int rL = 0, rH = mat.length - 1, cL = 0, cH = mat[0].length - 1;

    //     while(rL <= rH && cL <= cH) {
    //         for(int i = cL; i <= cH; i++) {
    //             System.out.print(mat[rL][i] + " ");
    //         }
    //         rL++;
    //         for(int i = rL; i <= rH; i++) {
    //             System.out.print(mat[i][cH] + " ");
    //         }
    //         cH--;
    //         for(int i = cH; i >= cL; i--) {
    //             System.out.print(mat[rH][i] + " ");
    //         }
    //         rH--;
    //         for(int i = rH; i >= rL; i--) {
    //             System.out.print(mat[i][cL] + " ");
    //         }
    //         cL++;
    //     }
    //     System.out.println();
    // }

    // public static void countingSort(int arr[]) {
    //     int max = max(arr), min = min(arr), range = max - min + 1,
    //     count[] = new int[range],
    //     n = arr.length;

    //     for(int i = 0; i < n; i++) {
    //         count[arr[i] - min]++;
    //     }

    //     for(int i = 0, j = 0; i < range; i++) {

    //         while(count[i] > 0) {
    //             arr[j++] = min + i;
    //             count[i]--;
    //         }
    //     }
    // }
    
    // public static int min(int arr[]) {
    //     int min = arr[0], n = arr.length;
    //     for(int i = 1; i < n; i++) {
    //         min = (arr[i] < min) ? arr[i] : min;
    //     }
    //     return min;
    // }
    
    // public static void printAnArray(Integer array[]) {
    //     int n = array.length;
    //     System.out.print("Given array is : ");
    //     for(int  i = 0; i < n; i++) {
    //         System.out.print(array[i] + " ");
    //     }
    //     System.out.println();
    // }

    // public static void insertionSort(int arr[]) {
    //     int n = arr.length;

    //     for(int i = 1; i < n; i++) {
    //         int x = arr[i], j;
    //         for(j = i - 1; j >= 0 && arr[j] > x; j--) {
    //             arr[j + 1] = arr[j];
    //         }
    //         arr[j + 1] = x;
    //     }
    // }
    
    // public static void selectionSort(int arr[]) {
    //     int n = arr.length;

    //     for(int i = 0; i < n - 1; i++) {
    //         int min = i;
    //         for(int j = i + 1; j < n; j++) {
    //             min = (arr[min] < arr[j]) ? min : j;
    //         }
    //         if(i != min) {
    //             int temp = arr[min];
    //             arr[min] = arr[i];
    //             arr[i] = temp;
    //         }
    //     }
    // }

    // public static void bubbleSortOpt(int arr[]) {
    //     int n = arr.length;

    //     for(int i = 0; i < n - 1; i++) {
    //         int swap = 0;
    //         for(int j = 0; j < n - i - 1; j++) {
    //             if(arr[j] > arr[j + 1]) {
    //                 swap++;
    //                 int temp = arr[j];
    //                 arr[j] = arr[j + 1];
    //                 arr[j + 1] = temp;
    //             }
    //         }
    //         if(swap == 0) return;
    //     }
    // }

    // public static void bubbleSort(int arr[]) {
    //     int n = arr.length;

    //     for(int i = 0; i < n - 1; i++) {
    //         for(int j = 0; j < n - i - 1; j++) {
    //             if(arr[j] > arr[j + 1]) {
    //                 int temp = arr[j];
    //                 arr[j] = arr[j + 1];
    //                 arr[j + 1] = temp;
    //             }
    //         }
    //     }
    // }

    // public static int trapRainwater(int arr[]) {
    //     int n = arr.length, l = 0, r = n - 1,
    //     lMax = arr[l], rMax = arr[r], sum = 0;

    //     while(l < r) {
    //         if(lMax < rMax) {
    //             lMax = Math.max(lMax, arr[++l]);
    //             sum += lMax - arr[l];
    //         } else {
    //             rMax = Math.max(rMax, arr[--r]);
    //             sum += rMax - arr[r];
    //         }
    //     }
    //     return sum;
    // }

    // public static int buyAndSellStocks(int prices[]) {
    //     int n = prices.length,buyPrice = prices[0], profit = 0;

    //     for(int i = 1; i < n; i++) {
    //         if(buyPrice > prices[i]) {
    //             buyPrice = prices[i];
    //         } else {
    //             profit = Math.max(prices[i] - buyPrice, profit);
    //         }
    //     }
    //     return profit;
    // }

    // public static int searchInRotatedArr(int arr[], int target) {
    //     int n = arr.length, min = minSearch(arr);

    //     if(arr[min] <= target && target < arr[n - 1]) {
    //         return binarySearch(arr, target, min, n - 1);
    //     } else {
    //         return binarySearch(arr, target, 0, min);
    //     }
    // }

    // public static int minSearch(int arr[]) {
    //     int left = 0, right = arr.length - 1;

    //     while(left < right) {
    //         int mid = left + (right - left) / 2;

    //         if(arr[mid] < arr[mid - 1] && mid > 0) {
    //             return mid;
    //         }
    //         else if(arr[left] <= arr[mid] && arr[mid] > arr[right]) {
    //             left = mid + 1;
    //         } else {
    //             right = mid - 1;
    //         }
    //     }
    //     return left;
    // }

    
    // public static int binarySearch(int arr[], int key, int start, int end) {
    //     // int start = 0, end = arr.length - 1;

    //     while(start <= end) {
    //         int mid = start + (end - start) / 2;
    //         if(arr[mid] == key) {
    //             return mid;
    //         }
    //         if(arr[mid] > key) {
    //             end = mid - 1;
    //         } else {
    //             start = mid + 1;
    //         }
    //     }
    //     return -1;
    // }

    // public static boolean duplicateElement(int arr[]) {
    //     int n = arr.length;
    //     for(int i = 0; i < n - 1; i++) {
    //         for(int j = i + 1; j < n; j++) {
    //             if(arr[i] == arr[j]) return true;
    //         }
    //     }
    //     return false;
    // }

    // public static int maxProfitOptd(int prices[]) {
    //     int profit = 0, n = prices.length, 
    //     buyPrice = Integer.MAX_VALUE;
    //     for(int i = 0; i < n; i++) {
    //         buyPrice = Math.min(prices[i], buyPrice);
    //         profit = Math.max(profit, prices[i] - buyPrice);
    //     }
    //     return profit;
    // }

    // public static int maxProfit(int prices[]) {
    //     int profit = 0, n = prices.length;
    //     for(int i = 0; i < n - 1; i++) {
    //         for(int j = i + 1; j < n; j++) {
    //             profit = Math.max(prices[j] - prices[i], profit);
    //         }
    //     }
    //     return profit;
    // }

    // public static int trapRainwater(int arr[]) {
    //     int n = arr.length, sum = 0,
    //     lMax[] = new int[n], rMax[] = new int[n];
    //     lMax[0] = arr[0];
    //     rMax[n - 1] = arr[n - 1];

    //     for(int i = 1, j = n - 2; i < n; i++, j--) {
    //         lMax[i] = Math.max(arr[i], lMax[i - 1]);
    //         rMax[j] = Math.max(arr[j], rMax[j + 1]);
    //     }

    //     for(int i = 1; i < n - 1; i++) {
    //         sum += Math.min(lMax[i], rMax[i]) - arr[i];
    //     }

    //     return sum;
    // }

    // public static int trapRainwaterOptd(int arr[]) {
    //     int n = arr.length, sum = 0,
    //     left = 0, right = n - 1,
    //     lMax = 0, rMax = n - 1, max = max(arr);

    //     while(left < right) {
    //         lMax = (arr[lMax] > arr[left]) ? lMax : left;
    //         rMax = (arr[rMax] > arr[right]) ? rMax : right;

    //         sum += arr[lMax] - arr[left] + arr[rMax] - arr[right];

    //         if(left < max) left++;
    //         if(right > max) right--;
    //     }
    //     return sum;
    // }

    // public static int trapRainwaterOpt(int arr[]) {
    //     int n = arr.length, sum = 0,
    //     lMax = arr[0], rMax = arr[n - 1], max = max(arr);

    //     for(int i = 1, j = n - 2; i < n; i++, j--) {
    //         lMax = (lMax > arr[i]) ? lMax : arr[i];
    //         rMax = (rMax > arr[j]) ? rMax : arr[j];
    //         sum += lMax - arr[i];
    //         sum += rMax - arr[j];
    //     }

    //     for(int i = 0; i < n; i++) {
    //         sum -= (arr[i] == max) ? 0 : max - arr[i];
    //     }

    //     return sum;
    // }

    // public static int trapRainwater(int arr[]) {
    //     int n = arr.length,
    //     lArr[] = new int[n],
    //     rArr[] = new int[n],
    //     lMax = arr[0], rMax = arr[n - 1],
    //     sum = 0;

    //     for(int i = 1; i < n; i++) {
    //         lMax = (lMax > arr[i]) ? lMax : arr[i];
    //         rMax = (rMax > arr[n - i]) ? rMax : arr[n - i];
    //         lArr[i] = lMax - arr[i];
    //         rArr[n - i] = rMax - arr[n - i];
    //     }

    //     for(int i = 0; i < n; i++) {
    //         sum += (lArr[i] > rArr[i]) ? rArr[i] : lArr[i];
    //     }
    //     return sum;
    // }

    // public static void maxSubarraySumOpt(int arr[]) {
    //     int sum = 0, maxSum = Integer.MIN_VALUE, n = arr.length;
    //     for(int i = 0; i < n; i++) {
    //         sum += (arr[i] + sum > 0) ? arr[i] : -sum;
    //         maxSum = (sum > maxSum) ? sum : maxSum;
    //     }
    //     int maxArr = max(arr);
    //     maxSum = (maxSum == 0 && maxArr < 0) ? maxArr : maxSum;
    //     System.out.println("Max = " + maxSum);
    // }

    // public static int max(int arr[]) {
    //     int max = arr[0], n = arr.length;
    //     for(int i = 1; i < n; i++) {
    //         max = (arr[i] > max) ? arr[i] : max;
    //     }
    //     return max;
    // }

    // public static void maxSubarraySum(int arr[]) {
    //     int n = arr.length, sum = 0, maxSum = Integer.MIN_VALUE, 
    //     prefixArr[] = new int[n];
        
    //     for(int i = 0; i < n; i++) {
    //         prefixArr[i] = sum += arr[i];
    //         maxSum = maxSum > sum ? maxSum : sum;
    //     }

    //     for(int i = 1; i < n; i++) {
    //         for(int j = i; j < n; j++) {
    //             sum = prefixArr[j] - prefixArr[i - 1];
    //             maxSum = maxSum > sum ? maxSum : sum;
    //         }
    //     }
    //     System.out.println("Max = " + maxSum);
    // }

    // public static void maxMinSubarraySum(int arr[]) {
    //     int n = arr.length, maxSum = Integer.MIN_VALUE, minSum = Integer.MAX_VALUE;
    //     for(int i = 0; i < n; i++) {
    //         for(int j = i; j < n; j++) {
    //             int sum = subarraySum(arr, i, j);
    //             maxSum = sum > maxSum ? sum : maxSum;
    //             minSum = sum < minSum ? sum : minSum;
    //         }
    //     }
    //     System.out.println("Max = " + maxSum);
    //     System.out.println("Min = " + minSum);
    // }

    // public static int subarraySum(int arr[], int start, int end) {
    //     int sum = 0;
    //     for(int i = start; i <= end; i++) {
    //         sum += arr[i];
    //     }
    //     return sum;
    // }

    // public static void printAllSubarray(int arr[]) {
    //     int n = arr.length;
    //     for(int i = 0; i < n; i++) {
    //         for(int j = i; j < n; j++) {
    //             printSubarray(arr, i, j);
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void printSubarray(int arr[], int start, int end) {
    //     for(int i = start; i <= end; i++) {
    //         System.out.print(arr[i] + " ");
    //     }
    //     System.out.println();
    // }

    // public static void pairsInAnArray(int arr[]) {
    //     int n = arr.length;
    //     System.out.println();
    //     for(int i = 0; i < n - 1; i++) {
    //         for(int j = i + 1; j < n; j++) {
    //             System.out.print("( " + arr[i] + ", " + arr[j] + " )  ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void revArr(int arr[]) {
    //     int start = 0, end = arr.length - 1;
    //     while(start < end) {
    //         int temp = arr[start];
    //         arr[start] = arr[end];
    //         arr[end] = temp;

    //         start++;
    //         end--;
    //     }
    // }

    // public static void reverseAnArray(int arr[]) {
    //     int n = arr.length;
    //     for(int i = 0; i < n / 2; i++) {
    //         int temp = arr[i];
    //         arr[i] = arr[n - i - 1];
    //         arr[n - i - 1] = temp;
    //     }
    // }

    // public static int binarySearch(int arr[], int key) {
    //     int start = 0, end = arr.length - 1;

    //     while(start <= end) {
    //         int mid = start + (end - start) / 2;
    //         if(arr[mid] == key) {
    //             return mid;
    //         }
    //         if(arr[mid] > key) {
    //             end = mid - 1;
    //         } else {
    //             start = mid + 1;
    //         }
    //     }
    //     return -1;
    // }

    // public static void palindromicPattWithNums(int n) {
    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = i; j >= 2; j--) {
    //             System.out.print( j + " " );
    //         }
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print(j + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void numberPyramid(int n) {
    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print(i + "   ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void diamond(int n) {
    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= 2 * i - 1; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
        
    //     for(int i = n; i >= 1; i--) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= 2 * i - 1; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void holllowRhombus(int n) {
    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= n; j++) {
    //             System.out.print((i == 1 || j == 1 || j == n || i == n) ? "* " : "  "); 
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void solidRhombus(int n) {
    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= n; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void butterfly(int n) {
    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         for(int j = 1; j <= 2 * (n - i); j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }

    //     for(int i = n; i >= 1; i--) {
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         for(int j = 1; j <= 2 * (n - i); j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void triangle_0_1(int n) {
    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print((i + j) % 2 == 0 ? "1 " : "0 ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void floydsTriangle(int n) {
    //     int f = 1;
    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print(f++ + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void invertedHalfPyramid(int n) {
    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i + 1; j++) {
    //             System.out.print(j + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void rotatedHalfPyramid(int n) {
    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void hollowRectangle(int m, int n) {
    //     for(int i = 1; i <= m; i++) {
    //         for(int j = 1; j <= n; j++) {
    //             if(i == 1 || i == m || j == 1 || j == n) {
    //                 System.out.print("* ");
    //             } else {
    //                 System.out.print("  ");
    //             }
    //         }
    //         System.out.println();
    //     }
    // }

    // public static int sumOfDigits(int n) {
    //     int sum = 0;
    //     while(n > 0) {
    //         sum += n % 10;
    //         n /= 10;
    //     }
    //     return sum;
    // }

    // public static boolean isPalindrome(int n) {
    //     return n == reverseAnInt(n);
    // }

    // public static int reverseAnInt(int n) {
    //     int revN = 0;
    //     while(n > 0) {
    //         revN *= 10;
    //         revN += n % 10;
    //         n /= 10;
    //     }
    //     return revN;
    // }

    // public static int decToBin(int n) {
    //     int binN = 0, pow = 1;
    //     while(n > 0) {
    //         binN += n % 2 * pow;
    //         pow *= 10;
    //         n /= 2;
    //     }
    //     return binN;
    // }

    // public static int binToDec(int n) {
    //     int decN = 0, pow = 1;
    //     while(n > 0) {
    //         decN += n % 10 * pow;
    //         pow *= 2;
    //         n /= 10;
    //     }
    //     return decN;
    // }

    // public static void selectionSort(int array[]) {
    //     int n = array.length;
    //     for(int i = 0; i < n - 1; i++) {
    //         int selector = 
    //         for(int j = i + 1; j < n; j++) {

    //         }
    //     }
    // }

    // public static void bubbleSort3(int array[]) {
    //     int n = array.length, i = 0;
    //     while(i < n - 1) {
    //         int j = 1, checkSwap = 0;
    //         while (j < n - i) {
    //             if(array[j - 1] > array[j]) {
    //                 array[j - 1] = array[j] ^ array[j - 1];
    //                 array[j] = array[j] ^ array[j - 1];
    //                 array[j - 1] = array[j] ^ array[j - 1];
    //                 checkSwap++;
    //             }
    //             j++;
    //         }
    //         if(checkSwap == 0) return;
    //         i++;
    //     }
    // }

    // public static void bubbleSort2(int array[]) {
    //     int n = array.length, i = 0;
    //     while(i < n - 1) {
    //         int j = 1;
    //         while (j < n - i) {
    //             if(array[j - 1] > array[j]) {
    //                 array[j - 1] = array[j] ^ array[j - 1];
    //                 array[j] = array[j] ^ array[j - 1];
    //                 array[j - 1] = array[j] ^ array[j - 1];
    //             }
    //             j++;
    //         }
    //         i++;
    //     }
    // }

    // public static void bubbleSort1(int array[]) {
    //     int n = array.length, i = 0;
    //     while(i < n) {
    //         int j = 1;
    //         while (j < n) {
    //             if(array[j - 1] > array[j]) {
    //                 array[j - 1] = array[j] ^ array[j - 1];
    //                 array[j] = array[j] ^ array[j - 1];
    //                 array[j - 1] = array[j] ^ array[j - 1];
    //             }
    //             j++;
    //         }
    //         i++;
    //     }
    // }

    // public static int trapRainwaterOptd(int array[]) {
    //     int n = array.length, vol = 0, left = 0, right = n - 1, leftMax = array[left], rightMax = array[right];
        
    //     while(left < right) {
    //         if(leftMax < rightMax) {
    //             left++;
    //             leftMax = leftMax > array[left] ? leftMax : array[left];
    //             vol += leftMax - array[left];
    //         } else {
    //             right--;
    //             rightMax = rightMax > array[right] ? rightMax : array[right];
    //             vol += rightMax - array[right];
    //         }
    //     }
    //     return vol;
    // }

    // public static int[][] triplets(int array[]) {
    //     int n = array.length, counter = 0, triplet[][] = new int[binomialCoefficient(n, 3)][3];
    //     for(int i = 0; i < n - 2; i++) {
    //         for(int j = i + 1; j < n - 1; j++) {
    //             for(int k = j + 1; k < n; k++) {
    //                 if(array[i] + array[j] + array[k] == 0) {
    //                     triplet[counter][0] = array[i];
    //                     triplet[counter][1] = array[j];
    //                     triplet[counter][2] = array[k];
    //                     counter++;
    //                 }
    //             }
    //         }
    //     }
    //     return triplet;
    // }

    // public static int trapRainwater(int array[]) {
    //     int vol = 0, n = array.length, leftMax[] = new int[n], rightMax[] = new int[n];
    //     leftMax[0] = array[0];
    //     rightMax[n - 1] = array[n - 1];
    //     for(int i = 1; i < n; i++) {
    //         leftMax[i] = leftMax[i - 1] > array[i] ? leftMax[i - 1] : array[i];
    //         int j = n - i - 1;
    //         rightMax[j] = rightMax[j + 1] > array[j] ? rightMax[j + 1] : array[j];
    //     }
    //     for(int i = 1; i < n - 1; i++) {
    //         vol += (leftMax[i] < rightMax[i] ? leftMax[i] : rightMax[i]) - array[i];
    //     }
    //     return vol;
    // }

    // public static int search(int array[], int target, int rotateCount) {
    //     int low = 0, high = array.length - rotateCount - 1, mid = 0;
    //     while(low <= high) {
    //         mid = (low + high) / 2;
    //         if(array[mid] == target) return mid;
    //         else if(array[mid] > target) high = mid - 1;
    //         else low = mid + 1;
    //     }
    //     low = array.length - rotateCount;
    //     high = array.length - 1;
    //     while(low <= high) {
    //         mid = (low + high) / 2;
    //         if(array[mid] == target) return mid;
    //         else if(array[mid] > target) high = mid - 1;
    //         else low = mid + 1;
    //     }
    //     return -1;
    // }

    // public static void rotateArray(int array[], int rotateCount) {
    //     int n = array.length;
    //     while(rotateCount > 0) {
    //         int temp = array[0];
    //         for(int i = 1; i < n; i++) {
    //             array[i - 1] = array[i];
    //         }
    //         array[n - 1] = temp;
    //         rotateCount--;
    //         printAnArray(array);
    //     }
    // }

    // public static boolean checkRepeat(int nums[]) {
    //     int n = nums.length;
    //     for(int i = 0; i < n - 1; i++) {
    //         for(int j = i + 1; j < n; j++) {
    //             if(nums[i] == nums[j]) return true;
    //         }
    //     }
    //     return false;
    // }

    // public static int maxProfit2(int array[]) {
    //     int buyPrice = array[0], profit = 0, n = array.length;
    //     for(int i = 1; i < n; i++) {
    //         if(buyPrice < array[i]) {
    //             profit = profit > array[i] - buyPrice ? profit : array[i] - buyPrice;
    //         } else {
    //             buyPrice = array[i];
    //         }
    //     }
    //     return profit;
    // }

    // public static int maxProfit1(int array[]) {
    //     int n = array.length, profit = 0, min[] = new int[n], max[] = new int[n];
    //     min[0] = array[0];
    //     max[n - 1] = array[n - 1];
    //     for(int i = 1; i < n; i++) {
    //         min[i] = min[i - 1] < array[i] ? min[i - 1] : array[i];
    //         int j = n - i - 1;
    //         max[j] = max[j + 1] > array[j] ? max[j + 1] : array[j];
    //     }
    //     for(int i = 0; i < n; i++) {
    //         profit = (max[i] - min[i] > profit) ? max[i] - min[i] : profit;
    //     }
        
    //     return profit;
    // }
    
    // public static int trapRainwater2(int array[]) {
    //     int vol = 0, n = array.length;
    //     int leftMax[] = new int[n], rightMax[] = new int[n];
    //     leftMax[0] = array[0];
    //     rightMax[n - 1] = array[n - 1];
    //     for(int i = 1; i < n; i++) {
    //         leftMax[i] = leftMax[i - 1] > array[i] ? leftMax[i - 1] : array[i];
    //         int j = n - i - 1;
    //         rightMax[j] = array[j] > rightMax[j + 1] ? array[j] : rightMax[j + 1];
    //     }
    //     for(int i = 1; i < n - 1; i++) {
    //         vol += (leftMax[i] < rightMax[i] ? leftMax[i] : rightMax[i]) - array[i];
    //     }
    //     return vol;
    // }

    // public static int trapRainwater(int array[]) {
    //     int vol = 0, n = array.length - 1;
    //     for(int i = 1; i < n; i++) {
    //         int leftMax = 0, rightMax = 0;
    //         for(int j = i; j >= 0; j--) {
    //             leftMax = array[j] > leftMax ? array[j] : leftMax;
    //         }
    //         for(int j = i; j <= n; j++) {
    //             rightMax = array[j] > rightMax ? array[j] : rightMax;
    //         }
    //         vol += (leftMax < rightMax ? leftMax : rightMax) - array[i];
    //     }
    //     return vol;
    // }

    // public static void sumOfSubarray3(int array[]) {
    //     int n = array.length, max = Integer.MIN_VALUE, sum = 0;
    //     for(int i = 0; i < n; i++) {
    //         sum += array[i];
    //         if(sum < 0) sum = 0;
    //         if(max < sum) max = sum;
    //     }
    //     System.out.println("Maximum Sum of subarrays = " + max);
    // }

    // public static void sumOfSubarray2(int array[]) {
    //     int n = array.length, prefix[] = new int[n], sum = 0, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
    //     prefix[0] = array[0];
    //     for(int i = 1; i < n; i++) {
    //         prefix[i] = prefix[i - 1] + array[i];
    //     }
    //     for(int i = 0; i < n; i++) {
    //         for(int j = i; j < n; j++) {
    //             sum = i >= 0 ? prefix[j] : prefix[j] - prefix[i - 1];

    //             max = max > sum ? max : sum;
    //             min = min < sum ? min : sum;
    //         }
    //     }
    //     System.out.println("Maximum Sum of subarrays = " + max);
    //     System.out.println("Minimum Sum of subarrays = " + min);
    // }

    // public static void sumOfSubarray(int array[]) {
    //     int n = array.length, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
    //     for(int i = 0; i < n; i++) {
    //         for(int j = i; j < n; j++) {
    //             int sum = 0;
    //             for(int k = i; k <= j; k++) {
    //                 sum += array[k];
    //             }
    //             if(sum > max) max = sum;
    //             if(sum < min) min = sum;
    //         }
    //     }
    //     System.out.println("Maximum Sum of subarrays = " + max);
    //     System.out.println("Minimum Sum of subarrays = " + min);
    // }

    // public static void printSubarray(int array[]) {
    //     int n = array.length;
    //     System.out.println("Subarrays of an Array :");
    //     for(int i = 0; i < n; i++) {
    //         for(int j = i; j < n; j++) {
    //             for(int k = i; k <= j; k++) {
    //                 System.out.print(array[k] + " ");
    //             }
    //             System.out.println();
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void pairInAnArray(int array[]) {
    //     int n = array.length;
    //     System.out.println("Pair in an Array :");
    //     for(int i = 0; i < n; i++) {
    //         for(int j = i + 1; j < n; j++) {
    //             System.out.println("( " + array[i] + ", " + array[j] + " )");
    //         }
    //     }
    // }

    public static void printAnArray(byte array[]) {
        int n = array.length;
        System.out.print("Given array is : ");
        for(int  i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void printAnArray(int array[]) {
        int n = array.length;
        System.out.print("Given array is : ");
        for(int  i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void printAnArray(char array[]) {
        int n = array.length;
        System.out.print("Given array is : ");
        for(int  i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void printAnArray(String array[]) {
        int n = array.length;
        System.out.print("Given array is : ");
        for(int  i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    // public static void reverseAnArray(int array[]) {
    //     int n = array.length;
    //     for(int  i = 0; i < n / 2; i++) {
    //         array[i] = array[i] ^ array[n - i -1];
    //         array[n - i - 1] = array[i] ^ array[n - i -1];
    //         array[i] = array[i] ^ array[n - i -1];
    //     }
    //     printAnArray(array);
    // }

    // public static int binarySearch(int array[], int key) {
    //     int start = 0, end = array.length - 1, mid;
    //     while(start <= end) {
    //         mid = (start + end) >> 1;
    //         System.out.println(mid);
    //         if(array[mid] == key) return mid;
    //         else if(array[mid] < key) start = mid + 1;
    //         else end = mid - 1;
    //     }
    //     return -1;
    // }

    // public static int maxElementSD(int array[]) {
    //     int max = Integer.MIN_VALUE, n = array.length;
    //     for(int i = 0; i < n; i++) {
    //         if(array[i] > max) max = array[i];
    //     }
    //     return max;
    // }

    // public static int maxElement(int array[]) {
    //     int max = array[0], n = array.length;
    //     for(int i = 1; i < n; i++) {
    //         if(array[i] > max) max = array[i];
    //     }
    //     return max;
    // }

    // public static int linearSearch(int array[], int key) {
    //     int n = array.length;
    //     for(int i = 0; i < n; i++) {
    //         if(array[i] == key) return i;
    //     }
    //     return -1;
    // }

    // public static void palindromicPatternWithNumbers(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();

    //     System.out.println("\nRequired Pattern is\n");

    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = i; j >= 1; j--) {
    //             System.out.print(j + " ");
    //         }
    //         for(int j = 2; j <= i; j++) {
    //             System.out.print(j + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void numberedPyramid(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();

    //     System.out.println("\nRequired Pattern is\n");

    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print(" ");
    //         }
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print(i + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void diamondPattern(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();

    //     System.out.println("\nRequired Pattern is\n");

    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= 2 * i - 1; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }

    //     for(int i = n; i >= 1; i--) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= 2 * i - 1; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void holllowRhombus(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();

    //     System.out.println("\nRequired Pattern is\n");

    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= n; j++) {
    //             System.out.print((i == 1 || i == n || j == 1 || j == n) ? "* " : "  ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void solidRhombus(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();

    //     System.out.println("\nRequired Pattern is\n");

    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= n; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void butterflyPattern(Scanner sc) {
    //     System.out.print("Enter number of rows : ");
    //     int n = sc.nextInt();

    //     System.out.println("\nRequired pattern is : \n");

    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }

    //         for(int j = 1; j <= 2 * (n - i); j++) {
    //             System.out.print("  ");
    //         }

    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }

    //     for(int i = n; i >= 1; i--) {
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }

    //         for(int j = 1; j <= 2 * (n - i); j++) {
    //             System.out.print("  ");
    //         }

    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void triangle0_1(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt();

    //     System.out.println("\nRequired pattern is : \n");

    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print((i + j & 1) == 0 ? "1 " : "0 ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void floydsTriangle(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern to be printed : ");
    //     int n = sc.nextInt(), k = 1;

    //     System.out.println("\nRequired pattern is : \n");

    //     for(int i = 0; i < n; i++) {
    //         for(int j = 0; j <= i; j++) {
    //             System.out.print(k++ + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void numberedHalfPyramid(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern : ");
    //     int n = sc.nextInt();

    //     System.out.println("\nRequired Pattern is :\n");

    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i + 1; j++) {
    //             System.out.print(j + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void rotatedHalfPyramid(Scanner sc) {
    //     System.out.print("Enter number of rows of pattern : ");
    //     int n = sc.nextInt();

    //     System.out.println("\nRequired Pattern is : \n");

    //     for(int i = 1; i <= n; i++) {
    //         for(int j = 1; j <= n - i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(int j = 1; j <= i; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static void hollowRectangle(Scanner sc) {
    //     System.out.print("Enter number of rows : ");
    //     int rows = sc.nextInt();
    //     System.out.print("Enter number of columns : ");
    //     int columns = sc.nextInt();

    //     System.out.println("\nRequired Pattern is : \n");

    //     for(int i = 0; i < rows; i++) {
    //         for(int j = 0; j < columns; j++) {
    //             System.out.print((i == 0 || j == 0 || i == rows - 1 || j == columns - 1) ? "* " : "  ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static int sumOfDigits(long n) {
    //     int sum = 0;
    //     while(n > 0) {
    //         sum += n % 10;
    //         n /= 10;
    //     }
    //     return sum;
    // }

    // public static boolean palindrome(long n) {
    //     long newN = 0, oldN = n;
    //     while(n > 0) {
    //         newN *= 10;
    //         newN += n % 10;
    //         n /= 10;
    //     }
    //     return (oldN == newN) ? true : false;
    // }

    // public static long decToBin(int dec) {
    //     long power = 1, bin = 0;
    //     while(dec > 0) {
    //         bin += dec % 2 * power;
    //         power *= 10;
    //         dec /= 2;
    //     }
    //     return bin;
    // }

    // public static int binToDec(long bin) {
    //     int dec = 0, power = 1;
    //     while (bin > 0) {
    //         dec += power * (bin & 1);
    //         bin /= 10;
    //         power *= 2;
    //     }
    //     return dec;
    // }

    // public static void primesInRange(int lowerLimit, int upperLimit) {
    //     System.out.println("Prime numbers in range " + lowerLimit + " to " + upperLimit + " : ");
    //     while(lowerLimit <= upperLimit) {
    //         if(primeOrNot(lowerLimit)) System.out.print(lowerLimit + "  ");
    //         lowerLimit++;
    //     }
    //     System.out.println();
    // }

    // public static boolean primeOrNot(int n) {
    //     if(n <= 1) return false;
    //     for(int i = 2; i * i <= n; i++) {
    //         if(n % i == 0) return false;
    //     }
    //     return true;
    // }

    // public static int reverseOfNumber(Scanner sc) {
    //     System.out.print("Enter a natural number : ");
    //     int n = sc.nextInt(), x = 0;
    //     while(n != 0 ) {
    //         x *= 10;
    //         x += n % 10;
    //         n /= 10;
    //     }
    //     return x;
    // }

    // public static void printReverseOfNumber(Scanner sc) {
    //     System.out.print("Enter a natural number : ");
    //     int n = sc.nextInt(), x = n;
    //     System.out.print("Reversed number : ");
    //     while(x != 0 ) {
    //         System.out.print(x % 10);
    //         x /= 10;
    //     }
    // }

    // public static void leapYearOrNot(Scanner sc) {
    //     System.out.print("Enter the year : ");
    //     int year = sc.nextInt();
    //     boolean leap = false;
    //     if(year % 4 != 0) ;
    //     else if(year % 100 != 0) leap = !leap;
    //     else if(year % 400 == 0) leap = !leap;
    //     System.out.println("Year " + year + " is " + (leap ? "" : "not ") + "a leap year"); 
    // }

    // public static int sum(int a, int b) {
    //     return a + b;
    // }

    // public static int sum(int a, int b, int c) {
    //     return a + b + c;
    // }

    // public static float sum(float a, float b) {
    //     return a + b;
    // }

    // public static int binomialCoefficient(int n, int r) {
    //     return (int)(factorial(n) / (factorial(n - r) * factorial(r)));
    // }

    // public static long factorial(int n) {
    //     long fact = 1;
        
    //     while (n > 1) {
    //         fact = fact * n;
    //         n--;
    //     }
    //     return fact;
    // }

    // public static int product(int a, int b) {
    //     return a * b;
    // }

    // public static int sum(int num1, int num2) {
    //     return num1 + num2;
    // }

    // public static void printHelloWorld() {
    //     System.out.println("Hello World");
    //     System.out.println("Hello World");
    //     System.out.println("Hello World");
    // }
    
    // public static int partition(int arr[], int start, int end) {
    //     int pvt = arr[end], j = start;

    //     for(int i = start; i < end; i++) {
    //         if(arr[i] < pvt) {
    //             int temp = arr[i];
    //             arr[i] = arr[j];
    //             arr[j++] = temp;
    //         }
    //     }
    //     int temp = arr[end];
    //     arr[end] = arr[j];
    //     arr[j] = temp;
    //     return j;
    // }

    // public static void quickSort(int arr[], int start, int end) {
    //     if(start < end) {
    //         int pIdx = partition(arr, start, end);
    //         quickSort(arr, start, pIdx - 1);
    //         quickSort(arr, pIdx + 1, end);
    //     }
    // }

    // public static void mergeSort(int arr[], int start, int end) {
    //     if(start < end) {
    //         int mid = start + (end - start) / 2;
    //         mergeSort(arr, start, mid);
    //         mergeSort(arr, mid + 1, end);
    //         merge(arr, start, end, mid);
    //     }
    // }

    // public static void merge(int arr[], int start, int end, int mid) {
    //     int n1 = mid - start + 1, n2 = end - mid,
    //     arr1[] = new int[n1],
    //     arr2[] = new int[n2];

    //     for(int i = 0; i < n1; i++) {
    //         arr1[i] = arr[start + i];
    //     }
    //     for(int i = 0; i < n2; i++) {
    //         arr2[i] = arr[mid + i + 1];
    //     }
    //     for(int i = start, j = 0, k = 0; i <= end; i++) {
    //         arr[i] = (k >= n2 || (j < n1 && (arr1[j] < arr2[k]))) ? arr1[j++] : arr2[k++];
    //     }
    // }

    // public static void towerOfHanoi(int n, String i, String h, String f) {
    //     if(n > 0) {
    //         towerOfHanoi(n - 1, i, f, h);
    //         System.out.println("Move disc " + n + " from " + i + " to " + f);
    //         towerOfHanoi(n - 1, h, i, f);
    //     }        
    // }

    // public static int numOfSubStr(String str, int i) {
    //     if(i >= str.length()) {
    //         return 0;
    //     }
    //     return helper(str, i, i + 1) + numOfSubStr(str, i + 1);
    // }

    // public static int helper(String str, int i, int j) {
    //     if(j > str.length() ) {
    //         return 0;
    //     }
    //     String sub = str.substring(i, j);
    //     int n = (sub.charAt(0) == sub.charAt(sub.length() - 1)) ? 1 : 0;

    //     return n + helper(str, i, j + 1);
    // }

    // public static int strLen(String str, String newStr, int n) {
    //     if(str.equals(newStr)) return n;
    //     return strLen(str, newStr + str.charAt(n), n + 1);
    // }

    // public static int strLen(String str) {
    //     if(str.equals("")) return 0;
    //     return strLen(str.substring(1)) + 1;
    // }

    // public static String intToString(int n) {
    //     if(n == 0) return "";
    //     String str = "";

    //     switch(n % 10) {
    //         case 1 : str = "one";
    //             break;
    //         case 2 : str = "two";
    //             break;
    //         case 3 : str = "three";
    //             break;
    //         case 4 : str = "four";
    //             break;
    //         case 5 : str = "five";
    //             break;
    //         case 6 : str = "six";
    //             break;
    //         case 7 : str = "seven";
    //             break;
    //         case 8 : str = "eight";
    //             break;
    //         case 9 : str = "nine";
    //             break;
    //         case 0 : str = "zero";
    //     }
    //     return intToString(n / 10) + str + " ";
    // }

    // public static void findOccurance(int arr[], int key, int n) {
    //     if(n == arr.length) return;
    //     if(arr[n] == key) {
    //         System.out.println(n);
    //     }
    //     findOccurance(arr, key, n + 1);
    // }

    // public static void printBinStr(int n, int prev, String str) {
    //     if(n == 0) {
    //         System.out.println(str);
    //         return;
    //     }
    //     printBinStr(n - 1, 0, str + 0);
    //     if(prev == 0) {
    //         printBinStr(n - 1, 1, str + 1);
    //     }
    // }

    // public static int friendPairingProb(int n) {
    //     return (n > 2) ? friendPairingProb(n - 1) + (n - 1) * friendPairingProb(n - 2) : n;
    // }

    // public static String removeDuplicates(String str, int n, boolean map[]) {
    //     if(n == str.length()) {
    //         return "";
    //     }
    //     return ((!map[str.charAt(n) - 'a'] && (map[str.charAt(n) - 'a'] = true)) ? str.charAt(n) : "") + removeDuplicates(str, n + 1, map);
    // }

    // public static String removeDuplicates(String str, int n) {
    //     if(n == str.length()) {
    //         return "";
    //     }
    //     return (!checkDuplicates(str, n - 1, str.charAt(n)) ? str.charAt(n) : "") + removeDuplicates(str, n + 1);
    // }

    // public static boolean checkDuplicates(String str, int n, char ch) {
    //     if(n < 0) return false;
    //     if(ch == str.charAt(n)) return true;
    //     return checkDuplicates(str, n - 1, ch);
    // }

    // public static int tilingProb(int n) {
    //     return (n > 2) ? tilingProb(n - 1) + tilingProb(n - 2) : n;
    // }
    
    // public static int powerOptd(int x, int n) {
    //     if(n == 0) return 1;
    //     int pow = powerOptd(x, n >> 1);
    //     return ((n & 1) == 1) ? x * pow * pow : pow * pow;
    // }

    // public static int powerOpt(int x, int n) {
    //     if(n == 0) return 1;
    //     int pow = powerOpt(x * x, n >> 1);
    //     return ((n & 1) == 1) ? x * pow : pow;
    // }

    // public static int power(int x, int n) {
    //     return (n > 0) ? x * power(x, n - 1) : 1;
    // }
    
    // public static int lastOccurance(int arr[], int n, int key) {
    //     if(n == arr.length) return -1;
    //     int x = lastOccurance(arr, n + 1, key);
    //     if(x < 0 && arr[n] == key) return n;
    //     return x;
    // }

    // public static int firstOccurance(int arr[], int n, int key) {
    //     if(n == arr.length) return -1;
    //     if(arr[n] == key) return n;
    //     return firstOccurance(arr, n + 1, key);
    // }

    // public static boolean isSorted(int arr[], int n) {
    //     if(n - 1 < 0) return true;
    //     if(arr[n - 1] <= arr[n]) {
    //         return isSorted(arr, n - 1);
    //     }
    //     else {
    //         return false;
    //     }
    // }

//     public static int fibo(int n) {
//         return (n > 1) ? fibo(n - 1) + fibo(n - 2) : n;
//     }

//     public static int sum(int n) {
//         return (n > 1) ? sum(n - 1) + n : n;
//     }

    // public static int fact(int n) {
    //     return (n > 1) ? n * fact(n - 1) : 1;
    // }

//     public static void printNumInIncrOrder(int n) {
//         if(n > 0) {
//             printNumInIncrOrder(n - 1);
//             System.out.print(n + " ");
//         }
//     }
    
//     public static void printNumInDecOrder(int n) {
//         if(n <= 1) {
//             System.out.println(n);
//             return;
//         }
//         System.out.print(n + " ");
//         printNumInDecOrder(n - 1);
//     }

    // public static ArrayList<Integer> beautifulArrayListOptd(int n) {
    //     ArrayList<Integer> list = new ArrayList<>();
    //     list.add(1);
        
    //     while(list.size() < n) {
    //         ArrayList<Integer> temp = new ArrayList<>();
    //         for(Integer e : list) {
    //             if(2 * e <= n) {
    //                 temp.add(e * 2);
    //             }
    //         }
    //         for(Integer e : list) {
    //             if(2 * e - 1 <= n) {
    //                 temp.add(2 * e - 1);
    //             }
    //         }
    //         list = temp;
    //         System.out.println(list);
    //     }
    //     return list;
    // }

    // public static void beautifulArrayList(int start, int incr, ArrayList<Integer> list, int n) {
    //     if(start + incr > n) {
    //         list.add(start);
    //         return;
    //     }
    //     beautifulArrayList(start, 2 * incr, list, n);
    //     beautifulArrayList(start + incr, 2 * incr, list, n);
    // }

    // public static ArrayList<Integer> beautifulArrayList(int n) {
    //     ArrayList<Integer> list = new ArrayList<>();
    //     list.add(1);
        
    //     for(int i = 2; i <= n; i++) {
    //         ArrayList<Integer> temp = new ArrayList<>();
    //         for(Integer e : list) {
    //             if(2 * e <= n) {
    //                 temp.add(e * 2);
    //             }
    //         }
    //         for(Integer e : list) {
    //             if(2 * e - 1 <= n) {
    //                 temp.add(2 * e - 1);
    //             }
    //         }
    //         list = temp;
    //         System.out.println(list);
    //     }
    //     return list;
    // }

    // public static int mostFreqNumFollowingKey(ArrayList<Integer> list, int key) {
    //     int n = list.size(), freq[] = new int[1000];

    //     for(int i = 0; i < n; i++) {
    //         if(list.get(i) == key) {
    //             freq[list.get(i + 1) - 1]++;
    //         }
    //     }
    //     int max = 0;

    //     for(int i = 1; i < 1000; i++) {
    //         if(freq[max] < freq[i]) {
    //             max = i;
    //         }
    //     }
    //     return max + 1;
    // }

    // public static void lonelyNumsInArrayListOptd(ArrayList<Integer> list) {
    //     int n = list.size();
    //     Collections.sort(list);

    //     for(int i = 0; i < n; i++) {
    //         int x = list.get(i);
    //         boolean checker = true;
    //         if(i - 1 >= 0 && list.get(i - 1) == x - 1) {
    //             checker = false;
    //         }
    //         else if(i + 1 < n && list.get(i + 1) == x + 1) {
    //             checker = false;
    //         }
    //         else if((i - 1 >= 0 && list.get(i - 1) == x) || (i + 1 < n && list.get(i + 1) == x)) {
    //             checker = false;
    //         }

    //         if(checker) {
    //             System.out.print(x + " ");
    //         }
    //     }
    //     System.out.println();
    // }

    // public static void lonelyNumsInArrayList(ArrayList<Integer> list) {
    //     int n = list.size();

    //     for(int i = 0; i < n; i++) {
    //         int x = list.get(i);
    //         list.remove(i);

    //         if(!list.contains(x) && !list.contains(x - 1) && !list.contains(x + 1)) {
    //             System.out.print(x + " ");
    //         }
    //         list.add(i, x);
    //     }
    //     System.out.println();
    // }

    // public static boolean monolithicArrayList(ArrayList<Integer> list) {
    //     int n = list.size(), x = 0, y = 0;

    //     for(int i = 0; i < n - 1; i++) {
    //         if(list.get(i) == list.get(i + 1)) {
    //             x++; y++;
    //         }
    //         if(list.get(i) < list.get(i + 1)) {
    //             x++;
    //         }
    //         if(list.get(i) > list.get(i + 1))  {
    //             y++;
    //         }
    //     }
    //     return (x == n - 1 || y == n - 1);
    // }

    // public static boolean pairSum2Optd(ArrayList<Integer> list, int target) {
    //     int n = list.size(), left = 0, right = n - 1, mid = 0, min = -1;
        
    //     while(left <= right) {
    //         mid = left + (right - left) / 2;
    //         if(list.get(mid - 1) > list.get(mid)) {
    //             min = mid;
    //             break;
    //         }
    //         if(list.get(mid) < list.get(left) && list.get(mid) < list.get(right)) {
    //             left = mid + 1;
    //         } else {
    //             right = mid - 1;
    //         }
    //     }
    //     System.out.println(min);
    //     if(min == -1) {
    //         left = 0; right = n - 1;
    //     } else {
    //         left = min; right = min - 1;
    //     }

    //     while(left != right) {
    //         if(list.get(left) + list.get(right) == target) {
    //             System.out.println(list.get(left) + " " + list.get(right));
    //             return true;
    //         }
    //         if(list.get(left) + list.get(right) < target) {
    //             left = (left + 1) % n;
    //         } else {
    //             right = (right + n - 1) % n;
    //         }
    //     }

    //     return false;
    // }

    // public static boolean pairSum1Optd(ArrayList<Integer> list, int target) {
    //     int n = list.size(), left = 0, right = n - 1;

    //     while(left < right) {
    //         if(target == list.get(left) + list.get(right)) {
    //             System.out.println(list.get(left) + " " + list.get(right));
    //             return true;
    //         }
    //         if(target < list.get(right) + list.get(left)) {
    //             right--;
    //         } else {
    //             left++;
    //         }
    //     }
    //     return false;
    // }

    // public static boolean pairSum1(ArrayList<Integer> list, int target) {
    //     int n = list.size();

    //     for(int i = 0; i < n - 1; i++) {
    //         for(int j = i + 1; j < n; j++) {
    //             if(list.get(i) + list.get(j) == target) {
    //                 System.out.println(list.get(i) + " " + list.get(j));
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;
    // }

    // public static int containerWithMostWaterOptd(ArrayList<Integer> height) {
    //     int n = height.size(), maxVol = 0, left = 0, right = n - 1;
        
    //     while(left < right) {
    //         int min = Math.min(height.get(left), height.get(right)),
    //         vol = min * (right - left);
    //         maxVol = Math.max(maxVol, vol);

    //         if(height.get(left) < height.get(right)) left++;
    //         else right--;
    //     }
    //     return maxVol;
    // }

    // public static int containerWithMostWater(ArrayList<Integer> height) {
    //     int n = height.size(), maxVol = 0;
    //     for(int i = 0; i < n - 1; i++) {
    //         for(int j = i + 1; j < n; j++) {
    //             int min = Math.min(height.get(i), height.get(j)),
    //             vol = min * (j - i);
    //             maxVol = Math.max(maxVol, vol);
    //         }
    //     }
    //     return maxVol;
    // }

    // public static void swap(ArrayList<Integer> list, int idx1, int idx2) {
    //     int temp = list.get(idx1);
    //     list.set(idx1, list.get(idx2));
    //     list.set(idx2, temp);
    // }

    // public static int maxInArrayList(ArrayList<Integer> list) {
    //     int n = list.size(), max = list.get(0);

    //     for(int i = 1; i < n; i++) {
    //         max = Math.max(max, list.get(i));
    //     }
    //     return max;
    // }
    
    // public static void printReverseOfArrayList(ArrayList<Integer> list) {
    //     int n = list.size();

    //     for(int i = n - 1; i >= 0; i--) {
    //         System.out.print(list.get(i) + " ");
    //     }
    //     System.out.println();
    // }

    // public static void reverseAnArrayList(ArrayList<Integer> list) {
    //     int left = 0, right = list.size();

    //     while(left < right) {
    //         int temp = list.get(left);
    //         list.set(left, list.get(right));
    //         list.set(right, temp);
            
    //         left++; right--;
    //     }
    // }

    // static int calls = 0;

    
    // public static boolean knightsTour1Sol(int board[][], int i, int j, int visited, int moveX[], int moveY[]) {
    //     calls++;
    //     int n = board.length;
    //     if(visited == n * n) {
    //         printBoard(board);
    //         return true;
    //     }
        
    //     for(int k = 0; k < n; k++) {
    //         int x = i + moveX[k];
    //         int y = j + moveY[k];
    //         if(isSafe(board, x, y)) {
    //             board[x][y] = visited + 1;
    //             if(knightsTour1Sol(board, x, y, visited + 1, moveX, moveY)) {
    //                 return true;
    //             }
    //             board[x][y] = 0;
    //         }
    //     }
    //     return false;
    // }

    // public static boolean isSafe(int board[][], int i, int j) {
    //     return (i >= 0 && j >= 0 && j < board.length && i < board.length) && board[i][j] == 0;
    // }
    
    // public static void printBoard(int mat[][]) {
    //     int n = mat.length, m = mat[0].length;

    //     System.out.println("------------------------");
    //     for(int i = 0; i < n; i++) {
    //         for(int j = 0; j < m; j++) {
    //             System.out.print(mat[i][j] + " ");
    //         }
    //         System.out.println();
    //     }
    //     System.out.println("------------------------");
    // }

    // public static void keypadCombination(String keypad[], int i, String str) {
    //     if(i == 0 || i == 1) {
    //         System.out.println(str);
    //         return;
    //     }
    //     int n = keypad[i % 10].length();
    //     for(int j = 0; j < n; j++) {
    //         keypadCombination(keypad, i / 10, keypad[i % 10].charAt(j) + str);
    //     }
    // }

    // public static void ratInAMaze(int maze[][], int i, int j, boolean path[][]) {
    //     int n = maze.length, m = maze[0].length;
    //     if(i == n - 1 && j == m - 1) {
    //         path[i][j] = true;
    //         printPath(path);
    //         path[i][j] = false;
    //         return;
    //     }
    //     if(i < 0 || j < 0 || i == n || j == m || maze[i][j] == 0) {
    //         return;
    //     }
    //     path[i][j] = true;
    //     ratInAMaze(maze, i + 1, j, path);
    //     ratInAMaze(maze, i, j + 1, path);
    //     path[i][j] = false;
    // }

    
    // public static void printPath(boolean mat[][]) {
    //     int n = mat.length, m = mat[0].length;
    //     System.out.println("----- Maze -----");
    //     for(int i = 0; i < n; i++) {
    //         for(int j = 0; j < m; j++) {
    //             System.out.print((mat[i][j] ? "1" : "0") + " ");
    //         }
    //         System.out.println();
    //     }
    //     System.out.println("----------------");
    // }
    
    // public static void printSudoku(int mat[][]) {
    //     int n = mat.length, m = mat[0].length;
    //     System.out.println("---- Sudoku solved ----");
    //     for(int i = 0; i < n; i++) {
    //         for(int j = 0; j < m; j++) {
    //             System.out.print(mat[i][j] + " ");
    //         }
    //         System.out.println();
    //     }
    //     System.out.println("-----------------------");
    // }

    // static int calls = 0;

    // public static boolean sudokuSolverOnly1Sol(int sudoku[][], int i, int j) {
    //     calls++;
    //     int n = sudoku.length;
    //     if(j == n) {
    //         printSudoku(sudoku);
    //         return true;
    //     }
    //     if(i == n) {
    //         return sudokuSolverOnly1Sol(sudoku, 0, j + 1);
    //     }
    //     if(sudoku[i][j] > 0) {
    //         return sudokuSolverOnly1Sol(sudoku, i + 1, j);
    //     }

    //     for(int x = 1; x <= n; x++) {
    //         if(validTillNow(sudoku, i, j, x)) {
    //             sudoku[i][j] = x;
    //             if(sudokuSolverOnly1Sol(sudoku, i + 1, j)) {
    //                 return true;
    //             }
    //             sudoku[i][j] = 0;
    //         }
    //     }
    //     return false;
    // }

    // public static void sudokuSolver(int sudoku[][], int i, int j) {
    //     calls++;
    //     int n = sudoku.length;
    //     if(j == n) {
    //         printSudoku(sudoku);
    //         return;
    //     }
    //     if(i == n) {
    //         sudokuSolver(sudoku, 0, j + 1);
    //         return;
    //     }
    //     if(sudoku[i][j] > 0) {
    //         sudokuSolver(sudoku, i + 1, j);
    //         return;
    //     }

    //     for(int x = 1; x <= n; x++) {
    //         if(validTillNow(sudoku, i, j, x)) {
    //             sudoku[i][j] = x;
    //             sudokuSolver(sudoku, i + 1, j);
    //             sudoku[i][j] = 0;
    //         }
    //     }
    // }

    // public static boolean validTillNow(int sudoku[][], int i, int j, int x) {
    //     int n = sudoku.length, blockX = i / 3, blockY = j / 3;
    
    //     for(int k = 0; k < n; k++) {
    //         if(sudoku[i][k] == x) {
    //             return false;
    //         }
    //         if(sudoku[k][j] == x) {
    //             return false;
    //         }
    //     }
    //     for(int k = 3 * blockX; k < 3 * (blockX + 1); k++) {
    //         for(int z = 3 * blockY; z < 3 * (blockY + 1); z++) {
    //             if(sudoku[k][z] == x) {
    //                 return false;
    //             }
    //         }
    //     }
    //     return true;
    // }

    // public static int noOfGridWaysOptd(int n, int m) {
    //     return fact(n + m - 2) / (fact(n - 1) * fact(m - 1));
    // }

    // public static int noOfGridWays(int i, int j, int n, int m) {
    //     if(i == n - 1 && j == m - 1) {
    //         return 1;
    //     }
    //     if(i == n - 1) {
    //         return noOfGridWays(i, j + 1, n, m);
    //     }
    //     if(j == m - 1) {
    //         return noOfGridWays(i + 1, j, n, m);
    //     }
    //     return noOfGridWays(i + 1, j, n, m) + noOfGridWays(i, j + 1, n, m);
    // }

    // static int calls = 0;
    
    // public static boolean nQueensPrint1Sol(boolean board[][], int i) {
    //     // calls++;
    //     int n = board.length;
    //     if(i == n) {
    //         printBoard(board);
    //         return true;
    //     }

    //     for(int j = 0; j < n; j++) {
    //         if(isSafe(board, i, j)) {
    //             board[i][j] = true;
    //             if(nQueensPrint1Sol(board, i + 1)) return true;
    //             board[i][j] = false;
    //         }
    //     }
    //     return false;
    // }

    // public static int countWays = 0;

    // public static int nQueensCountWays(boolean board[][], int i) {
    //     int n = board.length, ways = 0;
    //     if(i == n) {
    //         // countWays++;
    //         return 1;
    //     }

    //     for(int j = 0; j < n; j++) {
    //         if(isSafe(board, i, j)) {
    //             board[i][j] = true;
    //             ways += nQueensCountWays(board, i + 1);
    //             board[i][j] = false;
    //         }
    //     }
    //     return ways;
    // }

    // public static void nQueens(boolean board[][], int i) {
    //     int n = board.length;
    //     if(i == n) {
    //         printBoard(board);
    //         return;
    //     }

    //     for(int j = 0; j < n; j++) {
    //         if(isSafe(board, i, j)) {
    //             board[i][j] = true;
    //             nQueens(board, i + 1);
    //             board[i][j] = false;
    //         }
    //     }
    // }

    // public static boolean isSafe(boolean board[][], int i, int j) {
    //     int n = board.length;

    //     for(int k = i - 1, l = j - 1, m = j + 1; k >= 0; k--, l--, m++) {
    //         if(board[k][j]) {
    //             return false;
    //         }
    //         if(l >= 0 && board[k][l]) {
    //             return false;
    //         }
    //         if(m < n && board[k][m]) {
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    // public static void nQueens(boolean board[][], int i, int j, int sol) {
    //     int n = board.length;
    //     if(sol > n - 1) {
    //         printBoard(board);
    //     }
        
    //     if(i == n || j == n) {
    //         return;
    //     }
    //     if(board[i][j]) {
    //         nQueens(board.clone(), i + 1, j, sol);
    //         return;
    //     }
    //     sol++;
    //     for(int x = 0; x < n; x++) {
    //         board[x][j] = true;
    //         board[i][x] = true;
    //     }

    //     for(int x1 = i, y1 = j, x2 = i, y2 = j; x1 < n || y1 < n || x2 >= 0 || y2 >= 0; x1++, x2--, y1++, y2--) {
    //         if(x1 < n) {
    //             if(y1 < n) board[x1][y1] = true;
    //             if(y2 >= 0) board[x1][y2] = true;
    //         }
    //         if(x2 >= 0) {
    //             if(y1 < n) board[x2][y1] = true;
    //             if(y2 >= 0) board[x2][y2] = true;
    //         }
    //     }
    //     board[i][j] = false;
    //     nQueens(board.clone(), 0, j + 1, sol);
    // }

    // public static void printBoard(boolean board[][]) {
    //     int n = board.length;

    //     System.out.println("------- Chess --------");
    //     for(int i = 0; i < n; i++) {
    //         for(int j = 0; j < n; j++) {
    //             if(board[i][j]) {
    //                 System.out.print(" Q ");
    //             } else {
    //                 System.out.print(" x ");
    //             }
    //         }
    //         System.out.println();
    //     }
    //     System.out.println("----------------------");
    // }

    // public static void printAllPermute(String str, String newStr) {
    //     int n = str.length();
    //     if(n == 0) {
    //         System.out.println(newStr);
    //         return;
    //     }

    //     for(int i = 0; i < n; i++) {
    //         printAllPermute(str.substring(0, i) + str.substring(i + 1),  newStr + str.charAt(i));
    //     }
    // }

    // public static void printAllSubsets(String str, int idx, String newStr) {
    //     if(idx == str.length()) {
    //         System.out.println(newStr);
    //         return;
    //     }
    //     printAllSubsets(str, idx + 1, newStr);
    //     printAllSubsets(str, idx + 1, newStr + str.charAt(idx));
    // }

    // public static void backTrackArray(int arr[], int n) {
    //     if(n == arr.length) {
    //         printAnArray(arr);
    //         return;
    //     }
    //     arr[n] = n + 1;
    //     backTrackArray(arr, n + 1);
    //     arr[n] -= 2;
    // }

    // public static int inversionCount(int arr[], int low, int high) {
    //     if(low < high) {
    //         int mid = low + (high - low) / 2,
    //         count1 = inversionCount(arr, low, mid),
    //         count2 = inversionCount(arr, mid + 1, high);
    //         return count1 + count2 + count(arr, low, mid, high);
    //     }
    //     return 0;
    // }

    // public static int count(int arr[], int low, int mid, int high) {
    //     int count = 0, n1 = mid - low + 1, n2 = high - mid,
    //     arr1[] = new int[n1], arr2[] = new int[n2];

    //     for(int i = 0; i < n1; i++) {
    //         arr1[i] = arr[low + i];
    //     }
    //     for(int i = 0; i < n2; i++) {
    //         arr2[i] = arr[mid + i + 1];
    //     }

    //     for(int i = low, j = 0, k = 0; i <= high; i++) {
    //         if((k >= arr2.length) || (j < arr1.length && arr1[j] < arr2[k])) {
    //             arr[i] = arr1[j++];
    //             count += k;
    //         } else {
    //             arr[i] = arr2[k++];
    //         }
    //     }
    //     return count;
    // }

    // public static int majEle(int arr[], int left, int right) {
    //     if(left == right) {
    //         return arr[left];
    //     }
    //     int center = left + (right - left) / 2;
    //     int maj1 = majEle(arr, left, center), maj2 = majEle(arr, center + 1, right);
    //     return (maj1 == maj2) ? maj1 : major(arr, left, right, maj1, maj2);
    // }

    // public static int major(int arr[], int left, int right, int maj1, int maj2) {
    //     int freq1 = 0, freq2 = 0;

    //     for(int i = left; i <= right; i++) {
    //         if(maj1 == arr[i]) freq1++;
    //         else if(maj2 == arr[i]) freq2++;
    //     }
    //     return (freq1 > freq2) ? maj1 : maj2;
    // }

    // public static void merge(String[] arr, int start, int mid, int end) {
    //     int n1 = mid - start + 1, n2 = end - mid;

    //     String arr1[] = new String[n1], arr2[] = new String[n2];

    //     for(int i = 0; i < n1; i++) {
    //         arr1[i] = arr[start + i];
    //     }
    //     for(int i = 0; i < n2; i++) {
    //         arr2[i] = arr[mid + i + 1];
    //     }
    //     for(int i = start, j = 0, k = 0; i <= end; i++) {
    //         arr[i] = ( (k >= arr2.length) || ((j < arr1.length) && (arr1[j].compareToIgnoreCase(arr2[k]) <= 0)) ) ? arr1[j++] : arr2[k++];
    //     }
    // }
    
    // public static void mergeSort(String[] arr, int start, int end) {
    //     if(start < end) {
    //         int mid = start + (end - start) / 2;
    
    //         mergeSort(arr, start, mid);
    //         mergeSort(arr, mid + 1, end);
    //         merge(arr, start, mid, end);
    //     }
    // }
    
    // public static void printAnArray(String array[]) {
    //     int n = array.length;
    //     System.out.print("Given array is : ");
    //     for(int  i = 0; i < n; i++) {
    //         System.out.print("'" + array[i] + "' ");
    //     }
    //     System.out.println();
    // }

    // public static int searchInRotatedSortedArr(int arr[], int start, int end, int target) {
    //     if(start <= end) {
    //         int mid = start + (end - start) / 2;
            
    //         if( target == arr[mid] ) {
    //             return mid;
    //         }
    //         if( arr[start] < arr[mid] ) {
    //             if(target < arr[mid] && arr[start] <= target) {
    //                 return searchInRotatedSortedArr(arr, start, mid - 1, target);
    //             } else {
    //                 return searchInRotatedSortedArr(arr, mid + 1, end, target);
    //             }
    //         } else {
    //             if(target <= arr[end] && arr[mid] < target) {
    //                 return searchInRotatedSortedArr(arr, mid + 1, end, target);
    //             } else {
    //                 return searchInRotatedSortedArr(arr, start, mid - 1, target);
    //             }
    //         }
    //     }
    //     return -1;
    // }

    // public static int searchInRotatedSortedArr(int arr[], int start, int end, int target) {
    //     if(start <= end) {
    //         int mid = start + (end - start) / 2;
    //         if(arr[mid - 1] > arr[mid]) {
    //             return ( target < arr[0] ) ? bSearch(arr, mid, arr.length - 1, target) : bSearch(arr, 0, mid - 1, target);
    //         }
    //         if(arr[end] <= arr[mid] && arr[start] <= arr[mid]) {
    //             return searchInRotatedSortedArr(arr, mid + 1, end, target);
    //         } else {
    //             return searchInRotatedSortedArr(arr, start, mid - 1, target);
    //         }
    //     }
    //     return -1;
    // }

    // public static int bSearch(int arr[], int start, int end, int target) {
    //     if(start <= end) {
    //         int mid = start + (end - start) / 2;

    //         if( arr[mid] == target ) {
    //             return mid;
    //         }
    //         if( arr[mid] < target ) {
    //             return bSearch(arr, mid + 1, end, target);
    //         } else {
    //             return bSearch(arr, start, mid - 1, target);
    //         }
    //     }
    //     return -1;
    // }

    // @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        // System.out.print("Hello World");

        // System.out.println("Hello World");
        // System.out.println("Hello World");
        // System.out.println("Hello World");

        // System.out.print("Hello World\n");
        // System.out.print("Hello World\n");
        // System.out.print("Hello World\n");

        // System.out.println("Hello World\n Hello World\n Hello World");

        // System.out.println("* * * *\n* * *\n* *\n*");

        // int a = 10;
        // int b = 5;

        // System.out.println(a);
        // System.out.println(b);

        // String name = "Tony Stark";
        // System.out.println(name);

        // a = b;
        // System.out.println(a);

        // byte bMax = 127, bMin = -128;
        // System.out.println(bMax);
        // System.out.println(bMin);

        // char c = 'a', cMax = 255, cMin = 0;
        // System.out.println(c);
        // System.out.println(cMax);
        // System.out.println(cMin);

        // boolean t = true, f = false;
        // System.out.println(t);
        // System.out.println(f);

        // int integer = 1087;
        // System.out.println(integer);

        // float pi = 3.14f;
        // System.out.println(pi);

        // long number = 1234567890;
        // System.out.println(number);

        // double num = 1234567.7654321;
        // System.out.println(num);

        // short s = 1024;
        // System.err.println(s);

        // int a = 12, b = 8, sum = a + b;
        // System.out.println(sum);

        Scanner sc  = new Scanner(System.in);

        // String name = sc.next();
        // System.out.println(name);

        // String fullName = sc.nextLine();
        // System.out.println(fullName);

        // int a = sc.nextInt();
        // System.out.println(a);

        // short s = sc.nextShort();
        // System.out.println(s);

        // long l = sc.nextLong();
        // System.out.println(l);

        // byte b = sc.nextByte();
        // System.out.println(b);

        // char c = sc.next().charAt(0);
        // System.out.println(c);

        // double d = sc.nextDouble();
        // System.out.println(d);

        // float f = sc.nextFloat();
        // System.out.println(f);

        // boolean b = sc.nextBoolean();
        // System.out.println(b);

        // System.out.print("Enter 1st number : ");
        // int a  = sc.nextInt();
        // System.out.print("Enter 2nd number : ");
        // int b = sc.nextInt();
        // System.out.println("Sum of " + a + " and " + b + " is " + (a + b));

        // System.out.print("Enter 1st number : ");
        // int a  = sc.nextInt();
        // System.out.print("Enter 2nd number : ");
        // int b = sc.nextInt();
        // System.out.println("Product of " + a + " and " + b + " is " + (a * b));

        // System.out.print("Enter radius of a circle : ");
        // float radius = sc.nextFloat();
        // System.out.println("Area of circle of radius " + radius + " = " + (3.14f * radius * radius));

        // float f = 99.9999f;
        // int i = (int) f;
        // System.out.println(i);

        // char a = 'a';
        // int num = a;
        // System.out.println(num);

        // char a = 'a', b = 'b';
        // System.out.println(a);
        // System.out.println(b);
        // System.out.println((int) a);
        // System.out.println((int) b);
        // System.out.println(b - a);

        // int a = 10;
        // float f = 11.25f;
        // long l = 8472;
        // double d = 4873.8374;
        // double sum = a + f + l + d;
        // System.out.println(sum);

        // byte b = 23, a = (byte) (b * 2);
        // System.out.println(a);

        // System.out.print("Enter 1st number : ");
        // float a = sc.nextFloat();

        // System.out.print("Enter 2nd number : ");
        // float b = sc.nextFloat();

        // System.out.print("Enter 3rd number : ");
        // float c = sc.nextFloat();

        // System.out.println("Average = " + (a + b + c) / 3);

        // System.out.print("Enter side of a square : ");
        // float side = sc.nextFloat();
        // System.out.println("Area of the square = " + side * side);

        // System.out.print("Enter cost of pencil : ");
        // float pencil = sc.nextFloat();
        // System.out.print("Enter cost of pen : ");
        // float pen = sc.nextFloat();
        // System.out.print("Enter cost of eraser : ");
        // float eraser = sc.nextFloat();
        // System.out.println("Total cost of the items = " + (pencil + pen + eraser));
        // System.out.println("Total cost including gst = " + 1.18f * (pencil + pen + eraser));

        // int $ = 64;
        // System.out.println($);

        // int A = 14, B = 5;
        // System.out.println("Sum = " + (A + B));
        // System.out.println("Difference = " + (A - B));
        // System.out.println("Product = " + (A * B));
        // System.out.println("Division = " + (A / B));
        // System.out.println("Remainder = " + (A % B));

        // int a = 10, b = -a;
        // a = -b;
        // System.out.println(b);
        // System.out.println(a);

        // int a = 10, b = ++a;
        // System.out.println(a);
        // System.out.println(b);

        // int a = 10, b = a++;
        // System.out.println(a);
        // System.out.println(b);

        // int a = 10, b = --a;
        // System.out.println(a);
        // System.out.println(b);

        // int a = 10, b = a--;
        // System.out.println(a);
        // System.out.println(b);

        // int A = 10, B = 5;
        // System.out.println(A == B);
        // System.out.println(A != B);
        // System.out.println(A > B);
        // System.out.println(A < B);
        // System.out.println(A >= B);
        // System.out.println(A <= B);

        // System.out.println(5 > 3 && 6 > 0);
        // System.out.println(3 > 2 && 0 > 2);
        // System.out.println(3 > 5 || 4 > 8);
        // System.out.println(3 < 2 || 4 > 0);
        // System.out.println(!(5 > 3));
        // System.out.println(!(4 > 5));

        // int a = 5;
        // a += 5;
        // System.out.println(a);

        // a -= 5;
        // System.out.println(a);

        // a *= 5;
        // System.out.println(a);

        // a /= 5;
        // System.out.println(a);

        // a %= 5;
        // System.out.println(a);

        // System.out.print("Enter age : ");
        // int age = sc.nextInt();

        // if (age >= 18) System.out.println("Adult : can drive, vote");
        // else System.out.println("Not Adult");

        // System.out.print("Enter 1st number : ");
        // int a = sc.nextInt();

        // System.out.print("Enter 2nd number : ");
        // int b = sc.nextInt();

        // if (a >= b) {
        //     System.out.println(a + " is greater than or equal to " + b);
        // } else {
        //     System.out.println(b + " is greater than " + a);
        // }

        // System.out.print("Enter a whole number : ");
        // int n = sc.nextInt();

        // if (n % 2 == 0) System.out.println(n + " is an even number");
        // else System.out.println(n + " is an odd number");

        // System.out.print("Enter age : ");
        // int age = sc.nextInt();

        // if (age >= 18) System.out.println("Adult : can drive, vote");
        // else if (age < 18 && age >= 13) System.out.println("Teenager");
        // else System.out.println("Child");

        // System.out.print("Enter your income (in Rs) : ");
        // int income = sc.nextInt(), tax = 0;

        // if (income < 500000) {
        //     tax = (int) (0.0 * income);
        // }
        // else if (income < 1000000) {
        //     tax = (int) (0.2 * income);
        // } else {
        //     tax = (int) (0.3 * income);
        // }

        // System.out.println("Your tax is : Rs " + tax);

        // System.out.print("Enter 1st number : ");
        // int a = sc.nextInt();

        // System.out.print("Enter 2nd number : ");
        // int b = sc.nextInt();

        // System.out.print("Enter 3rd number : ");
        // int c = sc.nextInt();

        // if (a >= b) {
        //     if (a >= c) {
        //         System.out.println(a + " is the largest");
        //     } else {
        //         System.out.println(c + " is the largest");
        //     }
        // } else {
        //     if (b >= c) {
        //         System.out.println(b + " is the largest");
        //     } else {
        //         System.out.println(c + " is the largest");
        //     }
        // }

        // System.out.print("Enter 1st number : ");
        // int a = sc.nextInt();

        // System.out.print("Enter 2nd number : ");
        // int b = sc.nextInt();

        // System.out.print("Enter 3rd number : ");
        // int c = sc.nextInt();

        // if (a >= b && a >= c) {
        //     System.out.println(a + " is the largest");
        // }
        // else if (b >= c) {
        //     System.out.println(b + " is the largest");
        // } else {
        //     System.out.println(c + " is the largest");
        // }

        // System.out.print("Enter a whole number : ");
        // int n = sc.nextInt();
        // String type = ((n & 1) == 0) ? "Even" : "Odd";

        // System.out.println(n + " is " + type);

        // System.out.println(n + " is " + (((n & 1) == 0) ? "Even" : "Odd"));

        // System.out.print("Enter marks : ");
        // int marks = sc.nextInt();

        // System.out.println("Status : " + ((marks >= 33) ? "Passed" : "Failed"));

        // System.out.print("Enter a numerical digit : ");
        // char digit = sc.next().charAt(0);

        // switch (digit) {
        //     case '1' : System.out.println(digit + " : One");
        //             break;
        //     case '2' : System.out.println(digit + " : Two");
        //             break;
        //     case '3' : System.out.println(digit + " : Three");
        //             break;
        //     case '4' : System.out.println(digit + " : Four");
        //             break;
        //     case '5' : System.out.println(digit + " : Five");
        //             break;
        //     case '6' : System.out.println(digit + " : Six");
        //             break;
        //     case '7' : System.out.println(digit + " : Seven");
        //             break;
        //     case '8' : System.out.println(digit + " : Eight");
        //             break;
        //     case '9' : System.out.println(digit + " : Nine");
        //             break;
        //     case '0' : System.out.println(digit + " : Zero");
        //             break;
        //     default : System.out.println("Not a numerical digit");
        // }

        // System.out.print("Enter 1st number : ");
        // int a = sc.nextInt();

        // System.out.print("Enter 2nd number : ");
        // int b = sc.nextInt();

        // System.out.println("Menu");
        // System.out.println("Enter + for Addition");
        // System.out.println("Enter - for Subtraction");
        // System.out.println("Enter * for Multiplication");
        // System.out.println("Enter / for Division(Quotient)");
        // System.out.println("Enter % for Division(Remainder)");
        // System.out.println();
        // System.out.print("Enter an operand : ");
        // char operand = sc.next().charAt(0);
        
        // String operation = "";
        // int result = 0;

        // switch (operand) {
        //     case '+' : operation = "Sum";
        //                result = a + b;
        //             break;
        //     case '-' : operation = "Difference";
        //                result =  a - b;
        //             break;
        //     case '*' : operation = "Product";
        //                result = a * b;
        //             break;
        //     case '/' : operation = "Quotient";
        //                result = a / b;
        //             break;
        //     case '%' : operation = "Remainder";
        //                result = a % b;
        //             break;
        //     default : System.out.println("Invalid Operand");
        // }

        // System.out.println((operation != "") ? ("Result :\n" + operation + " of " + a + " and " + b + " = " + result) : "");
        
        // System.out.print("Enter an integer : ");
        // int z = sc.nextInt();

        // System.out.println(z + " is " + ((z >= 0) ? ((z > 0) ? "Positive" : "Zero") : "Negative"));

        // System.out.print("Enter temperature : ");
        // double temp = sc.nextDouble();

        // System.out.print("You " + ((temp > 100) ? "" : "don't ") + "have a fever");

        // System.out.print("Enter a natural number (from 1 to 7) : ");
        // int n = sc.nextInt();

        // switch (n) {
        //     case 1 : System.out.println("1 : Monday");
        //             break;
        //     case 2 : System.out.println("2 : Tuesday");
        //             break;
        //     case 3 : System.out.println("2 : Wednesday");
        //             break;
        //     case 4 : System.out.println("4 : Thursday");
        //             break;
        //     case 5 : System.out.println("5 : Friday");
        //             break;
        //     case 6 : System.out.println("6 : Saturday");
        //             break;
        //     case 7 : System.out.println("7 : Sunday");
        //             break;
        //     default : System.out.println("Invalid Input");
        // }

        // System.out.print("Enter year : ");
        // int year = sc.nextInt();

        // if (year % 400 == 0) System.out.println(year + " is a leap year");
        // else if (year % 100 == 0) System.out.println(year + " is not a leap year");
        // else if (year % 4 == 0) System.out.println(year + " is a leap year");
        // else System.out.println(year + " is not a leap year");

        // int counter = 0;

        // while (counter < 10) {
        //     System.out.println("Hello World");
        //     counter++;
        // }
        // System.out.println("Printed HW 10 times");

        // System.out.print("Enter a natural number : ");
        // int n = sc.nextInt(), i = 1;
        // while (i <= n) {
        //     System.out.print(i + " ");
        //     i++;
        // }
        // System.out.println();

        // System.out.print("Enter a natural number : ");
        // int n = sc.nextInt(), i = 1, sum = 0;
        // while (i <= n) {
        //     sum += i;
        //     i++;
        // }
        // System.out.println("Sum of first " + n +" natural number = " + sum);

        // for (int i = 0; i < 10; i++) {
        //     System.out.println("Hello World");
        // }

        // System.out.print("Enter number of rows/columns : ");
        // int n = sc.nextInt();
        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j < n; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // System.out.print("Enter a natural number : ");
        // int n = sc.nextInt();

        // printReverseOfNumber(n);
        // int revN = reverseOfNumber(n);
        // System.out.println("Reversed number = " + revN);

        // int i = 0;
        // do {
        //     System.out.println("Hello World");
        //     i++;
        // } while(i < 10);

        // for (int i = 1; i < 10; i++) {
        //     System.out.println(i);
        //     if (i == 4) break;
        // }
        // System.out.println("Finally, I am out of the loop");

        // while (true) {
        //     System.out.print("Enter a number : ");
        //     int n = sc.nextInt();
        //     if (n % 10 == 0) {
        //         System.out.println(n + " is a multiple of 10");
        //         break;
        //     }
        //     System.out.println("Given number = " + n);
        // }

        // for (int i = 1; i < 10; i++) {
        //     if (i == 4) continue;
        //     System.out.println(i);
        // }

        // for (int i = 0; i < 5; i++) {
        //     System.out.print("Enter a number : ");
        //     int n = sc.nextInt();

        //     if (n % 10 == 0) continue;
        //     System.out.println("Given number = " + n);
        // }

        // System.out.print("Enter a natural number : ");
        // int n = sc.nextInt();
        // boolean flag = true;
        // System.out.println((n == 1) ? "Neither prime nor composite" : "");

        // for (int i = 2; i * i <= n; i++) {
        //     if (n % i == 0) {
        //         flag = false;
        //         break;
        //     }
        // }
        // System.out.println(n + " is " + ((flag && n != 1) ? "" : "not ") + "prime");

        // System.out.print("Enter number of integers you want to take as input : ");
        // int n = sc.nextInt(), sumOdd = 0, sumEven = 0;

        // while (n > 0) {
        //     System.out.print("Enter an integer here : ");
        //     int z = sc.nextInt();

        //     if ((z & 1) == 0) sumEven += z;
        //     else sumOdd += z;
        //     n--;
        // }

        // System.out.println("Sum of odd integers = " + sumOdd);
        // System.out.println("Sum of even integers = " + sumEven);

        // System.out.print("Enter a whole number : ");
        // int n = sc.nextInt();

        // System.out.println("Factorial of " + n + " (" + n + "!) = " + factorial(n));

        // System.out.print("Enter a natural number : ");
        // int n = sc.nextInt();

        // for (int i = 1; i <= 10; i++) {
        //     System.out.println(n + " x " + i + " = " + n * i);
        // }

        // halfPyramid(sc);
        // invertedHalfPyramid2(sc);
        // invertedHalfPyramid(sc);
        // numberedHalfPyramid(sc);
        // characterHalfPyramid(sc);

        // printHelloWorld();

        // System.out.print("Enter 1st number : ");
        // int a = sc.nextInt();
        // System.out.print("Enter 2nd number : ");
        // int b = sc.nextInt();

        // // System.out.println("Sum = " + sum(a, b));

        // System.out.println("Product = " + product(a, b));

        // System.out.print("Enter a whole number : ");
        // int n = sc.nextInt();

        // System.out.println("Factorial of " + n + " (" + n + "!) = " + factorial(n));

        // System.out.print("Enter the value of n : ");
        // int n = sc.nextInt();

        // System.out.print("Enter the value of r : ");
        // int r = sc.nextInt();

        // System.out.println((n >= r) ? ("Binomial coefficient, C(" + n + ", " + r + ") = " + binomialCoefficient(n, r)) : "Operation not possible as r > n");

        // System.out.println("Sum = " + sum(1, 2));
        // System.out.println("Sum = " + sum(1, 2, 3));

        // int a = 5;
        // float b = 5.1f;
        // long c = 8;
        // float x = a + b + c;
        // System.out.println(x);

        // int $ = 5;
        // System.out.println($);

        // int array[] = {1, 2, 3, 4, 5};
        // reverseArray(array);

        // leapYearOrNot(sc);

        // System.out.println(reverseOfNumber(sc));

        // System.out.print("Enter a natural number : ");
        // int n = sc.nextInt();
        // System.out.println(n + " is " + (primeOrNot(n) ? "" : "not ") + "a prime number");

        // System.out.println(sum(1.8f, 1.8f));
        // System.out.println(sum(4, 3));

        // System.out.println("Enter range in which you want to find prime numbers");
        // System.out.print("Enter lower limit : ");
        // int lowerLimit = sc.nextInt();
        // System.out.print("Enter upper limit : ");
        // int upperLimit = sc.nextInt();

        // primesInRange(lowerLimit, upperLimit);

        // System.out.print("Enter a binary number : ");
        // long bin = sc.nextLong();
        // System.out.println(bin + " = " + binToDec(bin) + " in decimal");

        // System.out.print("Enter a decimal number : ");
        // int dec = sc.nextInt();
        // System.out.println(dec + " = " + decToBin(dec) + " in binary");

        // System.out.print("Enter a natural number : ");
        // long n = sc.nextLong();
        // System.out.println(n + " is " + (palindrome(n) ? "" : "not ") + "a palindrome");

        // System.out.print("Enter a whole number : ");
        // long n = sc.nextLong();
        // System.out.println("Sum of digits of " + n + " = " + sumOfDigits(n));

        // hollowRectangle(sc);

        // rotatedHalfPyramid(sc);

        // numberedHalfPyramid(sc);

        // floydsTriangle(sc);

        // triangle0_1(sc);

        // butterflyPattern(sc);

        // solidRhombus(sc);

        // holllowRhombus(sc);

        // diamondPattern(sc);

        // numberedPyramid(sc);

        // palindromicPatternWithNumbers(sc);

        // int array[] = {1, 2, 3, 4, 5}; //key = 6, index = linearSearch(array, key);

        // System.out.println(key + (index == -1 ? " is not found in the given array" : " is found at index " + index));
        
        // System.out.println("Largest number of the given array is " + maxElement(array));
        // int key = 2, index = binarySearch(array, key);
        // System.out.println(key + (index == -1 ? " is not found in the given array" : " is found at index " + index));

        // reverseAnArray(array);

        // pairInAnArray(array);

        // printSubarray(array);
        // sumOfSubarray(array);

        // sumOfSubarray2(array);

        // sumOfSubarray3(array);

        // int array1[] = {4, 2, 0, 6, 3, 2, 5};
        // int array2[] = {7, 1, 5, 3, 6, 4};
        // int array3[] = {4, 3, 2, 1};

        // System.out.println(trapRainwater2(array));
        // System.out.println(trapRainwater2(array2));

        // System.out.println(maxProfit2(array));
        // System.out.println(maxProfit2(array2));
        // System.out.println(maxProfit2(array3));

        // int nums1[] = {1, 2, 3, 1};
        // int nums2[] = {1, 2, 3, 4},
        // int nums3[] = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};

        // System.out.println(checkRepeat(nums1));
        // System.out.println(checkRepeat(nums2));
        // System.out.println(checkRepeat(nums3));

        // int array1[] = {0, 1, 2, 4, 5, 6, 7}, rotateCount = 3;

        // rotateArray(array1, rotateCount);
        // System.out.println(search(array1, 3, rotateCount));

        // int array1[] = {4, 2, 0, 6, 3, 2, 5}, array2[] = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        // int array3[] = {4, 2, 0, 3, 2, 5};

        // System.out.println(trapRainwater(array));
        // System.out.println(trapRainwater(array2));
        // System.out.println(trapRainwater(array3));

        // int array[] = {-1, 0, 1, 2, -1, -4}, n = binomialCoefficient(array.length, 3);

        // int triplet[][] = triplets(array);

        // for(int i = 0; i < n; i++) {
        //     for(int j = 0; j < 3; j++) {
        //         System.out.print(triplet[i][j] + " ");
        //     }
        //     System.out.println();
        // }

    //     System.out.println(trapRainwaterOptd(array3));

    //     int array[] = {5, 4, 1, 3, 2};

    //     bubbleSort3(array);
    //     printAnArray(array);

        // int n = 10899;

        // for(int i = n; i > 0; i /= 10) {
        //     System.out.print(i % 10);
        // }
        // System.out.println();

        // int n = 10899, newN = 0;

        // for(int i = n; i > 0; i /= 10) {
        //     newN *= 10;
        //     newN += i % 10;
        // }
        // System.out.println(newN);

        // int n = 2;
        // boolean isPrime = true;

        // for(int i = 2; i * i <= n; i++) {
        //     if(n % i == 0) {
        //         isPrime = false;
        //         break;
        //     }
        // }

        // System.out.println((isPrime) ? "Prime" : "Not Prime");

        // int n = 5;

        // for(int i = 0; i < n; i++) {
        //     for(int j = 0; j <= i; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // for(int i = 0; i < n; i++) {
        //     for(int j = 0; j < n - i; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // for(int i = 1; i <= n; i++) {
        //     for(int j = 1; j <= i; j++) {
        //         System.out.print(j + " ");
        //     }
        //     System.out.println();
        // }

        // char ch = 'A';

        // for(int i = 1; i <= n; i++) {
        //     for(int j = 1; j <= i; j++) {
        //         System.out.print(ch++ + " ");
        //     }
        //     System.out.println();
        // }

    //     System.out.println(binToDec(101));
    //     System.out.println(decToBin(14));

        // System.out.println((isPalindrome(121)) ? "Palindrome" : "Not Palindrome");

        // System.out.println(sumOfDigits(54321));

        // hollowRectangle(4, 5);

        // rotatedHalfPyramid(5);

        // invertedHalfPyramid(5);

        // floydsTriangle(5);

        // triangle_0_1(5);

        // butterfly(3);

        // solidRhombus(5);

        // holllowRhombus(5);

        // diamond(5);

        // numberPyramid(5);

        // palindromicPattWithNums(5);

        // int arr[] = { 2, 4, 6, 8, 10, 12, 14}, key = 12,
        // idx = binarySearch(arr, key);

        // if(idx == -1) {
        //     System.out.println("Key Not Found");
        // } else {
        //     System.out.println("Key is at index : " + idx);
        // }

        // int arr[] = { 2, 4, 6, 8, 10, 12, 14};

        // reverseAnArray(arr);
        // printAnArray(arr);
        // revArr(arr);
        // printAnArray(arr);

        // int arr[] = { 2, 4, 6, 8, 10};
        // int arr2[] = {1, -2, 6, -1, 3};
        // int arr3[] = {-2, -4, -6, -8, -10};

        // pairsInAnArray(arr);

        // printAllSubarray(arr);

        // maxMinSubarraySum(arr2);

        // maxSubarraySumOpt(arr3);

        // int arr[] = {4, 2, 0, 6, 3, 2, 5};
        // System.out.println(trapRainwater(arr));

        // System.out.println(trapRainwater(arr));

        // int prices[] = {7, 1, 5, 3, 6, 4};
        // System.out.println(maxProfitOptd(prices));

        // int nums[] = {1, 2, 3, 1};

        // System.out.println(duplicateElement(nums));

        // int nums[] = {4, 5, 6, 7, 0, 1, 2}, target = 0;

        // System.out.println(searchInRotatedArr(nums, target));

        // System.out.println(buyAndSellStocks(prices));

        // int arr[] = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};

        // System.out.println(trapRainwater(arr));

        // Integer arr[] = {3, 1, 5, 4, 2};

        // insertionSort(arr);

        // Arrays.sort(arr);

        // Arrays.sort(arr, 0, 3);

        // Arrays.sort(arr, Collections.reverseOrder());

        // Arrays.sort(arr, 0, 3, Collections.reverseOrder());
        // printAnArray(arr);

        // int arr[] = {1, 4, 1, 3, 2, 4, 3, 7};

        // countingSort(arr);
        // printAnArray(arr);
        
        // int mat[][] = new int[5][5],
        // n = mat.length, m = mat[0].length;

        // for(int i = 0, k = 1; i < n; i++) {
        //     for(int j = 0; j < m; j++) {
        //         mat[i][j] = k++;
        //     }
        // }

        // System.out.println(diagonalSum(mat));

        // spiralMat(mat);

        // int key = 24;

        // searchInMat(mat, key);

        // int mat[][] = { {4, 7, 8}, {8, 8, 7} }, target = 8;
        // System.out.println(freqOfTarget(mat, target));

        // int mat[][] = { {1, 4, 9}, {11, 4, 3}, {2, 2, 3} }, targetRow  = 2;

        // System.out.println(sumOfRow(mat, targetRow));

        // int mat[][] = { {4, 7, 8}, {8, 8, 7} };

        // int trans[][] = transpose(mat);
        // printMat(trans);

        // String fullName = "Tony Stark";

        // System.out.println(fullName.length());

        // String firstName = "Tony", lastName = "Stark",
        // fullName = firstName + " " + lastName;

        // System.out.println(fullName);

        // String str = "Hello World";

        // printLetters(str);

        // String str = "racecar";

        // System.out.println(isPalindrome(str));

        // String str = "WNEENESENNN";

        // System.out.println(shortestPath(str));

        // String str = "substring";
        // int sIdx = 0, eIdx = 3;

        // System.out.println(substring(str, sIdx, eIdx));

        // System.out.println(str.substring(sIdx, eIdx));

        // String arr[] = { "apple", "mango", "banana" };

        // System.out.println(maxStr(arr));

        // String str = "hi, i am neo";

        // System.out.println(convEach1stLetterToUppercase(str));

        // System.out.println(strCompress("aaabbcccdd"));

        // String str = sc.nextLine();
        // int count = 0, n = str.length();

        // for(int i = 1; i < n; i++) {
        //     switch(str.charAt(i)) {
        //         case 'a':
        //         case 'e':
        //         case 'i':
        //         case 'o':
        //         case 'u':
        //             count++;
        //     }
        // }

        // System.out.println(count);

        // String str1 = "race", str2 = "care";

        // System.out.println(anagramOrNot(str1, str2));

        // System.out.println(oddOrNot(6));
        // System.out.println(evenOrNot(6));

        // System.out.println(get_ith_bit(7, 3));
        // System.out.println(set_ith_bit(8, 4));
        // System.out.println(clr_ith_bit(7, 1));
        // System.out.println(update_ith_bit(8, 4, 1));
        // System.out.println(clr_last_i_bit(15, 2));
        // System.out.println(clr_range_of_bits(2515, 2, 7));

        // System.out.println(isPowerOf2(8));

        // System.out.println(count_set_bits(8));

        // System.out.println(fastPow(2, 10));

        // Complex c = new Complex(2, 3, 5, 7);

        // c.sum();
        // c.diff();
        // c.prod();

        // printNumInDecOrder(10);

        // printNumInIncrOrder(10);

        // System.out.println(fact(7));

        // System.out.println(sum(10));

        // System.out.println(fibo(5));

        // int arr[] = {6, 1, 3, 4, 5};

        // System.out.println(isSorted(arr, arr.length - 1));

        // System.out.println(firstOccurance(arr, 0, 3));
        // System.out.println(lastOccurance(arr, 0, 3));

        // System.out.println(power(2, 10));

        // System.out.println(powerOptd(2, 10));

        // System.out.println(tilingProb(6));

        // String str = "appnnacollege";
        // boolean map[] = new boolean[26];

        // System.out.println(removeDuplicates(str, 0, map));

        // System.out.println(friendPairingProb(3));

        // printBinStr(3, 0, "");

        // int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};

        // findOccurance(arr, 2, 0);

        // System.out.println(intToString(1947));

        // String str = "Hello World";

        // System.out.println(strLen(str, "", 0));

        // String str = "abcab";

        // System.out.println(numOfSubStr(str, 0));

        // towerOfHanoi(3, "initial", "helper", "final");

        // int arr[] = {3, 2, 5, 4, 1};

        // mergeSort(arr, 0, arr.length - 1);
        // quickSort(arr, 0, arr.length - 1);
        // printAnArray(arr);

        // int arr[] = { 4, 5, 6, 7, 0, 1, 2 }, target = 1;

        // System.out.println(searchInRotatedSortedArr(arr, 0, arr.length - 1, target));

        // String str1 = "apple", str2 = "mango";

        // System.out.println(str1.compareToIgnoreCase(str2));
        // System.out.println(str2.compareToIgnoreCase(str1));

        // String arr[] = { "sun", "earth", "mars", "mercury" };

        // // System.out.println(arr[2].compareToIgnoreCase(arr[3]));

        // mergeSort(arr, 0, arr.length - 1);
        // printAnArray(arr);

        // int arr[] = { 2, 2, 1, 1, 1, 2, 2 }, arr2[] = { 3, 2, 3 };

        // System.out.println(majEle(arr2, 0, arr2.length - 1));

        // int arr[] = { 2, 4, 1, 3, 5 };

        // System.out.println(inversionCount(arr, 0, arr.length - 1));

        // int arr[] = new int[5];
        // backTrackArray(arr, 0);
        // printAnArray(arr);

        // String str = "abc";
        // printAllSubsets(str, 0, "");

        // String str = "abc";
        // printAllPermute(str, "");

        // nQueens(new boolean[4][4], 0, 0, 0);
        // nQueens(new boolean[4][4], 1, 0, 0);
        // nQueens(new boolean[4][4], 2, 0, 0);
        // nQueens(new boolean[4][4], 3, 0, 0);

        // nQueens(new boolean[8][8], 0);

        // System.out.println(nQueensCountWays(new boolean[8][8], 0));
        // System.out.println(countWays);

        // System.out.println(nQueensPrint1Sol(new boolean[4][4], 0));
        // System.out.println(calls);

        // System.out.println(noOfGridWays(0, 0, 3, 4));
        
        // System.out.println(noOfGridWaysOptd(3, 4));

        // int sudoku[][] = new int[9][9];

        // sudoku[3][0] = sudoku[1][3] = sudoku[2][6] = sudoku[8][7] = 1;
        // sudoku[1][8] = sudoku[3][7] = sudoku[4][4] = sudoku[6][5] = sudoku[8][1] = 2;
        // sudoku[2][2] = sudoku[5][6] = sudoku[6][1] = sudoku[7][4] = sudoku[8][8] = 3;
        // sudoku[1][0] = sudoku[2][5] = sudoku[5][3] = sudoku[6][8] = sudoku[7][1] = 4;
        // sudoku[1][4] = sudoku[3][2] = sudoku[5][5] = sudoku[7][7] = 5;
        // sudoku[3][4] = sudoku[4][7] = sudoku[5][1] = 6;
        // sudoku[1][5] = sudoku[6][4] = sudoku[7][8] = sudoku[8][2] = 7;
        // sudoku[0][2] = sudoku[3][1] = sudoku[8][0] = 8;
        // sudoku[1][1] = sudoku[2][7] = sudoku[5][0] = sudoku[7][2] = sudoku[8][5] = 9;

        // printMat(sudoku);
        // sudokuSolver(sudoku, 0, 0);
        // System.out.println(sudokuSolverOnly1Sol(sudoku, 0, 0));
        // System.out.println("Calls = " + calls);

        // int maze[][] = {
        //     { 1, 0, 0, 0 },
        //     { 1, 1, 0, 1 },
        //     { 0, 1, 0, 1 },
        //     { 1, 1, 1, 1 }
        // },
        // n = maze.length, m = maze[0].length;
        
        // ratInAMaze(maze, 0, 0, new boolean[n][m]);
        
        // String keypad[] = {" ", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        // int n = 123;
        // keypadCombination(keypad, n, "");
        
        // int n = 7,
        // moveX[] = { 2, 2, 1, 1, -1, -1, -2, -2 },
        // moveY[] = { 1, -1, 2, -2, 2, -2, 1, -1 },
        // board[][] = new int[n][n];
        // board[0][0] = 1;
        // System.out.println(knightsTour1Sol(board, 0, 0, 1, moveX, moveY));
        // System.out.println(calls);

        // ArrayList<Integer> list = new ArrayList<>();

        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     list.add(i + 1);
        // }
        
        // printReverseOfArrayList(list);

        // System.out.println(maxInArrayList(list));

        // swap(list, 0, n - 1);
        // System.out.println(list);

        // Collections.sort(list);
        // System.out.println(list);

        // Collections.sort(list, Collections.reverseOrder());
        // System.out.println(list);

        // ArrayList<ArrayList<Integer>> list2D = new ArrayList<>();

        // ArrayList<Integer> list1 = new ArrayList<>();
        // ArrayList<Integer> list2 = new ArrayList<>();
        // ArrayList<Integer> list3 = new ArrayList<>();

        // list2D.add(list1);
        // list2D.add(list2);
        // list2D.add(list3);

        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     list1.add(i + 1);
        //     list2.add(2 * (i + 1));
        //     list3.add(3 * (i + 1));
        // }

        // System.out.println(list2D);

        // ArrayList<ArrayList<Integer>> list2D = new ArrayList<>();

        // for(int i = 0; i < 3; i++) {
        //     list2D.add(new ArrayList<>());
        //     ArrayList<Integer> list = list2D.get(i);
        //     for(int j = 0; j < 5; j++) {
        //         list.add((i + 1) * (j + 1));
        //     }
        // }

        // System.out.println(list2D);

        // ArrayList<Integer> height = new ArrayList<>();

        // height.add(1);
        // height.add(8);
        // height.add(6);
        // height.add(2);
        // height.add(5);
        // height.add(4);
        // height.add(8);
        // height.add(3);
        // height.add(7);

        // System.out.println(containerWithMostWaterOptd(height));

        // ArrayList<Integer> list = new ArrayList<>();
        // int n = 6;

        // for(int i = 0; i < n; i++) {
        //     list.add(i + 1);
        // }

        // System.out.println(pairSum1Optd(list, 5));

        // ArrayList<Integer> list = new ArrayList<>();

        // list.add(11);
        // list.add(15);
        // list.add(6);
        // list.add(8);
        // list.add(9);
        // list.add(10);

        // System.out.println(pairSum2Optd(list, 16));

        // ArrayList<Integer> list = new ArrayList<>();

        // list.add(1);
        // list.add(3);
        // list.add(2);
        // list.add(3);

        // System.out.println(monolithicArrayList(list));

        // ArrayList<Integer> list = new ArrayList<>();

        // list.add(1);
        // list.add(3);
        // list.add(5);
        // list.add(3);

        // lonelyNumsInArrayListOptd(list);
        
        // ArrayList<Integer> list = new ArrayList<>();

        // list.add(2);
        // list.add(2);
        // list.add(2);
        // list.add(2);
        // list.add(3);

        // System.out.println(mostFreqNumFollowingKey(list, 2));

        // int n = 10;

        // System.out.println(beautifulArrayListOptd(n));

        // ArrayList<Integer> list = new ArrayList<>();

        // beautifulArrayList(1, 1, list, n);
        // System.out.println(list);

        // Node node1 = new Node(1), node2 = new Node(2);

        // node1.next = node2;

        // printLL(node1);

        // int n = 10;
        // LL ll = new LL();

        // for(int i = 0; i < n; i++) {
        //     ll.addFirst(i + 1);
        // }

        // ll.printLL();
        // ll.addAtIndex(9, 11);
        // ll.printLL();
        // System.out.println(ll.size);

        // System.out.println(ll.removeFirst());
        // ll.printLL();

        // System.out.println(ll.removeLast());
        // ll.printLL();

        // System.out.println(ll.search(11));

        // System.out.println(ll.search(12, 0, ll.head));

        // ll.printLL();

        // ll.reverse();
        // ll.printLL();

        // System.out.println(ll.removeNthNodeFromEnd(10));
        
        // ll.removeNthFromEnd(2);
        // ll.printLL();

        // ll.addLast(1);
        // ll.addLast(2);
        // // ll.addLast(3);
        // ll.addLast(2);
        // ll.addLast(1);
        // ll.printLL();
        // ll.tail.next = ll.head;

        // System.out.println(ll.detectALoop());
        // ll.removeALoop();

        // ll.printLL();

        // System.out.println(ll.checkPalindrome());
        // ll.printLL();

        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     ll.addLast(i + 1);
        // }

        // ll.printLL();
        // ll.head = ll.mergeSort(ll.head);
        // ll.printLL();

        // ll.zigZagLLOptd();
        // ll.printLL();

        // ll.zigZag();
        // ll.printLL();

        // DoubleLL dLL = new DoubleLL();
        // int n = 10;

        // for(int i = 0; i < n; i++) {
        //     dLL.addLast(i + 1);
        // }
        // dLL.printLL();

        // dLL.removeFirst();
        // dLL.removeLast();
        // dLL.printLL();
        // dLL.printReverseLL();

        // dLL.reverse();
        // dLL.printLL();
        // dLL.printReverseLL();


        // StackUsingAL stack = new StackUsingAL();

        // stack.push(1);
        // stack.push(2);
        // stack.push(3);

        // System.out.println(stack.peek());

        // while(!stack.isEmpty()) {
        //     System.out.println(stack.pop());
        // }

        // StackUsingLL stack = new StackUsingLL();

        // stack.push(1);
        // stack.push(2);
        // stack.push(3);

        // System.out.println(stack.peek());

        // while(!stack.isEmpty()) {
        //     System.out.println(stack.pop());
        // }

        // Stack<Integer> s = new Stack<>();

        // s.push(1);
        // s.push(2);
        // s.push(3);

        // System.out.println(s.peek());

        // while(!s.empty()) {
        //     System.out.println(s.pop());
        // }
        
        // Stack<Integer> stack = new Stack<>();

        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     pushAtBottom(stack, i + 1);
        // }

        // System.out.println(stack);

        // while(!stack.empty()) {
        //     System.out.println(stack.pop());
        // }

        // String str = "abcd";
        // str = reverseAString(str);

        // System.out.println(str);

        // Stack<Integer> stack = new Stack<>();

        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     stack.push(i + 1);
        // }

        // System.out.println(stack);
        // reverseAStack(stack);
        // System.out.println(stack);

        // int price[] = { 100, 80, 60, 70, 60, 85, 100 };

        // int span[] = stockSpan(price);
        // printAnArray(span);

        // int arr[] = { 6, 8, 0, 1, 3 };

        // int nextGreater[] = nextGreaterEle(arr);
        // printAnArray(nextGreater);

        // String str = "[{()}]";

        // System.out.println(validParenthesis(str));

        // String str = "((a+b)+(c+d))";

        // System.out.println(checkDuplicateParenthesisSD(str));

        // int heights[] = { 2, 1, 5, 6, 2, 3 };

        // System.out.println(maxAreaInHistogramSD(heights));

        // int n = 5;
        // QueueUsingArr q = new QueueUsingArr(n);

        // for(int i = 0; i <= n; i++) {
        //     q.enqueue(i + 1);
        // }

        // q.printQueue();

        // for(int i = 0; i <= n; i++) {
        //     System.out.println(q.dequeue());
        // }

        // int n = 5;
        // CircularQueueUsingArr q = new CircularQueueUsingArr(n);

        // for(int i = 0; i <= n; i++) {
        //     q.enqueue(i + 1);
        // }

        // q.printQueue();
        // System.out.println(q.peek());

        // for(int i = 0; i <= 3; i++) {
        //     System.out.println(q.dequeue());
        // }

        // for(int i = 0; i <= 2; i++) {
        //     q.enqueue(i + 1);
        // }
        // q.printQueue();

        // QueueUsingLL q = new QueueUsingLL();

        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     q.enqueue(i + 1);
        // }
        // System.out.println(q.peek());
        // q.printQueue();

        // while(!q.isEmpty()) {
        //     System.out.println(q.dequeue());
        // }

        // Queue<Integer> q = new LinkedList<>();

        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     q.add(i + 1);
        // }
        // System.out.println(q.peek());

        // while(!q.isEmpty()) {
        //     System.out.println(q.remove());
        // }

        // QueueUsing2Stacks q = new QueueUsing2Stacks();

        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     q.enqueue(i + 1);
        // }

        // System.out.println(q.peek());

        // for(int i = 0; i <= n; i++) {
        //     System.out.println(q.dequeue());
        // }

        // StackUsing2Queue s = new StackUsing2Queue();

        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     s.push(i + 1);
        // }

        // System.out.println(s.peek());

        // for(int i = 0; i <= n; i++) {
        //     System.out.println(s.pop());
        // }

        // String str = "aabccxb";

        // printAnArray(nonRepeatingLetter(str));

        // Queue<Integer> q = new LinkedList<>();

        // int n = 10;
        // for(int i = 0; i < n; i++) {
        //     q.add(i + 1);
        // }

        // interleave2HalvesOfAQueue(q);

        // while(!q.isEmpty()) {
        //     System.out.print(q.remove() + " ");
        // }
        // System.out.println();

        // Queue<Integer> q = new LinkedList<>();
        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     q.add(i + 1);
        // }
        
        // queueReversal(q);

        // while(!q.isEmpty()) {
        //     System.out.print(q.remove() + " ");
        // }
        // System.out.println();

        // Deque<Integer> dq = new LinkedList<>();

        // int n = 10;
        // for(int i = 0; i < n; i++) {
        //     if((1 & (i + 1)) == 0) {
        //         dq.addFirst(i + 1);
        //     } else {
        //         dq.addLast(i + 1);
        //     }
        // }

        // for(int i = 0; i < n / 2; i++) {
        //     System.out.print(dq.removeFirst() + " ");
        // }

        // while(!dq.isEmpty()) {
        //     System.out.print(dq.removeLast() + " ");
        // }
        // System.out.println();

        // StackUsingDeque stack = new StackUsingDeque();
        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     stack.push(i + 1);
        // }
        // System.out.println(stack.peek());
        // for(int i = 0; i <= n; i++) {
        //     System.out.println(stack.pop());
        // }

        // QueueUsingDeque q = new QueueUsingDeque();
        // int n = 5;
        // for(int i = 0; i < n; i++) {
        //     q.enqueue(i + 1);
        // }
        // System.out.println(q.peek());
        // for(int i = 0; i <= n; i++) {
        //     System.out.println(q.dequeue());
        // }

        // int start[] = {10, 12, 20}, end[] = {20, 25, 30};
        // System.out.println(activitySelection(start, end));

        // int start[] = {1, 3, 0, 5, 8, 5}, end[] = {2, 4, 6, 7, 9, 9};
        // System.out.println(activitySelection(start, end));

        // int start[] = {10, 12, 20}, end[] = {20, 25, 30};
        // System.out.println(activitySelectionSD(start, end));

        // int start[] = {1, 3, 0, 5, 8, 5}, end[] = {2, 4, 6, 7, 9, 9};
        // System.out.println(activitySelectionSD(start, end));

        // int start[] = {0, 1, 3, 5, 5, 8}, end[] = {6, 2, 4, 7, 9, 9};
        // System.out.println(unsortedActivitySelection(start, end));
        
        // int arr[][] = { {0, 1, 2, 3, 4, 5}, {0, 1, 3, 5, 5, 8}, {6, 2, 4, 7, 9, 9} };
        // sortingForActivitySelection(arr);

        // printAnArray(arr[0]);
        // printAnArray(arr[1]);
        // printAnArray(arr[2]);

        // int value[] = {60, 100, 120}, weight[] = {10, 20, 30}, W = 50;
        // System.out.println(fractionalKnapsack(value, weight, W));

        // int A[] = {1, 2, 3}, B[] = {2, 1, 3};
        // System.out.println(minAbsoluteDifferencePair(A, B));

        // int A[] = {4, 1, 8, 7}, B[] = {2, 3, 6, 5};
        // System.out.println(minAbsoluteDifferencePair(A, B));

        // int firstHalfPair[] = { 5, 39, 5, 27, 50 }, secondHalfPair[] = { 24, 60, 28, 40, 90 };
        // System.out.println(maxLenChainOfPairs(firstHalfPair, secondHalfPair));

        // System.out.println(minNoOfCoins(121));
        // System.out.println(minNoOfCoins(590));

        // int deadlines[] = { 4, 1, 1, 1 }, profits[] = { 20, 10, 40, 30 };
        // System.out.println(jobSequencing(deadlines, profits));

        // int X[] = {1, 2}, Y[] = {3, 4};
        // System.out.println(chocolaProb(X, Y));

        // int X[] = {2, 1, 3, 1, 4}, Y[] = {4, 1, 2};
        // System.out.println(chocolaProb(Y, X));

        // Integer x[] = {2, 1, 3, 1, 4}, y[] = {4, 1, 2};
        // System.out.println(chocolaProbSD(x, y));

        // int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        // BinaryTree tree = new BinaryTree();

        // Node root = tree.buildTreePreorder(nodes);
        // System.out.println(root.data);

        // tree.preorder(root);
        // tree.inorder(root);
        // tree.postorder(root);
        // tree.levelorder(root);

        // System.out.println(tree.height(root));
        // System.out.println(tree.countNodes(root));
        // System.out.println(tree.sumOfNodes(root));

        // System.out.println(tree.diameterOfTree(root));

        // Node root2 = new Node(1);
        // root2.left = new Node(2);
        // root2.right = new Node(3);
        // root2.left.left = new Node(4);
        // root2.left.right = new Node(5);
        // root2.left.left.left = new Node(8);
        // root2.left.left.left.left = new Node(9);
        // root2.left.right.right = new Node(6);
        // root2.left.right.right.right = new Node(7);
        
        // System.out.println(tree.diameterOfTree(root2));

        // System.out.println(tree.diameterOfTreeOpt(root));
        // System.out.println(tree.diameterOfTreeOpt(root2));

        // System.out.println(tree.diameterOfTreeOpt(root).diameter);
        // System.out.println(tree.diameterOfTreeOpt(root2).diameter);

        // Node subroot = new Node(2);
        // subroot.left = new Node(4);
        // subroot.right = new Node(5);

        // System.out.println(tree.subtreeOrNot(root, subroot));
        // System.out.println(tree.isSubtree(root, subroot));

        // tree.topView(root);

        // tree.kthLevelOfTree(root, 3);

        // System.out.println(tree.lowestCommonAncestor(root, 4, 6));
        // System.out.println(tree.lowestCommonAncestor(root, 4, 5));

        // for(int i = 1; i <= 6; i++) {
        //     for(int j = 1; j <= 6; j++) {
        //         System.out.print(tree.lowestCommonAncestor(root, i, j).data + " ");
        //     }
        //     System.out.println();
        // }

        // for(int i = 1; i <= 6; i++) {
        //     for(int j = 1; j <= 6; j++) {
        //         System.out.print(tree.minDistance(root, i, j) + " ");

        //     }
        //     System.out.println();
        // }

        // System.out.println(tree.kthAncestor(root, 3, 1));

        // System.out.println(tree.transformToSumTree(root));
        // tree.preorder(root);

        // Node root = new Node(4);
        // root.left = new Node(2);
        // root.right = new Node(5);
        // root.left.left = new Node(1);
        // root.left.right = new Node(3);
        // root.right.right = new Node(6);

        // BinarySearchTree tree = new BinarySearchTree();

        // tree.inorder(root);
        // System.out.println(tree.search(root, 3));

        // int values[] = {5, 1, 3, 4, 2, 7};
        // Node root = tree.buildBST(values);

        // tree.inorder(root);
        // System.out.println();

        // tree.inorder(root.left.right);
        // System.out.println();

        // root = tree.delete(root, 5);
        // tree.inorder(root);

        // tree.printInRange(root, 2, 5);

        // tree.rootToLeafPaths(root, new ArrayDeque<>());

        // System.out.println(tree.validateBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE));

        // tree.inorder(tree.mirrorBST(root));

        // int arr[] = {3, 5, 6, 8, 10, 11, 12};
        // tree.inorder(tree.sortedArrToBalancedBST(arr, 0, arr.length - 1));

        // Node root = new Node(8);
        // root.left = new Node(6);
        // root.left.left = new Node(5);
        // root.left.left.left = new Node(3);
        // root.right = new Node(10);
        // root.right.right = new Node(11);
        // root.right.right.right = new Node(12);

        // tree.inorder(tree.bST2BalancedBST(root));

        // Node root = new Node(50);
        // root.left = new Node(30);
        // root.right = new Node(60);
        // root.left.left = new Node(5);
        // root.left.right = new Node(20);
        // root.right.left = new Node(45);
        // root.right.right = new Node(70);
        // root.right.right.left = new Node(65);
        // root.right.right.right = new Node(80);

        // System.out.println(tree.sizeOfLargestBST(root).sizeOfBST);

        // Node root = new Node(2);
        // root.left = new Node(1);
        // root.right = new Node(4);

        // Node root2 = new Node(9);
        // root2.left = new Node(3);
        // root2.right = new Node(12);

        // tree.preorder(tree.merge2BSTs(root, root2));

        // PriorityQueue<Integer> pq = new PriorityQueue<>();

        // pq.add(3);
        // pq.add(4);
        // pq.add(1);
        // pq.add(7);

        // while(!pq.isEmpty()) System.out.print(pq.remove() + " ");
        // System.out.println();

        // PriorityQueue<Integer> rpq = new PriorityQueue<>(Comparator.reverseOrder());

        // rpq.add(3);
        // rpq.add(4);
        // rpq.add(1);
        // rpq.add(7);

        // while(!rpq.isEmpty()) System.out.print(rpq.remove() + " ");
        // System.out.println();

        // PriorityQueue<Student> pq = new PriorityQueue<>();

        // pq.add(new Student("A", 4));
        // pq.add(new Student("B", 5));
        // pq.add(new Student("C", 2));
        // pq.add(new Student("D", 12));

        // while(!pq.isEmpty()) pq.remove().about();

        // Heap h = new Heap();

        // h.add(2);
        // h.add(3);
        // h.add(4);
        // h.add(5);
        // h.add(10);

        // h.add(1);

        // System.out.println(h.peek());

        // while(!h.isEmpty()) System.out.println(h.remove());

        // int arr[] = {1, 2, 4, 5, 3};
        // h.heapSort(arr);
        // printAnArray(arr);

        // int arr[] = {1, 2, 4, 5, 3};
        // heapSort(arr);
        // printAnArray(arr);

        // int x[] = {3, 5, -2}, y[] = {3, -1, 4}, k = 2;

        // nearbyCars(x, y, k);

        // int ropes[] = {4, 3, 2, 6};

        // System.out.println(connectRopes(ropes));

        // int mat[][] = { {1, 0, 0, 0}, {1, 1, 1, 1}, {1, 0, 0, 0}, {1, 0, 0, 0} };
        // weakestRow(mat, 2);

        // int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, arr2[] = {1, 3, -1, -3, 5, 3, 6, 7};

        // printAnArray(slidingWindowMax(arr, 3));
        // printAnArray(slidingWindowMax(arr2, 3));

        // HashMap<String, Integer> hm = new HashMap<>();

        // hm.put("India", 100);
        // hm.put("China", 150);
        // hm.put("US", 50);
        // hm.put("Nepal", 5);
        // hm.put("Bhutan", 1);

        // System.out.println(hm);
        
        // hm.put("India", 120);
        // System.out.println(hm);

        // System.out.println(hm.get("China"));
        // System.out.println(hm.get("Indonesia"));

        // System.out.println(hm.containsKey("India"));
        // System.out.println(hm.containsKey("Indonesia"));

        // System.out.println(hm.remove("Bhutan"));
        // System.out.println(hm.remove("Indonesia"));

        // Set<String> keys = hm.keySet();
        // System.out.println(keys);

        // for (String key : keys) {
        //     System.out.println("Key: " + key + " | Value: " + hm.get(key));
        // }

        // HashMap<String, Integer> hm = new HashMap<>();

        // hm.put("India", 100);
        // hm.put("China", 150);
        // hm.put("US", 50);
        // hm.put("Nepal", 5);

        // System.out.println(hm.containsKey("India"));
        // System.out.println(hm.containsKey("China"));
        // System.out.println(hm.containsKey("US"));
        // System.out.println(hm.containsKey("Nepal"));
        // System.out.println(hm.containsKey("Indonesia"));

        // System.out.println(hm.get("India"));
        // System.out.println(hm.get("China"));
        // System.out.println(hm.get("US"));
        // System.out.println(hm.get("Nepal"));
        // System.out.println(hm.get("Indonesia"));

        // System.out.println(hm.keySet());

        // System.out.println(hm.remove("India"));
        // System.out.println(hm.remove("China"));
        // System.out.println(hm.remove("US"));
        // System.out.println(hm.remove("Nepal"));
        // System.out.println(hm.remove("Indonesia"));

        // System.out.println(hm.isEmpty());

        // LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();

        // lhm.put("India", 100);
        // lhm.put("China", 150);
        // lhm.put("US", 50);

        // System.out.println(lhm);

        // System.out.println(lhm.containsKey("India"));
        // System.out.println(lhm.get("India"));

        // Set<String> set = lhm.keySet();

        // for (String string : set) {
        //     System.out.println(lhm.get(string));
        // }
        
        // TreeMap<String, Integer> tm = new TreeMap<>();

        // tm.put("India", 100);
        // tm.put("China", 150);
        // tm.put("US", 50);

        // System.out.println(tm);

        // Set<String> keys = tm.keySet();
        // System.out.println(keys);

        // int nums[] = {1, 3, 2, 5, 1, 3, 1, 5, 1}, nums2[] = {1, 2};
        // System.out.println(majorityEle(nums));
        // System.out.println(majorityEle(nums2));

        // System.out.println(isAnagram("keen", "knee"));

        // HashSet<Integer> set = new HashSet<>();

        // set.add(1);
        // set.add(2);
        // set.add(3);
        // set.add(1);

        // System.out.println(set);

        // System.out.println(set.contains(2));
        // set.remove(2);
        // System.out.println(set.contains(2));

        // HashSet<String> cities = new HashSet<>();

        // cities.add("New Delhi");
        // cities.add("Gurgaon");
        // cities.add("Noida");
        // cities.add("Jaipur");

        // Iterator<String> i = cities.iterator();

        // while(i.hasNext()) System.out.println(i.next());

        // for (String city : cities) {
        //     System.out.println(city);
        // }

        // LinkedHashSet<String> lhm = new LinkedHashSet<>();

        // lhm.add("New Delhi");
        // lhm.add("Gurgaon");
        // lhm.add("Noida");
        // lhm.add("Jaipur");

        // System.out.println(lhm);

        // for (String str : lhm) {
        //     System.out.println(str);
        // }

        // TreeSet<String> ts = new TreeSet<>();

        // ts.add("New Delhi");
        // ts.add("Gurgaon");
        // ts.add("Noida");
        // ts.add("Jaipur");

        // System.out.println(ts);

        // for (String str : ts) {
        //     System.out.println(str);
        // }

        // int arr[] = { 4, 3, 2, 5, 6, 7, 3, 4, 2, 1 };
        // System.out.println(countDistEle(arr));

        // int arr1[] = { 7, 3, 9 }, arr2[] = {6, 3, 9, 2, 9, 4};
        // printAnArray(union(arr1, arr2));
        // printAnArray(intersection(arr1, arr2));

        // String from[] = { "Chennai", "Mumbai", "Goa", "Delhi" }, to[] = { "Bengaluru", "Delhi", "Chennai", "Goa" };
        // itineraryFromTickets(from, to);

        // int arr[] = { 15, -2, 2, -8, 1, 7, 10, 23 }, arr2[] = { 3, 4, 5 };
        // System.out.println(largestSubarrWith0Sum(arr));
        // System.out.println(largestSubarrWith0Sum(arr2));

        // int arr[] = { 1, 2, 3 }, k = 3;
        // System.out.println(numOfSubarrSumEqK(arr, k));

        // int arr2[] = { 10, 2, -2, -20, 10 };
        // System.out.println(numOfSubarrSumEqK(arr2, -10));

        // String words[] = { "the", "a", "there", "their", "any", "thee" };
        // Trie trie = new Trie();

        // for (int i = 0; i < words.length; i++) trie.insert(root, words[i]);
        
        // trie.display(root, "");

        // for (int i = 0; i < words.length; i++) System.out.println(trie.search(root, words[i]));

        // System.out.println(trie.search(root, "an"));

        // String words[] = { "i", "like", "sam", "samsung", "mobile", "ice" }, key = "ilikesamsung";
        // Trie trie = new Trie();
        
        // for (int i = 0; i < words.length; i++) insert(root, words[i]);

        // System.out.println(wordBreakProb(root, key));
        // System.out.println(wordBreakSD(root, key));

        // String arr[] = { "zebra", "dog", "duck", "dove" };

        // for (int i = 0; i < arr.length; i++) insert(root, arr[i]);
        // display(root, "");

        // printAnArray(shortestUniquePrefix(root, arr));

        // String arr[] = { "zebra", "dog", "duck", "dove" };

        // for (int i = 0; i < arr.length; i++) insert(root2, arr[i]);
        // root2.freq = -1;
        // display(root2, "");

        // printAnArray(shortestUniquePrefix(root2, arr));

        // findPrefix(root2, "");

        // String words[] = { "apple", "app", "mango", "man", "woman" };

        // Trie trie = new Trie();

        // for (int i = 0; i < words.length; i++) trie.insert(root, words[i]);

        // System.out.println(trie.startWith(root, "app"));
        // System.out.println(trie.startWith(root, "moon"));

        // String str = "ababa";
        // System.out.println(countUniqueSubstr(str));

        // Trie trie = new Trie();
        // String str = "apple";

        // System.out.println(trie.countUniqSubstr(root, str));

        // String words[] = { "a", "banana", "app", "appl", "ap", "apply", "apple" };

        // Trie trie = new Trie();

        // for (int i = 0; i < words.length; i++) trie.insert(root, words[i]);
        
        // System.out.println(trie.longestWordWithAllPrefixes(root));

        // int V = 5;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) {
        //     graph[i] = new ArrayList<>();
        // }

        // graph[0].add(new Edge(0, 1, 5));

        // graph[1].add(new Edge(1, 0, 5));
        // graph[1].add(new Edge(1, 2, 1));
        // graph[1].add(new Edge(1, 3, 3));

        // graph[2].add(new Edge(2, 1, 1));
        // graph[2].add(new Edge(2, 3, 1));
        // graph[2].add(new Edge(2, 4, 2));

        // graph[3].add(new Edge(3, 1, 3));
        // graph[3].add(new Edge(3, 2, 1));

        // graph[4].add(new Edge(4, 2, 2));

        // for (int i = 0; i < graph.length; i++) {
        //     for (int j = 0; j < graph[i].size(); j++) {
        //         graph[i].get(j).about();
        //     }
        //     System.out.println();
        // }

        // BFS(graph, 0);
        // DFS(graph, 0);

        // int V = 7;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) {
        //     graph[i] = new ArrayList<>();
        // }

        // graph[0].add(new Edge(0, 1, 1));
        // graph[0].add(new Edge(0, 2, 1));

        // graph[1].add(new Edge(1, 0, 1));
        // graph[1].add(new Edge(1, 3, 1));

        // graph[2].add(new Edge(2, 0, 1));
        // graph[2].add(new Edge(2, 4, 1));

        // graph[3].add(new Edge(3, 1, 1));
        // graph[3].add(new Edge(3, 4, 1));
        // graph[3].add(new Edge(3, 5, 1));

        // graph[4].add(new Edge(4, 2, 1));
        // graph[4].add(new Edge(4, 3, 1));
        // graph[4].add(new Edge(4, 5, 1));

        // graph[5].add(new Edge(5, 3, 1));
        // graph[5].add(new Edge(5, 4, 1));
        // graph[5].add(new Edge(5, 6, 1));

        // graph[6].add(new Edge(6, 5, 1));

        // for (int i = 0; i < graph.length; i++) {
        //     for (int j = 0; j < graph[i].size(); j++) {
        //         graph[i].get(j).about();
        //     }
        //     System.out.println();
        // }

        // for (int i = 0; i < graph.length; i++) BFS(graph, i);

        // for (int i = 0; i < graph.length; i++) {
        //     DFS(graph, new boolean[graph.length], i);
        //     System.out.println();
        // }

        // System.out.println(hasPath(graph, new boolean[graph.length], 0, 6));

        // int V = 7;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) {
        //     graph[i] = new ArrayList<>();
        // }

        // graph[0].add(new Edge(0, 1, 1));
        // graph[0].add(new Edge(0, 2, 1));

        // graph[1].add(new Edge(1, 0, 1));
        // graph[1].add(new Edge(1, 3, 1));

        // graph[2].add(new Edge(2, 0, 1));
        // graph[2].add(new Edge(2, 4, 1));

        // graph[3].add(new Edge(3, 1, 1));
        // graph[3].add(new Edge(3, 4, 1));
        // graph[3].add(new Edge(3, 5, 1));

        // graph[4].add(new Edge(4, 2, 1));
        // graph[4].add(new Edge(4, 3, 1));
        // graph[4].add(new Edge(4, 5, 1));

        // graph[5].add(new Edge(5, 3, 1));
        // graph[5].add(new Edge(5, 4, 1));
        // graph[5].add(new Edge(5, 6, 1));

        // graph[6].add(new Edge(6, 5, 1));

        // System.out.println(detectCycle(graph));

        // int V = 4;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) {
        //     graph[i] = new ArrayList<>();
        // }

        // graph[0].add(new Edge(0, 1, 1));
        // graph[0].add(new Edge(0, 2, 1));

        // graph[1].add(new Edge(1, 0, 1));
        // graph[1].add(new Edge(1, 3, 1));

        // graph[2].add(new Edge(2, 0, 1));
        // graph[2].add(new Edge(2, 3, 1));

        // graph[3].add(new Edge(3, 1, 1));
        // graph[3].add(new Edge(3, 2, 1));

        // System.out.println(isBipartiteGraph(graph));

        // int V2 = 5;
        // ArrayList<Edge> graph2[] = new ArrayList[V2];

        // for (int i = 0; i < graph2.length; i++) {
        //     graph2[i] = new ArrayList<>();
        // }

        // graph2[0].add(new Edge(0, 1, 1));
        // graph2[0].add(new Edge(0, 2, 1));

        // graph2[1].add(new Edge(1, 0, 1));
        // graph2[1].add(new Edge(1, 3, 1));

        // graph2[2].add(new Edge(2, 0, 1));
        // graph2[2].add(new Edge(2, 4, 1));

        // graph2[3].add(new Edge(3, 1, 1));
        // graph2[3].add(new Edge(3, 4, 1));

        // graph2[4].add(new Edge(4, 2, 1));
        // graph2[4].add(new Edge(4, 3, 1));

        // System.out.println(isBipartiteGraph(graph2));

        // int V = 4;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        // graph[0].add(new Edge(0, 1, 1));
        // graph[0].add(new Edge(0, 2, 1));
        // graph[1].add(new Edge(1, 3, 1));
        // graph[2].add(new Edge(2, 3, 1));

        // int V2 = 4;
        // ArrayList<Edge> graph2[] = new ArrayList[V2];

        // for (int i = 0; i < graph2.length; i++) graph2[i] = new ArrayList<>();

        // graph2[0].add(new Edge(0, 2, 1));
        // graph2[1].add(new Edge(1, 0, 1));
        // graph2[2].add(new Edge(2, 3, 1));
        // graph2[3].add(new Edge(3, 0, 1));

        // int V3 = 5;
        // ArrayList<Edge> graph3[] = new ArrayList[V3];

        // for (int i = 0; i < graph3.length; i++) graph3[i] = new ArrayList<>();

        // graph3[0].add(new Edge(0, 1, 1));
        // graph3[2].add(new Edge(2, 1, 1));
        // graph3[2].add(new Edge(2, 3, 1));
        // graph3[3].add(new Edge(3, 4, 1));
        // graph3[4].add(new Edge(4, 2, 1));
        
        // System.out.println(detectCycleDirected(graph));
        // System.out.println(detectCycleDirected(graph2));
        // System.out.println(detectCycleDirected(graph3));

        // int V = 6;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        // graph[2].add(new Edge(2, 3, 1));
        // graph[3].add(new Edge(3, 1, 1));
        // graph[4].add(new Edge(4, 0, 1));
        // graph[4].add(new Edge(4, 1, 1));
        // graph[5].add(new Edge(5, 0, 1));
        // graph[5].add(new Edge(5, 2, 1));
        
        // topologicalSort(graph);

        // int V = 6;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        // graph[2].add(new Edge(2, 3, 1));
        // graph[3].add(new Edge(3, 1, 1));
        // graph[4].add(new Edge(4, 0, 1));
        // graph[4].add(new Edge(4, 1, 1));
        // graph[5].add(new Edge(5, 0, 1));
        // graph[5].add(new Edge(5, 2, 1));
        
        // int V = 6;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        // graph[2].add(new Edge(2, 3, 1));
        // graph[3].add(new Edge(3, 1, 1));
        // graph[4].add(new Edge(4, 0, 1));
        // graph[4].add(new Edge(4, 1, 1));
        // graph[5].add(new Edge(5, 0, 1));
        // graph[5].add(new Edge(5, 2, 1));
        
        // topologicalSort(graph);

        // int numCourses = 4, prerequisites[][] = { {1, 0}, {2, 0}, {3, 1}, {3, 2} };

        // courseSchedule(numCourses, prerequisites);

        // int V = 6;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        // graph[0].add(new Edge(0, 3, 1));
        // graph[2].add(new Edge(2, 3, 1));
        // graph[3].add(new Edge(3, 1, 1));
        // graph[4].add(new Edge(4, 0, 1));
        // graph[4].add(new Edge(4, 1, 1));
        // graph[5].add(new Edge(5, 0, 1));
        // graph[5].add(new Edge(5, 2, 1));
        
        // allPaths(graph, 5, 1, new boolean[V], new Stack<>());

        // int V = 6;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        // graph[0].add(new Edge(0, 1, 2));
        // graph[0].add(new Edge(0, 2, 4));
        // graph[1].add(new Edge(1, 2, 1));
        // graph[1].add(new Edge(1, 3, 7));
        // graph[2].add(new Edge(2, 4, 3));
        // graph[3].add(new Edge(3, 5, 1));
        // graph[4].add(new Edge(4, 3, 2));
        // graph[4].add(new Edge(4, 5, 5));

        // printAnArray(shortestPath(graph, 0));

        // int V = 5;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        // graph[0].add(new Edge(0, 1, 2));
        // graph[0].add(new Edge(0, 2, 4));
        // graph[1].add(new Edge(1, 2, -4));
        // graph[2].add(new Edge(2, 3, 2));
        // graph[3].add(new Edge(3, 4, 4));
        // graph[4].add(new Edge(4, 1, -1));
        
        // bellmanFordAlgo(graph, 0);

        // bellmanFord(graph, 0);

        // int V = 5;
        // ArrayList<Edge> graph = new ArrayList<>();

        // graph.add(new Edge(0, 1, 2));
        // graph.add(new Edge(0, 2, 4));
        // graph.add(new Edge(1, 2, -4));
        // graph.add(new Edge(2, 3, 2));
        // graph.add(new Edge(3, 4, 4));
        // graph.add(new Edge(4, 1, -1));

        // printAnArray(bellmanFord(V, graph, 0));

        // int V = 4;
        // ArrayList<Edge> graph = new ArrayList<>();

        // graph.add(new Edge(0, 1, 10));
        // graph.add(new Edge(0, 2, 15));
        // graph.add(new Edge(0, 3, 30));
        // graph.add(new Edge(1, 3, 40));
        // graph.add(new Edge(2, 3, 50));

        // ArrayList<Edge> mst = mst(graph, V);

        // for (Edge edge : mst) {
        //     edge.about();
        // }

        // int V = 4;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        // graph[0].add(new Edge(0, 1, 10));
        // graph[0].add(new Edge(0, 2, 15));
        // graph[0].add(new Edge(0, 3, 30));
        // graph[1].add(new Edge(1, 0, 10));
        // graph[1].add(new Edge(1, 3, 40));
        // graph[2].add(new Edge(2, 0, 15));
        // graph[2].add(new Edge(2, 3, 50));
        // graph[3].add(new Edge(3, 0, 30));
        // graph[3].add(new Edge(3, 1, 40));
        // graph[3].add(new Edge(3, 2, 50));

        // System.out.println(primsAlgo(graph));

        // int V = 3;
        // Edge flights[] = new Edge[3];

        // flights[0] = new Edge(0, 1, 100);
        // flights[1] = new Edge(0, 2, 500);
        // flights[2] = new Edge(1, 2, 100);

        // System.out.println(cheapestFlightsWithinKStops(V, flights, 0, 2, 1));

        // int V2 = 4;
        // Edge flights2[] = new Edge[5];

        // flights2[0] = new Edge(0, 1, 100);
        // flights2[1] = new Edge(1, 2, 100);
        // flights2[2] = new Edge(2, 0, 100);
        // flights2[3] = new Edge(1, 3, 600);
        // flights2[4] = new Edge(2, 3, 200);

        // System.out.println(cheapestFlightsWithinKStops(V2, flights2, 0, 3, 1));
        // System.out.println(cheapestFlightsWithinKStops(V2, flights2, 0, 3, 2));

        // int V3 = 4;
        // Edge flights3[] = new Edge[4];

        // flights3[0] = new Edge(0, 1, 1);
        // flights3[1] = new Edge(1, 2, 1);
        // flights3[2] = new Edge(0, 2, 5);
        // flights3[3] = new Edge(2, 3, 1);

        // System.out.println(cheapestFlightsWithinKStops(V3, flights3, 0, 3, 1));
        // System.out.println(cheapestFlightsWithinKStops(V3, flights3, 0, 3, 2));
        
        // int cities[][] = { {0, 1, 2, 3, 4},
        //                    {1, 0, 5, 0, 7},
        //                    {2, 5, 0, 6, 0},
        //                    {3, 0, 6, 0, 0},
        //                    {4, 7, 0, 0, 0} };

        // System.out.println(minCostOfConnectingAllCities(cities));

        // System.out.println(connectingCities(cities));

        // disjointSet(7);

        // ArrayList<Edge> graph = new ArrayList<>();

        // graph.add(new Edge(0, 1, 10));
        // graph.add(new Edge(0, 2, 15));
        // graph.add(new Edge(0, 3, 30));
        // graph.add(new Edge(1, 3, 40));
        // graph.add(new Edge(2, 3, 50));

        // System.out.println(kruskalAlgo(graph, 4));

        // int image[][] = {{1, 1, 1},
        //                  {1, 1, 0},
        //                  {1, 0, 1}};

        // floodFillAlgo(image, 1, 1, 2, image[1][1]);
        // printMat(image);

        // ArrayList<Edge> graph[] = new ArrayList[5];
        // for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        // graph[0].add(new Edge(0, 2, 1));
        // graph[0].add(new Edge(0, 3, 1));
        // graph[1].add(new Edge(1, 0, 1));
        // graph[2].add(new Edge(2, 1, 1));
        // graph[3].add(new Edge(3, 4, 1));

        // kosarajuAlgo(graph);

        // int V = 6;
        // ArrayList<Edge> graph[] = new ArrayList[V];

        // for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        // graph[0].add(new Edge(0, 1, 1));
        // graph[0].add(new Edge(0, 2, 1));
        // graph[0].add(new Edge(0, 3, 1));
        // graph[1].add(new Edge(1, 0, 1));
        // graph[1].add(new Edge(1, 2, 1));
        // graph[2].add(new Edge(2, 0, 1));
        // graph[2].add(new Edge(2, 1, 1));
        // graph[3].add(new Edge(3, 0, 1));
        // graph[3].add(new Edge(3, 4, 1));
        // graph[3].add(new Edge(3, 5, 1));
        // graph[4].add(new Edge(4, 3, 1));
        // graph[4].add(new Edge(4, 5, 1));
        // graph[5].add(new Edge(5, 3, 1));
        // graph[5].add(new Edge(5, 4, 1));

        // bridgeInGraph(graph, new boolean[V], new int[V], new int[V], 0, -1, 0);

        // articulationPointInGraph(graph, new boolean[V], new int[V], new int[V], 0, -1, 0);

        // int n = 5, f[] = new int[n + 1];
        // System.out.println(fibMemo(n, f));

        // int n = 5;
        // System.out.println(fibTab(n));

        // System.out.println(climbingStairs(5));
        // System.out.println(climbingStairsMemo(5, new int[5]));
        // System.out.println(climbingStairsTab(5));

        // int val[] = { 15, 14, 10, 45, 30 }, wt[] = { 2, 5, 1, 3, 4 }, W = 7;
        // int dp[][] = new int[val.length + 1][W + 1];

        // System.out.println(knapsack_0_1(val, wt, W, new boolean[wt.length]));

        // System.out.println(knapsack_0_1(val, wt, W, wt.length));

        // System.out.println(knapsack_0_1_memo(val, wt, W, val.length, dp));
        // printMat(dp);

        // System.out.println(knapsack_0_1_tab(val, wt, W));

        // int nums[] = { 4, 2, 7, 1, 3 }, target = 10;

        // System.out.println(targetSum(nums, target, nums.length));

        // int dp[][] = new int[nums.length + 1][target + 1];
        // System.out.println(targetSumMemo(nums, target, nums.length, dp));
        // printMat(dp);
        // System.out.println();

        // System.out.println(targetSumTab(nums, target));

        // int val[] = { 15, 14, 10, 45, 30 }, wt[] = { 2, 5, 1, 3, 4 }, W = 7;

        // System.out.println(unboundedKnapsack(val, wt, W));

        // System.out.println(unboundedKnapsackTab(val, wt, W));

        // int coins[] = { 1, 2, 3 }, sum = 4;
        // System.out.println(coinChange(coins, sum, coins.length));

        // int coins[] = { 2, 5, 3, 6 }, sum = 10;
        // System.out.println(coinChange(coins, sum, coins.length));

        // int coins[] = { 1, 2, 3 }, sum = 4;
        // System.out.println(coinChangeMemo(coins, sum, coins.length, new int[coins.length + 1][sum + 1]));

        // int coins[] = { 2, 5, 3, 6 }, sum = 10;
        // System.out.println(coinChangeMemo(coins, sum, coins.length, new int[coins.length + 1][sum + 1]));

        // int coins[] = { 1, 2, 3 }, sum = 4;
        // System.out.println(coinChangeTab(coins, sum));

        // int coins[] = { 2, 5, 3, 6 }, sum = 10;
        // System.out.println(coinChangeTab(coins, sum));

        // int len[] = { 1, 2, 3, 4, 5, 6, 7, 8 }, price[] = { 1, 5, 8, 9, 10, 17, 17, 20 }, rodLen = 8;

        // System.out.println(rodCutting(len, price, rodLen, len.length));

        // int dp[][] = new int[len.length + 1][rodLen + 1];
        // System.out.println(rodCuttingMemo(len, price, rodLen, rodLen, dp));
        // printMat(dp);

        // System.out.println(rodCuttingTab(len, price, rodLen));

        // String str1 = "abcde", str2 = "ace", str3 = "abcdge", str4 = "abedg";

        // System.out.println(lcs(str1, str2, str1.length(), str2.length()));
        // System.out.println(lcs(str3, str4, str3.length(), str4.length()));

        // System.out.println(lcsMemo(str1, str2, str1.length(), str2.length(), new int[str1.length() + 1][str2.length() + 1]));
        // System.out.println(lcsMemo(str3, str4, str3.length(), str4.length(), new int[str3.length() + 1][str4.length() + 1]));

        // System.out.println(lcsTab(str1, str2));
        // System.out.println(lcsTab(str3, str4));

        // String s1 = "ABCDE", s2 = "ABGCE", s3 = "ABCDGH", s4 = "ACDGHR";

        // System.out.println(longestCommonSubstr(s1, s2, s1.length(), s2.length(), false));
        // System.out.println(longestCommonSubstr(s3, s4, s3.length(), s4.length(), false));

        // System.out.println(longestCommonSubstr(s1, s2));
        // System.out.println(longestCommonSubstr(s3, s4));

        // int arr[] = { 50, 3, 10, 7, 40, 80 };
        // System.out.println(longestIncreasingSubseq(arr));

        // String word1 = "intention", word2 = "execution";
        // System.out.println(editDistance(word1, word2));
        // System.out.println(editDistance("abcdef", "bdef"));

        // System.out.println(stringConversion("pear", "sea"));
        // System.out.println(stringConversion("abcdef", "aceg"));

        // String text = "baaabab", pattern = "*****ba*****ab", pattern2 = "a*ab";

        // System.out.println(wildcardMatching(text, pattern));
        // System.out.println(wildcardMatching(text, pattern2));

        // System.out.println(wildcardMatching("aa", "*"));
        // System.out.println(wildcardMatching("abc", "**?b*"));

        // System.out.println(wildcardMatching("baaabab", "*ba*ab"));

        // System.out.println(catalanNumber(4));
        // System.out.println(catalanNumberMemo(4, new int[4 + 1]));
        // System.out.println(catalanNumberTab(4));

        // System.out.println(countBST(3));
        // System.out.println(countBST(4));

        // System.out.println(mountainRanges(3));
        // System.out.println(mountainRanges(4));

        // int arr[] = { 1, 2, 3, 4, 3 };

        // System.out.println(mcm(arr, 1, arr.length - 1));

        // int dp[][] = new int[arr.length][arr.length];
        // System.out.println(mcmMemo(arr, 1, arr.length - 1, dp));
        // printMat(dp);

        // System.out.println(mcmTab(arr));

        // int nums[] = { 1, 6, 11, 5 }, arr[] = { 1, 2, 3, 4 };

        // System.out.println(minPartition(nums, 0));
        // System.out.println(minPartition(arr, 0));

        // System.out.println(minPartition(nums));
        // System.out.println(minPartition(arr));

        // int arr[] = { 2, 3, 1, 1, 4 };

        // System.out.println(minArrJumps(arr, 0));

        // System.out.println(minArrJumps(arr, 0, arr.length - 1));

        // int dp[][] = new int[arr.length][arr.length];
        // System.out.println(minArrJumpsMemo(arr, 0, arr.length - 1, dp));
        // printMat(dp);

        // System.out.println(minArrJumpsTab(arr));

        // System.out.println(minArrJumpsOpt(arr));

        // System.out.println(minArrJumpsSD(arr));

        // int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };

        // int tree[] = constructSegmentTree(arr);
        // printAnArray(tree);

        // System.out.println(queryOnSegmentTree(tree, 0, arr.length - 1, 2, 5, 0));
        // System.out.println(queryOnST(tree, 2, 5));
        // updateOnST(tree, arr, 2, 2);
        // printAnArray(tree);

        // updateST(tree, arr, 2, 2);
        // printAnArray(tree);

        // int arr[] = { 6, 8, -1, 2, 17, 1, 3, 2, 4 };

        // int tree[] = buildST(arr);
        // printAnArray(tree);
        // System.out.println(getSum(tree, arr, 2, 5));
        // maxSubarrSum(arr, tree);
        // update(arr, tree, 2, 1);
        // printAnArray(tree);

        // int tree[] = buildMaxST(arr);
        // printAnArray(tree);

        // System.out.println(maxInRange(tree, arr, 2, 5));

        // updateMaxST(tree, arr, 4, 5);
        // printAnArray(tree);

        sc.close();
    }

    // static void updateMaxSTUtil(int tree[], int idx, int si, int sj, int newVal, int nIdx) {
    //     if(nIdx < si || sj < nIdx) return;
    //     tree[idx] = newVal;

    //     if(si == sj) return;
    //     else {
    //         int mid = si + (sj - si) / 2;
    //         updateMaxSTUtil(tree, 2 * idx + 1, si, mid, newVal, nIdx);
    //         updateMaxSTUtil(tree, 2 * idx + 2, mid + 1, sj, newVal, nIdx);
            
    //         tree[idx] = Math.max(tree[2 * idx + 1], tree[2 * idx + 2]);
    //     }
    // }

    // static void updateMaxST(int tree[], int arr[], int idx, int newVal) {
    //     arr[idx] = newVal;
    //     updateMaxSTUtil(tree, 0, 0, arr.length - 1, newVal, idx);
    // }

    // static int maxInRangeUtil(int tree[], int idx, int si, int sj, int qi, int qj) {
    //     if(qj < si || sj < qi) return Integer.MIN_VALUE;
    //     else if(qi <= si && sj <= qj) return tree[idx];
    //     else {
    //         int mid = (si + sj) / 2;
    //         return Math.max(maxInRangeUtil(tree, 2 * idx + 1, si, mid, qi, qj), maxInRangeUtil(tree, 2 * idx + 2, mid + 1, sj, qi, qj));
    //     }
    // }

    // static int maxInRange(int tree[], int arr[], int qi, int qj) {
    //     return maxInRangeUtil(tree, 0, 0, arr.length - 1, qi, qj);
    // }

    // static void buildMaxSTUtil(int tree[], int arr[], int idx, int left, int right) {
    //     if(left == right) tree[idx] = arr[left];
    //     else {
    //         int mid = (left + right) / 2;
    //         buildMaxSTUtil(tree, arr, 2 * idx + 1, left, mid);
    //         buildMaxSTUtil(tree, arr, 2 * idx + 2, mid + 1, right);
    //         tree[idx] = Math.max(tree[2 * idx + 1], tree[2 * idx + 2]);
    //     }
    // }

    // static int[] buildMaxST(int arr[]) {
    //     int tree[] = new int[4 * arr.length];
    //     buildMaxSTUtil(tree, arr, 0, 0, arr.length - 1);

    //     return tree;
    // }

    // static void updateUtil(int tree[], int idx, int si, int sj, int diff, int nIdx) {
    //     if(nIdx < si || sj < nIdx) return;
    //     tree[idx] += diff;

    //     if(si == sj) return;
    //     else {
    //         int mid = (si + sj) / 2;

    //         updateUtil(tree, 2 * idx + 1, si, mid, diff, nIdx);
    //         updateUtil(tree, 2 * idx + 2, mid + 1, sj, diff, nIdx);
    //     }
    // }

    // static void update(int arr[], int tree[], int idx, int newVal) {
    //     int diff = newVal - arr[idx];

    //     updateUtil(tree, 0, 0, arr.length - 1, diff, idx);
    // }

    // static int maxSubarrSum(int arr[], int tree[]) {
    //     int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
    //     for (int i = 0; i < arr.length; i++) {
    //         for (int j = i; j < arr.length; j++) {
    //             max = Math.max(max, getSum(tree, arr, i, j));
    //             min = Math.min(min, getSum(tree, arr, i, j));
    //         }
    //     }
    //     System.out.println(max);
    //     System.out.println(min);

    //     return max;
    // }

    // static int getSumUtil(int tree[], int idx, int si, int sj, int qi, int qj) {
    //     if(sj < qi || qj < si) return 0;
    //     else if(qi <= si && sj <= qj) return tree[idx];
    //     else {
    //         int mid = (si + sj) / 2;
    //         return getSumUtil(tree, 2 * idx + 1, si, mid, qi, qj) + getSumUtil(tree, 2 * idx + 2, mid + 1, sj, qi, qj);
    //     }
    // }

    // static int getSum(int tree[], int arr[], int qi, int qj) {
    //     return getSumUtil(tree, 0, 0, arr.length - 1, qi, qj);
    // }

    // static void buildSTUtil(int tree[], int idx, int arr[], int low, int high) {
    //     if(low == high) tree[idx] = arr[low];
    //     else {
    //         int mid = (low + high) / 2;

    //         buildSTUtil(tree, 2 * idx + 1, arr, low, mid);
    //         buildSTUtil(tree, 2 * idx + 2, arr, mid + 1, high);
            
    //         tree[idx] = tree[2 * idx + 1] + tree[2 * idx + 2];
    //     }
    // }

    // static int[] buildST(int arr[]) {
    //     int tree[] = new int[arr.length * 4];
    //     buildSTUtil(tree, 0, arr, 0, arr.length - 1);

    //     return tree;
    // }

    // static void updateSTUtil(int tree[], int i, int si, int sj, int idx, int diff) {
    //     if(idx > sj || idx < si) return;
    //     tree[i] += diff;

    //     if(si != sj) {
    //         int mid = (si + sj) / 2;
    //         updateSTUtil(tree, 2 * i + 1, si, mid, idx, diff);
    //         updateSTUtil(tree, 2 * i + 2, mid + 1, sj, idx, diff);
    //     }
    // }

    // static void updateST(int tree[], int arr[], int idx, int newVal) {
    //     int diff = newVal - arr[idx];
    //     arr[idx] = newVal;
    //     updateSTUtil(tree, 0, 0, arr.length - 1, idx, diff);
    // }

    // static void updateOnSTUtil(int tree[], int idx, int diff, int min, int max, int nIdx) {
    //     tree[idx] -= diff;
    //     if(min == max) return;
    //     int mid = (min + max) / 2;
        
    //     if(nIdx <= mid) updateOnSTUtil(tree, 2 * idx + 1, diff, min, mid, nIdx);
    //     else updateOnSTUtil(tree, 2 * idx + 2, diff, mid + 1, max, nIdx);
    // }

    // static void updateOnST(int tree[], int arr[], int idx, int newVal) {
    //     int diff = arr[idx] - newVal;
    //     updateOnSTUtil(tree, 0, diff, 0, arr.length - 1, idx);
    // }

    // static int queryOnSTUtil(int tree[], int i, int si, int sj, int qi, int qj) {
    //     if(qj <= si || qi >= sj) return 0;
    //     else if(qi <= si && sj <= qj) return tree[i];
    //     else {
    //         int mid = (si + sj) / 2;
    //         return queryOnSTUtil(tree, 2 * i + 1, si, mid, qi, qj) + queryOnSTUtil(tree, 2 * i + 2, mid + 1, sj, qi, qj);
    //     }
    // }

    // static int queryOnST(int tree[], int qi, int qj) {
    //     return queryOnSTUtil(tree, 0, 0, 7, qi, qj);
    // }

    // static int queryOnSegmentTree(int tree[], int min, int max, int i, int j, int idx) {
    //     if(min == i && max == j) return tree[idx];
    //     int mid = (max + min) / 2, sum = 0;

    //     if(i <= mid) sum += queryOnSegmentTree(tree, min, mid, i, (j < mid) ? j : mid, 2 * idx + 1);
    //     if(mid + 1 <= j) sum += queryOnSegmentTree(tree, mid + 1, max, (mid + 1 > i) ? mid + 1 : i, j, 2 * idx + 2);
        
    //     return sum;
    // }

    // static void constructNode(int arr[], int left, int right, int tree[], int n) {
    //     if(left == right) tree[n] = arr[left];
    //     else {
    //         int mid = (left + right) / 2;
    //         constructNode(arr, left, mid, tree, 2 * n + 1);
    //         constructNode(arr, mid + 1, right, tree, 2 * n + 2);

    //         tree[n] = tree[2 * n + 1] + tree[2 * n + 2];
    //     }
    // }

    // static int[] constructSegmentTree(int arr[]) {
    //     int tree[] = new int[4 * arr.length];
    //     constructNode(arr, 0, arr.length - 1, tree, 0);
    //     return tree;
    // }

    // static int minArrJumpsSD(int arr[]) {
    //     int dp[] = new int[arr.length];
    //     Arrays.fill(dp, Integer.MAX_VALUE);
    //     dp[dp.length - 1] = 0;

    //     for(int i = arr.length - 2; i >= 0; i--) {
    //         for (int j = 1; j <= arr[i] && i + j < arr.length; j++) {
    //             dp[i] = Math.min(dp[i], 1 + dp[i + j]);
    //         }
    //     }
    //     printAnArray(dp);

    //     return dp[0];
    // }

    // static int minArrJumpsOpt(int arr[]) {
    //     int dp[] = new int[arr.length];
    //     boolean found[] = new boolean[arr.length];
    //     found[0] = true;

    //     for (int i = 0; i < arr.length - 1 && !found[arr.length - 1]; i++) {
    //         for(int j = 1; j <= arr[i] && i + j < arr.length; j++) {
    //             if(!found[i + j]) {
    //                 dp[i + j] = dp[i] + 1;
    //                 found[i + j] = true;
    //             }
    //         }
    //     }
    //     printAnArray(dp);

    //     return dp[dp.length - 1];
    // }

    // static int minArrJumpsTab(int arr[]) {
    //     int dp[][] = new int[arr.length][arr.length];

    //     for (int i = 0; i < dp.length - 1; i++) {
    //         for(int j = 1; j <= arr[i]; j++) {
    //             dp[i][j + i] = 1;
    //         }
    //     }
    //     printMat(dp);

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 0, k = i; k < dp.length; j++, k++) {
    //             if(dp[j][k] != 0) continue;
    //             int min = Integer.MAX_VALUE;
    //             for(int l = j + 1; l < k; l++) min = Math.min(dp[j][l] + dp[l][k], min);
    //             dp[j][k] = min;
    //         }
    //     }
    //     printMat(dp);

    //     return dp[0][arr.length - 1];
    // }

    // static int minArrJumpsMemo(int arr[], int i, int j, int dp[][]) {
    //     if(j == i) return 0;
    //     if(j - i <= arr[i]) return dp[i][j] = 1;
    //     if(dp[i][j] != 0) return dp[i][j];

    //     int min = Integer.MAX_VALUE;
    //     for (int k = i + 1; k < j; k++) {
    //         min = Math.min(min, minArrJumpsMemo(arr, i, k, dp) + minArrJumpsMemo(arr, k, j, dp));
    //     }

    //     return dp[i][j] = min;
    // }

    // static int minArrJumps(int arr[], int i, int j) {
    //     if(j == i) return 0;
    //     if(j - i <= arr[i]) return 1;

    //     int min = Integer.MAX_VALUE;
    //     for (int k = i + 1; k < j; k++) {
    //         min = Math.min(min, minArrJumps(arr, i, k) + minArrJumps(arr, k, j));
    //     }

    //     return min;
    // }
    
    // static int minArrJumps(int arr[], int n) {
    //     if(n >= arr.length - 1) return 0;

    //     int min = Integer.MAX_VALUE;
    //     for (int i = 1; i <= arr[n] && n + i < arr.length; i++) {
    //         min = Math.min(min, 1 + minArrJumps(arr, n  + i));
    //     }

    //     return min;
    // }

    // static int minPartition(int arr[]) {
    //     int sum = 0, halfSum = 0;
    //     for (int i = 0; i < arr.length; i++) sum += arr[i];
    //     halfSum = sum / 2;

    //     int dp[][] = new int[arr.length + 1][halfSum + 1];

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(arr[i - 1] <= j) dp[i][j] = Math.max(dp[i - 1][j], arr[i - 1] + dp[i - 1][j - arr[i - 1]]);
    //             else dp[i][j] = dp[i - 1][j];
    //         }
    //     }

    //     return sum - dp[arr.length][halfSum] - halfSum;
    // }

    // static int minPartition(int arr[], int n) {
    //     if(n == arr.length) return 0;

    //     int min = minPartition(arr, n + 1);
    //     return Math.abs(Math.min(arr[n] + min, -arr[n] + min));
    // }

    // static int mcmTab(int arr[]) {
    //     int dp[][] = new int[arr.length][arr.length];
    //     for(int i = 0; i < dp.length; i++) Arrays.fill(dp[i], Integer.MAX_VALUE);
    //     for(int i = 0; i < dp.length; i++) dp[i][i] = 0;

    //     for (int i = 1; i < arr.length; i++) {
    //         for (int j = 1, k = i + 1; k < arr.length; j++, k++) {
    //             for(int l = j; l < k; l++) {
    //                 dp[j][k] = Math.min(dp[j][k], dp[j][l] + dp[l + 1][k] + arr[j - 1] * arr[l] * arr[k]);
    //             }
    //         }
    //     }
    //     printMat(dp);

    //     return dp[1][arr.length - 1];
    // }

    // static int mcmMemo(int arr[], int i, int j, int dp[][]) {
    //     if(i == j) return 0;
    //     if(dp[i][j] != 0) return dp[i][j];

    //     int min = Integer.MAX_VALUE;
    //     for (int k = i; k < j; k++) {
    //         min = Math.min(min, mcmMemo(arr, i, k, dp) + mcmMemo(arr, k + 1, j, dp) + arr[i - 1] * arr[k] * arr[j]);
    //     }

    //     return dp[i][j] = min;
    // }

    // static int mcm(int arr[], int i, int j) {
    //     if(i == j) return 0;

    //     int min = Integer.MAX_VALUE;
    //     for (int k = i; k < j; k++) {
    //         min = Math.min(min, mcm(arr, i, k) + mcm(arr, k + 1, j) + arr[i - 1] * arr[k] * arr[j]);
    //     }

    //     return min;
    // }
    
    // static int MCM(int arr[], int i, int j) {
    //     if(i == j) return 0;
        
    //     int min = Integer.MAX_VALUE;
    //     for (int k = i; k < j; k++) {
    //         min = Math.min(MCM(arr, i, k) + MCM(arr, k + 1, j) + arr[i - 1] * arr[k] * arr[j], min);
    //     }

    //     return min;
    // }

    // static int mountainRanges(int n) {
    //     int dp[] = new int[n + 1];
    //     dp[0] = dp[1] = 1;

    //     for (int i = 2; i < dp.length; i++) {
    //         for (int j = 0; j < i; j++) {
    //             dp[i] += dp[j] * dp[i - j - 1];
    //         }
    //     }

    //     return dp[n];
    // }

    // static int countBST(int n) {
    //     int dp[] = new int[n + 1];
    //     dp[0] = dp[1] = 1;

    //     for (int i = 2; i < dp.length; i++) {
    //         for (int j = 0; j < i; j++) {
    //             dp[i] += dp[j] * dp[i - j - 1];
    //         }
    //     }

    //     return dp[n];
    // }

    // static int catalanNumberTab(int n) {
    //     int dp[] = new int[n + 1];
    //     dp[0] = dp[1] = 1;

    //     for (int i = 2; i < dp.length; i++) {
    //         for (int j = 0; j < i; j++) {
    //             dp[i] += dp[j] * dp[i - j - 1];
    //         }
    //     }

    //     return dp[n];
    // }

    // static int catalanNumberMemo(int n, int dp[]) {
    //     if(n == 0 || n == 1) return 1;
    //     if(dp[n] != 0) return dp[n];

    //     int sum = 0;
    //     for (int i = 0; i < n; i++) {
    //         sum += catalanNumberMemo(i, dp) * catalanNumberMemo(n - i - 1, dp);
    //     }

    //     return dp[n] = sum;
    // }

    // static int catalanNumber(int n) {
    //     if(n == 0 || n == 1) return 1;

    //     int sum = 0;
    //     for (int i = 0; i < n; i++) {
    //         sum += catalanNumber(i) * catalanNumber(n - i - 1);
    //     }

    //     return sum;
    // }

    // static boolean wildcardMatching(String text, String pattern) {
    //     boolean dp[][] = new boolean[text.length() + 1][pattern.length() + 1];
    //     dp[0][0] = true;
    //     for (int i = 1; i < dp[0].length; i++) {
    //         if(pattern.charAt(i - 1) != '*') break;
    //         dp[0][i] = true;
    //     }

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(text.charAt(i - 1) == pattern.charAt(j - 1) || pattern.charAt(j - 1) == '?') dp[i][j] = dp[i - 1][j - 1];
    //             else if(pattern.charAt(j - 1) == '*') dp[i][j] = dp[i - 1][j] || dp[i][j - 1];
    //         }
    //     }

    //     return dp[text.length()][pattern.length()];
    // }

    // static String compressPattern(String pattern) {
    //     int n = pattern.length();
    //     String newPatt = "";
    //     for (int i = 0; i < n; i++) {
    //         if(newPatt.length() > 0 && newPatt.charAt(newPatt.length() - 1) == '*' && pattern.charAt(i) == '*') continue;
    //         else newPatt += pattern.charAt(i);
    //     }
    //     return newPatt;
    // }

    // static boolean wildcardMatching(String text, String pattern) {
    //     String newPatt = compressPattern(pattern);
    //     int dp[][] = new int[newPatt.length() + 1][text.length() + 1];
    //     char dir[][] = new char[newPatt.length() + 1][text.length() + 1];

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if (newPatt.charAt(i - 1) == text.charAt(j - 1) || newPatt.charAt(i - 1) == '?') {
    //                 dp[i][j] = 1 + dp[i - 1][j - 1];
    //                 dir[i][j] = newPatt.charAt(i - 1);
    //             } else {
    //                 if(dp[i - 1][j] <= dp[i][j - 1]) {
    //                     dp[i][j] = dp[i][j - 1];
    //                     dir[i][j] = '<';
    //                 } else {
    //                     dp[i][j] = dp[i - 1][j];
    //                     dir[i][j] = '^';
    //                 }
    //             }
    //         }
    //     }

    //     int i = newPatt.length(), j = text.length();
    //     String str = "";
    //     while (i >= 0 && j >= 0) {
    //         if(i == 0 || dir[i][j] == '<') {
    //             str = '*' + str;
    //             j--;
    //         }
    //         else if(j == 0 || dir[i][j] == '^') {
    //             str = '*' + str;
    //             i--;
    //         }
    //         else {
    //             str = dir[i--][j--] + str;
    //         }
    //     }

    //     return newPatt.equals(compressPattern(str));
    // }

    // static int stringConversion(String str1, String str2) {
    //     int dp[][] = new int[str1.length() + 1][str2.length() + 1];

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(str1.charAt(i - 1) == str2.charAt(j - 1)) dp[i][j] = 1 + dp[i - 1][j - 1];
    //             else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
    //         }
    //     }

    //     return str1.length() - 2 * dp[str1.length()][str2.length()] + str2.length();
    // }

    // static int stringConversion(String str1, String str2) {
    //     int dp[][] = new int[str1.length() + 1][str2.length() + 1];

    //     for (int i = 1; i < dp.length; i++) dp[i][0] = i;
    //     for (int i = 1; i < dp[0].length; i++) dp[0][i] = i;

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(str1.charAt(i - 1) == str2.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1];
    //             else dp[i][j] = 1 + Math.min(dp[i - 1][j], dp[i][j - 1]);
    //         }
    //     }

    //     return dp[str1.length()][str2.length()];
    // }

    // static int editDistance(String word1, String word2) {
    //     int dp[][] = new int[word1.length() + 1][word2.length() + 1];

    //     for(int i = 1; i < dp.length; i++) dp[i][0] = i;
    //     for(int i = 1; i < dp[0].length; i++) dp[0][i] = i;

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(word1.charAt(i - 1) == word2.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1];
    //             else dp[i][j] = 1 + Math.min(Math.min(dp[i - 1][j], dp[i][j - 1]), dp[i - 1][j - 1]);
    //         }
    //     }
    //     printMat(dp);

    //     return dp[word1.length()][word2.length()];
    // }

    // static int editDistance(String word1, String word2) {
    //     int dp[][] = new int[word1.length() + 1][word2.length() + 1];
    //     char dir[][] = new char[word1.length() + 1][word2.length() + 1];

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(word1.charAt(i - 1) == word2.charAt(j - 1)) {
    //                 dp[i][j] = 1 + dp[i - 1][j - 1];
    //                 dir[i][j] = 'd';
    //             } else {
    //                 dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
    //                 dir[i][j] = dp[i - 1][j] >= dp[i][j - 1] ? 'u' : 'l';
    //             }
    //         }
    //     }
    //     printMat(dir);

    //     String word = "";
    //     int i = word1.length(), j = word2.length(), prevI = word1.length() + 1, prevJ = word2.length(), ans = 0;
    //     while (dp[i][j] > 0) {
    //         if(dir[i][j] == 'd') {
    //             word = word1.charAt(i - 1) + word;
    //             ans += Math.max(prevI - i - 1, prevJ - j - 1);
    //             prevI = i;
    //             prevJ = j;
    //             i--; j--;
    //         }
    //         else if(dir[i][j] == 'l') j--;
    //         else i--;
    //     }
    //     ans += Math.max(prevI - 1, prevJ - 1);
    //     System.out.println(word);
    //     return ans;
    // }

    // static int longestIncreasingSubseq(int arr[]) {
    //     int sorted[] = arr.clone(), dp[][] = new int[arr.length + 1][arr.length + 1];
    //     Arrays.sort(sorted);

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(arr[i - 1] == sorted[j - 1]) dp[i][j] = 1 + dp[i - 1][j - 1];
    //             else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
    //         }
    //     }
    //     printMat(dp);

    //     return dp[arr.length][arr.length];
    // }

    // static int longestIncreasingSubseq(int arr[]) {
    //     int dp[][] = new int[arr.length + 1][arr.length + 1];
    //     for (int i = 0; i < dp.length; i++) dp[i][0] = dp[0][i] = 1;

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(arr[i - 1] < arr[j - 1]) dp[i][j] = 1 +  dp[i - 1][j - 1];
    //             else dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
    //         }
    //     }

    //     return dp[arr.length][arr.length];
    // }

    // static int longestCommonSubstr(String s1, String s2) {
    //     int dp[][] = new int[s1.length() + 1][s2.length() + 1], max = 0;

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             dp[i][j] = (s1.charAt(i - 1) == s2.charAt(j - 1)) ? 1 + dp[i - 1][j - 1] : 0;
    //             max = Math.max(max, dp[i][j]);
    //         }
    //     }
    //     printMat(dp);

    //     return max;
    // }

    // static int lcsTab(String str1, String str2) {
    //     int dp[][] = new int[str1.length() + 1][str2.length() + 1];

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(str1.charAt(i - 1) == str2.charAt(j - 1)) dp[i][j] = 1 + dp[i - 1][j - 1];
    //             else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
    //         }
    //     }

    //     return dp[str1.length()][str2.length()];
    // }

    // static int lcsMemo(String str1, String str2, int i, int j, int dp[][]) {
    //     if(i == 0 || j == 0) return 0;

    //     if(dp[i][j] != 0) return dp[i][j];

    //     if(str1.charAt(i - 1) == str2.charAt(j - 1)) return dp[i][j] = 1 + lcsMemo(str1, str2, i - 1, j - 1, dp);

    //     return dp[i][j] = Math.max(lcsMemo(str1, str2, i - 1, j, dp), lcsMemo(str1, str2, i, j - 1, dp));
    // }

    // static int lcs(String str1, String str2, int i, int j) {
    //     if(i == 0 || j == 0) return 0;

    //     if(str1.charAt(i - 1) == str2.charAt(j - 1)) return 1 + lcs(str1, str2, i - 1, j - 1);

    //     return Math.max(lcs(str1, str2, i - 1, j), lcs(str1, str2, i, j - 1));
    // }

    // static int rodCuttingTab(int len[], int price[], int rodLen) {
    //     int dp[][] = new int[len.length + 1][rodLen + 1];

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(len[i - 1] <= j) dp[i][j] = Math.max(price[i - 1] + dp[i][j - len[i - 1]], dp[i - 1][j]);
    //             else dp[i][j] = dp[i - 1][j];
    //         }
    //     }
    //     printMat(dp);

    //     return dp[len.length][rodLen];
    // }

    // static int rodCuttingMemo(int len[], int price[], int rodLen, int n, int dp[][]) {
    //     if(rodLen == 0 || n == 0) return 0;

    //     if(dp[n][rodLen] != 0) return dp[n][rodLen];

    //     if(len[n - 1] <= rodLen) return dp[n][rodLen] = Math.max(price[n - 1] + rodCuttingMemo(len, price, rodLen - len[n - 1], n, dp), rodCuttingMemo(len, price, rodLen, n - 1, dp));
    //     else return dp[n][rodLen] = rodCuttingMemo(len, price, rodLen, n - 1, dp);
    // }

    // static int rodCutting(int len[], int price[], int rodLen, int n) {
    //     if(rodLen == 0 || n == 0) return 0;

    //     if(len[n - 1] <= rodLen) return Math.max(price[n - 1] + rodCutting(len, price, rodLen - len[n - 1], n), rodCutting(len, price, rodLen, n - 1));
    //     else return rodCutting(len, price, rodLen, n - 1);
    // }

    // static int coinChangeTab(int coins[], int sum) {
    //     int dp[][] = new int[coins.length + 1][sum + 1];

    //     for (int i = 0; i < dp.length; i++) dp[i][0] = 1;

    //     for(int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(coins[i - 1] <= j) dp[i][j] = dp[i][j - coins[i - 1]] + dp[i - 1][j];
    //             else dp[i][j] = dp[i - 1][j];
    //         }
    //     }

    //     return dp[coins.length][sum];
    // }

    // static int coinChangeMemo(int coins[], int sum, int idx, int dp[][]) {
    //     if(sum == 0) return 1;
    //     if(idx == 0) return 0;

    //     if(dp[idx][sum] != 0) return dp[idx][sum];

    //     if(coins[idx - 1] <= sum) return dp[idx][sum] = coinChangeMemo(coins, sum - coins[idx - 1], idx, dp) + coinChangeMemo(coins, sum, idx - 1, dp);
    //     else return dp[idx][sum] = coinChangeMemo(coins, sum, idx - 1, dp);
    // }

    // static int coinChange(int coins[], int sum, int idx) {
    //     if(sum == 0) return 1;
    //     if(idx == 0) return 0;

    //     if(coins[idx - 1] <= sum) return coinChange(coins, sum - coins[idx - 1], idx) + coinChange(coins, sum, idx - 1);
    //     else return coinChange(coins, sum, idx - 1);
    // }

    // static int unboundedKnapsackTab(int val[], int wt[], int W) {
    //     int dp[][] = new int[val.length + 1][W + 1];

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(wt[i - 1] <= j) {
    //                 dp[i][j] = Math.max(dp[i - 1][j], val[i - 1] + dp[i][j - wt[i - 1]]);
    //             } else {
    //                 dp[i][j] = dp[i - 1][j];
    //             }
    //         }
    //     }
    //     printMat(dp);

    //     return dp[val.length][W];
    // }

    // static int unboundedKnapsack(int val[], int wt[], int W) {
    //     if(W == 0) return 0;

    //     int max = 0;
    //     for (int i = 0; i < wt.length; i++) {
    //         if(wt[i] <= W) max = Math.max(max, val[i] + unboundedKnapsack(val, wt, W - wt[i]));
    //     }

    //     return max;
    // }

    // static int targetSumTab(int nums[], int target) {
    //     int dp[][] = new int[nums.length + 1][target + 1];

    //     for (int i = 0; i < dp.length; i++) dp[i][0] = 1;

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(nums[i - 1] <= j) dp[i][j] = dp[i - 1][j - nums[i - 1]] + dp[i - 1][j];
    //             else dp[i][j] = dp[i - 1][j];
    //         }
    //     }
    //     printMat(dp);

    //     return dp[nums.length][target];
    // }

    // static int targetSumMemo(int nums[], int target, int idx, int dp[][]) {
    //     if(target == 0) return 1;
    //     if(idx == 0) return 0;

    //     if(dp[idx][target] != 0) return dp[idx][target];

    //     if(nums[idx - 1] <= target) return dp[idx][target] = targetSumMemo(nums, target - nums[idx - 1], idx - 1, dp) + targetSumMemo(nums, target, idx - 1, dp);
    //     else return dp[idx][target] = targetSum(nums, target, idx - 1);
    // }

    // static int targetSum(int nums[], int target, int idx) {
    //     if(target == 0) return 1;
    //     if(idx == 0) return 0;

    //     if(nums[idx - 1] <= target) return targetSum(nums, target - nums[idx - 1], idx - 1) + targetSum(nums, target, idx - 1);
    //     else return targetSum(nums, target, idx - 1);
    // }

    // static int knapsack_0_1_tab(int val[], int wt[], int W) {
    //     int dp[][] = new int[val.length + 1][W + 1];

    //     for (int i = 1; i < dp.length; i++) {
    //         for (int j = 1; j < dp[i].length; j++) {
    //             if(wt[i - 1] <= j) dp[i][j] = Math.max(dp[i - 1][j - wt[i - 1]] + val[i - 1], dp[i - 1][j]);
    //             else dp[i][j] = dp[i - 1][j];
    //         }
    //     }
    //     printMat(dp);

    //     return dp[val.length][W];
    // }

    // static int knapsack_0_1_memo(int val[], int wt[], int W, int n, int dp[][]) {
    //     if(W == 0 || n == 0) return dp[n][W] = 0;

    //     if(dp[n][W] != 0) return dp[n][W];

    //     if (wt[n - 1] <= W) {
    //         return dp[n][W] = Math.max(val[n - 1] + knapsack_0_1_memo(val, wt, W - wt[n - 1], n - 1, dp), knapsack_0_1_memo(val, wt, W, n - 1, dp));
    //     } else {
    //         return dp[n][W] = knapsack_0_1_memo(val, wt, W, n - 1, dp);
    //     }
    // }

    // static int knapsack_0_1(int val[], int wt[], int W, int n) {
    //     if(W == 0 || n == 0) return 0;

    //     if(wt[n - 1] <= W) {
    //         int included = val[n - 1] + knapsack_0_1(val, wt, W - wt[n - 1], n - 1);
    //         int excluded = knapsack_0_1(val, wt, W, n - 1);
    //         return Math.max(included, excluded);
    //     } else {
    //         return knapsack_0_1(val, wt, W, n - 1);
    //     }
    // }

    // static int knapsack_0_1(int val[], int wt[], int W, boolean taken[]) {
    //     if(W == 0) return 0;
    //     int max = 0;
    //     for (int i = 0; i < wt.length; i++) {
    //         if(wt[i] <= W && !taken[i]) {
    //             taken[i] = true;
    //             int sum = val[i] + knapsack_0_1(val, wt, W - wt[i], taken);
    //             max = Math.max(max, sum);
    //             taken[i] = false;
    //         }
    //     }

    //     return max;
    // }

    // static int climbingStairsTab(int n) {
    //     int dp[] = new int[n];
    //     dp[0] = 1;
    //     dp[1] = 2;

    //     for (int i = 2; i < dp.length; i++) dp[i] = dp[i - 1] + dp[i - 2];

    //     return dp[n - 1];
    // }

    // static int climbingStairsMemo(int n, int dp[]) {
    //     n--;
    //     if(n == 0 || n == 1) return dp[n] = n + 1;
    //     return dp[n] == 0 ? climbingStairsMemo(n, dp) + climbingStairsMemo(n - 1, dp) : dp[n - 1] + dp[n - 2];
    // }

    // static int climbingStairs(int n) {
    //     if(n == 0) return 1;
    //     if(n < 0) return 0;

    //     return climbingStairs(n - 1) + climbingStairs(n - 2);
    // }

    // static int fibTab(int n) {
    //     int f[] = new int[n + 1];
    //     f[0] = 0;
    //     f[1] = 1;

    //     for (int i = 2; i < f.length; i++) f[i] = f[i - 1] + f[i - 2];

    //     return f[n];
    // }

    // static int fibMemo(int n, int f[]) {
    //     if(n == 0 || n == 1) return f[n] = n;
    //     return f[n] = f[n] == 0 ? fibMemo(n - 1, f) + fibMemo(n - 2, f) : f[n];
    // }

    // static void articulationPointInGraph(ArrayList<Edge> graph[], boolean visited[], int dTime[], int lowTime[], int curr, int prev, int time) {
    //     if (!visited[curr]) {
    //         visited[curr] = true;
    //         lowTime[curr] = dTime[curr] = ++time;
    //         int children = 0;

    //         for (Edge edge : graph[curr]) {
    //             if(edge.dest == prev) continue;
    //             if (visited[edge.dest]) lowTime[curr] = Math.min(lowTime[curr], dTime[edge.dest]);
    //             else {
    //                 articulationPointInGraph(graph, visited, dTime, lowTime, edge.dest, curr, time);

    //                 lowTime[curr] = Math.min(lowTime[curr], lowTime[edge.dest]);

    //                 if(prev != -1 && dTime[curr] <= lowTime[edge.dest]) System.out.println(curr);
    //                 children++;
    //             }
    //         }

    //         if(prev == -1 && children > 1) System.out.println(curr);
    //     }
    // }

    // static void bridgeInGraph(ArrayList<Edge> graph[], boolean visited[], int dTime[], int lowTime[], int curr, int prev, int time) {
    //     if (!visited[curr]) {
    //         visited[curr] = true;
    //         dTime[curr] = lowTime[curr] = ++time;

    //         for (Edge edge : graph[curr]) {
    //             if(edge.dest == prev) continue;
    //             if (!visited[edge.dest]) {
    //                 bridgeInGraph(graph, visited, dTime, lowTime, edge.dest, curr, time);

    //                 lowTime[curr] = Math.min(lowTime[curr], lowTime[edge.dest]);
    //                 if(dTime[curr] < lowTime[edge.dest]) System.out.println(edge.src + " " + edge.dest);
    //             } else {
    //                 lowTime[curr] = Math.min(lowTime[curr], dTime[edge.dest]);
    //             }
    //         }
    //     }
    // }

    // static void kosarajuAlgo(ArrayList<Edge> graph[]) {
    //     Stack<Integer> stack = topologicalSort(graph);

    //     ArrayList<Edge> transpose[] = transposeGraph(graph);

    //     boolean visited[] = new boolean[transpose.length];

    //     while (!stack.isEmpty()) {
    //         int temp = stack.pop();
    //         if(!visited[temp]) {
    //             dFSUtil(transpose, temp, visited);
    //             System.out.println();
    //         }
    //     }
    // }

    // static void dFSUtil(ArrayList<Edge> graph[], int src, boolean visited[]) {
    //     if (!visited[src]) {
    //         visited[src] = true;
    //         System.out.print(src + " ");

    //         for (Edge edge : graph[src]) {
    //             if(!visited[edge.dest]) dFSUtil(graph, edge.dest, visited);
    //         }
    //     }
    // }

    // @SuppressWarnings("unchecked")
    // static ArrayList<Edge>[] transposeGraph(ArrayList<Edge> graph[]) {
    //     ArrayList<Edge> transpose[] = new ArrayList[graph.length];
    //     for (int i = 0; i < transpose.length; i++) transpose[i] = new ArrayList<>();

    //     for (int i = 0; i < graph.length; i++) {
    //         for (Edge edge : graph[i]) {
    //             transpose[edge.dest].add(new Edge(edge.dest, edge.src, 1));
    //         }
    //     }

    //     return transpose;
    // }

    // static Stack<Integer> topologicalSort(ArrayList<Edge> graph[]) {
    //     boolean visited[] = new boolean[graph.length];
    //     Stack<Integer> stack = new Stack<>();

    //     for (int i = 0; i < graph.length; i++) {
    //         if(!visited[i]) topologicalSortUtil(graph, i, visited, stack);
    //     }

    //     return stack;
    // }

    // static void topologicalSortUtil(ArrayList<Edge> graph[], int src, boolean visited[], Stack<Integer> stack) {
    //     if (!visited[src]) {
    //         visited[src] = true;

    //         for (Edge edge : graph[src]) {
    //             if(!visited[edge.dest]) topologicalSortUtil(graph, edge.dest, visited, stack);
    //         }

    //         stack.push(src);
    //     }
    // }

    // static class Pixel {
    //     int row, col;
    //     Pixel(int row, int col) {
    //         this.row = row;
    //         this.col = col;
    //     }
    // }

    // static void floodFillAlgo(int image[][], int sr, int sc, int color, int prev) {
    //     if(sr >= 0 && sr < image.length && sc >= 0 && sc < image[sr].length && image[sr][sc] == prev) {
    //         image[sr][sc] = color;
    //         floodFillAlgo(image, sr + 1, sc, color, prev);
    //         floodFillAlgo(image, sr - 1, sc, color, prev);
    //         floodFillAlgo(image, sr, sc + 1, color, prev);
    //         floodFillAlgo(image, sr, sc - 1, color, prev);
    //     }
    // }

    // static void floodFillAlgo(int image[][], int sr, int sc, int color) {
    //     Queue<Pixel> q = new LinkedList<>();
    //     q.add(new Pixel(sr, sc));
    //     int prevColor = image[sr][sc];

    //     while (!q.isEmpty()) {
    //         Pixel temp = q.remove();
            
    //         if (image[temp.row][temp.col] == prevColor) {
    //             image[temp.row][temp.col] = color;
    //             if (temp.row + 1 < image.length && image[temp.row + 1][temp.col] == prevColor) q.add(new Pixel(temp.row + 1, temp.col));
    //             if (temp.row - 1 >= 0 && image[temp.row - 1][temp.col] == prevColor) q.add(new Pixel(temp.row - 1, temp.col));
    //             if (temp.col + 1 < image[temp.row].length && image[temp.row][temp.col + 1] == prevColor) q.add(new Pixel(temp.row, temp.col + 1));
    //             if (temp.col - 1 >= 0 && image[temp.row][temp.col - 1] == prevColor) q.add(new Pixel(temp.row, temp.col - 1));
    //         }
    //     }
    // }

    // static int kruskalAlgo(ArrayList<Edge> graph, int V) {
    //     PriorityQueue<Edge> pQ = new PriorityQueue<>(Comparator.comparing(o -> o.wt));
    //     ArrayList<Edge> mst = new ArrayList<>();

    //     for (Edge edge : graph) {
    //         pQ.add(edge);
    //     }

    //     int parent[] = new int[V], rank[] = new int[V], cost = 0;
    //     for (int i = 0; i < parent.length; i++) parent[i] = i;

    //     while (!pQ.isEmpty()) {
    //         Edge temp = pQ.remove();
    //         int parentI = find(parent, temp.src), parentJ = find(parent, temp.dest);

    //         if (parentI == parentJ) continue;

    //         union(parent, rank, parentI, parentJ);
    //         cost += temp.wt;
    //         mst.add(temp);
    //     }

    //     for (Edge edge : mst) {
    //         edge.about();
    //     }

    //     return cost;
    // }

    // static void disjointSet(int V) {
    //     int parent[] = new int[V], rank[] = new int[V];

    //     for (int i = 0; i < parent.length; i++) parent[i] = i;

    //     union(parent, rank, 1, 3);
    //     printAnArray(parent);
    //     printAnArray(rank);

    //     System.out.println(find(parent, 3));

    //     union(parent, rank, 2, 4);
    //     printAnArray(parent);
    //     printAnArray(rank);

    //     union(parent, rank, 3, 6);
    //     printAnArray(parent);
    //     printAnArray(rank);

    //     union(parent, rank, 1, 4);
    //     printAnArray(parent);
    //     printAnArray(rank);

    //     System.out.println(find(parent, 3));

    //     union(parent, rank, 1, 5);
    //     printAnArray(parent);
    //     printAnArray(rank);
    // }

    // static int find(int parent[], int ele) {
    //     if(parent[ele] == ele) return ele;
    //     return parent[ele] = find(parent, parent[ele]);
    // }

    // static void union(int parent[], int rank[], int i, int j) {
    //     int parentI = find(parent, i), parentJ = find(parent, j);

    //     if (rank[parentI] == rank[parentJ]) {
    //         rank[parentI]++;
    //         parent[parentJ] = parentI;
    //     } else {
    //         int temp = rank[parentI] > rank[parentJ] ? parent[parentI] : parent[parentJ];
    //         parent[parentI] = parent[parentJ] = temp;
    //     }
    // }

    // static class Pair {
    //     int v, cost;

    //     Pair(int v, int cost) {
    //         this.v = v;
    //         this.cost = cost;
    //     }
    // }

    // static int connectingCities(int cities[][]) {
    //     PriorityQueue<Pair> pQ = new PriorityQueue<>(Comparator.comparing(o -> o.cost));
    //     boolean visited[] = new boolean[cities.length];
    //     pQ.add(new Pair(0, 0));
    //     int cost = 0;

    //     while (!pQ.isEmpty()) {
    //         Pair temp = pQ.remove();

    //         if (!visited[temp.v]) {
    //             visited[temp.v] = true;
    //             cost += temp.cost;

    //             for (int i = 0; i < cities[temp.v].length; i++) {
    //                 if (!visited[i] && cities[temp.v][i] != 0) {
    //                     pQ.add(new Pair(i, cities[temp.v][i]));
    //                 }
    //             }
    //         }
    //     }

    //     return cost;
    // }

    // @SuppressWarnings("unchecked")
    // static int minCostOfConnectingAllCities(int cities[][]) {
    //     ArrayList<Edge> graph[] = new ArrayList[cities.length];

    //     for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

    //     for (int i = 0; i < cities.length; i++) {
    //         for (int j = 0; j < cities[i].length; j++) {
    //             if(cities[i][j] != 0) graph[i].add(new Edge(i, j, cities[i][j]));
    //         }
    //     }

    //     boolean visited[] = new boolean[graph.length];
    //     PriorityQueue<Pair> pQ = new PriorityQueue<>(Comparator.comparing(o -> o.cost));
    //     pQ.add(new Pair(0, 0));
    //     int cost = 0;

    //     while (!pQ.isEmpty()) {
    //         Pair temp = pQ.remove();

    //         if (!visited[temp.v]) {
    //             visited[temp.v] = true;
    //             cost += temp.cost;

    //             for (Edge edge : graph[temp.v]) {
    //                 if(!visited[edge.dest]) pQ.add(new Pair(edge.dest, edge.wt));
    //             }
    //         }
    //     }

    //     return cost;
    // }

    // static class Info implements Comparable<Info> {
    //     int v, cost, stops;

    //     Info(int v, int cost, int stops) {
    //         this.v = v;
    //         this.cost = cost;
    //         this.stops = stops;
    //     }

    //     public int compareTo(Info i) {
    //         return this.stops - i.stops != 0 ? this.stops - i.stops : this.cost - i.cost;
    //     }
    // }

    // @SuppressWarnings("unchecked")
    // static int cheapestFlightsWithinKStops(int V, Edge flights[], int src, int dest, int k) {
    //     ArrayList<Edge> graph[] = new ArrayList[V];
    //     for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

    //     for (Edge edge : flights) {
    //         graph[edge.src].add(edge);
    //     }

    //     Queue<Info> q = new LinkedList<>();
    //     int cost[] = new int[V];

    //     for (int i = 0; i < cost.length; i++) cost[i] = Integer.MAX_VALUE;

    //     cost[src] = 0;
    //     q.add(new Info(src, 0, 0));

    //     while (!q.isEmpty()) {
    //         Info temp = q.remove();
            
    //         if (temp.stops > k) break;
            
    //         for (Edge edge : graph[temp.v]) {
    //             if(temp.cost + edge.wt < cost[edge.dest]) {
    //                 cost[edge.dest] = temp.cost + edge.wt;
    //                 q.add(new Info(edge.dest, cost[edge.dest], temp.stops + 1));
    //             }
    //         }
    //     }

    //     return cost[dest] == Integer.MAX_VALUE ? -1 : cost[dest];
    // }

    // @SuppressWarnings("unchecked")
    // static int cheapestFlightsWithinKStops(int V, Edge flights[], int src, int dest, int k) {
    //     ArrayList<Edge> graph[] = new ArrayList[V];
    //     for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();
        
    //     for (Edge edge : flights) {
    //         graph[edge.src].add(edge);
    //     }
        
    //     int cost[] = new int[V];
    //     for (int i = 0; i < cost.length; i++) cost[i] = Integer.MAX_VALUE;

    //     boolean visited[] = new boolean[graph.length];
    //     PriorityQueue<Info> pQ = new PriorityQueue<>();

    //     cost[src] = 0;
    //     pQ.add(new Info(src, 0, 0));

    //     while (!pQ.isEmpty()) {
    //         Info temp = pQ.remove();

    //         if(temp.stops > k) break;
    //         if (!visited[temp.v]) {
    //             visited[temp.v] = true;

    //             for (Edge edge : graph[temp.v]) {
    //                 if(cost[temp.v] + edge.wt < cost[edge.dest]) {
    //                     cost[edge.dest] = cost[temp.v] + edge.wt;
    //                     pQ.add(new Info(edge.dest, cost[edge.dest], temp.stops + 1));
    //                 }
    //             }
    //         }
    //     }
        
    //     return cost[dest] == Integer.MAX_VALUE ? -1 : cost[dest];
    // }

    // static class Pair implements Comparable<Pair> {
    //     int v, cost;

    //     Pair(int v, int cost) {
    //         this.v = v;
    //         this.cost = cost;
    //     }

    //     @Override
    //     public int compareTo(Pair p) {
    //         return this.cost - p.cost;
    //     }
    // }

    // static int primsAlgo(ArrayList<Edge> graph[]) {
    //     ArrayList<Pair> mst = new ArrayList<>();
    //     boolean visited[] = new boolean[graph.length];
    //     PriorityQueue<Pair> pQ = new PriorityQueue<>();
    //     int cost = 0;

    //     pQ.add(new Pair(0, 0));

    //     while (!pQ.isEmpty()) {
    //         Pair temp = pQ.remove();
    //         if (!visited[temp.v]) {
    //             visited[temp.v] = true;
    //             mst.add(temp);
    //             cost += temp.cost;

    //             for (Edge edge : graph[temp.v]) {
    //                 if(!visited[edge.dest]) pQ.add(new Pair(edge.dest, edge.wt));
    //             }
    //         }
    //     }

    //     for (Pair pair : mst) {
    //         System.out.print(pair.v + " ");
    //     }
    //     System.out.println();

    //     return cost;
    // }

    // static ArrayList<Edge> primsAlgo(ArrayList<Edge> graph[]) {
    //     boolean visited[] = new boolean[graph.length];
    //     ArrayList<Edge> mst = new ArrayList<>();
    //     PriorityQueue<Edge> pQ = new PriorityQueue<>(Comparator.comparing(o -> o.wt));

    //     int temp = 0;
    //     for (int i = 0; i < graph.length - 1; i++) {
    //         visited[temp] = true;
    //         for (Edge edge : graph[temp]) {
    //             if(!visited[edge.dest]) pQ.add(edge);
    //         }

    //         while (visited[pQ.peek().dest]) pQ.remove();

    //         mst.add(pQ.peek());
    //         temp = pQ.remove().dest;
    //     }

    //     return mst;
    // }

    // static ArrayList<Edge> mst(ArrayList<Edge> graph, int V) {
    //     ArrayList<Edge> mst = new ArrayList<>();
    //     PriorityQueue<Edge> pQ = new PriorityQueue<>(Comparator.comparing(o -> o.wt));
    //     boolean visited[] = new boolean[V];

    //     for (Edge edge : graph) {
    //         pQ.add(edge);
    //     }

    //     while (!pQ.isEmpty()) {
    //         Edge temp = pQ.remove();

    //         if (!(visited[temp.src] && visited[temp.dest])) {
    //             mst.add(temp);
    //             visited[temp.src] = visited[temp.dest] = true;
    //         }
    //     }

    //     return mst;
    // }

    // static int[] bellmanFord(int V, ArrayList<Edge> graph, int src) {
    //     int dist[] = new int[V];
    //     for (int i = 0; i < V; i++) dist[i] = Integer.MAX_VALUE;

    //     dist[src] = 0;
    //     boolean flag = true;

    //     for (int i = 0; i < V - 1; i++) {
    //         for (Edge edge : graph) {
    //             if (dist[src] != Integer.MAX_VALUE && dist[edge.src] + edge.wt < dist[edge.dest]) {
    //                 dist[edge.dest] = dist[edge.src] + edge.wt;
    //                 flag = false;
    //             }
    //         }
    //         if(flag) break;
    //     }

    //     return dist;
    // }

    // static int[] bellmanFord(ArrayList<Edge> graph[], int src) {
    //     int dist[] = new int[graph.length];
    //     for (int i = 0; i < dist.length; i++) dist[i] = Integer.MAX_VALUE;
    //     dist[src] = 0;

    //     for (int i = 0; i < graph.length - 1; i++) {
    //         boolean flag = true;
    //         for (int j = 0; j < graph.length; j++) {
    //             for (Edge edge : graph[j]) {
    //                 if (dist[j] != Integer.MAX_VALUE && dist[j] + edge.wt < dist[edge.dest]) {
    //                     dist[edge.dest] = dist[j] + edge.wt;
    //                     flag = false;
    //                 }
    //             }
    //         }
    //         printAnArray(dist);
    //         if(flag) break;
    //     }

    //     return dist;
    // }

    // static int[] bellmanFordAlgo(ArrayList<Edge> graph[], int src) {
    //     boolean visited[] = new boolean[graph.length];
    //     int dist[] = new int[graph.length];
    //     Queue<Integer> q = new LinkedList<>();

    //     for (int i = 0; i < dist.length; i++) dist[i] = Integer.MAX_VALUE;

    //     q.add(src);
    //     dist[src] = 0;

    //     for (int i = 0; i < graph.length - 1; i++) {
    //         boolean flag = true;
    //         while (!q.isEmpty()) {
    //             int temp = q.remove();
                
    //             if(!visited[temp]) {
    //                 visited[temp] = true;

    //                 for (Edge edge : graph[temp]) {
    //                     if (dist[temp] + edge.wt < dist[edge.dest]) {
    //                         dist[edge.dest] = dist[temp] + edge.wt;
    //                         q.add(edge.dest);
    //                         flag = false;
    //                     }
    //                 }
    //             }
    //         }
    //         printAnArray(dist);
    //         if (flag) break;
    //         for (int j = 0; j < visited.length; j++) visited[j] = false;
    //     }

    //     return dist;
    // }

    // static class Pair {
    //     int node, wt;
        
    //     Pair(int node, int wt) {
    //         this.node = node;
    //         this.wt = wt;
    //     }
    // }

    // static int[] shortestPath(ArrayList<Edge> graph[], int src) {
    //     int path[] = new int[graph.length];
    //     for (int i = 0; i < path.length; i++) path[i] = Integer.MAX_VALUE;

    //     boolean visited[] = new boolean[graph.length];
    //     PriorityQueue<Pair> pQ = new PriorityQueue<>(Comparator.comparingDouble(o -> o.wt));

    //     pQ.add(new Pair(src, 0));
    //     path[src] = 0;

    //     while (!pQ.isEmpty()) {
    //         Pair temp = pQ.remove();
            
    //         if(!visited[temp.node]) {
    //             visited[temp.node] = true;
    //             for (Edge edge : graph[temp.node]) {
    //                 if (path[temp.node] + edge.wt < path[edge.dest]) {
    //                     path[edge.dest] = path[temp.node] + edge.wt;
    //                     pQ.add(new Pair(edge.dest, path[edge.dest]));
    //                 }
    //             }
    //         }
    //     }

    //     return path;
    // }

    // static class Node {
    //     int v, wt;
        
    //     Node(int v, int wt) {
    //         this.v = v;
    //         this.wt = wt;
    //     }
    // }

    // static int[] shortestPath(ArrayList<Edge> graph[], int src) {
    //     PriorityQueue<Node> pQ = new PriorityQueue<>(Comparator.comparingDouble(o -> o.wt));
    //     int path[] = new int[graph.length];
    //     boolean visited[] = new boolean[graph.length];

    //     pQ.add(new Node(src, 0));

    //     while (!pQ.isEmpty()) {
    //         int tempWt = pQ.peek().wt, tempVert = pQ.remove().v;
    //         path[tempVert] = tempWt;
    //         visited[tempVert] = true;
    //         pQ.removeIf(o -> o.v == tempVert);

    //         for (Edge edge : graph[tempVert]) {
    //             if(!visited[edge.dest]) pQ.add(new Node(edge.dest, tempWt + edge.wt));
    //         }
    //     }

    //     return path;
    // }

    // static void allPaths(ArrayList<Edge> graph[], int src, int tgt, boolean visited[], Stack<Integer> path) {
    //     if (!visited[src]) {
    //         visited[src] = true;
    //         path.push(src);
    //         if(src == tgt) System.out.println(path);
    //         else {
    //             for (Edge edge : graph[src]) {
    //                 allPaths(graph, edge.dest, tgt, visited, path);
    //             }
    //         }
    //         path.pop();
    //         visited[src] = false;
    //     }
    // }

    // @SuppressWarnings("unchecked")
    // static void courseSchedule(int numCourses, int prerequisites[][]) {
    //     ArrayList<Edge> graph[] = new ArrayList[numCourses];

    //     for (int i = 0; i < graph.length; i++) {
    //         graph[i] = new ArrayList<>();
    //     }

    //     for (int i = 0; i < prerequisites.length; i++) {
    //         graph[prerequisites[i][1]].add(new Edge(prerequisites[i][1], prerequisites[i][0], 1));
    //     }

    //     int inDeg[] = new int[graph.length];

    //     for (int i = 0; i < graph.length; i++) {
    //         for (Edge edge : graph[i]) {
    //             inDeg[edge.dest]++;
    //         }
    //     }

    //     Queue<Integer> q = new LinkedList<>();

    //     for (int i = 0; i < inDeg.length; i++) {
    //         if(inDeg[i] == 0) q.add(i);
    //     }

    //     while (!q.isEmpty()) {
    //         int temp = q.remove();
    //         System.out.print(temp + " ");

    //         for (Edge edge : graph[temp]) {
    //             if(--inDeg[edge.dest] == 0) q.add(edge.dest);
    //         }
    //     }
    //     System.out.println();
    // }

    // static void topologicalSort(ArrayList<Edge> graph[]) { // Using BFS
    //     int inDeg[] = new int[graph.length];

    //     for (int i = 0; i < graph.length; i++) {
    //         for (Edge edge : graph[i]) {
    //             inDeg[edge.dest]++;
    //         }
    //     }

    //     Queue<Integer> q = new LinkedList<>();

    //     for (int i = 0; i < inDeg.length; i++) {
    //         if(inDeg[i] == 0) q.add(i);
    //     }

    //     while (!q.isEmpty()) {
    //         int temp = q.remove();
    //         System.out.print(temp + " ");

    //         for (Edge edge : graph[temp]) {
    //             if(--inDeg[edge.dest] == 0) q.add(edge.dest);
    //         }
    //     }

    //     System.out.println();
    // }

    // static void topologicalSort(ArrayList<Edge> graph[]) { // Using DFS
    //     boolean visited[] = new boolean[graph.length];
    //     Stack<Integer> stack = new Stack<>();

    //     for (int i = 0; i < visited.length; i++) {
    //         if (!visited[i]) topologicalSortUtil(graph, visited, stack, i);
    //     }

    //     while (!stack.empty()) System.out.print(stack.pop() + " ");

    //     System.out.println();
    // }

    // static void topologicalSortUtil(ArrayList<Edge> graph[], boolean visited[], Stack<Integer> stack, int src) {
    //     if (!visited[src]) {
    //         visited[src] = true;

    //         for (Edge edge : graph[src]) {
    //             if (!visited[edge.dest]) topologicalSortUtil(graph, visited, stack, edge.dest);
    //         }

    //         stack.push(src);
    //     }
    // }

    // static boolean detectCycleDirected(ArrayList<Edge> graph[]) {
    //     boolean visited[] = new boolean[graph.length];

    //     for (int i = 0; i < graph.length; i++) {
    //         if(!visited[i] && detectCycleDirectedUtil(graph, visited, new boolean[graph.length], i)) return true;
    //     }

    //     return false;
    // }

    // static boolean detectCycleDirectedUtil(ArrayList<Edge> graph[], boolean visited[], boolean stack[], int src) {
    //     if(visited[src]) return false;
    //     visited[src] = stack[src] = true;

    //     for (Edge edge : graph[src]) {
    //         if(stack[edge.dest]) return true;
    //         if(!visited[edge.dest] && detectCycleDirectedUtil(graph, visited, stack, edge.dest)) return true;
    //     }
        
    //     return stack[src] = false;
    // }

    // static boolean isBipartiteGraph(ArrayList<Edge> graph[]) {
    //     byte color[] = new byte[graph.length];
    //     for (int i = 0; i < color.length; i++) color[i] = (byte) -1;

    //     for (int i = 0; i < color.length; i++) {
    //         if (color[i] == -1 && !isBipartiteGraphUtil(graph, color, i)) return false;
    //     }

    //     return true;
    // }

    // static boolean isBipartiteGraphUtil(ArrayList<Edge> graph[], byte color[], int src) {
    //     Queue<Integer> q = new LinkedList<>();
        
    //     q.add(src);
    //     color[src] = 0;

    //     while (!q.isEmpty()) {
    //         int temp = q.remove();

    //         for (Edge edge : graph[temp]) {
    //             if(color[edge.dest] == color[temp]) return false;

    //             if(color[edge.dest] == -1) {
    //                 color[edge.dest] = color[temp] == 1 ? 0 : (byte)1;
    //                 q.add(edge.dest);
    //             }
    //         }
    //     }

    //     return true;
    // }

    // static boolean detectCycle(ArrayList<Edge> graph[]) { // Using BFS
    //     boolean visited[] = new boolean[graph.length];

    //     for (int i = 0; i < visited.length; i++) {
    //         if (!visited[i] && detectCycleUtil(graph, visited, i)) return true;
    //     }

    //     return false;
    // }

    // static boolean detectCycleUtil(ArrayList<Edge> graph[], boolean visited[], int src) {
    //     Queue<Integer> q = new LinkedList<>();
    //     int prev = -1;
    //     q.add(src);

    //     while (!q.isEmpty()) {
    //         int temp = q.remove();

    //         if (!visited[temp]) {
    //             visited[temp] = true;

    //             for (Edge edge : graph[temp]) {
    //                 if(prev == edge.dest) continue;
    //                 if(visited[edge.dest]) return true;
    //                 else q.add(edge.dest);
    //             }
    //         }
    //         prev = temp;
    //     }

    //     return false;
    // }

    // static boolean detectCycle(ArrayList<Edge> graph[]) { // Using DFS
    //     boolean visited[] = new boolean[graph.length];

    //     for (int i = 0; i < visited.length; i++) {
    //         if (!visited[i] && detectCycleUtil(graph, visited, i, -1)) return true;
    //     }

    //     return false;
    // }

    // static boolean detectCycleUtil(ArrayList<Edge> graph[], boolean visited[], int src, int prev) {
    //     if (!visited[src]) {
    //         visited[src] = true;

    //         for (Edge edge : graph[src]) {
    //             if(prev == edge.dest) continue;
    //             if (visited[edge.dest] || detectCycleUtil(graph, visited, edge.dest, src)) return true;
    //         }
    //     }

    //     return false;
    // }

    // static void DFS(ArrayList<Edge> graph[]) { // For Disconnected Components also
    //     boolean visited[] = new boolean[graph.length];

    //     for (int i = 0; i < visited.length; i++) {
    //         if(!visited[i]) DFSUtil(graph, visited, i);
    //     }
    //     System.out.println();
    // }

    // static void DFSUtil(ArrayList<Edge> graph[], boolean visited[], int src) {
    //     if (!visited[src]) {
    //         visited[src] = true;
    //         System.out.print(src + " ");

    //         for (Edge edge : graph[src]) {
    //             if(!visited[edge.dest]) DFSUtil(graph, visited, edge.dest);
    //         }
    //     }
    // }

    // static void BFS(ArrayList<Edge> graph[]) {
    //     boolean visited[] = new boolean[graph.length];

    //     for (int i = 0; i < visited.length; i++) {
    //         if (!visited[i]) BFSUtil(graph, visited, i);
    //     }
    //     System.out.println();
    // }

    // static void BFSUtil(ArrayList<Edge> graph[], boolean visited[], int src) {
    //     Queue<Integer> q = new LinkedList<>();
    //     q.add(src);

    //     while (!q.isEmpty()) {
    //         int temp = q.remove();

    //         if (!visited[temp]) {
    //             visited[temp] = true;
    //             System.out.print(temp + " ");

    //             for (Edge edge : graph[temp]) {
    //                 if (!visited[edge.dest]) q.add(edge.dest);
    //             }
    //         }
    //     }
    // }

    // static boolean hasPath(ArrayList<Edge> graph[], boolean visited[], int src, int dest) {
    //     if(src == dest) return true;
    //     if (!visited[src]) {
    //         visited[src] = true;

    //         for (Edge edge : graph[src]) {
    //             if(!visited[edge.dest] && hasPath(graph, visited, edge.dest, dest)) return true;
    //         }
    //     }
    //     return false;
    // }

    // static void DFS(ArrayList<Edge> graph[], boolean visited[], int src) {
    //     if(!visited[src]) {
    //         visited[src] = true;
    //         System.out.print(src + " ");
    //         for (Edge edge : graph[src]) {
    //             if (!visited[edge.dest]) DFS(graph, visited, edge.dest);
    //         }
    //     }
    // }

    // static void DFS(ArrayList<Edge> graph[], int src) {
    //     Stack<Integer> s = new Stack<>();
    //     boolean visited[] = new boolean[graph.length];
    //     s.push(src);

    //     while (!s.isEmpty()) {
    //         int temp = s.pop();

    //         if (!visited[temp]) {
    //             visited[temp] = true;
    //             System.out.print(temp + " ");

    //             for (Edge edge : graph[temp]) {
    //                 s.push(edge.dest);
    //             }
    //         }
    //     }

    //     System.out.println();
    // }

    // static void BFS(ArrayList<Edge> graph[], int src) {
    //     Queue<Integer> q = new LinkedList<>();
    //     boolean visited[] = new boolean[graph.length];
    //     q.add(src);

    //     while (!q.isEmpty()) {
    //         int temp = q.remove();

    //         if(!visited[temp]) {
    //             System.out.print(temp + " ");
    //             visited[temp] = true;

    //             for (Edge edge : graph[temp]) {
    //                 q.add(edge.dest);
    //             }
    //         }
    //     }
    //     System.out.println();
    // }

    // static void BFS(ArrayList<Edge> graph[], int src) {
    //     Queue<Integer> q = new LinkedList<>();
    //     boolean visited[] = new boolean[graph.length];
    //     q.add(src);
    //     visited[src] = true;

    //     while (!q.isEmpty()) {
    //         int temp = q.peek();

    //         for (Edge edge : graph[temp]) {
    //             if(!visited[edge.dest]) {
    //                 q.add(edge.dest);
    //                 visited[edge.dest] = true;
    //             }
    //         }

    //         System.out.print(q.remove() + " ");
    //     }
    //     System.out.println();
    // }

    // static class Edge {
    //     int src, dest, wt;

    //     Edge(int src, int dest, int wt) {
    //         this.src = src;
    //         this.dest = dest;
    //         this.wt = wt;
    //     }

    //     void about() {
    //         System.out.println("Source: " + src + " | Destination: " + dest + " | Weight: " + wt);
    //     }
    // }
    
    // static Node root = new Node();
    // static NodePre root2 = new NodePre();
    
    // static int countUniqueSubstr(String str) {
    //     HashSet<String> hm = new HashSet<>();

    //     for (int i = 0; i < str.length(); i++) {
    //         for (int j = i; j <= str.length(); j++) {
    //             hm.add(str.substring(i, j));
    //         }
    //     }

    //     return hm.size();
    // }

    // static class NodePre {
    //     int freq = 1;    
    //     NodePre children[] = new NodePre[26];
    //     boolean endOfWord = false;

    //     NodePre() {
    //         for (int i = 0; i < children.length; i++) children[i] = null;    
    //     }
    // }

    // static void findPrefix(NodePre root, String str) {
    //     if(root == null) return;

    //     if(root.freq == 1) System.out.println(str);
    //     else {
    //         for (int i = 0; i < 26; i++) {
    //             if(root.children[i] != null) findPrefix(root.children[i], str + (char) ('a' + i));
    //         }
    //     }
    // }

    // static void insert(NodePre root, String str) {
    //     for (int i = 0; i < str.length(); i++) {
    //         int idx = str.charAt(i) - 'a';

    //         if(root.children[idx] == null) root.children[idx] = new NodePre();
    //         else root.children[idx].freq++;
    //         root = root.children[idx];
    //     }
    //     root.endOfWord = true;
    // }

    // static void display(NodePre root, String str) {
    //     if(root == null) return;
    //     if(root.endOfWord) System.out.println(str + " " + root.freq);
        
    //     for(int i = 0; i < 26; i++) {
    //         display(root.children[i], str + " " + root.freq + " " + (char) ('a' + i));
    //     }
    // }
    
    // static String prefix(NodePre root, String str) {
    //     for (int i = 1; i <= str.length(); i++) {
    //         int idx = str.charAt(i - 1) - 'a';
            
    //         root = root.children[idx];

    //         if(root.freq == 1) return str.substring(0, i);
    //     }

    //     return str;
    // }
    
    // static String[] shortestUniquePrefix(NodePre root, String arr[]) {
    //     String prefix[] = new String[arr.length];

    //     for (int i = 0; i < arr.length; i++) {
    //         prefix[i] = prefix(root, arr[i]);
    //     }

    //     return prefix;
    // }

    // static String prefix(Node root, String str) {
    //     for (int i = 1; i <= str.length(); i++) {
    //         int idx = str.charAt(i - 1) - 'a';
    //         boolean flag = true;

    //         for (int j = idx + 1; j < 26; j++) {
    //             if(root.children[j] != null) flag = false;
    //         }

    //         if(flag) return str.substring(0, i);

    //         root = root.children[idx];
    //     }

    //     return str;
    // }

    // static String[] shortestUniquePrefix(Node root, String arr[]) {
    //     String prefix[] = new String[arr.length];

    //     for (int i = 0; i < arr.length; i++) {
    //         prefix[i] = prefix(root, arr[i]);
    //     }

    //     return prefix;
    // }

    // static boolean wordBreakSD(Node root, String key) {
    //     if(key.length() == 0) return true;

    //     for (int i = 1; i <= key.length(); i++) {
    //         if(search(root, key.substring(0, i)) && wordBreakSD(root, key.substring(i))) return true;
    //     }

    //     return false;
    // }

    // static boolean wordBreakProb(Node root, String key) {
    //     if(search(root, key)) return true;

    //     for (int i = 1; i < key.length(); i++) {
    //         if(search(root, key.substring(0, i))) return wordBreakProb(root, key.substring(i));
    //     }
    //     return false;
    // }

    // static void insert(Node root, String str) {
    //     for (int i = 0; i < str.length(); i++) {
    //         int idx = str.charAt(i) - 'a';

    //         if(root.children[idx] == null) root.children[idx] = new Node();
    //         root = root.children[idx];
    //     }
    //     root.endOfWord = true;
    // }

    // static void display(Node root, String str) {
    //     if(root == null) return;
    //     if(root.endOfWord) System.out.println(str);
        
    //     for(int i = 0; i < 26; i++) {
    //         display(root.children[i], str + (char) ('a' + i));
    //     }
    // }

    // static boolean wordBreakProb(Node root, String key) {
    //     Node curr = root;
    //     for (int i = 0; i < key.length(); i++) {
    //         int idx = key.charAt(i) - 'a';
    //         if(curr.children[idx] == null) {
    //             if(!curr.endOfWord) return false;
    //             curr = root;
    //             if(curr.children[idx] == null) return false;
    //         }
    //         curr = curr.children[idx];
    //     }
    //     return curr.endOfWord;
    // }

    // static class Trie {
    //     void add(Node root, String str) {
    //         if(str == "") root.endOfWord = true;
    //         else {
    //             if(root.children[str.charAt(0) - 'a'] == null) root.children[str.charAt(0) - 'a'] = new Node();
                
    //             add(root.children[str.charAt(0) - 'a'], str.substring(1));
    //         }
    //     }

    //     void insert(Node root, String str) {
    //         for (int i = 0; i < str.length(); i++) {
    //             int idx = str.charAt(i) - 'a';

    //             if(root.children[idx] == null) root.children[idx] = new Node();
    //             root = root.children[idx];
    //         }
    //         root.endOfWord = true;
    //     }

    //     boolean search(Node root, String str) {
    //         for (int i = 0; i < str.length(); i++) {
    //             int idx = str.charAt(i) - 'a';
    //             if(root.children[idx] == null) return false;
    //             root = root.children[idx];
    //         }

    //         return root.endOfWord;
    //     }

    //     void display(Node root, String str) {
    //         if(root == null) return;
    //         if(root.endOfWord) System.out.println(str);
            
    //         for(int i = 0; i < 26; i++) {
    //             display(root.children[i], str + (char) ('a' + i));
    //         }
    //     }

    //     boolean startWith(Node root, String prefix) {
    //         for (int i = 0; i < prefix.length(); i++) {
    //             int idx = prefix.charAt(i) - 'a';

    //             if(root.children[idx] == null) return false;

    //             root = root.children[idx];
    //         }

    //         return true;
    //     }

    //     int countPrefixes(Node root) {
    //         int sum = 1;

    //         for (int i = 0; i < 26; i++) {
    //             if(root.children[i] != null) sum += countPrefixes(root.children[i]);
    //         }

    //         return sum;
    //     }

    //     int countUniqSubstr(Node root, String str) {
    //         for (int i = 0; i < str.length(); i++) insert(root, str.substring(i));

    //         return countPrefixes(root);
    //     }

    //     String longestWordWithAllPrefixes(Node root) {
    //         if(root == null) return "";
    //         String str = "";

    //         for (int i = 0; i < 26; i++) {
    //             String temp = "";
    //             if(root.children[i] != null && root.children[i].endOfWord) temp = (char) ('a' + i) + longestWordWithAllPrefixes(root.children[i]);
                
    //             str = temp.length() > str.length() ? temp : str;
    //         }

    //         return str;
    //     }
    // }

    // static class Node {
    //     Node children[] = new Node[26];
    //     boolean endOfWord = false;

    //     Node() {
    //         for (int i = 0; i < children.length; i++) children[i] = null;
    //     }
    // }

    // static int numOfSubarrSumEqK(int arr[], int k) {
    //     HashMap<Integer, Integer> hm = new HashMap<>();
    //     int sum = 0, count = 0;
    //     hm.put(0, 1);

    //     for (int i = 0; i < arr.length; i++) {
    //         sum += arr[i];
    //         if(hm.containsKey(sum - k)) count += hm.get(sum - k);
    //         hm.put(sum, hm.getOrDefault(sum, 0) + 1);
    //     }

    //     return count;
    // }

    // static int largestSubarrWith0Sum(int arr[]) {
    //     HashMap<Integer, Integer> hm = new HashMap<>();
    //     int sum = 0, len = 0;

    //     for (int i = 0; i < arr.length; i++) {
    //         sum += arr[i];
    //         if(hm.containsKey(sum)) len = i - hm.get(sum);
    //         else hm.put(sum, i);
    //     }

    //     return len;
    // }

    // static int largestSubarrWith0Sum(int arr[]) {
    //     int left = 0, right = arr.length - 1, sum = 0;

    //     for(int i = 0; i < arr.length; i++) sum += arr[i];

    //     while(left <= right) {
    //         if(sum == 0) return right - left + 1;
    //         if(Math.abs(sum - arr[left]) < Math.abs(sum - arr[right])) sum -= arr[left++];
    //         else sum -= arr[right--];
    //     }

    //     return 0;
    // }

    // static void itineraryFromTickets(String from[], String to[]) {
    //     HashSet<String> hs = new HashSet<>();
    //     String start = "";

    //     for (String str : to) {
    //         hs.add(str);
    //     }
        
    //     for (String str : from) {
    //         if(!hs.remove(str)) start = str;
    //     }

    //     HashMap<String, String> hm = new HashMap<>();

    //     for (int i = 0; i < from.length; i++) {
    //         hm.put(from[i], to[i]);
    //     }

    //     for(String str = start; str != null; str = hm.get(str)) {
    //         System.out.print(str + " -> ");
    //     }
    //     System.out.println("NULL");
    // }

    // static int[] union(int arr1[], int arr2[]) {
    //     HashSet<Integer> hs = new HashSet<>();

    //     for (int i : arr1) {
    //         hs.add(i);
    //     }

    //     for (int i : arr2) {
    //         hs.add(i);
    //     }

    //     int res[] = new int[hs.size()], j = 0;

    //     for (Integer i : hs) {
    //         res[j++] = i;
    //     }

    //     return res;
    // }

    // static int[] intersection(int arr1[], int arr2[]) {
    //     HashMap<Integer, Integer> hm = new HashMap<>();

    //     for (int i : arr1) {
    //         hm.put(i, 1);
    //     }

    //     for (int i : arr2) {
    //         if(hm.containsKey(i)) hm.put(i, 0);
    //         else hm.put(i, -1);
    //     }
        
    //     int n = 0;
    //     for (Integer i : hm.keySet()) {
    //         if(hm.get(i) == 0) n++;
    //     }
        
    //     int res[] = new int[n], j = 0;

    //     for (Integer i : hm.keySet()) {
    //         if(hm.get(i) == 0) res[j++] = i;
    //     }

    //     return res;
    // }

    // static int countDistEle(int arr[]) {
    //     HashSet<Integer> set = new HashSet<>();

    //     for (int i : arr) {
    //         set.add(i);
    //     }

    //     return set.size();
    // }

    // static boolean isAnagram(String s, String t) {
    //     int m = s.length(), n = t.length();
    //     HashMap<Character, Integer> hm = new HashMap<>();

    //     if(m != n) return false;

    //     for(int i = 0; i < m; i++) {
    //         hm.put(s.charAt(i), hm.getOrDefault(s.charAt(i), 0) + 1);
    //         hm.put(t.charAt(i), hm.getOrDefault(t.charAt(i), 0) - 1);
    //     }

    //     System.out.println(hm);
        
    //     for (Character c : hm.keySet()) {
    //         if(hm.get(c) != 0) return false;
    //     }
        
    //     return true;
    // }

    // static ArrayList<Integer> majorityEle(int nums[]) {
    //     ArrayList<Integer> majEle = new ArrayList<>();
    //     HashMap<Integer, Integer> hm = new HashMap<>();

    //     for(int i = 0; i < nums.length; i++) {
    //         hm.put(nums[i], hm.getOrDefault(nums[i], 0) + 1);
    //     }

    //     for (Integer key : hm.keySet()) {
    //         if(hm.get(key) > nums.length / 3) majEle.add(key);
    //     }

    //     return majEle;
    // }

    // static class HashMap<K, V> {
    //     private class Node {
    //         K key;
    //         V val;

    //         Node(K key, V val) {
    //             this.key = key;
    //             this.val = val;
    //         }
    //     }

    //     private int n, N;
    //     private LinkedList<Node> buckets[];

    //     @SuppressWarnings("unchecked")
    //     HashMap() {
    //         this.n = 0;
    //         this.N = 4;
    //         this.buckets = new LinkedList[this.N];

    //         for(int i = 0; i < this.N; i++) {
    //             buckets[i] = new LinkedList<>();
    //         }
    //     }

    //     private int hashFunc(K key) {
    //         return key.hashCode() % this.N;
    //     }

    //     private int searchInLL(int bIdx, K key) {
    //         LinkedList<Node> ll = buckets[bIdx];
    //         int dIdx = 0;
    //         for (Node node : ll) {
    //             if(node.key == key) return dIdx;
    //             dIdx++;
    //         }
    //         return -1;
    //     }

    //     @SuppressWarnings("unchecked")
    //     private void rehash() {
    //         LinkedList<Node> oldBuck[] = buckets;
    //         buckets = new LinkedList[2 * N];
    //         N *= 2;

    //         for(int i = 0; i < N; i++) buckets[i] = new LinkedList<>();

    //         for(int i = 0; i < oldBuck.length; i++) {
    //             LinkedList<Node> ll = oldBuck[i];
    //             for(int j = 0; j < ll.size(); j++) {
    //                 Node temp = ll.remove();
    //                 put(temp.key, temp.val);
    //             }
    //         }
    //     }

    //     void put(K key, V val) {
    //         int bIdx = hashFunc(key);
    //         int dIdx = searchInLL(bIdx, key);

    //         if(dIdx != -1) {
    //             Node node = buckets[bIdx].get(dIdx);
    //             node.val = val;
    //         } else {
    //             buckets[bIdx].addLast(new Node(key, val));
    //             n++;
    //         }

    //         double lambda = (double) n / N;
    //         if(lambda > 2.0) rehash();
    //     }

    //     V get(K key) {
    //         int bIdx = hashFunc(key), dIdx = searchInLL(bIdx, key);

    //         if(dIdx == -1) return null;
    //         else return buckets[bIdx].get(dIdx).val;
    //     }
        
    //     boolean containsKey(K key) {
    //         int bIdx = hashFunc(key), dIdx = searchInLL(bIdx, key);

    //         if(dIdx == -1) return false;
    //         else return true;
    //     }

    //     V remove(K key) {
    //         int bIdx = hashFunc(key), dIdx = searchInLL(bIdx, key);

    //         if(dIdx == -1) return null;
    //         n--;
    //         return buckets[bIdx].remove(dIdx).val;
    //     }

    //     ArrayList<K> keySet() {
    //         ArrayList<K> set = new ArrayList<>();

    //         for(int i = 0; i < N; i++) {
    //             LinkedList<Node> ll = buckets[i];
    //             for (Node node : ll) {
    //                 set.add(node.key);
    //             }
    //         }

    //         return set;
    //     }

    //     boolean isEmpty() {
    //         return n == 0;
    //     }
    // }

    // static class Pair implements Comparable<Pair> {
    //     int idx, val;

    //     Pair(int idx, int val) {
    //         this.idx = idx;
    //         this.val = val;
    //     }

    //     @Override
    //     public int compareTo(Pair p) {
    //         return p.val - this.val;
    //     }
    // }

    // static int[] slidingWindowMax(int arr[], int k) {
    //     int n = arr.length - k + 1, newArr[] = new int[n];
    //     PriorityQueue<Pair> pq = new PriorityQueue<>();

    //     for(int i = 0; i < k ; i++) pq.add(new Pair(i,arr[i]));
    //     newArr[0] = pq.peek().val;

    //     for(int i = k; i < arr.length; i++) {
    //         while(pq.size() > 0 && pq.peek().idx <= i - k) pq.remove();
            
    //         pq.add(new Pair(i, arr[i]));
    //         newArr[i - k + 1] = pq.peek().val;
    //     }

    //     return newArr;
    // }

    // static int[] slidingWindowMax(int arr[], int k) {
    //     int n = arr.length - k + 1, newArr[] = new int[n];
    //     PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

    //     for(int i = 0; i < k - 1; i++) pq.add(arr[i]);

    //     for(int i = k - 1; i < arr.length; i++) {
    //         pq.add(arr[i]);
    //         int temp = pq.peek();
    //         pq.remove(arr[i - k + 1]);
    //         newArr[i - k + 1] = temp;
    //     }

    //     return newArr;
    // }

    // static void weakestRow(int mat[][], int k) {
    //     PriorityQueue<Row> pq = new PriorityQueue<>();

    //     for(int i = 0; i < mat.length; i++) pq.add(new Row(mat[i], i));

    //     while(k-- > 0) System.out.println("Row" + pq.remove().idx);
    // }

    // static class Row implements Comparable<Row> {
    //     int idx, sum;

    //     Row(int arr[], int idx) {
    //         this.idx = idx;
    //         for(int i = 0; i < arr.length; i++) this.sum += arr[i];
    //     }

    //     public int compareTo(Row r) {
    //         return this.sum - r.sum != 0 ? this.sum - r.sum : this.idx - r.idx;
    //     }
    // }

    // static int connectRopes(int ropes[]) {
    //     PriorityQueue<Integer> pq = new PriorityQueue<>();
    //     int cost = 0;

    //     for(int i = 0; i < ropes.length; i++) pq.add(ropes[i]);

    //     while(pq.size() > 1) {
    //         int rope1 = pq.remove(), rope2 = pq.remove();
    //         cost += rope1 + rope2;
    //         pq.add(rope1 + rope2);
    //     }

    //     return cost;
    // }

    // static class Car implements Comparable<Car> {
    //     int id, x, y, distSq;

    //     Car(int id, int x, int y) {
    //         this.id = id;
    //         this.x = x;
    //         this.y = y;
    //         distSq = (int) (Math.pow(x, 2) + Math.pow(y, 2));
    //     }

    //     @Override
    //     public int compareTo(Car c) {
    //         return this.distSq - c.distSq;
    //     }
    // }

    // static void nearbyCars(int x[], int y[], int k) {
    //     PriorityQueue<Car> pq = new PriorityQueue<>();

    //     for(int i = 0; i < x.length; i++) pq.add(new Car(i, x[i], y[i]));

    //     while(k > 0) {
    //         System.out.println("C" + pq.remove().id);
    //         k--;
    //     }
    // }

    // static void heapify(int arr[], int idx, int n) {
    //     int i = 2 * idx + 1;
    //     if(i < n) {
    //         int maxIdx = arr[i] < arr[idx] ? idx : i;

    //         if(i + 1 < n) maxIdx = arr[i + 1] < arr[maxIdx] ? maxIdx : i + 1;
    //         if(idx == maxIdx) return;

    //         int temp = arr[idx];
    //         arr[idx] = arr[maxIdx];
    //         arr[maxIdx] = temp;

    //         heapify(arr, maxIdx, n);
    //     }
    // }

    // static void heapSort(int arr[]) {
    //     for(int i = arr.length / 2; i >= 0; i--) heapify(arr, i, arr.length);
    
    //     for(int i = 0; i < arr.length - 1; i++) {
    //         int temp = arr[arr.length - i - 1];
    //         arr[arr.length - i - 1] = arr[0];
    //         arr[0] = temp;

    //         heapify(arr, 0, arr.length - i - 1);
    //     }
    // }

    // static class Heap {
    //     ArrayList<Integer> heap;

    //     Heap() {
    //         heap = new ArrayList<>();
    //     }

    //     void add(int data) {
    //         heap.add(data);
    
    //         for(int i = heap.size() - 1; i > 0; i = (i - 1) / 2) {
    //             int j = (i - 1) / 2;
    //             if(heap.get(i) < heap.get(j)) {
    //                 int temp = heap.get(j);
    //                 heap.set(j, heap.get(i));
    //                 heap.set(i, temp);
    //             }
    //         }
    //     }

    //     int peek() {
    //         if(heap.isEmpty()) return -1;
    //         return heap.get(0);
    //     }

        // int remove() {
        //     if(heap.isEmpty()) return -1;
        //     int x = heap.get(0), n = heap.size(), i = 0;

        //     while(i < n) {
        //         int j = 2 * i + 1, k = 2 * i + 2;
        //         if(j < n) {
        //             if(k < n) {
        //                 int temp = heap.get(j) < heap.get(k) ? j : k;
        //                 heap.set(i, heap.get(temp));
        //                 i = temp;
        //             }
        //             else {
        //                 heap.set(i, heap.get(j));
        //                 i = j;
        //                 break;
        //             }
        //         } else break;
        //     }

        //     heap.remove(i);
        //     return x;
        // }

        // private void heapify(int idx) {
        //     int i = idx, n = heap.size();
        //     while(2 * i + 1 < n) {
        //         int j = 2 * i + 1, min = heap.get(i) < heap.get(j) ? i : j;

        //         if(j + 1 < n) min = heap.get(min) < heap.get(j + 1) ? min : j + 1;
        //         if(min == i) break;

        //         int temp = heap.get(min);
        //         heap.set(min, heap.get(i));
        //         heap.set(i, temp);
        //         i = min;
        //     }
        // }

    //     private void heapify(int idx) {
    //         int i = 2 * idx + 1;
    //         if(i < heap.size()) {
    //             int minIdx = heap.get(idx) < heap.get(i) ? idx : i;
    //             if(i + 1 < heap.size()) minIdx = heap.get(minIdx) <  heap.get(i + 1) ? minIdx : i + 1;

    //             if(idx == minIdx) return;

    //             int temp = heap.get(minIdx);
    //             heap.set(minIdx, heap.get(idx));
    //             heap.set(idx, temp);
    //             heapify(minIdx);
    //         }
    //     }

    //     int remove() {
    //         int x = heap.get(0);
    //         heap.set(0, heap.get(heap.size() - 1));
    //         heap.remove(heap.size() - 1);
    //         heapify(0);
    //         return x;
    //     }

    //     boolean isEmpty() {
    //         return heap.isEmpty();
    //     }

    //     void heapSort(int arr[]) {
    //         for(int i = 0; i < arr.length; i++) heap.add(arr[i]);

    //         for(int i = 0; i < arr.length; i++) arr[i] = remove();
    //     }
    // }

    // static class Student implements Comparable<Student> {
    //     String name;
    //     int rank;

    //     Student(String name, int rank) {
    //         this.name = name;
    //         this.rank = rank;
    //     }

    //     @Override
    //     public int compareTo(Student s2) {
    //         return this.rank - s2.rank;
    //     }

    //     void about() {
    //         System.out.println("Name: " + this.name + " | Rank: " + this.rank);
    //     }
    // }

    // static class BinaryTree {
    //     int index = -1;
    //     Node buildTreePreorder(int nodes[]) {
    //         if(nodes[++index] == -1) return null;
    //         Node node = new Node(nodes[index]);
    //         node.left = buildTreePreorder(nodes);
    //         node.right = buildTreePreorder(nodes);
    //         return node;
    //     }

    //     void preorder(Node root) {
    //         if(root != null) {
    //             System.out.print(root.data + " ");
    //             preorder(root.left);
    //             preorder(root.right);
    //         }
    //     }

    //     void inorder(Node root) {
    //         if(root != null) {
    //             inorder(root.left);
    //             System.out.print(root.data + " ");
    //             inorder(root.right);
    //         }
    //     }

    //     void postorder(Node root) {
    //         if(root != null) {
    //             postorder(root.left);
    //             postorder(root.right);
    //             System.out.print(root.data + " ");
    //         }
    //     }

        // void levelorder(Node root) {
        //     Queue<Node> queue = new ArrayDeque<>();
        //     queue.add(root);

        //     while(!queue.isEmpty()) {
        //         Node popped = queue.remove();
        //         System.out.print(popped.data + " ");
        //         if(popped.left != null) queue.add(popped.left);
        //         if(popped.right != null) queue.add(popped.right);
        //     }
        // }

        // int height(Node root) {
        //     if(root == null) return 0;
        //     // int leftHeight = height(root.left), rightHeight = height(root.right);
        //     // return leftHeight > rightHeight ? leftHeight + 1 : rightHeight + 1;
        //     return Math.max(height(root.left), height(root.right)) + 1;
        // }

        // int countNodes(Node root) {
        //     if(root == null) return 0;
        //     return countNodes(root.left) + countNodes(root.right) + 1;
        // }

        // int sumOfNodes(Node root) {
        //     if(root == null) return 0;
        //     return sumOfNodes(root.left) + sumOfNodes(root.right) + root.data;
        // }

        // int diameterOfTree(Node root) { // O(n^2)
        //     if(root == null) return 0;
        //     return Math.max(1 + height(root.left) + height(root.right), Math.max(diameterOfTree(root.left), diameterOfTree(root.right)));
        // }

        // int diameterOfTreeOpt(Node root) {
        //     ArrayList<Integer> leftHeight = new ArrayList<>(), rightHeight = new ArrayList<>();
        //     storeHeights(root, leftHeight, rightHeight);

        //     System.out.println(leftHeight);
        //     System.out.println(rightHeight);

        //     return calculateDiameter(root, leftHeight, rightHeight);
        // }

        // int idx = -1;

        // int calculateDiameter(Node root, ArrayList<Integer> leftHeight, ArrayList<Integer> rightHeight) {
        //     if(root == null) return 0;
        //     return Math.max(Math.max(calculateDiameter(root.left, leftHeight, rightHeight), calculateDiameter(root.right, leftHeight, rightHeight)), 1 + leftHeight.get(++idx) + rightHeight.get(idx));
        // }

        // int storeHeights(Node root, ArrayList<Integer> leftHeight, ArrayList<Integer> rightHeight) {
        //     if(root == null) return 0;

        //     int lHeight = storeHeights(root.left, leftHeight, rightHeight), rHeight = storeHeights(root.right, leftHeight, rightHeight);
        //     leftHeight.add(lHeight);
        //     rightHeight.add(rHeight);

        //     return 1 + Math.max(lHeight, rHeight);
        // }

        // Info diameterOfTreeOpt(Node root) {
        //     if(root == null) return new Info(0, 0);
        //     Info left = diameterOfTreeOpt(root.left), right = diameterOfTreeOpt(root.right);
        //     return new Info(Math.max(left.height + right.height + 1, Math.max(left.diameter, right.diameter)), Math.max(left.height, right.height) + 1);
        // }

        // boolean subtreeOrNot(Node root, Node subroot) {
        //     if(root == null && subroot == null) return true;
        //     if(subroot == null || root == null) return false;
        //     if(root.data == subroot.data) return subtreeOrNot(root.left, subroot.left) && subtreeOrNot(root.right, subroot.right);
        //     return subtreeOrNot(root.left, subroot) || subtreeOrNot(root.right, subroot);
        // }

        // boolean isSubtree(Node root, Node subroot) {
        //     if(root == null) return false;
        //     if(root.data == subroot.data) if(isIdentical(root, subroot)) return true;
        //     return isSubtree(root.left, subroot) || isSubtree(root.right, subroot);
        // }

        // boolean isIdentical(Node root, Node subroot) {
        //     if(root == null && subroot == null) return true;
        //     if(root == null || subroot == null || root.data != subroot.data) return false;
        //     if(!isIdentical(root.left, subroot.left)) return false;
        //     if(!isIdentical(root.right, subroot.right)) return false;
        //     return true;
        // }

        // void topView(Node root) {
        //     Map<Integer, Integer> map = new HashMap<>();
        //     topViewHelper(root, 0, map);

        //     for(Integer i:map.keySet()) {
        //         System.out.print(map.get(i) + " ");
        //     }
        // }

        // void topViewHelper(Node root, int key, Map<Integer, Integer> map) {
        //     if(root == null) return;
        //     topViewHelper(root.left, key - 1, map);
        //     map.put(key, root.data);
        //     topViewHelper(root.right, key + 1, map);
        // }

        // void topView(Node root) {
        //     Map<Integer, Integer> map = new HashMap<>();
        //     Queue<Node> q = new ArrayDeque<>();
        //     Queue<Integer> qHoriDist = new ArrayDeque<>();
        //     int min = 0, max = 0;
            
        //     q.add(root);
        //     qHoriDist.add(0);

        //     while(!q.isEmpty()) {
        //         Node node = q.remove();
        //         int horiDist = qHoriDist.remove();

        //         if(!map.containsKey(horiDist)) map.put(horiDist, node.data);
                    
        //         if(node.left != null) {
        //             q.add(node.left);
        //             qHoriDist.add(horiDist - 1);
        //             min = Math.min(min, horiDist - 1);
        //         }
        //         if(node.right != null) {
        //             q.add(node.right);
        //             qHoriDist.add(horiDist + 1);
        //             max = Math.max(max, horiDist + 1);
        //         }
        //     }

        //     for(int i = min; i <= max; i++) {
        //         System.out.print(map.get(i) + " ");
        //     }
        //     System.out.println();
        // }

        // void kthLevelOfTree(Node root, int k) {
        //     if(root == null) return;
        //     if(k == 1) {
        //         System.out.print(root.data + " ");
        //     } else {
        //         k--;
        //         kthLevelOfTree(root.left, k);
        //         kthLevelOfTree(root.right, k);
        //     }
        // }

        // int lowestCommonAncestor(Node root, int n1, int n2) {
        //     Map<Integer, Integer> map = new HashMap<>();
        //     findlca(root, n1, map);
        //     findlca(root, n2, map);

        //     for(Integer i:map.keySet()) {
        //         if(map.get(i) == 2) return i;
        //     }

        //     return -1;
        // }

        // boolean findlca(Node root, int n, Map<Integer, Integer> map) {
        //     if(root == null) return false;
        //     if(root.data == n) return true;
        //     if(findlca(root.left, n, map) || findlca(root.right, n, map))
        //         if(!map.containsKey(root.data)) {
        //             map.put(root.data, 1);
        //             return true;
        //         } else
        //             map.put(root.data, 2);
        //     return false;
        // }

        // int lowestCommonAncestor(Node root, int n1, int n2) {
        //     if(root == null) return -1;
        //     if(root.data == n1 || root.data == n2) return root.data;

        //     int lLCA = lowestCommonAncestor(root.left, n1, n2), rLCA = lowestCommonAncestor(root.right, n1, n2);

        //     if(lLCA == n1 && rLCA == n2) return root.data;
        //     return Math.max(lLCA, rLCA);
        // }

        // int lowestCommonAncestor(Node root, int n1, int n2) {
        //     Queue<Integer> path1 = new ArrayDeque<>(), path2 = new ArrayDeque<>();
        //     findPath(root, n1, path1);
        //     findPath(root, n2, path2);

        //     int lca = -1, m1 = path1.size(), m2 = path2.size(), m = Math.min(m1, m2);

        //     for(int i = 0;  i < m && path1.peek() == path2.peek(); i++) {
        //         lca = path1.remove();
        //         path2.remove();
        //     }

        //     return lca;
        // }

        // boolean findPath(Node root, int n, Queue<Integer> path) {
        //     if(root == null) return false;
        //     path.add(root.data);

        //     if(root.data == n) return true;
        //     boolean isPath = findPath(root.left, n, path) || findPath(root.right, n, path);
        //     if(!isPath) path.remove(root.data);

        //     return isPath;
        // }

        // Node lowestCommonAncestor(Node root, int n1, int n2) {
        //     if(root == null || root.data == n1 || root.data == n2) return root;

        //     Node lLCA = lowestCommonAncestor(root.left, n1, n2), rLCA = lowestCommonAncestor(root.right, n1, n2);

        //     if(lLCA == null) return rLCA;
        //     if(rLCA == null) return lLCA;

        //     return root;
        // }

        // int minDistance(Node root, int n1, int n2) {
        //     Node LCA = lowestCommonAncestor(root, n1, n2);
        //     return distFromRoot(LCA, n1) + distFromRoot(LCA, n2);
        // }

        // int distFromRoot(Node root, int n) {
        //     if(root == null) return -1;

        //     if(root.data == n) return 0;

        //     int lDist = distFromRoot(root.left, n);
        //     if(lDist > -1) return 1 + lDist;

        //     int rDist = distFromRoot(root.right, n);
        //     if(rDist > -1) return 1 + rDist;

        //     return -1;
        // }

        // int kthAncestor(Node root, int n, int k) {
        //     if(root == null) return -1;

        //     if(root.data == n) return k - 1;
            
        //     k = Math.max(kthAncestor(root.left, n, k), kthAncestor(root.right, n, k));
        //     if(k == 0) return root.data;
        //     return k;
        // }

    //     int transformToSumTree(Node root) {
    //         if(root == null) return 0;

    //         int rootData = root.data;
    //         root.data = transformToSumTree(root.left) + transformToSumTree(root.right);

    //         return rootData + root.data;
    //     }
    // }

    // static class BinarySearchTree extends BinaryTree {
    //     boolean search(Node root, int key) {
    //         if(root == null) return false;

    //         if(root.data == key) return true;
    //         if(key < root.data) return search(root.left, key);
    //         return search(root.right, key);
    //     }

    //     Node insert(Node root, int value) {
    //         if(root == null) return new Node(value);
    //         if(value < root.data) root.left = insert(root.left, value);
    //         else root.right = insert(root.right, value);

    //         return root;
    //     }

    //     Node buildBST(int values[]) {
    //         Node root = null;
    //         for(Integer value : values) {
    //             root = insert(root, value);
    //         }
    //         return root;
    //     }

    //     Node max(Node root) {
    //         if(root == null || root.right == null) return root;
    //         return max(root.right);
    //     }

    //     Node min(Node root) {
    //         if(root == null || root.left == null) return root;
    //         return min(root.left);
    //     }

    //     Node delete(Node root, int value) {
    //         if(root == null) return null;
    //         if(root.data == value) {
    //             if(root.left == null && root.right == null) return null;
    //             if(root.right == null) root = root.left;
    //             if(root.left == null) root = root.right;
    //             else {
    //                 root.data = max(root.left).data;
    //                 root.left = delete(root.left, root.data);
    //             }
    //         }
    //         if(value < root.data) root.left = delete(root.left, value);
    //         root.right = delete(root.right, value);
            
    //         return root;
    //     }

    //     void printInRange(Node root, int k1, int k2) {
    //         if(root == null) return;
    //         if(k2 < root.data) printInRange(root.left, k1, k2);
    //         else if(root.data <= k2 && k1 <= root.data) {
    //             printInRange(root.left, k1, k2);
    //             System.out.print(root.data + " ");
    //             printInRange(root.right, k1, k2);
    //         }
    //         else printInRange(root.right, k1, k2);
    //     }

    //     void rootToLeafPaths(Node root, Queue<Integer> q) {
    //         if(root == null) return;
    //         q.add(root.data);
    //         if(root.left == null && root.right == null) {
    //             q.forEach((x) -> {
    //                 System.out.print(x + " -> ");
    //             });
    //             System.out.println("NULL");
    //         } else {
    //             rootToLeafPaths(root.left, q);
    //             rootToLeafPaths(root.right, q);
    //         }
    //         q.remove(root.data);
    //     }

    //     // boolean validateBST(Node root) {
    //     //     if(root == null) return true;
    //     //     boolean leftBST = true, rightBST = true;

    //     //     if(root.left != null && max(root.left).data > root.data) leftBST = false;
    //     //     if(root.right != null && min(root.right).data < root.data) rightBST = false;

    //     //     return leftBST && rightBST && validateBST(root.left) && validateBST(root.right);
    //     // }

    //     boolean validateBST(Node root, int min, int max) {
    //         if(root == null) return true;

    //         boolean leftBST = validateBST(root.left, min, root.data), rightBST = validateBST(root.right, root.data, max);
    //         if(root.data < max && min < root.data) return leftBST && rightBST;

    //         return false;
    //     }

    //     Node newMirrorBST(Node root) {
    //         if(root == null) return null;
    //         Node newRoot = new Node(root.data);
    //         newRoot.left = newMirrorBST(root.right);
    //         newRoot.right = newMirrorBST(root.left);

    //         return newRoot;
    //     }

    //     Node mirrorBST(Node root) {
    //         if(root == null) return null;

    //         Node temp = root.left;
    //         root.left = mirrorBST(root.right);
    //         root.right = mirrorBST(temp);

    //         return root;
    //     }

    //     Node sortedArrToBalancedBST(Integer arr[], int low, int high) {
    //         if(low > high) return null;

    //         int mid = (low + high) / 2;
    //         Node root = new Node(arr[mid]);

    //         root.left = sortedArrToBalancedBST(arr, low, mid - 1);
    //         root.right = sortedArrToBalancedBST(arr, mid + 1, high);

    //         return root;
    //     }

    //     void storeInorderSeq(Node root, ArrayList<Integer> sorted) {
    //         if(root == null) return;
            
    //         storeInorderSeq(root.left, sorted);
    //         sorted.add(root.data);
    //         storeInorderSeq(root.right, sorted);
    //     }

    //     Node bST2BalancedBST(Node root) {
    //         ArrayList<Integer> sorted = new ArrayList<>();
    //         storeInorderSeq(root, sorted);

    //         Integer arr[] = new Integer[sorted.size()];
    //         arr = sorted.toArray(arr);
    //         return sortedArrToBalancedBST(arr, 0, arr.length - 1);
    //     }

    //     static class Info {
    //         int sizeOfBST, max, min;
    //         boolean isBST;

    //         Info(int sizeOfBST, boolean isBST, int max, int min) {
    //             this.sizeOfBST = sizeOfBST;
    //             this.isBST = isBST;
    //             this.max = max;
    //             this.min = min;
    //         }
    //     }

    //     Info sizeOfLargestBST(Node root) {
    //         if(root == null) return new Info(0, true, Integer.MIN_VALUE, Integer.MAX_VALUE);

    //         Info leftBST = sizeOfLargestBST(root.left), rightBST = sizeOfLargestBST(root.right);
    //         if(root.data < rightBST.min && leftBST.max < root.data && leftBST.isBST && rightBST.isBST) return new Info(1 + rightBST.sizeOfBST + leftBST.sizeOfBST, true, Math.max(root.data, rightBST.max), Math.min(root.data, leftBST.min));
            
    //         return new Info(Math.max(leftBST.sizeOfBST, rightBST.sizeOfBST), false, Math.max(rightBST.max, root.data), Math.min(leftBST.min, root.data));
    //     }

    //     Node merge2BSTs(Node root, Node root2) {
    //         ArrayList<Integer> arr = new ArrayList<>(), arr2 = new ArrayList<>();
    //         storeInorderSeq(root, arr);
    //         storeInorderSeq(root2, arr2);
    //         Integer n1 = arr.size(), n2 = arr2.size(), arr3[] = new Integer[n1 + n2];

    //         for(int i = 0, j = 0, k = 0; i < n1 + n2; i++) {
    //             if(k == n2 || (j < n1 && arr.get(j) <= arr2.get(k))) arr3[i] = arr.get(j++);
    //             else arr3[i] = arr2.get(k++);
    //         }

    //         return sortedArrToBalancedBST(arr3, 0, arr3.length - 1);
    //     }
    // }

    // static class Info {
    //     int diameter, height;
    //     Info(int diameter, int height) {
    //         this.diameter = diameter;
    //         this.height = height;
    //     }
    // }

    // static class Node {
    //     int data;
    //     Node left, right;
        
    //     Node(int data) {
    //         this.data = data;
    //         this.left = this.right = null;
    //     }
    // }

    // static int chocolaProbSD(Integer costX[], Integer costY[]) {
    //     Arrays.sort(costX, Collections.reverseOrder());
    //     Arrays.sort(costY, Collections.reverseOrder());
        
    //     int x = 0, y = 0, xp = 1, yp = 1, cost = 0;

    //     while(x < costX.length && y < costY.length) {
    //         if(costY[y] <= costX[x]) {
    //             cost += costX[x++] * yp;
    //             xp++;
    //         } else {
    //             cost += costY[y++] * xp;
    //             yp++;
    //         }
    //     }

    //     while(x < costX.length) {
    //         cost += costX[x++] * yp;
    //         xp++;
    //     }

    //     while(y < costY.length) {
    //         cost += costY[y++] * xp;
    //         yp++;
    //     }

    //     return cost;
    // }

    // static int chocolaProb(int x[], int y[]) {
    //     int minCost = 0, costX[][] = new int[x.length][2], costY[][] = new int[y.length][2];

    //     for(int i = 0; i < x.length; i++) {
    //         costX[i][0] = i;
    //         costX[i][1] = x[i];
    //     }

    //     for(int i = 0; i < y.length; i++) {
    //         costY[i][0] = i;
    //         costY[i][1] = y[i];
    //     }

    //     Arrays.sort(costX, Comparator.comparingDouble(o -> o[1]));
    //     Arrays.sort(costY, Comparator.comparingDouble(o -> o[1]));
    //     int n = x.length + y.length;

    //     for(int i = 0, j = costX.length - 1, k = costY.length - 1, coefX = 1, coefY = 1; i < n; i++) {
    //         if(j < 0 || (k >= 0 && costX[j][1] < costY[k][1])) {
    //             minCost += coefY * costY[k--][1];
    //             coefX++;
    //             System.out.print(" Y" + costY[k + 1][0]);
    //         } else {
    //             minCost += coefX * costX[j--][1];
    //             coefY++;
    //             System.out.print(" X" + costX[j + 1][0]);
    //         }
    //     }
    //     System.out.println();

    //     return minCost;
    // }

    // static int jobSequencing(int deadlines[], int profits[]) {
    //     int maxProfit = 0;
    //     ArrayList<Job> jobs = new ArrayList<>();
    //     ArrayList<Integer> selectedJobs = new ArrayList<>();
        
    //     for(int i = 0; i < deadlines.length; i++) {
    //         jobs.add(new Job(deadlines[i], profits[i], i));
    //     }

    //     Collections.sort(jobs, (obj1, obj2) -> obj2.profit - obj1.profit);
    //     int time = 0, n = jobs.size();

    //     for(int i = 0; i < n; i++) {
    //         if(time < jobs.get(i).deadline) {
    //             selectedJobs.add(jobs.get(i).id);
    //             maxProfit += jobs.get(i).profit;
    //             time++;
    //         }
    //     }

    //     System.out.println(selectedJobs);
    //     return maxProfit;
    // }

    // static class Job {
    //     int deadline, profit, id;
    //     Job(int deadline, int profit, int id) {
    //         this.deadline = deadline;
    //         this.profit = profit;
    //         this.id = id;
    //     }
    // }
    
    // static int jobSequencing(int deadlines[], int profits[]) {
    //     int maxProfit = 0, jobs[][] = new int[profits.length][3];
    //     ArrayList<Integer> selectedJobs = new ArrayList<>();

    //     for(int i = 0; i < jobs.length; i++) {
    //         jobs[i][0] = i;
    //         jobs[i][1] = deadlines[i];
    //         jobs[i][2] = profits[i];
    //     }

    //     Arrays.sort(jobs, Comparator.comparingDouble(o -> o[1]));

    //     int i = 0;
    //     while(i < jobs.length) {
    //         int deadline = jobs[i][1], job = jobs[i][0], profit = jobs[i++][2];
    //         while(i < jobs.length && deadline == jobs[i][1]) {
    //             if(jobs[i][2] > profit) {
    //                 profit = jobs[i][2];
    //                 job = jobs[i][0];
    //             }
    //             i++;
    //         }
    //         maxProfit += profit;
    //         selectedJobs.add(job);
    //     }
    //     System.out.println(selectedJobs);

    //     return maxProfit;
    // }

    // static int minNoOfCoins(int V) {
    //     int coins = 0, denominations[] = { 500, 200, 100, 50, 20, 10, 5, 2, 1 };
    //     ArrayList<ArrayList<Integer>> coinSet = new ArrayList<>();

    //     for(int i = 0; i < denominations.length && V > 0; i++) {
    //         if(V >= denominations[i]) {
    //             coinSet.add(new ArrayList<>(Arrays.asList(denominations[i], V / denominations[i])));

    //             coins += V / denominations[i];
    //             V %= denominations[i];
    //         }
    //     }
    //     System.out.println(coinSet);

    //     return coins;
    // }

    // static int maxLenChainOfPairs(int firstHalfPair[], int secondHalfPair[]) {
    //     int pairs[][] = new int[firstHalfPair.length][3], maxLen = 0;

    //     for(int i = 0; i < firstHalfPair.length; i++) {
    //         pairs[i][0] = i;
    //         pairs[i][1] = firstHalfPair[i];
    //         pairs[i][2] = secondHalfPair[i];
    //     }

    //     Arrays.sort(pairs, Comparator.comparingDouble(o -> o[2]));
        
    //     maxLen++;
    //     int end = pairs[0][2];
    //     System.out.print("Pairs: P" + pairs[0][0]);
        
    //     for(int i = 1; i < pairs.length; i++) {
    //         if(end <= pairs[i][1]) {
    //             maxLen++;
    //             System.out.print(" P" + pairs[i][0]);
    //             end = pairs[i][2];
    //         }
    //     }
    //     System.out.println();

    //     return maxLen;
    // }

    // static int minAbsoluteDifferencePair(int A[], int B[]) {
    //     int sum = 0;

    //     Arrays.sort(A);
    //     Arrays.sort(B);

    //     for(int i = 0; i < A.length; i++) {
    //         sum += Math.abs(A[i] - B[i]);
    //     }
    //     return sum;
    // }

    // static float fractionalKnapsack(int value[], int weight[], int W) {
    //     float totalWeight = 0;
    //     Obj items[] = new Obj[value.length];
        
    //     for(int i = 0; i < items.length; i++) {
    //         items[i] = new Obj(value[i], weight[i]);
    //     }

    //     Arrays.sort(items, Comparator.comparing(o -> o.valPerWt));

    //     // for(int i = 0; i < items.length; i++) {
    //     //     items[i].print();
    //     // }

    //     for(int i = items.length - 1; i >= 0; i--) {
    //         if(items[i].weight < W) {
    //             totalWeight += items[i].value;
    //             W -= items[i].weight;
    //         } else {
    //             totalWeight += items[i].valPerWt * W;
    //             break;
    //         }
    //     }

    //     return totalWeight;
    // }

    // static class Obj {
    //     int value, weight;
    //     float valPerWt;
    //     Obj(int value, int weight) {
    //         this.value = value;
    //         this.weight = weight;
    //         this.valPerWt = (float) value / weight;
    //     }

    //     void print() {
    //         System.out.println(value + " / " + weight + " = " + valPerWt);
    //     }
    // }

    // static void sortingForActivitySelection(int arr[][]) {
    //     for(int i = 0; i < arr[0].length - 1; i++) {
    //         for(int j = 0; j < arr[0].length - i - 1; j++) {
    //             if(arr[2][j + 1] < arr[2][j] || (arr[2][j + 1] == arr[2][j] && arr[1][j] < arr[1][j + 1])) {
    //                 int temp1 = arr[0][j + 1], temp2 = arr[1][j + 1], temp3 = arr[2][j + 1];
    //                 arr[0][j + 1] = arr[0][j];
    //                 arr[1][j + 1] = arr[1][j];
    //                 arr[2][j + 1] = arr[2][j];
    //                 arr[0][j] = temp1;
    //                 arr[1][j] = temp2;
    //                 arr[2][j] = temp3;
    //             }
    //         }
    //     }
    // }

    // static int unsortedActivitySelection(int start[], int end[]) {
    //     int activites[][] = new int[start.length][3];

    //     for(int i = 0; i < start.length; i++) {
    //         activites[i][0] = i;
    //         activites[i][1] = start[i];
    //         activites[i][2] = end[i];
    //     }

    //     Arrays.sort(activites, Comparator.comparingDouble(o -> o[2]));

    //     // for(int i = 0; i < activites.length; i++) {
    //     //     System.out.println(activites[i][0] + " " + activites[i][1] + " " + activites[i][2]);
    //     // }

    //     int maxAct = 0;
    //     ArrayList<Integer> acts = new ArrayList<>();

    //     maxAct++;
    //     acts.add(activites[0][0]);
    //     int endTime = activites[0][2];
    //     System.out.print("Activites are: A" + activites[0][0]);

    //     for(int i = 1; i < activites.length; i++) {
    //         if(endTime <= activites[i][1]) {
    //             maxAct++;
    //             acts.add(activites[i][0]);
    //             endTime = activites[i][2];
    //             System.out.print(" A" + activites[i][0]);
    //         }
    //     }
    //     System.out.println();

    //     return maxAct;
    // }

    // static int activitySelectionSD(int start[], int end[]) {
    //     int maxAct = 0;
    //     ArrayList<Integer> acts = new ArrayList<>();

    //     maxAct++;
    //     acts.add(0);
    //     int endTime = end[0];
    //     System.out.print("Activites are: A0");

    //     for(int i = 1; i < end.length; i++) {
    //         if(endTime <= start[i]) {
    //             maxAct++;
    //             acts.add(i);
    //             endTime = end[i];
    //             System.out.print(" A" + i);
    //         }
    //     }
    //     System.out.println();

    //     return maxAct;
    // }

    // static int activitySelection(int start[], int end[]) {
    //     int maxN = 0;

    //     for(int i = 0; i < start.length; i++) {
    //         int n = 1;
    //         int endTime = end[i];
    //         for(int j = i + 1; j < start.length; j++) {
    //             if(endTime <= start[j]) {
    //                 n++;
    //                 endTime = end[j];
    //             }
    //         }
    //         if (maxN < n) maxN = n;
    //     }

    //     return maxN;
    // }

    // static class QueueUsingDeque {
    //     Deque<Integer> q;

    //     QueueUsingDeque() {
    //         q = new LinkedList<>();
    //     }

    //     boolean isEmpty() {
    //         return q.isEmpty();
    //     }

    //     void enqueue(int data) {
    //         q.addLast(data);
    //     }

    //     int dequeue() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return q.removeFirst();
    //     }
        
    //     int peek() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return q.getFirst();
    //     }
    // }

    // static class StackUsingDeque {
    //     Deque<Integer> stack;

    //     StackUsingDeque() {
    //         stack = new LinkedList<>();
    //     }

    //     boolean isEmpty() {
    //         return stack.isEmpty();
    //     }

    //     void push(int data) {
    //         stack.addFirst(data);
    //     }

    //     int pop() {
    //         if(isEmpty()) {
    //             System.out.println("Stack is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return stack.removeFirst();
    //     }

    //     int peek() {
    //         if(isEmpty()) {
    //             System.out.println("Stack is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return stack.getFirst();
    //     }
    // }

    // public static void queueReversal(Queue<Integer> q) {
    //     Stack<Integer> stack = new Stack<>();

    //     while(!q.isEmpty()) {
    //         stack.push(q.remove());
    //     }

    //     while(!stack.empty()) {
    //         q.add(stack.pop());
    //     }
    // }

    // public static void interleave2HalvesOfAQueue(Queue<Integer> q) {
    //     Queue<Integer> temp = new LinkedList<>();
    //     int size = q.size();

    //     for(int i = 0; i < size / 2; i++) {
    //         temp.add(q.remove());
    //     }

    //     while(!temp.isEmpty()) {
    //         q.add(temp.remove());
    //         q.add(q.remove());
    //     }
    // }

    // public static void interleave2HalvesOfAQueue(Queue<Integer> q) {
    //     Queue<Integer> q1 = new LinkedList<>(), q2 = new LinkedList<>();
    //     int size = 0, i = 0;

    //     while(!q.isEmpty()) {
    //         q2.add(q.remove());
    //         size++;
    //     }

    //     while(i < size / 2) {
    //         q1.add(q2.remove());
    //         i++; 
    //     }
        
    //     while(!q1.isEmpty()) {
    //         q.add(q1.remove());
    //         q.add(q2.remove());
    //     }
    // }

    // public static char[] nonRepeatingLetter(String str) {
    //     Queue<Character> q = new LinkedList<>();
    //     int freqMap[] = new int[26], n = str.length();
    //     char arr[] = new char[n];

    //     for(int i = 0; i < n; i++) {
    //         char ch = str.charAt(i);
    //         freqMap[ch - 'a']++;
    //         q.add(ch);
    //         while(!q.isEmpty() && freqMap[q.peek() - 'a'] > 1) {
    //             q.remove();
    //         }
    //         arr[i] = q.isEmpty() ? '-' : q.peek();
    //     }
    //     return arr;
    // }

    // static class StackUsing2Queue {
    //     Queue<Integer> q1, q2;

    //     StackUsing2Queue() {
    //         q1 = new LinkedList<>();
    //         q2 = new LinkedList<>();
    //     }

    //     boolean isEmpty() {
    //         return q1.isEmpty();
    //     }

    //     void push(int data) {
    //         q1.add(data);
    //     }

    //     int pop() {
    //         if(isEmpty()) {
    //             System.out.println("Stack is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         int val = -1;
    //         while(!q1.isEmpty()) {
    //             val = q1.remove();
    //             if(!isEmpty()) {
    //                 q2.add(val);
    //             }
    //         }
    //         Queue<Integer> temp = q1;
    //         q1 = q2;
    //         q2 = temp;
    //         return val;
    //     }

    //     int peek() {
    //         if(isEmpty()) {
    //             System.out.println("Stack is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         int val = -1;
    //         while(!q1.isEmpty()) {
    //             val = q1.remove();
    //             q2.add(val);
    //         }
    //         Queue<Integer> temp = q1;
    //         q1 = q2;
    //         q2 = temp;
    //         return val;
    //     }
    }

    // static class StackUsing2Queue {
    //     Queue<Integer> q1, q2;

    //     StackUsing2Queue() {
    //         q1 = new LinkedList<>();
    //         q2 = new LinkedList<>();
    //     }

    //     boolean isEmpty() {
    //         return q2.isEmpty();
    //     }

    //     void push(int data) {
    //         while(!q2.isEmpty()) {
    //             q1.add(q2.remove());
    //         }
    //         q2.add(data);
    //         while(!q1.isEmpty()) {
    //             q2.add(q1.remove());
    //         }
    //     }

    //     int pop() {
    //         if(isEmpty()) {
    //             System.out.println("Stack is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return q2.remove();
    //     }

    //     int peek() {
    //         if(isEmpty()) {
    //             System.out.println("Stack is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return q2.peek();
    //     }
    // }

    // static class QueueUsing2Stacks {
    //     Stack<Integer> s1, s2;

    //     QueueUsing2Stacks() {
    //         s1 = new Stack<>();
    //         s2 = new Stack<>();
    //     }

    //     boolean isEmpty() {
    //         return s1.empty();
    //     }

    //     void enqueue(int data) {
    //         s1.push(data);
    //     }

    //     int dequeue() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         while(!s1.empty()) {
    //             s2.push(s1.pop());
    //         }
    //         int val = s2.pop();
    //         while(!s2.empty()) {
    //             s1.push(s2.pop());
    //         }
    //         return val;
    //     }

    //     int peek() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         while(!s1.empty()) {
    //             s2.push(s1.pop());
    //         }
    //         int val = s2.peek();
    //         while(!s2.empty()) {
    //             s1.push(s2.pop());
    //         }
    //         return val;
    //     }
    // }

    // static class QueueUsing2Stacks {
    //     Stack<Integer> s1, s2;

    //     QueueUsing2Stacks() {
    //         s1 = new Stack<>();
    //         s2 = new Stack<>();
    //     }

    //     boolean isEmpty() {
    //         return s2.empty();
    //     }

    //     void enqueue(int data) {
    //         while(!s2.empty()) {
    //             s1.push(s2.pop());
    //         }
    //         s2.push(data);
            
    //         while(!s1.empty()) {
    //             s2.push(s1.pop());
    //         }
    //     }

    //     int dequeue() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return s2.pop();
    //     }

    //     int peek() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return s2.peek();
    //     }
    // }
    
    // static class QueueUsing2Stacks {
    //     Stack<Integer> s1, s2;
        
    //     QueueUsing2Stacks() {
    //         s1 = new Stack<>();
    //         s2 = new Stack<>();
    //     }

    //     void enqueue(int data) {
    //         while(!s2.empty()) {
    //             s1.push(s2.pop());
    //         }
    //         s1.push(data);
    //     }

    //     int dequeue() {
    //         if(s1.empty() && s2.empty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         while(!s1.empty()) {
    //             s2.push(s1.pop());
    //         }
    //         return s2.pop();
    //     }
    // }

    // static class QueueUsingLL {
    //     static class Node {
    //         int data;
    //         Node next;
    //         Node(int data) {
    //             this.data = data;
    //             this.next = null;
    //         }
    //     }

    //     static Node front, rear;

    //     QueueUsingLL() {
    //         front = rear = null;
    //     }

    //     boolean isEmpty() {
    //         return front == null;
    //     }

    //     void enqueue(int data) {
    //         Node newNode = new Node(data);
    //         if(isEmpty()) {
    //             front = rear = newNode;
    //         } else {
    //             rear.next = newNode;
    //             rear = rear.next;
    //         }
    //     }

    //     int dequeue() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         if(front == rear) {
    //             rear = null;
    //         }
    //         int val = front.data;
    //         front = front.next;
    //         return val;
    //     }

    //     int peek() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return front.data;
    //     }

    //     void printQueue() {
    //         Node x = front;
    //         while(x != null) {
    //             System.out.print(x.data + " ");
    //             x = x.next;
    //         }
    //         System.out.println();
    //     }
    // }

    // static class CircularQueueUsingArr {
    //     static int queue[];
    //     public static int front, rear, size;

    //     public CircularQueueUsingArr(int n) {
    //         queue = new int[n];
    //         front = rear = 0;
    //         size = 0;
    //     }

    //     public boolean isEmpty() {
    //         return size == 0;
    //     }

    //     public void enqueue(int data) {
    //         if(size == queue.length) {
    //             System.out.println("Queue is Full");
    //             return;
    //         }
    //         if(isEmpty()) {
    //             front = rear = 0;
    //             queue[rear] = data;
    //         } else {
    //             rear = (rear + 1) % queue.length;
    //             queue[rear] = data;
    //         }
    //         size++;
    //     }

    //     public int dequeue() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         size--;
    //         int val = queue[front];
    //         front = (front + 1) % queue.length;
    //         return val;
    //     }

    //     public int peek() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return queue[front];
    //     }

    //     public void printQueue() {
    //         int i = front, j = 0;
    //         while(j < size) {
    //             System.out.print(queue[i] + " ");
    //             i = (i + 1) % queue.length;
    //             j++;
    //         }
    //         System.out.println();
    //     }
    // }

    // static class QueueUsingArr {
    //     static int queue[];
    //     public static int front = -1, rear = -1;

    //     public QueueUsingArr(int n) {
    //         queue = new int[n];
    //     }

    //     public static boolean isEmpty() {
    //         return rear == -1;
    //     }

    //     public void enqueue(int data) {
    //         if(rear == queue.length - 1) {
    //             System.out.println("Queue is Full");
    //             return;
    //         }
    //         if(isEmpty()) {
    //             front = ++rear;
    //             queue[front] = data;
    //         } else {
    //             queue[++rear] = data;
    //         }
    //     }

    //     public int dequeue() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         if(front == rear) {
    //             rear--;
    //             return queue[front--];
    //         }
    //         int idx = 0, val = queue[idx];
    //         while(rear != idx) {
    //             queue[idx] = queue[idx + 1];
    //             idx++;
    //         }
    //         rear--;
    //         return val;
    //     }

    //     public int peek() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return Integer.MIN_VALUE;
    //         }
    //         return queue[front];
    //     }

    //     public void printQueue() {
    //         int i = front;
    //         while(i <= rear) {
    //             System.out.print(queue[i++] + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // public static int maxAreaInHistogramSD(int heights[]) {
    //     int n = heights.length, maxArea = 0,
    //     smallL[] = new int[n],
    //     smallR[] = new int[n];
    //     Stack<Integer> stack = new Stack<>();

    //     for(int i = 0; i < n; i++) {
    //         while(!stack.empty() && heights[stack.peek()] >= heights[i]) {
    //             stack.pop();
    //         }
    //         smallL[i] = stack.empty() ? -1 : stack.peek();
    //         stack.push(i);
    //     }
    //     stack.clear();

    //     for(int i = n - 1; i >= 0; i--) {
    //         while(!stack.empty() && heights[stack.peek()] >= heights[i]) {
    //             stack.pop();
    //         }
    //         smallR[i] = stack.empty() ? n : stack.peek();
    //         stack.push(i);
    //     }

    //     for(int i = 0; i < n; i++) {
    //         int area = heights[i] * (smallR[i] - smallL[i] - 1);
    //         maxArea = Integer.max(maxArea, area);
    //     }
    //     return maxArea;
    // }

    // public static int maxAreaInHistogramOptd(int heights[]) {
    //     int n = heights.length, left = 0, right = n - 1, maxArea = 0,
    //     smallL[] = new int[n],
    //     smallR[] = new int[n];
    //     Stack<Integer> stack = new Stack<>();

    //     for(int i = 0; i < n; i++) {
    //         while(!stack.empty() && heights[stack.peek()] >= heights[i]) {
    //             stack.pop();
    //         }
    //         smallL[i] = stack.empty() ? -1 : stack.peek();
    //         stack.push(i);
    //     }
    //     stack.clear();

    //     for(int i = n - 1; i >= 0; i--) {
    //         while(!stack.empty() && heights[stack.peek()] >= heights[i]) {
    //             stack.pop();
    //         }
    //         smallR[i] = stack.empty() ? -1 : stack.peek();
    //         stack.push(i);
    //     }

    //     while(left <= right) {
    //         int width = right - left + 1, min;
    //         if(heights[left] < heights[right]) {
    //             min = (smallR[left] != -1 && smallR[left] < right) ? heights[smallR[left]] : heights[left];
    //             left++;
    //         } else {
    //             min = (smallL[right] != -1 && smallL[right] > left) ? heights[smallL[right]] : heights[right];
    //             right--;
    //         }
    //         maxArea = Integer.max(width * min, maxArea);
    //     }
    //     return maxArea;
    // }

    // public static int maxAreaInHistogram(int heights[]) {
    //     int n = heights.length, maxArea = 0;

    //     for(int i = 0; i < n; i++) {
    //         int min = Integer.MAX_VALUE;
    //         for(int j = i; j < n; j++) {
    //             min = Integer.min(min, heights[j]);
    //             maxArea = Integer.max(maxArea, min * (j - i + 1));
    //         }
    //     }
    //     return maxArea;
    // }

    // public static boolean checkDuplicateParenthesisSD(String str) {
    //     int n = str.length();
    //     Stack<Character> stack = new Stack<>();

    //     for(int i = 0; i < n; i++) {
    //         if(str.charAt(i) == ')') {
    //             int check = 0;
    //             while(stack.pop() != '(') {
    //                 check++;
    //             }
    //             if(check == 0) {
    //                 return true;
    //             }
    //         } else {
    //             stack.push(str.charAt(i));
    //         }
    //     }
    //     return false;
    // }

    // public static boolean checkDuplicateParenthesis(String str) {
    //     int n = str.length(), prevBraceL = 0, prevBraceR = 0;
    //     Stack<Integer> stack = new Stack<>();

    //     for(int i = 0; i < n; i++) {
    //         if(str.charAt(i) == '(') {
    //             stack.push(i);
    //         }
    //         else if(str.charAt(i) == ')') {
    //             if(prevBraceL - 1 == stack.peek() && prevBraceR + 1 == i) {
    //                 return true;
    //             } else {
    //                 prevBraceL = stack.pop();
    //                 prevBraceR = i;
    //             }
    //         }
    //     }

    //     return false;
    // }

    // public static boolean validParenthesis(String str) {
    //     int n = str.length();
    //     Stack<Character> stack = new Stack<>();

    //     for(int i = 0; i < n; i++) {
    //         if(str.charAt(i) == '(' || str.charAt(i) == '{' || str.charAt(i) == '[') {
    //             stack.push(str.charAt(i));
    //         } else {
    //             if(stack.empty()) {
    //                 return false;
    //             }
    //             if((stack.peek() == '(' && str.charAt(i) == ')')
    //                 || (stack.peek() == '{' && str.charAt(i) == '}')
    //                 || (stack.peek() == '[' && str.charAt(i) == ']')) 
    //             {
    //                     stack.pop();
    //             } else {
    //                 return false;
    //             }
    //         }
    //     }
    //     return stack.empty();
    // }

    // public static int[] nextGreaterEle(int arr[]) {
    //     int n = arr.length, nextGreater[] = new int[n];
    //     Stack<Integer> stack = new Stack<>();

    //     for(int i = n - 1; i >= 0; i--) {
    //         while(!stack.empty() && arr[stack.peek()] <= arr[i]) {
    //             stack.pop();
    //         }
    //         nextGreater[i] = stack.empty() ? -1 : arr[stack.peek()];
    //         stack.push(i);
    //     }
    //     return nextGreater;
    // } 

    // public static int[] stockSpan(int price[]) {
    //     int n = price.length, span[] = new int[n];
    //     Stack<Integer> stack = new Stack<>();

    //     for(int i = 0; i < n; i++) {
    //         while(!stack.empty() && price[stack.peek()] <= price[i]) {
    //             stack.pop();
    //         }
    //         span[i] = stack.empty() ? i + 1 : i - stack.peek();
    //         stack.push(i);
    //     }
    //     return span;
    // }

    // public static void reverseAStack(Stack<Integer> stack) {
    //     if(stack.empty()) {
    //         return;
    //     }
    //     int val = stack.pop();
    //     reverseAStack(stack);
    //     pushAtBottom(stack, val);
    // }
    
    // public static void pushAtBottom(Stack<Integer> stack, int data) {
    //     if(stack.empty()) {
    //         stack.push(data);
    //     } else {
    //         int val = stack.pop();
    //         pushAtBottom(stack, data);
    //         stack.push(val);
    //     }
    // }

    // public static String reverseAString(String str) {
    //     int n = str.length();
    //     Stack<Character> stack = new Stack<>();
    //     StringBuilder revStr = new StringBuilder();

    //     for(int i = 0; i < n; i++) {
    //         stack.push(str.charAt(i));
    //     }
    //     while(!stack.empty()) {
    //         revStr = revStr.append(stack.pop());
    //     }
    //     return revStr.toString();
    // }

    // public static void pushAtBottom(Stack<Integer> stack, int data) {
    //     if(stack.empty()) {
    //         stack.push(data);
    //     } else {
    //         int val = stack.pop();
    //         pushAtBottom(stack, data);
    //         stack.push(val);
    //     }
    // }
// }

// class StackUsingLL {
//     public static class Node {
//         int data;
//         Node next;
//         public Node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }

//     public static Node top;

//     public boolean isEmpty() {
//         return top == null;
//     }

//     public void push(int data) {
//         Node newNode = new Node(data);
//         if(isEmpty()) {
//             top = newNode;
//         } else {
//             newNode.next = top;
//             top = newNode;
//         }
//     }

//     public int pop() {
//         if(isEmpty()) {
//             System.out.println("Stack is empty");
//             return -1;
//         }

//         int val = top.data;
//         top = top.next;
//         return val;
//     }

//     public int peek() {
//         if(isEmpty()) {
//             System.out.println("Stack is empty");
//             return -1;
//         }

//         return top.data;
//     }
// }

// class StackUsingAL {
//     public static ArrayList<Integer> stack = new ArrayList<>();

//     public void push(int data) {
//         stack.add(data);
//     }

//     public int pop() {
//         return isEmpty() ? -1 : stack.remove(stack.size() - 1);
//     }

//     public int peek() {
//         return isEmpty() ? -1 : stack.get(stack.size() - 1);
//     }

//     public boolean isEmpty() {
//         return stack.size() == 0;
//     }
// }

// class DoubleLL {
//     public static class Node {
//         int data;
//         Node prev, next;
//         public Node(int data) {
//             this.data = data;
//             this.prev = this.next = null;
//         }
//     }

//     public static Node head, tail;
//     public static int size;

//     public void addFist(int data) {
//         size++;
//         Node newNode = new Node(data);
//         if(head == null) {
//             head = tail = newNode;
//         } else {
//             newNode.next = head;
//             head.prev = newNode;
//             head = newNode;
//         }
//     }

//     public void addLast(int data) {
//         size++;
//         Node newNode = new Node(data);
//         if(tail == null) {
//             tail = head = newNode;
//         } else {
//             newNode.prev = tail;
//             tail.next = newNode;
//             tail = newNode;
//         }
//     }

//     public int removeFirst() {
//         if(head == null) {
//             return Integer.MIN_VALUE;
//         }
//         size--;
//         int temp = head.data;
//         if(head == tail) {
//             head = tail = head.next;
//         } else {
//             head = head.next;
//             head.prev = null;
//         }
//         return temp;
//     }

//     public int removeLast() {
//         if(tail == null) {
//             return Integer.MIN_VALUE;
//         }
//         size--;
//         int temp = tail.data;
//         if(head == tail) {
//             head = tail = tail.prev;
//         } else {
//             tail = tail.prev;
//             tail.next = null;
//         }
//         return temp;
//     }

//     public void printLL() {
//         Node x = head;
//         while(x != null) {
//             System.out.print(x.data + " ");
//             x = x.next;
//         }
//         System.out.println();
//     }

//     public void printReverseLL() {
//         Node x = tail;
//         while(x != null) {
//             System.out.print(x.data + " ");
//             x = x.prev;
//         }
//         System.out.println();
//     }

//     public void reverse() {
//         Node curr = head;

//         while(curr != null) {
//             Node temp = curr.prev;
//             curr.prev = curr.next;
//             curr.next = temp;

//             curr = curr.prev;
//         }

//         Node temp = head;
//         head = tail;
//         tail = temp;
//     }
// }

// class LL {
//     public static class Node {
//         int data;
//         Node next;
//         public Node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }

//     public Node head, tail;

//     public int size;

//     public void addFirst(int data) {
//         size++;
//         if(head == null) {
//             head = tail = new Node(data);
//         } else {
//             Node temp = new Node(data);
//             temp.next = head;
//             head = temp;
//         }
//     }

//     public void addLast(int data) {
//         size++;
//         if(head == null) {
//             head = tail = new Node(data);
//         } else {
//             tail = tail.next = new Node(data);
//         }
//     }

//     public void printLL() {
//         Node x = head;
//         while(x != null) {
//             System.out.print(x.data + " ");
//             x = x.next;
//         }
//         System.out.println();
//     }

//     public void addAtIndex(int idx, int data) {
//         if(idx == 0) {
//             addFirst(data);
//         } else {
//             Node x = head;
//             int i = 0;
//             while(x.next != null && i != idx - 1) {
//                 x = x.next;
//                 i++;
//             }
//             if(x.next == null) {
//                 addLast(data);
//             } else {
//                 size++;
//                 Node temp = new Node(data);
//                 temp.next = x.next;
//                 x.next = temp;
//             }
//         }
//     }

//     public int removeFirst() {
//         if(head == null) {
//             System.out.println("Linked List is empty");
//             return Integer.MIN_VALUE;
//         }
//         size--;
//         int val = head.data;
//         if(head == tail) {
//             tail = null;
//         }
//         head = head.next;
//         return val;
//     }

//     public int removeLast() {
//         if(head == null) {
//             System.out.println("Linked List is empty");
//             return Integer.MIN_VALUE;
//         }
//         size--;
//         int val = head.data;
//         if(head == tail) {
//             head = tail = null;
//             return val;
//         }
//         Node x = head;
//         while(x.next.next != null) {
//             x = x.next;
//         }
//         val = x.next.data;
//         x.next = null;
//         tail = x;
//         return val;
//     }
    
//     public int search(int key) {
//         Node x = head;
//         int i = 0;
//         while(x != null) {
//             if(x.data == key) {
//                 return i;
//             }
//             i++;
//             x = x.next;
//         }
//         return -1;
//     }

//     public int search(int key, int i, Node currNode) {
//         if(currNode == null) {
//             return -1;
//         }
//         if(currNode.data == key) {
//             return i;
//         }
//         return search(key, i + 1, currNode.next);
//     }

//     public void reverse() {
//         Node curr = tail = head, prev = null;

//         while(head != null) {
//             head = head.next;
//             curr.next = prev;
//             prev = curr;
//             curr = head;
//         }
//         head = prev;
//     }

//     public int removeNthNodeFromEnd(int n) {
//         Node x, y = x = head;
//         int i = 1;
//         while(x != tail) {
//             if(i > n) {
//                 y = y.next;
//             }
//             i++;
//             x = x.next;
//         }
//         if(i == n) {
//             return removeFirst();
//         }
//         x = y.next;
//         y.next = y.next.next;
//         return x.data;
//     }

//     public void removeNthFromEnd(int n) {
//         int sz = 0;
//         Node x = head;
//         while(x != null) {
//             x = x.next;
//             sz++;
//         }

//         if(n == sz) {
//             head = head.next;
//             return;
//         }

//         int i = 1, dest = sz - n;
//         Node prev = head;
//         while(i < dest) {
//             prev = prev.next;
//             i++;
//         }
//         prev.next = prev.next.next;
//     }

//     public Node findMid() {
//         Node fast, slow = fast = head;
//         while(fast != null && fast.next != null) {
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         return slow;
//     }

//     public boolean checkPalindrome() {
//         if(head == null || head.next == null) {
//             return true;
//         }

//         Node curr = findMid(), prev = null, next = curr;
//         while(curr != null) {
//             next = next.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }

//         Node x = head, y = tail;
//         boolean isPalin = true;
//         while(y != null && x != null) {
//             if(x.data != y.data) {
//                 isPalin = false;
//             }
//             x = x.next;
//             y = y.next;
//         }

//         curr = next = tail;
//         prev = null;
//         while(curr != null) {
//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }

//         return isPalin;
//     }

//     public boolean detectALoop() {
//         Node slow, fast = slow = head;
//         while(fast != null && fast.next != null) {
//             fast = fast.next.next;
//             slow = slow.next;
//             if(slow == fast) {
//                 return true;
//             }
//         }
//         return false;
//     }

//     public void removeALoop() {
//         Node slow, fast, prev = fast = slow = head;
//         while(fast != null && fast.next != null) {
//             prev = slow;
//             fast = fast.next.next;
//             slow = slow.next;
//             if(slow == fast) {
//                 break;
//             }
//         }

//         slow = head;
//         while(fast != slow) {
//             prev = fast;
//             fast = fast.next;
//             slow = slow.next;
//         }
//         prev.next = null;
//     }

//     public Node findMid(Node start) {
//         Node fast = start.next, slow = start;
//         while(fast != null && fast.next != null) {
//             fast = fast.next.next;
//             slow = slow.next;
//         }
//         return slow;
//     }

//     public Node mergeSort(Node start) {
//         if(start != null && start.next != null) {
//             Node mid = findMid(start), subLL1 = start, subLL2 = mid.next;
//             mid.next = null;

//             subLL1 = mergeSort(subLL1);
//             subLL2 = mergeSort(subLL2);
//             start = merge(subLL1, subLL2);
//         }
//         return start;
//     }

//     public Node merge(Node subLL1, Node subLL2) {
//         Node start, curr = start = new Node(-1);

//         while(subLL1 != null && subLL2 != null) {
//             if(subLL1.data < subLL2.data) {
//                 curr = curr.next = subLL1;
//                 subLL1 = subLL1.next;
//             } else {
//                 curr = curr.next = subLL2;
//                 subLL2 = subLL2.next;
//             }
//         }

//         curr.next = (subLL1 == null) ? subLL2 : subLL1;
//         return start.next;
//     }

//     public void print(Node start) {
//         Node x = start;
//         while(x != null) {
//             System.out.print(x.data + " ");
//             x = x.next;
//         }
//         System.out.println();
//     }

//     public Node extract1stNode() {
//         Node x = head;
//         if(head == null) {
//             return null;
//         }
//         if(head.next == null) {
//             tail = head = head.next;
//             return x;
//         }

//         head = head.next;
//         return x;
//     }

//     public Node extractlastNode() {
//         Node x = head;
//         if(head == null) {
//             return null;
//         }
//         if(head.next == null) {
//             tail = head = head.next;
//             return x;
//         }

//         while(x.next != tail) {
//             x = x.next;
//         }
//         tail = x;
//         x = x.next;
//         tail.next = null;
//         return x;
//     }

//     public void zigZagLL() {
//         Node start, x = start = new Node(-1);

//         while(head != null) {
//             x = x.next = extract1stNode();
//             x = x.next = extractlastNode();
//         }
//         head = start.next;
//     }

//     public void zigZagLLOptd() {
//         Node start, x = start = new Node(-1),
//         mid = findMid();
//         reverse(mid);

//         while(head != null && tail != null) {
//             x = x.next = extractFirstNode();
//             x = x.next = extractLastNode();
//         }
//         head = start.next;
//     }

//     public Node extractFirstNode() {
//         if(head == null) {
//             return null;
//         }
//         Node x = head;
//         if(head == tail) {
//             tail = null;
//         }
//         head = head.next;
//         return x;
//     }

//     public Node extractLastNode() {
//         if(tail == null) {
//             return null;
//         }
//         Node x = tail;
//         if(head == tail) {
//             head = null;
//         }
//         tail = tail.next;
//         return x;
//     }

//     public void reverse(Node start) {
//         Node curr = start, prev = null;

//         while(start != null) {
//             start = start.next;
//             curr.next = prev;
//             prev = curr;
//             curr = start;
//         }
//     }

//     public void zigZag() {
//         Node mid = findMid(head);

//         reverse(mid.next);
//         mid.next = null;

//         Node left = head, right = tail, nextL, nextR;

//         while(left != null && right != null) {
//             nextL = left.next;
//             left.next = right;
//             nextR = right.next;
//             right.next = nextL;

//             left = nextL;
//             right = nextR;
//         }
//     }
// }

// class Complex {
//     int num1Rp, num1Ip, num2Rp, num2Ip;

//     Complex(int num1Rp, int num1Ip, int num2Rp, int num2Ip) {
//         this.num1Rp = num1Rp;
//         this.num1Ip = num1Ip;
//         this.num2Rp = num2Rp;
//         this.num2Ip = num2Ip;
//         System.out.println("1st Number = " + (num1Rp) + " + i" + (num1Ip));
//         System.out.println("2nd Number = " + (num2Rp) + " + i" + (num2Ip));
//     }
//     void sum() {
//         System.out.println((num1Rp + num2Rp) + " + i" + (num1Ip + num2Ip));
//     }
//     void diff() {
//         System.out.println((num1Rp - num2Rp) + " + i" + (num1Ip - num2Ip));
//     }
//     void prod() {
//         System.out.println((num1Rp * num2Rp - num1Ip * num2Ip) + " + i" + (num1Rp * num2Ip + num1Ip * num2Ip));
//     }
// }