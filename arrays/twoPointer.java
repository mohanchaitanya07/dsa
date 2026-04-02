//reverse an array using two pointers
//Two Pointer
public class twoPointer {

    public static void printArray(int arr[],int n){
    for(int i=0;i<n;i++){
        System.out.println(arr[i]+ " ");
        }
    }


    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6,7,8,9,10};

        System.out.println("Starting Array is: ");
        printArray(arr, arr.length);
        int i=0;
        int j = arr.length-1;
        while(i<j){
            int temp= arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }

        System.out.println("Reversed Array is: ");
        printArray(arr, arr.length);
    }
}
