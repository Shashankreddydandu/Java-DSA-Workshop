public class insertionSortProblem {
    static void insertionSort(int[] arr) {
        int n = arr.length;
        for(int i = 1; i<n; i++) {
            int j = i;
            while(j > 0 && arr[j] < arr[j-1]){
                //swap
                int temp = arr[j];
                arr[j] =arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
    }
    static void printArray(int[] arr) {
        for(int i : arr){
            System.out.print(i + " ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {4,3,5,1,2,6};
        System.out.println("Array before insertionsort");
        System.out.println();//Line break
        printArray(arr);
        insertionSort(arr);
        System.out.println("Array afer insertionsort");
        printArray(arr); 
    }
}
