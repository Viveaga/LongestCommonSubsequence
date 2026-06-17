public class LongCommonSubsequence {
    public static int lcs(String s1,String s2,int index1,int index2)
    {
        if(index1<0 || index2<0)
              return 0;
        if(s1.charAt(index1)==s2.charAt(index2))
        {
            return 1+lcs(s1,s2,index1-1,index2-1);
        }
        return Math.max(lcs(s1,s2,index1-1,index2),lcs(s1,s2,index1,index2-1));
    }
    public static void main(String[] args) {
        String s1="adebc";
        String s2="dcadb";
        int ans=lcs(s1,s2,s1.length()-1,s2.length()-1);
        System.out.println("The Longest Common Subsequence is :"+ans);
    }
}
