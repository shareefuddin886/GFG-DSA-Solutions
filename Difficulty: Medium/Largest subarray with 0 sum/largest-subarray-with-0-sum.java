class Solution {
    int maxLength(int arr[]) {
        // code here
       HashMap<Integer,Integer> map=new HashMap<>();
       int maxlen=0;
       map.put(0,-1);
       int prefixsum=0;
       for(int i=0;i<arr.length;i++){
           prefixsum+=arr[i];
           if(!map.containsKey(prefixsum)){
               map.put(prefixsum,i);
           }
           else{
               int index=map.get(prefixsum);
               maxlen=Math.max(maxlen,i-index);
           }
       }
       return maxlen;
    }
}
 