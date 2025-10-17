class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Lists {
    Node head;

    public Node insert(int arr[]) {
        System.out.println(head);
        for (int i : arr) {
            Node newNode = new Node(i);
            System.out.print(newNode.data + " ");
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

        System.out.println("\n" + head.data);
        return head;
    }

    public void display() {

        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
          if(current.next !=null)  System.out.print(current.next+" -> ");
            current = current.next;
        }
        System.out.println();
        System.out.println("null");
        System.out.println("Length is :- " + LengthOfTheLL(head));
        System.out.println("Searched Element :- " + searchInLL(head,2));
    }

    public int LengthOfTheLL(Node head) {
        Node current = head;
        int cnt = 0;
        while (current != null) {
            cnt++;
            current = current.next;
        }
        return cnt;
    }

    public int searchInLL(Node head, int val) {
        Node current = head;
        while (current != null) {
            if (current.data == val)
                return val;
            current = current.next;
        }
        return -1;

    }
}

class MyLinkedList {
    public static void main(String[] args) {
        Lists list=new Lists();
        int[] arr={1,2,3,4,5};
        list.insert(arr);
        list.display();
       
    }
}
