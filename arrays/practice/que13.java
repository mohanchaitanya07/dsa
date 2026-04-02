//count number of elements divided by 3, divided by 5 and divided by both 3 and 5

public class que13{
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        int count3=0;
        int count5=0;
        int count15=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%3==0){
                count3++;
            }
            if(arr[i]%5==0){
                count5++;
            }
            if(arr[i]%15==0){
                count15++;
            }
        }
        System.out.println("Number of elements divided by 3: " + count3);
        System.out.println("Number of elements divided by 5: " + count5);
        System.out.println("Number of elements divided by both 3 and 5: " + count15);
    }
}