
import java.lang.reflect.Array;

public class ReBinarySort {
    public static void main(String[] args) {
        int recBin(int[],int key,int low,int high){
            static boolean sorted=false;
            if(low>high)return -1;
            int mid=(low+high)/2;
            if(arr[mid]==key) return mid;
            else if(arr[mid>key]) return recBin(arr,key,low,mid-1);
            else if(arr[mid>key]) return recBin(arr,key,mid-1,high);
           return -1;
        }
      
    
    }
    
    
}
