//create new array contianing even numbers from the given array
public class que7 {
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6,5,4,3,5,10};
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                count++;
            }
        }
        int even[] = new int[count];
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even[index]=arr[i];
                index++;
            }
        }

        System.out.println("New Array is:");
        for(int i=0;i<even.length;i++){
            System.out.print(even[i]+" ");
        }
        System.out.println();
    }
    
}
