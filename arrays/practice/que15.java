//difference between max and min element in an array
public class que15{
    public static void main(String[] args){
        int arr[]={1,3,2,4,5,6,10,9};
        int maxEle = Integer.MIN_VALUE;
        int minEle = Integer.MAX_VALUE;
        int diff;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>maxEle){
                maxEle = arr[i];
            }
             if(arr[i]<minEle){
                minEle=arr[i];
            }
        }
        diff = maxEle-minEle;
        System.out.println("Difference is: "+diff);
    }
}
