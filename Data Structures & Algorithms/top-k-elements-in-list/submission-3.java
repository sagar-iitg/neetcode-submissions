
class Solution {
    
    class Pair{
        int a;
        int b;
        Pair(int a,int b){
            this.a=a;
            this.b=b;
        }
        int getB(){
            return b;
        }
        int getA(){
            return a;
        }

    }
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer,Integer> map=new HashMap<>();
        
        for(int ele:nums)
            map.put(ele,map.getOrDefault(ele,0)+1);
        PriorityQueue<Pair> pq=new PriorityQueue<>(Comparator.comparing(Pair::getB));

        for(Map.Entry<Integer,Integer> entry:map.entrySet()){

            pq.add(new Pair(entry.getKey(),entry.getValue()));
            if(pq.size()>k){
                pq.remove();
            }
        }
        int[] ans=new int[k];
        int i=0;
         while (!pq.isEmpty()) {
            ans[i++] = pq.poll().getA(); // Extract elements
        }
        return ans;
        
    }

}
