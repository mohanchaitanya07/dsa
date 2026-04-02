public class basics{
    public static void main(String[] args){
        int arr[] = {12,24,35,13,28}; //static declaration
        int arr2[] =new int[5]; //dynamic declaration

        arr2[0]=12;
        arr2[1]=24;
        arr2[2]=89;
        arr2[3]=13;
        arr2[4]=28;

        System.out.println(arr2[3]);

        for (int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

        int arr3[][]={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        for(int i=0;i<arr3.length;i++){
            for(int j=0;j<arr3[i].length;j++){
                System.out.println(arr3[i][j]);
            }
        }  
    }
}