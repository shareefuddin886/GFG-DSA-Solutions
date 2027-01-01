class Solution {
    public ArrayList<Integer> calculateSpan(int[] arr) {
        // code here
        Stack<Integer> stk=new Stack<>(); 
        int n=arr.length;
        int[] res=new int[n];
        
        stk.push(0);
        for(int i=1;i<n;i++){
            while(!stk.isEmpty() && arr[i]>=arr[stk.peek()]){
                stk.pop();
            }
            if(stk.isEmpty()){
                res[i]=i+1;
                stk.push(i);
            }
            else{
                res[i]=i-stk.peek();
                stk.push(i);
            }
        }
        res[0]=1;
        ArrayList<Integer> list=new ArrayList<>();
        for(int ele:res){
            list.add(ele);
        }
        return list;
    }
}