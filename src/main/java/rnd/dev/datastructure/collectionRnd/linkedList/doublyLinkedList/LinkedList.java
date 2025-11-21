package rnd.dev.datastructure.collectionRnd.linkedList.doublyLinkedList;

public interface LinkedList {

    Node addFirst(Node head, Node newNode);

    Node addLast(Node head, Node newNode);

    Node add(Node head, Node newNode, int index);

    Node removeFirst(Node head);

    Node removeLast(Node head);

    Node remove(Node head, int index);

    Node getLastNode(Node head);

    Node get(Node head, int index);

    Node reverse(Node head);

    int size(Node head);

    void iterate(Node head);

    Node bubbleSort(Node head);

    Node mergeSort(Node head);
}
