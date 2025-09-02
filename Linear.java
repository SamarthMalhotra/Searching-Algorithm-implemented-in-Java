//Time Complexity of Linear Search is Quadratic
import java.util.*;

public class Linear{
    public static int LinearSearch(int arr[], int key){
        for(int i=0;i<arr.length;i++){
                  if(arr[i]==key){
                    return i;
                  }
        }
        return -1;
    }
    public static void main(String args[]){
                 int arr[]={10,20,30,40,50,60,70,80};
                 int key=10;
                 int index=LinearSearch(arr,key);
                 if(index==-1){
                    System.out.println("Element is not found");
                 }else{
                    System.out.println("Element is Found at index:"+(index+1));
                 }
    }
}