class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        int[] preCount = new int[numCourses];
        Map<Integer, List<Integer>> preReq = new HashMap<>();

        for (int[] courses : prerequisites){

            preCount[courses[0]]++;
            preReq.putIfAbsent(courses[1], new ArrayList<>());
            preReq.get(courses[1]).add(courses[0]);

        }

        Deque<Integer> toTake = new ArrayDeque<>();

        for (int i = 0; i < preCount.length; i++){

            if (preCount[i] == 0){
                toTake.offer(i);
            }
        }

        int[] taken = new int[numCourses];
        int numTaken = 0;

        while (!toTake.isEmpty()){

            int currCourse = toTake.poll();
            taken[numTaken] = currCourse;
            numTaken++;
            List<Integer> preReqList = preReq.get(currCourse);

            if (preReqList != null){
                for (int nextCourse : preReqList){

                    preCount[nextCourse]--;
                    if (preCount[nextCourse] == 0){
                        toTake.offer(nextCourse);
                    }

                }
            }

        }

        return numTaken == numCourses ? taken : new int[]{};
        
    }
}
