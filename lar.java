package arays;

public class lar {
    public static void main(String[] args){
        int []arr = {1,2,124,32,34,43,243,43,354,43,243,5342,3342,4334};
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;
         for(int i =0;i<arr.length;i++){
             if(arr[i]>first){
                 third=second;
                 second=first;
                 first=arr[i];
             }else if(arr[i]<first&& arr[i]>second){
                 third=second;
                 second=arr[i];
             }else if(arr[i]<second&&arr[i]>third){
                 third=arr[i];
             }
         } System.out.print("third largest :" + third);

    }
}
