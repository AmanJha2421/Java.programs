#include<stdio.h>
#include<string.h>

int main(){

    // FILE *fptr;
    // FILE *fpntr;
    // fptr = fopen("File1.txt","w");
    // fpntr = fopen("File2.txt","w");
    // fprintf(fptr,"%s","Hello");
    // fprintf(fpntr,"%s","World");
    // fclose(fptr);
    // fclose(fpntr);
    // fptr = fopen("File1.txt","r");
    // fpntr = fopen("File2.txt","a");
    // int ch[100];
    // fscanf(fptr,"%s",ch);
    // fputs(ch,fpntr);
    // fclose(fptr);
    // fclose(fpntr);

    for(int i=0;i<=3;i++){
        for(int l=0;l<i;l++){
            printf(" ");
        }
        printf("%d", i);
        for(int j=i-1;j>=0;j--){
            printf(" %d",j);
        }
        for(int k=1;k<=i;k++){
            printf(" %d",k);
        }
        printf("\n");
    }

    return 0;
}