// average of elements of array
public class que1{
    public static void main(String[] args){
        int arr[] ={1,2,3,4,5};
        int sum=0;
        float average=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        average = (float)sum/arr.length;
        System.out.println("Average of elements of array is: "+average);
    }
}