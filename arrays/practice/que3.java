//print numbers greater than x
public class que3 {
    public static void main(String[] args){
        int arr[] ={1,2,3,4,5,6,7,8,9};
        int x=5;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>x){
                System.out.println(arr[i]);
            }
        }
    }
}

