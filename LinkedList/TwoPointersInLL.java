class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList4 {
    Node head;

    // Insert array elements into linked list
    public Node insert(int[] arr) {
        for (int val : arr) {
            Node newNode = new Node(val);
            if (head == null) {
                head = newNode;
            } else {
                Node current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newNode;
            }
        }
        return head;
    }

    // Display linked list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Find length of linked list
    public int length() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Search for a value in linked list
    public boolean search(int val) {
        Node current = head;
        while (current != null) {
            if (current.data == val) return true;
            current = current.next;
        }
        return false;
    }

    // Find middle node using two pointers
    public Node middle() {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}

public class TwoPointersInLL {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        LinkedList4 list = new LinkedList4();

        list.insert(arr);
        list.display();

        System.out.println("Length: " + list.length());
        System.out.println("Search 3: " + list.search(3));
        System.out.println("Search 10: " + list.search(10));
        System.out.println("Middle Node: " + list.middle().data);
    }
}
