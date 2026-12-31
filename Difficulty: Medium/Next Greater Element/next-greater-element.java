class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        Stack<Integer>  stk=new Stack<>();
        int[] res=new int[arr.length];
        ArrayList<Integer> list=new ArrayList<>();
        int n=arr.length;
        stk.push(arr[n-1]);
        res[n-1]=-1;
        
        int i=n-2;
       while(i>=0){
            if(arr[i]<stk.peek()){
                res[i]=stk.peek();
                stk.push(arr[i]);
                i--;
            }
            else if (arr[i] >= stk.peek()) {
                while (!stk.isEmpty() && i >= 0 && arr[i] >= stk.peek()) {
                    stk.pop();
                    if (stk.isEmpty()) {
                        stk.push(arr[i]);
                        res[i] = -1;
                        i--;
                    }
                }
            }

                }
            
            
            for(int ele:res){
                list.add(ele);
            }
            return list;
        }
        
    }
