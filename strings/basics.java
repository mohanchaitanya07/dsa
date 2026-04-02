public class basics {
    public static String modifyString(){
        StringBuilder sb1= new StringBuilder("Hello");

        //to append strings
        sb1.append("World");
        sb1.append("!");

        //to insert at specific index
        sb1.insert(5,"-");

        //to delete from specific index range to specific range
        sb1.delete(11,11);

        sb1.replace(5,12,"Java");

        sb1.reverse();

    
        System.out.println(sb1);
    }
    public static void main(String[] args){
        modifyString();
    }
}
