#include<stdio.h>
int binarySearch(int arr[],int n, int key);

int main(){
    int arr[100],n,key;
    printf("Enter number of elements : ");
    scanf("%d",&n);
    printf("Enter array elements : ");
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }
    printf("Enter key : ");
    scanf("%d",&key);
    int result = binarySearch(arr,n,key);
    printf("Index : %d",result);

    return 0;
}
int binarySearch(int arr[],int n, int key){
    int low =0, high =n-1,mid;
    while(low<=high){
        mid = (low+high)/2;
        if(low==high){
            return low;
        }
        else if(arr[mid]==key){
            return mid;
        }
        else if(arr[mid]<key){
            low = mid+1;
        }
        else{
            high = mid-1;
        }
    }
}

