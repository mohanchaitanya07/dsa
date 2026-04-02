//count how many times at a given number is present in an array
public class que5 {
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6,5,4,3,5,10};
        int count=0;
        int x=5;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                count++;
            }
        }
        System.out.println("Count is: "+count);
    }   
}
