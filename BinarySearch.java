import java.util.*;
// Time Complexity of Binary Search is Logarithmic.
public class BinarySearch{
    public static int binarySearch(int arr[],int key)
    {  int start=0;
       int end=arr.length-1;
        while(start<=end)
        {    int mid=(start+end)/2;
             if(arr[mid]==key)
             {
                return mid;
             }
             else if(arr[mid]<key)
             {
                start=mid+1;
             }else{
                end=mid-1;
             }
        }
        return -1;

    }
    public  static void main(String args[])
    {
        // Array must be sorted for binary  Search
        int valueArr[]={10,20,30,40,50,60,70,80,90,100};
        int keySearch=90;
        int index=binarySearch(valueArr,keySearch);
        if(index==-1)
        {
            System.out.println("Key is Not Found");
        }else{
            System.out.println("Key is found at index "+ (index+1));
        }
    }
} 