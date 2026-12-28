class Solution {
    public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(b[0], a[0])); //max heap for 1st element by 0
        
        int n = difficulty.length;
        int m = worker.length;

        //O(n)
        for(int i=0; i<n; i++){
            int diff = difficulty[i];
            int prof = profit[i];

            maxHeap.offer(new int[]{prof, diff});
        }

        //O(nlogn)
        Arrays.sort(worker);
        int x = m-1;

        int i = 0;
        int totalProfit = 0;
        //O(m * log(n))
        while(i < m && !maxHeap.isEmpty()){
            if(maxHeap.peek()[1] > worker[x]){
                maxHeap.poll();
            }
            else{
                totalProfit += maxHeap.peek()[0];
                i++;
                x--;
            }
        }

        return totalProfit;
    }
}