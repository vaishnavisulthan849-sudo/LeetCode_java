class Solution {
    public int findJudge(int n, int[][] trust) {
        int [] res = new int[n + 1];

        //traverse through the array out degree - 1; indegree +1
        for(int i = 0 ; i < trust.length; i++){
            int a = trust[i][0];
            int b = trust[i][1];

            res[a]--;
            res[b]++;
            
        }
        //if component has n - 1 value return that index else return -1
        for(int i = 1; i <= n; i++){
            if(res[i] == n - 1){
                return i;
            }
        }
        return - 1;
    }
}