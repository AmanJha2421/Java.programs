class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] index = new int[2];
        for(int i=0;i<nums.length-1;i++){
            index[0] = i;
            for(int j=i+1;j<nums.length;j++){
                if((nums[i]+nums[j])==target){
                    index[1]=j;
                    break;
                }
                if(index[1]>0){
                    break;
                }
            }
        }
        return index;
    }
    public int[] addTwoNumbers(int[] l1, int[] l2) {
        int num1=0;
        int num2=0;
        for(int i=0;i<l1.length;i++){
            num1=num1+l1[l1.length-1-i];
            if(i<l1.length-1){
                num1 = num1*10;
            }
        }
        for(int i=0;i<l2.length;i++){
            num2=num2+l1[l2.length-1-i];
            if(i<l2.length-1){
                num2 = num2*10;
            }
        }
        int result = num1+num2;
        int count=0;
        for(int i=0;result>=1;i++){
            result = result%10;
            count++;
        }
        int[] output = new int[count];
        for(int i=0;result>0;i++){
            if(result<10){
                output[i] = result;
                break;
            }
            output[i] = result%10;
            result = result/10;
        }
        return output;
    }
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int Final = 1;
        for(int i=0;i<n;i++){
            int temp = 1;
            int li = i;
            int a = s.charAt(i);
            for(int j=i+1;j<n;j++){
                if(a==s.charAt(j)){                     //"mcsokjedowix"
                    break;
                }
                li++;
                temp++;
            }
            for(int k=i+1;k<li;k++){
                    if(s.charAt(i+1)==s.charAt(k+1)){
                        temp = temp - li + i+2;
                        break;
                    }
                }
                if(Final<temp){
                Final=temp;
                }
        }
        return Final;
    }
}