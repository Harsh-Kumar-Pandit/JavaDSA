class Stack2{
    private class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head = null;
    private int size = 0;

    void push(int x) {
        Node newNode = new Node(x);
        newNode.next = head;
        head = newNode;
        size++;
    }

    void pop(){
        head = head.next;
        size--;
    }

    int peek() {
        return head.data;
    }

    boolean empty() {
        return head == null;
    }

    int size() {
        return size;
    }
}
public class _3_Implementation_of_Stack_LinkedList {
    public static void main(String[] args) {
        Stack2 st = new Stack2();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        System.out.println(st.peek());

        st.pop();
        System.out.println(st.peek());

        System.out.println(st.empty());
        System.out.println(st.size());
    }
}
