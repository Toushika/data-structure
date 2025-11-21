package rnd.dev.datastructure.collectionRnd.linkedList.doublyLinkedList;

public class Node {

    private String value;
    private Node prev;
    private Node next;

    public Node(String value, Node prev, Node next) {
        this.value = value;
        this.prev = prev;
        this.next = next;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Node getPrev() {
        return prev;
    }

    public void setPrev(Node prev) {
        this.prev = prev;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
