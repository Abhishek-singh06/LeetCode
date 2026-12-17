class Solution {
    public int[][] diagonalSort(int[][] mat) {
        List<List<Integer>> ans=new ArrayList<>();
        int l=mat.length;
        int l1=mat[0].length;
        for(int i=0;i<l;i++)
        {
            int p=i;
            int q=0;
            List<Integer> temp=new ArrayList<>();
           while(p<l && q<l1)
            {
               temp.add(mat[p++][q++]);
            }
            Collections.sort(temp);
            ans.add(temp);
        }
           for(int i=1;i<l1;i++)
        {
            int p=0;
            int q=i;
            List<Integer> temp=new ArrayList<>();
           while(p<l && q<l1)
            {
               temp.add(mat[p++][q++]);
            }
            Collections.sort(temp);
            ans.add(temp);
        }
        int[][] ans1=new int[l][l1];
        for(int i=0;i<ans.size();i++)
        {
            int p=0;
            int q=0;
            if(i<l)
            {
                p=i;
            }
            else
            {
                q=i-l+1;
            }
            for(int j=0;j<ans.get(i).size();j++)
            {
               int t =ans.get(i).get(j);
               ans1[p++][q++]=t;
            }
        }
        return ans1;
    }
}