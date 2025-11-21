package rnd.dev.datastructure.collectionRnd.linkedList.singleLinkedList;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LinkedListImpl implements LinkedList {

    @Override
    public Node addFirst(Node head, Node newNode) {
        newNode.setNext(head);
        return newNode;
    }

    @Override
    public Node addLast(Node head, Node newNode) {
        if (head == null) {
            return newNode;
        }
        Node lastNode = getLast(head);
        lastNode.setNext(newNode);
        return head;
    }

    @Override
    public Node add(Node head, Node newNode, int index) {
        if (index == 0) {
            head = newNode;
        }
        Node currentNode = get(head, index - 1);
        newNode.setNext(currentNode.getNext());
        currentNode.setNext(newNode);
        return head;
    }

    @Override
    public Node removeFirst(Node head) {
        if (head == null || head.getNext() == null) {
            return null;
        } else {
            return head.getNext();
        }
    }

    @Override
    public Node removeLast(Node head) {
//        Node prevNode = get(head)
//        Node lastNode = getLast(head);
//        System.out.println("lastNode " + lastNode.getValue());
//        lastNode = null;
//        return head;
        return null;
    }

    @Override
    public Node remove(Node head, int index) {
        Node node = get(head, index - 1);
        node.setNext(node.getNext().getNext());
        return head;
    }

    @Override
    public Node reverse(Node head) {
        Node newHead = null;
        while (head != null) {
            newHead = addFirst(newHead, new Node(head.getValue(), null));
            head = head.getNext();
        }
        return newHead;
    }

    @Override
    public Node get(Node head, int index) {
        if (head == null) {
            return head;
        } else {
            if (index == 0) {
                return head;
            }
            int i = 0;
            while (head.getNext() != null) {
                i++;
                if (i == index) {
                    return head.getNext();

                } else {
                    head = head.getNext();
                }
            }
            return null;
        }
    }

    @Override
    public Node getLast(Node head) {
        while (head != null && head.getNext() != null) {
            head = head.getNext();
        }

        return head;
    }

    @Override
    public int size(Node head) {
        int i = 0;
        while (head != null) {
            head = head.getNext();
            i++;
        }
        return i;
    }

    @Override
    public void iterate(Node head) {
        while (head != null) {
//            log.info("value {}", head.getValue());
            System.out.print(head.getValue() + " -> ");
            head = head.getNext();
        }
        System.out.println();
    }
}
