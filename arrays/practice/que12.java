//print elements at even and odd indexes separately
public class que12{
    public static void main(String[] args){
        int[] arr ={1,2,3,4,5,6,7,8,9};
        System.out.println("Elements at even indexes:");
        for(int i=0;i<arr.length;i+=2){
            System.out.println(arr[i]);
        }
        System.out.println("Elements at odd indexes:");
        for(int i=1;i<arr.length;i+=2){
            System.out.println(arr[i]);
        }

    } 
}