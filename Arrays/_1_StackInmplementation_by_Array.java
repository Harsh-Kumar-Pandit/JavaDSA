class Stack {
//    final — Cannot be reassigned
//    Once initialized, the variable cannot be assigned a different value.
    private final int MAX_SIZE = 100;
    private int[] arr = new int[MAX_SIZE];
    private int top = -1;

    void push(int x) {
        arr[++top] = x;
    }

    void pop() {
        top--;
    }

    int peek() {
        return arr[top];
    }

    boolean empty() {
        return top == -1;
    }

    int size() {
        return top + 1;
    }

}
public class _1_StackInmplementation_by_Array {
    public static void main(String[] args) {
        Stack st = new Stack();

        st.push(10);
        st.push(12);
        st.push(13);
        System.out.println(st.peek());
        st.pop();
        System.out.println(st.peek());
        System.out.println(st.empty());
        System.out.println(st.size());
    }
}
