import java.util.*;
public class FindMin{
    public static void main(String[] args){
        int[] arr={18,12,1,0,14,28};
        System.out.println(min(arr));
    }
    static int min(int[] arr){
        int ans=arr[1];
        for(int i=2;i<5;i++){
        if(arr[i]<ans){
            ans=arr[i];
        }
    }
    return ans;
}
}
