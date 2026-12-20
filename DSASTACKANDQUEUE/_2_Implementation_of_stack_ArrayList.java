import java.util.ArrayList;

class Stack1{
    private ArrayList<Integer> arr = new ArrayList<>();

    void push(int x) {
        arr.add(x);
    }

    void pop() {
        arr.remove(arr.size() - 1);
    }

    int peek() {
        return arr.get(arr.size() - 1);
    }

    boolean empty() {
        return arr.size() == 0;
    }

    int size() {
        return arr.size();
    }
}

public class _2_Implementation_of_stack_ArrayList {
    public static void main(String[] args) {
        Stack1 st = new Stack1();

        st.push(12);
        st.pop();
        st.push(12);
        System.out.println(st.peek());
        System.out.println(st.size());
    }
}
