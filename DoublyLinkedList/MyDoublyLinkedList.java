class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

    Node(int data, Node next, Node prev) {
        this.data = data;
        this.next = next;
        this.prev = prev;
    }
}

class DLL {
    Node head, tail;

    Node insert(int data[]) {
        for (int i : data) {
            Node newNode = new Node(i);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }
        return head;
    }

    void display() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    Node deleteValueAtHead() {
        if (head == null)
            return head;
        Node prev = head;
        head = head.next;
        head.prev = null;
        prev.next = null;
        return head;
    }

    Node deleteValueAtTail() {
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }

        Node prev = curr.prev;
        prev.next = null;
        curr.next = null;

        return head;
    }

    Node deleteValueAtKth(int k) {
        Node curr = head;
        int cnt = 0;
        while (curr != null) {
            cnt++;
            if (cnt == k)
                break;

            curr = curr.next;
        }

        Node prev = curr.prev;
        Node front = curr.next;
        if (prev == null && front == null)
            return null;
        else if (prev == null) {
            deleteValueAtHead();
            return head;
        } else if (front == null) {
            deleteValueAtTail();
            return head;
        } else {
            prev.next = front;
            front.prev = prev;
            curr.next = null;
            curr.prev = null;
        }
        return head;
    }

    void deleteAtNode(Node node) {
        Node prev = node.prev;
        Node front = node.next;
        if (front == null) {
            prev.next = null;
            node.prev = null;
            return;
        }
        prev.next = front;
        front.prev = prev;

        node.next = node.prev = null;
    }
}

public class MyDoublyLinkedList {
    public static void main(String[] args) {
        DLL dll = new DLL();
        int arr[] = { 1, 2, 3, 4, 5 };
        dll.insert(arr);
        /*
         * dll.deleteValueAtHead();
         * dll.display();
         */
        // dll.deleteValueAtTail();
        // dll.display();
        // dll.deleteValueAtKth(3);
        // dll.display();

        dll.deleteAtNode(dll.head.next);
        dll.display();
    }
}
