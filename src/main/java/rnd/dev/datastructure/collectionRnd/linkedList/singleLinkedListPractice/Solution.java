package rnd.dev.datastructure.collectionRnd.linkedList.singleLinkedListPractice;

public class Solution {

    public static void main(String[] args) {

        Node head = null;

        LinkedListImpl linkedList = new LinkedListImpl();

        String[] fruits = new String[]{"Apple", "Banana", "Orange", "Grapes", "Pomegranate", "Strawberry", "Cranberry"};

        for (String fruit : fruits) {
            head = linkedList.addLast(head, new Node(fruit, null));
        }
        linkedList.iterate(head);

        System.out.println("After reversing --- ");
        head = linkedList.reverse(head);
        linkedList.iterate(head);

        System.out.println("Add at index 2");
        head = linkedList.add(head, new Node("Rasberry", null), 2);
        linkedList.iterate(head);

        System.out.println("Remove First -- ");
        head = linkedList.removeFirst(head);
        linkedList.iterate(head);

        System.out.println("Remove Last -- ");
        head = linkedList.removeLast(head);
        linkedList.iterate(head);

        System.out.println("Size of linkedList " + linkedList.size(head));
    }
}
