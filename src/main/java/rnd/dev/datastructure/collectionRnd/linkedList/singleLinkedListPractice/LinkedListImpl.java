package rnd.dev.datastructure.collectionRnd.linkedList.singleLinkedListPractice;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LinkedListImpl implements LinkedList {
    @Override
    public Node addFirst(Node head, Node newNode) {
        if (head == null) {
            return newNode;
        } else {
            newNode.setNext(head);
            return newNode;
        }
    }

    @Override
    public Node addLast(Node head, Node newNode) {
        if (head == null) {
            return newNode;
        } else {
            Node lastNode = getLast(head);
            lastNode.setNext(newNode);
            return head;
        }
    }

    @Override
    public Node add(Node head, Node newNode, int index) {
        Node prevNode = get(head, index - 1);
        newNode.setNext(prevNode.getNext());
        prevNode.setNext(newNode);
        return head;
    }


    @Override
    public Node removeFirst(Node head) {
        if (head != null && head.getNext() != null) {
            head = head.getNext();
        }
        return head;
    }

    @Override
    public Node removeLast(Node head) {
        if (head == null) {
            return null;
        }
        Node lastNode = getLast(head);
        Node secondLast = getSecondLast(head);
        secondLast.setNext(null);
        lastNode = null;
        return head;
    }

    @Override
    public Node remove(Node head, int index) {
        return null;
    }

    @Override
    public void iterate(Node head) {
        while (head != null) {
            System.out.print(head.getValue() + " -> ");
            head = head.getNext();
        }
        System.out.println();
    }

    @Override
    public int size(Node head) {
        int count = 0;
        while (head != null) {
            head = head.getNext();
            count++;
        }
        return count;
    }

    @Override
    public Node reverse(Node head) {
        Node reverseNodeHead = null;
        while (head != null) {
            reverseNodeHead = addFirst(reverseNodeHead, new Node(head.getValue(), null));
            head = head.getNext();
        }
        return reverseNodeHead;
    }

    @Override
    public Node getLast(Node head) {
        while (head != null && head.getNext() != null) {
            head = head.getNext();
        }
        return head;
    }

    @Override
    public Node getSecondLast(Node head) {
        while (head != null && head.getNext().getNext() != null) {
            head = head.getNext();
        }
        return head;
    }

    @Override
    public Node get(Node head, int index) {
        if (index < 0) {
            return null;
        }
        int count = 0;
        while (head != null && count < index) {
            head = head.getNext();
            count++;
        }
        return head;
    }


}
