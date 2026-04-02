public class arrayque1 {
    public static void main(String[] args) {
    int arr[]={12,23,34,11,56,67,29};
    boolean isfound=false; 

    for(int i=0;i<arr.length;i++){
        if(arr[i]==11){
            isfound=true;
            break;
        }
    }
    if(isfound){
        System.out.println("Element is found in the array");
    }
    else{
        System.out.println("Element is not found in the array");
    }
}
}