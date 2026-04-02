//maximum element in array
public class arrayque3 {
    public static void main(String[] args) {
        int arr[]={12,4,56,78,90};
        int maxEle = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>maxEle){
                maxEle=arr[i];
            }
        }
        System.out.println("Maximum element in the array is: "+maxEle);

    }
}
