public class Mergsort {
    static void mergsort(int[] arr,int low,int high){
        if(low==high){
            return;
        }
        int mid = (low+high)/2;
        mergsort(arr,low,mid);
        mergsort(arr,mid+1,high);
        merg(arr,low,mid,high);
    }
    static void merg(int[] arr,int low,int mid,int high){
        int[] tempArr = new int[high-low+1];
        int left = low;
        int right = mid+1;
        int index = 0;
        while(left<=mid&&right<=high){
            if(arr[left]<=arr[right]){
                tempArr[index]=arr[left];
                left++;
            }else{
                tempArr[index]=arr[right];
                right++;
            }
            index++;
        }
        while(left<=mid){
            tempArr[index]=arr[left];
            left++;
            index++;

        }
        while(right<=high){
            tempArr[index]=arr[right];
            right++;
            index++;
        }

        for(int i = 0; i<tempArr.length;i++){
            arr[low+i]=tempArr[i];
        }
    }
    public static void main(String[] args) {
        int[] arr = {9,3,4,5,61,2,9,87};
        mergsort(arr,0,7);
        System.out.print("soted arr: ");
        for(int num : arr){
            System.out.print(num+ " ");
        }
    }
    
}
