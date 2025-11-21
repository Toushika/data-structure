package rnd.dev.datastructure.collectionRnd.linkedList.singleLinkedList;

public interface LinkedList {

    Node addFirst(Node head, Node newNode);

    Node addLast(Node head, Node newNode);

    Node add(Node head, Node newNode, int index);

    Node removeFirst(Node head);

    Node removeLast(Node head);

    Node remove(Node head, int index);

    Node reverse(Node head);

    Node get(Node head, int index);

    Node getLast(Node head);

    int size(Node head);

    void iterate(Node head);
}
