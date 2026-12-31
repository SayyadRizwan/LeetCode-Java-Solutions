class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
       Stack<Integer> st = new Stack<>();
       Deque<Integer> q = new ArrayDeque<>();
       for(int i=0;i<students.length;i++){
        st.push(sandwiches[students.length-1-i]);
        q.add(students[i]);
       }
       int count = students.length;
       for(int i=0;i<4*students.length;i++){
        if(st.isEmpty())return count;
        if(st.peek()==q.peekFirst()){
            count--;
            st.pop();
            q.removeFirst();
        }
        else{

            q.addLast(q.removeFirst());
        }


       }
       return count;
    }
}