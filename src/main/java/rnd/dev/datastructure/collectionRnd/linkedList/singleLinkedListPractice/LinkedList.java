package rnd.dev.datastructure.collectionRnd.linkedList.singleLinkedListPractice;

public interface LinkedList {

    Node addFirst(Node head, Node newNode);

    Node addLast(Node head, Node newNode);

    Node add(Node head, Node newNode, int index);

    Node removeFirst(Node head);

    Node removeLast(Node head);

    Node remove(Node head, int index);

    void iterate(Node head);

    int size(Node head);

    Node reverse(Node head);

    Node getLast(Node head);

    Node getSecondLast(Node head);

    Node get(Node head, int index);
}
