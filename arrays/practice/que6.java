//replace all negative numbers with 0
public class que6 {
    public static void main(String[] args){
        int arr[]={1,-2,3,-4,5,-6,5,-4,3,-5,10};
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                arr[i]=0;
            }
        }
        System.out.println("New Array is: ");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
