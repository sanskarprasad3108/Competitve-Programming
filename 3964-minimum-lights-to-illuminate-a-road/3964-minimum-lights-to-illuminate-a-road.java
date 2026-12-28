class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int diff[]=new int[n+1];
        for(int i=0;i<n;i++){
            int v=lights[i];
            if(v>0){
                int left=Math.max(0,i-v);
                int r=Math.min(n-1,i+v);
                diff[left]++;
                diff[r+1]--;
            }
        }
        boolean[] canSee=new boolean[n];
        int cur=0;
        for(int i=0;i<n;i++){
            cur+=diff[i];
            canSee[i]=cur>0;
        }
        int ans=0;
        int i=0;
        while(i<n){
            if(canSee[i]){
                i++;
                continue;
            }
            ans++;
            int bulb=Math.min(n-1,i+1);
            int covered=Math.min(n-1,bulb+1);
            i++;
            while(i<=covered){
                i++;
            }
        }
        return ans;
    }
}