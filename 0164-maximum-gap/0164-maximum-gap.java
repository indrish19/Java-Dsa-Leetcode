class Solution {
    public int maximumGap(int[] nums) {
        int n=nums.length;
        if(nums.length<2)
        {
            return 0;

        }
        Arrays.sort(nums);
        int Maxgap=0;
        for(int i=1;i<n;i++)
        {
           int gap=nums[i]-nums[i-1];
           Maxgap=Math.max(Maxgap,gap);
        }
        return Maxgap;
    }
}