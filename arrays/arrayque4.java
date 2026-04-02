//minimum element in array
public class arrayque4 {
    public static void main(String[] args){
        int arr[]={12,34,23,10,37};
        int minEle=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<minEle){
                minEle=arr[i];
            }   
        
        }
        System.out.println("Minimum element in the array is: "+minEle);
    }
}