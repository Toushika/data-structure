package rnd.dev.datastructure.collectionRnd.linkedList.doublyLinkedList;

public class Solution {

    public static void main(String[] args) {

        Node head = null;

        String[] fruits = new String[]{"Pineapple", "Apple", "Orange", "Guava"};

        LinkedList linkedList = new LinkedListImpl();

        for (String fruit : fruits) {
            head = linkedList.addFirst(head, new Node(fruit, null, null));
        }

        linkedList.iterate(head);

        head = linkedList.addLast(head, new Node("Kiwi", null, null));

        linkedList.iterate(head);

        head = linkedList.add(head, new Node("Grapes", null, null), 0);

        linkedList.iterate(head);

        head = linkedList.removeFirst(head);
        linkedList.iterate(head);

//        head = linkedList.removeLast(head);
//        linkedList.iterate(head);
//
//
//        head = linkedList.remove(head, 2);
//        linkedList.iterate(head);
//
//        head = linkedList.reverse(head);
//        linkedList.iterate(head);
//
//        head= linkedList.bubbleSort(head);
//        linkedList.iterate(head);

        head = linkedList.mergeSort(head);
        linkedList.iterate(head);

    }
}
