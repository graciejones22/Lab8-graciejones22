/**
 * Implements a generic stack.  
 * 
 * @author Gracie
 * @version Fall 2026
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    //add the required methods here
    public void push(E element) {
        if (head == null){
            head = new Node(element, null);
        } else {
            head = new Node(element, head);
        }
    }

    public E pop(){
        E popped = null;

        if (head != null){
            popped = head.value;
            head = head.next;
        }

        return popped;
    }

    public E peek(){
        E peeked = null;

        if (head != null){
            peeked = head.value;
        }

        return peeked;
    }

    public boolean isEmpty(){
        return head == null;
    }

    public void clear(){
        head = null;
    }

    public int search(Object obj){
        E object = (E) obj;
        Node finger = head;
        int i = 1;

        while(finger != null && !finger.value.equals(object)){
            finger = finger.next;
            i++;
        }

        if (finger == null) {
            i = -1;
        }

        return i;
    }

    public String toString(){
        StringBuffer s = new StringBuffer();
        Node<E> finger = head;

        if (head != null){
            while(finger.next != null){
                s.append(finger.value);
                s.append(" ");
                finger = finger.next;
            }

            s.append(finger.value);
        }

        return s.toString();
    }
}
