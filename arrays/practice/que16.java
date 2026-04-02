//check if all elements are positive or not
public class que16 {
    public static void main(String[] args){
        int arr[]={1,3,4,-2,19};
        boolean isPositive=true;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                isPositive=false;
                break;
            }
        }
        if(isPositive){
            System.out.println("All Elements are positive");
        }
        else{
            System.out.println("NO all are not positive");
        }
    }    
}
