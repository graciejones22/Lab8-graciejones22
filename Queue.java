/**
 * Implements a generic queue.
 * 
 * @author Gracie
 * @version Fall 2026
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }
    
    public void enqueue(E element) {
        if (head == null){
            head = new Node(element, null);
            tail = head;
        } else {
            Node<E> temp = tail;
            tail = new Node(element, null);
            tail.previous = temp;
            temp.next = tail;
        }
    }
    
    public E getFront(){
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
        tail = null;
    }
    
    public E dequeue(){
        E popped = null;

        if (head != null){
            popped = head.value;
            head = head.next;
            if (head != null) {
                head.previous = null;
            }
        }

        return popped;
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
