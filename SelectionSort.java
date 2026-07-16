public class SelectionSort {
    //to perform selection sort
    public static void selection_sort(int arr[]){

        int n=arr.length;

        for(int i=0;i<n-1;i++){
            int minindex=i;
            
            for(int j=i+1;j<n-1;j++){//we get index of smallest element of the array
                if(arr[j]<arr[minindex]){
                    minindex = j; //Update minIndex if smaller is found     
                }
            }
            //swapping of the first element of unsorted list and smallest
            int temp;
            temp=arr[minindex];
            arr[minindex]=arr[i];
            arr[i]=temp;

        }
        //printing the array
        for (int num : arr){
            System.out.print( num + " ");
        }        
    }
    public static void main(){
        int arr[]= {49,50,23,7,29,19,45};
        selection_sort(arr);

       }
    
}
