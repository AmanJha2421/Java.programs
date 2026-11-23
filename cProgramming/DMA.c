#include<stdio.h>
#include<stdlib.h>

int main(){

    float *ptr;
    ptr = (float *)malloc(5*sizeof(float));
    ptr[0] = 21.24;
    ptr[1] = 24.21;
    ptr[2] = 34.45;
    ptr[3] = 45.56;
    ptr[4] = 98.134;
    for(int i=0;i<5;i++){
        printf("%.2f\n",ptr[i]);
    }



    return 0;
}