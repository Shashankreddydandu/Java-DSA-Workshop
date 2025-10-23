import java.util.Scanner;
public class countsort {
    static void printArray(int[] arr) {
        for(int i = 0; i< arr.length; i++) {
            if(i < arr.length){
                System.out.print(arr[i] + " ");
            }
        }
    }
    static int findMax(int[] arr) {
        int max = arr[0];
        for(int i = 1; i< arr.length ; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    static void countSort(int[] arr) {
        int n = arr.length;
        int[] output = new int[n];
        int max = findMax(arr);
        int count[] = new int[max+1];
        for(int i = 0; i<arr.length ; i++) {
            count[arr[i]]++;
        }
        //Make prefix sum arraya of count array
        for(int i = 1; i<count.length; i++) {
            count[i] += count[i-1];
        }
        //find the index of each element in the orgonal array
        //in the output array
        for(int i = n-1; i>=0 ; i--) {
            int idx = count[arr[i]] - 1;
            output[idx] = arr[i];
            count[arr[i]]--;
        }
        //copy all the elements of output to arr
        for(int i = 0; i< n ;i++) {
            arr[i] = output[i];
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of Array");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Array before count sort: ");
        printArray(arr);
        System.out.println();
        countSort(arr);
        System.out.println("Array before count sort: ");
        printArray(arr);
    }
}