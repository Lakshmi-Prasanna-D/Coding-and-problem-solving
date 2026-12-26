class myQueue {

    // Initialize your data members
   Stack<Integer> st=new Stack<>();
   Stack<Integer> s=new Stack<>();
    void enqueue(int x) {
        // Implement enqueue operation
        st.add(x);
       
        
        
        
    }

    void dequeue() {
        // Implement dequeue operation
      while(!st.isEmpty())
         s.push(st.pop());
    s.pop();
    while(!s.isEmpty())
       st.push(s.pop());
       
    }

    int front() {
        // Implement front operation
        if(st.isEmpty())return -1;
        s=new Stack<>();
        while(!st.isEmpty())
           s.push(st.pop());
        int res= s.peek();
        while(!s.isEmpty())
           st.push(s.pop());
       return res;
    }

    int size() {
        // Implement size operation
        return st.size();
    }
}
