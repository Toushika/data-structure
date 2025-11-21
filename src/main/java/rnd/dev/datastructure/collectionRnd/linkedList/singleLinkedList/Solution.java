package rnd.dev.datastructure.collectionRnd.linkedList.singleLinkedList;

public class Solution {
    public static void main(String[] args) {
        String[] fruits = new String[]{"Orange", "Banana", "Apple", "Grapes", "Cherry", "Pomegranate", "Pineapple"};
        LinkedList list = new LinkedListImpl();

        Node head = null;

        for (String fruit : fruits) {
            Node node = new Node(fruit, null);
            head = list.addLast(head, node);
        }

        list.iterate(head);
        System.out.println(list.size(head));

        System.out.println(list.get(head, 6).getValue());

        list.add(head, new Node("Kiwi", null), 3);

        list.iterate(head);

        head = list.removeFirst(head);
        System.out.println("After Removing First element -- ");
        list.iterate(head);

//        head = list.removeLast(head);
//        System.out.println("After Removing Last element -- ");
//        list.iterate(head);

        head = list.remove(head, 2);
        System.out.println("After Removing 2nd element -- ");
        list.iterate(head);

        head= list.reverse(head);
        System.out.println("After reversing element -- ");
        list.iterate(head);

    }
}
