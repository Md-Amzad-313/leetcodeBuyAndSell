class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int [] leftMax=new int[n];
        leftMax[0]=height[0];
        for(int i=1;i<n;i++){
            leftMax[i]= Math.max(height[i],leftMax[i-1]);
        }
        int [] RightMax=new int[n];
        RightMax[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            RightMax[i]=Math.max(height[i],RightMax[i+1]);
        }
        int trapWater=0;
        for(int i=0;i<n;i++){
            int WaterLevel=Math.min(leftMax[i],RightMax[i]);
            trapWater += WaterLevel-height[i];
        }
        return trapWater;
    }
}
