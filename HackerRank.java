import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashSet;
// class hecker<G1,G2>{
//     public void PrintArray(G1[] g1, G2[] g2){
//         for(int i=0;i<g1.length;i++){
//             System.out.println(g1[i]);
//         }
//         for(int i=0;i<g2.length;i++){
//             System.out.println(g2[i]);
//         }
//     }
import java.util.LinkedList;
    
// }
public class HackerRank {
    static boolean isAnagram(String a, String b) {
        String st1 = a.toLowerCase();
        String st2 = b.toLowerCase();
        LinkedList<Integer> l1 = new LinkedList<>();
        LinkedList<Integer> l2 = new LinkedList<>();
        if(st1.length()!=st2.length()){return false;}
        for(int i=0;i<st1.length();i++){
            l1.add((int)st1.charAt(i));
        }
        for(int j=0;j<st2.length();j++){
            l2.add((int)st2.charAt(j));
        }
        while(!l1.isEmpty()&&!l2.isEmpty()){
        if(l1.contains(l2.element()) && st1.length()==st2.length()){
            l1.remove(Integer.valueOf(l2.element()));
            l2.removeFirst();
        }
        else{
            return false;
        }
    }
        return true;
    }
// public static boolean canWin(int leap, int[] game){
//     LinkedList<Integer> toTry = new LinkedList<>();
//     ArrayList<Integer> Visited = new ArrayList<>();
//     boolean result = false;
//     int n = game.length;
//     toTry.add(0);
//     while(!toTry.isEmpty()){
//         int index = toTry.pop();
//         if((index+1)>=n || (index+leap)>=n ){
//             result = true;
//             break;
//         }
//         int[] arr = {index-1,index+leap,index+1};
//         for(int e : arr){
//             if(e>=0 && !Visited.contains(e) && game[e]==0){
//                 toTry.push(e);
//             }
//         }
//         Visited.add(index);
//     }
//     return result;
// }

// static String large(int n,String st){
    // int temp = st.charAt(0);
    // int index = 0;
    // for(int i=0;i<st.length()-n+1;i++){
    //     if(st.charAt(i)>temp){
    //         temp = st.charAt(i);
    //         index = i;
    //     }
    //     else if(st.charAt(i)==temp){
    //         for(int j=i;j<i+n-1;j++){ 
    //             if(st.charAt(j+1)>st.charAt(index+j-i+1)){
    //                 temp = st.charAt(i);
    //                 index = i;
    //             }
    //         }
    //     }
    // }
    // return st.substring(index,index+n);

// static String getSmallestAndLargest(String st,int n){
//     int temp = st.charAt(0);
//     int index = 0;
//     for(int i=0;i<st.length()-n+1;i++){
//         if(st.charAt(i)<temp){
//             temp = st.charAt(i);
//             index = i;
//         }
//         else if(st.charAt(i)==temp){
//             for(int j=i;j<n+i-1;j++){ 
//                 if(st.charAt(j+1)<st.charAt(index+j-i+1)){
//                     temp = st.charAt(i);
//                     index = i;
//                     break;
//                 }
//                 else if (st.charAt( j + 1) > st.charAt(index + j-i + 1)) {
//                         break;
//                     }
//             }
//         }
//     }
//     // return st.substring(index,index+n);
//     int temp1 = st.charAt(0);
//     int index1 = 0;
//     for(int i=0;i<st.length()-n+1;i++){
//         if(st.charAt(i)>temp1){
//             temp1 = st.charAt(i);
//             index1 = i;
//         }
//         else if(st.charAt(i)==temp1){
//             for(int j=i;j<i+n-1;j++){ 
//                 if(st.charAt(j+1)>st.charAt(index1-i+j+1)){
//                     temp1 = st.charAt(i);
//                     index1 = i;
//                     break;
//                 }
//                 else if (st.charAt( j + 1) < st.charAt(index1-i + j + 1)) {
//                         break;
//                     }
//             }
//         }
//     }
//     return st.substring(index,index+n)+"\n"+st.substring(index1,index1+n);
// }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // String[] arr = new String[2];
        // arr[0] = sc.nextLine();
        // arr[1] = sc.nextLine();
        // int arr1 = arr[0].length();
        // int arr2 = arr[1].length();
        // System.out.println(arr1+arr2);
        // int small = Math.min(arr1,arr2);
        // for(int i=0;i<small;i++){
        //     int a = arr[0].charAt(i);
        //     int b = arr[1].charAt(i);
        //     if(a>b){
        //         System.out.println("Yes");
        //         break;
        //     }
        //     else if(b>a){
        //         System.out.println("No");
        //         break;
        //     }
        //     else if(a==b){
        //         if(i==(small-1)){
        //             System.out.println("No");
        //             break;
        //         }
        //         continue;
        //     }
        // }
        // String a = arr[0].substring(0,1);
        // String b = arr[1].substring(0,1);
        // System.out.println(arr[0].replaceFirst(a,a.toUpperCase())+" "+arr[1].replaceFirst(b,b.toUpperCase()));


        // String st = sc.next();
        // int start = sc.nextInt();
        // int end = sc.nextInt();
        // System.out.println(st.substring(start,end));
        
        // String st = sc.next();
        // int n = sc.nextInt();
        // System.out.println(getSmallestAndLargest(st, n));
        // int t = sc.nextInt();
        // for(int i=0;i<t;i++){
        //     try {
        //         long x = sc.nextLong();
        //         System.out.println(x+" can be fitted in:");
        //     if(x>=-128 && x<=127){
        //         System.out.println("* byte");
        //     }
        //     if(x>=-32768 && x<=32767){
        //         System.out.println("* short");
        //     }
        //     if(x>=-Math.pow(2,31) && x<=(Math.pow(2,31)-1)){
        //         System.out.println("* int");
        //     }
        //     if(x>=-Math.pow(2,63) && x<=(Math.pow(2,63)-1)){
        //         System.out.println("* long");
        //     }
                
        //     } catch (Exception e) {
        //         System.out.println(sc.next()+" can't be fitted anywhere.");
        //     }
            
        // }
        // String st = sc.next();
        // int n = st.length();
        // int result = 0;
        // for(int i=0;i<n/2;i++){
        //     if(st.charAt(i)!=st.charAt(n-1-i)){
        //         result++;
        //         break;
        //     }
        // }
        // if(result==1){
        //     System.out.println("No");
        // }
        // else{
        //     System.out.println("Yes");
        // }
        // System.out.println("Enter length");
        // int n = sc.nextInt();
        // System.out.println("enter elements");
        // int[] arr = new int[n];
        // for(int i=0;i<n;i++){
        //     arr[i] = sc.nextInt();
        // }
        // int count = 0;
        // for(int i=0;i<n;i++){
        //     int sum =arr[i];
        //     if(sum<0){
        //         count++;
        //     }
        //     for(int j=i+1;j<n;j++){
        //         sum = sum+arr[j];
        //         if(sum<0){
        //             count++;
        //             // sum=arr[i];
        //         }
        //     }
        // }
        // System.out.println(count);
        // int[][] arr1 = new int[6][6];
        // for(int i=0;i<arr1.length;i++){
        //     for(int j=0;j<arr1.length;j++){
        //         arr1[i][j] = sc.nextInt();
        //     }
        // }
        // int Final = Integer.MIN_VALUE;
        // for(int i=0;i<arr1.length-2;i++){
        //     for(int j=0;j<arr1.length-2;j++){
        //         int sum = 0;
        //         sum+=arr1[i][j]+arr1[i][j+1]+arr1[i][j+2]+arr1[i+1][j+1]+arr1[i+2][j]+arr1[i+2][j+1]+arr1[i+2][j+2];
        //         if(sum>Final){
        //             Final = sum;
        //         }
        //     }
        // }
        // System.out.println(Final);
        // ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        // System.out.print("Enter no. of ArrayLists : ");
        // int n = sc.nextInt();
        // for(int i=0;i<n;i++){
        //     arr.add(new ArrayList<>());
        //     int t = sc.nextInt();
        //     for(int j=0;j<t;j++){
        //         arr.get(i).add(sc.nextInt());
        //     }
        // }
        // System.out.println(arr);
        // System.out.print("Enter no. of queries : ");
        // int q = sc.nextInt();
        // for(int i=0;i<q;i++){
        //     try {
        //         System.out.println(arr.get(sc.nextInt()-1).get(sc.nextInt()-1)); 
        //     } catch (Exception e) {
        //         System.out.println("ERROR!");
        //     }
        // // }
        // int q = sc.nextInt();
        // while (q-- > 0) {
        //     int n = sc.nextInt();
        //     int leap = sc.nextInt();
            
        //     int[] game = new int[n];
        //     for (int i = 0; i < n; i++) {
        //         game[i] = sc.nextInt();
        //     }

        //     System.out.println( (canWin(leap, game)) ? "YES" : "NO" );
        // }
        // sc.close();
        // ArrayList<Integer> ele = new ArrayList<>();
        // int n = sc.nextInt();
        // for(int i=0;i<n;i++){
        //     ele.add(sc.nextInt());
        // }
        // int q = sc.nextInt();
        // for(int j=0;j<q;j++){
        //     String var = sc.next();
        //     sc.nextLine();
        //     if(var.equals("Insert")){
        //         int index = sc.nextInt();
        //         int value = sc.nextInt();
        //         ele.add(index,value);
        //     }
        //     else if(var.equals("Delete")){
        //         int ind = sc.nextInt();
        //         ele.remove(ind);
        //     }
        // }
        // for(int i=0;i<ele.size();i++){
        //     System.out.print(ele.get(i)+" ");
        // }
        // hecker<Integer,String> loop = new hecker<>();
        // Integer[] arr = {1,2,3};
        // String[] arr1 = {"Hello","World"};
        // loop.PrintArray(arr, arr1);
        // int t = sc.nextInt();
        // String [] pair_left = new String[t];
        // String [] pair_right = new String[t];
        
        // for (int i = 0; i < t; i++) {
        //     pair_left[i] = sc.next();
        //     pair_right[i] = sc.next();
        // }
        // HashSet<String> st = new HashSet<>(t);
        // for(int i=0;i<t;i++){
        //     st.add(pair_left[i]+" "+pair_right[i]);
        //     System.out.println(st.size());
        // }
        if(isAnagram(sc.nextLine(),sc.nextLine())){
            System.out.println("Anagram");
        }
        else{System.out.println("Not Anagram");}

    }
}
