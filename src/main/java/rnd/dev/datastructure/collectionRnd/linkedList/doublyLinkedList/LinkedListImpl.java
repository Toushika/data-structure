package rnd.dev.datastructure.collectionRnd.linkedList.doublyLinkedList;

import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;

import java.util.concurrent.LinkedTransferQueue;

public class LinkedListImpl implements LinkedList {

    @Override
    public Node addFirst(Node head, Node newNode) {
        if (head == null) {
            head = newNode;
            return head;
        } else {
            newNode.setNext(head);
            newNode.setPrev(null);
            head.setPrev(newNode);
            return newNode;
        }
    }

    @Override
    public Node addLast(Node head, Node newNode) {
        if (head == null) {
            head = newNode;
        } else {
            Node lastNode = getLastNode(head);
            lastNode.setNext(newNode);
            newNode.setPrev(lastNode);
            newNode.setNext(null);
        }
        return head;
    }

    @Override
    public Node add(Node head, Node newNode, int index) {
        if (index == 0) {
            return addFirst(head, newNode);
        } else {
            Node prevNode = get(head, index - 1);
            if (prevNode == null) {
                throw new IndexOutOfBoundsException("Invalid Index");
            }
            Node currentNode = prevNode.getNext();
            if (currentNode == null) {
                return addLast(head, newNode);
            }
            newNode.setNext(currentNode);
            currentNode.setPrev(newNode);
            prevNode.setNext(newNode);
            newNode.setPrev(prevNode);

            return head;
        }
    }

    @Override
    public Node removeFirst(Node head) {
        Node headNextNode = head.getNext();
        head = headNextNode;
        headNextNode.setPrev(null);
        return head;
    }

    @Override
    public Node removeLast(Node head) {
        Node lastNode = getLastNode(head);
        Node prevNode = lastNode.getPrev();
        prevNode.setNext(null);
        return head;
    }

    @Override
    public Node remove(Node head, int index) {
        if (index == 0) {
            return removeFirst(head);
        } else {
            Node prevNode = get(head, index - 1);
            Node currentNode = prevNode.getNext();

            if (currentNode.getNext() == null) {
                return removeLast(head);

            }

            if (currentNode != null && currentNode.getNext() != null) {
                prevNode.setNext(currentNode.getNext());
                currentNode.getNext().setPrev(prevNode);
            }
        }
        return head;
    }

    @Override
    public Node getLastNode(Node head) {
        while (head != null && head.getNext() != null) {
            head = head.getNext();
        }
        return head;
    }

    @Override
    public Node get(Node head, int index) {
        int count = 0;
        while (head != null && count < index) {
            head = head.getNext();
            count++;
        }
        return head;
    }

    @Override
    public Node reverse(Node head) {
        Node reverseHead = null;

        while (head != null) {
            reverseHead = addFirst(reverseHead, new Node(head.getValue(), null, null));
            head = head.getNext();
        }
        return reverseHead;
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
    public void iterate(Node head) {
        while (head != null) {
            System.out.print(head.getValue() + " -> ");
            head = head.getNext();

        }
        System.out.println();
    }

    @Override
    public Node bubbleSort(Node head) {
        int size = size(head);
        for (int i = 0; i < size - 1; i++) {
            Node currentNode = head;
            Node nextNode = head.getNext();
            for (int j = 0; j < size - i - 1; j++) {
                if (currentNode.getValue().compareTo(nextNode.getValue()) > 0) {
                    String temp = currentNode.getValue();
                    currentNode.setValue(nextNode.getValue());
                    nextNode.setValue(temp);

                }
                currentNode = nextNode;
                nextNode = nextNode.getNext();
            }
        }
        return head;
    }

    @Override
    public Node mergeSort(Node head) {
        if (head == null || head.getNext() == null) {
            return head;
        }

        // split into two halves
        Node middle = getMiddle(head);
        Node secondHalf = middle.getNext();
        middle.setNext(null);

        // sort each halves

        Node left = mergeSort(head);
        Node right = mergeSort(secondHalf);


        return merge(left, right);
    }


    private Node getMiddle(Node head) {
        if (head == null) {
            return head;
        }

        Node slow = head;
        Node fast = head;
        while (fast.getNext() != null && fast.getNext().getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        return slow;
    }

    private Node merge(Node left, Node right) {
        if (left == null) {
            return right;

        }
        if (right == null) {
            return left;
        }

        Node result;

        if (left.getValue().compareTo(right.getValue()) <= 0) {
            result = left;
            result.setNext(merge(left.getNext(), right));
        } else {
            result = right;
            result.setNext(merge(left, right.getNext()));
        }

        return result;
    }
}
