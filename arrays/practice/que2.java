//count odd and even numbers in array
public class que2 {
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6,7,8,9};
        int oddCount=0;
        int evenCount=0;
        for(int i=0;i<arr.length;i++){
            if (arr[i]%2==0){
                evenCount++;
            }
            else{
                oddCount++;

            }
        }
        System.out.println("Number of odd numbers in array is: "+oddCount);
        System.out.println("Number of even numbers in array is: "+evenCount);
    }
}
