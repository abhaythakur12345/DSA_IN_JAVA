class solution{
    String reverse_string(String str){
        char[] chararr=str.toCharArray();
        int l=0;
        int r=chararr.length-1;
        while(l<=r){
            char temp=chararr[l];
            chararr[l]=chararr[r];
            chararr[r]=temp;
            l++;
            r--;
        }
        String ans= new String(chararr);
        return ans;
        }

    }


public class Reverse_String{
    public static void main(String[] args) {
        solution obj=new solution();
        String str="ABHAY";
        String s=obj.reverse_string(str);
        System.out.println(s);
    }
}