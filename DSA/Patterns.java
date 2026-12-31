package DSA;
import java.util.*;

public class Patterns {
    public static void p1(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void p2(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }
    public static void p3(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(i+1);
            }
            System.out.println();
        }
    }
    public static void p4(int n){
        for(int i=n;i>0;i--){
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void p5(int n){
        for(int i=n;i>0;i--){
            for(int j=0;j<i;j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }
    public static void p6(int n){
        for(int i=0;i<n;i++){
            for(int k=i;k<n-1;k++){
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void p7(int n){
        for(int i=0;i<n;i++){
            for(int k=0;k<i;k++){
                System.out.print(" ");
            }
            for(int j=0;j<2*(n-i-1)+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void p8(int n){
        for(int i=0;i<n;i++){
            for(int k=i;k<n-1;k++){
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=0;i<n;i++){
            for(int k=0;k<i;k++){
                System.out.print(" ");
            }
            for(int j=0;j<2*(n-i-1)+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void p9(int n){
        for(int i=0;i<2*n;i++){
            int star = i;
            if(i>n){
                star=2*n-i;
            }
            for(int j=0;j<star;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void p10(int n){
        for(int i=0;i<n;i++){
            int initial=0;
                if(i%2==0){
                    initial = 1;
                }
            for(int j=0;j<=i;j++){
                System.out.print(initial);
                initial = 1 - initial;
            }
            System.out.println();
        }
    }
    public static void p11(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            for(int k=0;k<2*(n-i);k++){
                System.out.print(" ");
            }
            for(int l=i;l>0;l--){
                System.out.print(l);
            }
            System.out.println();
        }
    }
    public static void p12(int n){
        int in = 1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(in+" ");
                in++;
            }
            System.out.println();
        }
    }
    public static void p13(int n){
        
        for(int i=1;i<=n;i++){
            char in = 'A';
            for(int j=1;j<=i;j++){
                System.out.print(in);
                in++;
            }
            System.out.println();
        }
    }
    public static void p14(int n){
        
        for(int i=n;i>0;i--){
            char in = 'A';
            for(int j=i;j>0;j--){
                System.out.print(in);
                in++;
            }
            System.out.println();
        }
    }
    public static void p15(int n){
        for(char i='A';i<='A'+n-1;i++){
            
            for(int j='A';j<=i;j++){
                System.out.print(i);
                
            }
            System.out.println();
        }
    }
    public static void p16(int n){
        for(int i=0;i<n;i++){
            for(int j=1;j<n-i;j++){
                System.out.print(" ");
            }
            char p = 'A';
            for(char j=0;j<2*i+1;j++){
                System.out.print(p);
                if(j<i){
                    p++;
                }
                else{
                    p--;
                }
            }
            System.out.println();
        }
    }
    public static void p17(int n){
        for(int i=0;i<n;i++){
            for(int j=n-i;j<=n;j++){
                System.out.print((char)('A'+j-1));
            }
            System.out.println();
        }
    }
    public static void p18(int n){
        for(int i=0;i<n/2;i++){
            for(int j=0;j<(n-2*i)/2;j++){
                System.out.print("*");
            }
            for(int k=0;k<2*i;k++){
                System.out.print(" ");
            }
            for(int l=0;l<(n-2*i)/2;l++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=0;i<n/2;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            for(int k=0;k<(n-2*(i+1));k++){
                System.out.print(" ");
            }
            for(int l=0;l<=i;l++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
    public static void p19(int n){
        for(int i=0;i<n/2;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            for(int k=0;k<(n-2*(i+1));k++){
                System.out.print(" ");
            }
            for(int l=0;l<=i;l++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=1;i<n/2;i++){
            for(int j=0;j<(n-2*i)/2;j++){
                System.out.print("*");
            }
            for(int k=0;k<2*i;k++){
                System.out.print(" ");
            }
            for(int l=0;l<(n-2*i)/2;l++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void p20a(int n){
        for(int i=0;i<n;i++){
            if(i==0 || i==n-1){
                for(int j=0;j<n;j++){
                System.out.print("*  ");
                }
            }
            else{
                System.out.print("*  ");
            for(int k=0;k<n-2;k++){
                System.out.print("   ");
            }
            System.out.print("*");
            }
            System.out.println();
        }   
    }
    public static void p20b(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0 || i==n-1 || j==0 || j==n-1){
                    System.out.print("*  ");
                }
                else
                System.out.print("   ");
            }
            System.out.println();
        }
    }
    public static void p21(int n){
        for(int i=0;i<2*n-1;i++){
            
            for(int j=0;j<2*n-1;j++){
            int top = i;
            int bottom = 2*n-2-i;
            int left = j;
            int right = 2*n-2-j;
            System.out.print(n-Math.min(Math.min(top, bottom),Math.min(left, right)));
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        // p1(5);
        // p2(5);
        // p3(5);
        // p4(5);
        // p5(5);
        // p6(5);
        // p7(4);
        // p8(5);
        // p9(5);
        // p10(5);
        // p11(4);
        // p12(5);
        // p13(5);
        // p14(5);
        // p15(5);
        // p16(4);
        // p17(10);
        // p18(10);
        // p19(20);
        // p20a(10);
        // p20b(5);
        p21(4);
    }
}
