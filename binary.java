public static void main(String[] args){
    int low=0;
    int high=18;
    int key=0;
    while(low<=high){
        int mid=(low+high)/2;
        if(key==mid){
            System.out.println("key");
            break;
        }
        else if(mid > key){
            high = mid-1;
        }
        else{
            low = mid+1;
        }
    }
}