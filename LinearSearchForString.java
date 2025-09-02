import java.util.*;
public class LinearSearchForString{
    
    public static int Search(String arr[],String value){
           for(int i=0;i<arr.length;i++){
            if(arr[i].equals(value)){
                return i;
            }
           }
           return -1;
    }
    public static void main(String args[]){
               String value[]={"Apple","Banana" ,"Papaya","Banana","Orange","Coconut","Strowbery"};
               Scanner sc=new Scanner(System.in);
               String key=sc.nextLine();
               int index=Search(value,key);
                  if(index==-1){
                         System.out.println("Element Not Found");
                  }else{
                    System.out.println("Element is Found at index :"+(index+1));
                  }
    }
}