

public class Swapping {
    public static void main(String args[]){
        int arr[]={2,5,7,9};
        
        for (int num:arr){
             System.out.print(num + " ");
        }

        System.out.print("\n");

        int temp;
        temp = arr[3];
        arr[3]=arr[0];
        arr[0]=temp;

        for (int num : arr){
            System.out.print( num + " ");
        }    
    }
}    

