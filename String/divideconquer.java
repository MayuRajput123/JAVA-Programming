public class divideconquer {
    
    public static void printarr(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void mergesort(int arr[],int si, int ei){
        //basecase
        if(si >= ei){
            return;
        }

        int mid = si+(ei-si)/2;
        mergesort(arr, si, mid);
        mergesort(arr, mid+1, ei);
        merge(arr,si,mid,ei);
    }

    public static void merge(int arr[], int si, int mid, int ei){
        int temp[] = new int [ei-si+1];
        int i = si;
        int j = mid +1;
        int k = 0;

        while(i <= mid && j <= ei){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++; 
            }
            else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        //excess element in left part
        while(i <= mid){
            temp[k++] = arr[i++];
        }

        //excess element in right part
        while(j <= ei){
            temp[k++] = arr[j++];
        }
 
        //copy temp array ele to original arry
        for(k = 0 , i = si; k < temp.length ; k++, i++){
            arr[i] = temp[k];
        }

    }

    public static void quicksort(int arr[],int si,int ei){
        //BC
        if(si >= ei){
            return;
        }
        //kam
        int pindx = partision(arr,si,ei);
        quicksort(arr, si, pindx-1);//left part
        quicksort(arr, pindx+1, ei);//right part
    }

    public static int partision(int arr[],int si, int ei){
        int pivot = arr[ei];
        int i = si - 1;//to make position for elements
        for(int j = si; j <ei; j++){
            if(arr[j]<=pivot){
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        //to fix the position of pivot
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;
        return i;
    }

    public static int searchinsortedrotatedarray(int arr[],int tar, int si, int ei){
        //BC
        if(si > ei){
            return -1;
    
        }
        int mid = si +(ei - si)/2;
        //case found
        if(arr[mid] == tar){
            return mid;
        }

        //mid on line l1
        if(arr[si] <= arr[mid]){
            //case a left part
            if(arr[si] <= tar && tar <= arr[mid]){
                return searchinsortedrotatedarray(arr, tar, si, mid - 1);
            }
             //case b right part
            else{
                return searchinsortedrotatedarray(arr, tar, mid+1, ei);
            }

        }
                //mid on line l2

        else{
            // if(arr[mid] <= tar && tar <= arr[ei]){

            //     //case a left part
            //     return searchinsortedrotatedarray(arr, tar, si, mid - 1);

            // }
            // else{
            //     //case b right part
            //     return searchinsortedrotatedarray(arr, tar, mid +1, ei);
            // }
            if (arr[mid] < tar && tar <= arr[ei]) {
                return searchinsortedrotatedarray(arr, tar, mid +1, ei);
            }
            // Case B: Target lies in the left part
            else {
                return searchinsortedrotatedarray(arr, tar, si,mid-1);
            }
        }
    }
    public static void main(String args[]){
        int arr[] = {4,5,6,7,0,1,2};
        //mergesort(arr, 0, arr.length-1);
        // quicksort(arr, 0, arr.length-1);
        // printarr(arr);
        System.out.println(searchinsortedrotatedarray(arr, 0, 0, arr.length-1));
    }
}
