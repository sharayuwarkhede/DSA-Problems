public class BubbleSort{
    public static void bubble_sort(int arr[]){

        int n=arr.length;

        for(int i=0;i<n;i++){
            
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp;
                    temp=arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]=temp;
                }
            }
            
        }
        //printing the array
        for (int num : arr){
            System.out.print( num + " ");
        }        
    }
    public static void main(){
        int arr[]= {49,50,23,7,29,19,45,25,90,246,146,67,14};
        bubble_sort(arr);

       }
}