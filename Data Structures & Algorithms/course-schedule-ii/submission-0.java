class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        List<List<Integer>> req = new ArrayList<>();
        int [] indegree = new int[numCourses];
        int [] res = new int[numCourses];
        int k = 0;

        for(int i = 0; i < numCourses; i++){
            req.add(new ArrayList<>());
        }

        for(int [] r : prerequisites){
            req.get(r[1]).add(r[0]);
            indegree[r[0]]++;
        }

        Queue<Integer> q = new LinkedList<>();


        for(int i = 0; i < numCourses; i++){
            if(indegree[i] == 0){
                res[k] = i;
                k++;
                q.add(i);
            }
        }

        while(!q.isEmpty() && k < numCourses){
            int node = q.poll();
            List<Integer> temp = req.get(node);

            for(int ele : temp){
                indegree[ele]--;
                if(indegree[ele] == 0){
                    res[k] = ele;
                    k++;
                    q.add(ele);
                }
            }
            
        }
        return k == numCourses ? res : new int[0];     
    }
}
