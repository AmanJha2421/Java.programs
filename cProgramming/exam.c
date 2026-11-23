#include<stdio.h>

int main(){

    // for(int i=0;i<5;i++){
    //     for(int k=0;k<5-i;k++){
    //         printf(" ");
    //     }
    //     for(int j=0;j<=2*i;j++){
    //         printf("*");
    //     }
    //     printf("\n");
    // }

    // int n;
    // printf("Write a number : \n");
    // scanf("%d",&n);
    // for(int i=2;i<(n/2);i++){
    //     if(n%i==0){
    //         printf("not prime");
    //         break;
    //     }
    // }
    // printf("%.6f",exp(1));
    // double x;
    // printf("Enter the value of x: ");
    // scanf("%lf", &x);
    // printf("e^%.2f = %.6f\n", x, exp(x));
    int arr[100],key,n;
    printf("Enter length : ");
    scanf("%d\n",&n);
    printf("Enter elements : ");
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }
    for(int i=1;i<n;i++){
        key = arr[i];
        for(int j=i-1;arr[j]>key && j>=0;j--){
            arr[j+1] = arr[j];
        }
        arr[i]=key;
    }
    printf("Sorted array : ");
    for(int i=0;i<n;i++){
        printf("%d ",arr[i]);
    }
    
    return 0;
}