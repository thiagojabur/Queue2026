public class Queue {
    private Node head = null;
    private Node tail;
    private int size = 0;
    public Queue() {
        super();
    }

    public void enqueue(Node newNode) {
        if (size == 0) {
            head = newNode;
        } else
            tail.setNext(newNode);
        newNode.setPrevious(tail);
        tail = newNode;
        size++;
    }

    public Node search(int value) {
        Node aux = head;
        boolean notFound = true;
        while (notFound && aux != null) {
            if (aux.getValue() == value)
                notFound = false;
            else
                aux = aux.getNext();
        }
        return aux;
    }

    public int getSize() {
        return size;
    }

    public String toString() {
        String toPrint = "";
        Node auxNode = head;
        for (int i = 0; i < size; i++) {
            toPrint = toPrint + auxNode.getValue() + " ";
            auxNode = auxNode.getNext();
        }
        if (toPrint == "") toPrint = "Lista vazia";
        return toPrint;
    }

    public Node getHead() {
        return head;
    }

    public Node getTail() {
        return tail;
    }

    public void dequeue() {
        if (size == 0)
            return;

        head = head.getNext();
        if (head != null)
            head.setPrevious(null);
        size--;
        if (size == 0)
            head = tail = null;
    }

    public boolean isEmpty() {
        return size==0;
    }

     public Node front() {
        return head;
    }

}