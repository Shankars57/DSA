class Node {
  int data;
  Node next;

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

class MyLinkedListTwo {
  Node head;

  Node insert(int data[]) {
    for (int i : data) {
      Node newNode = new Node(i);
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

  void display() {

    Node current = head;
    while (current != null) {
      System.out.print(current.data);
      if (current.next != null)
        System.out.print("->");
      current = current.next;
    }
    System.out.println();
  }

  void display(Node header) {
    Node current = header;
    while (current != null) {
      System.out.print(current.data);
      if (current.next != null)
        System.out.print("->");
      current = current.next;
    }
    System.out.println();
  }

  Node addTwoNumbers(Node head1, Node head2) {
    Node t1 = head1, t2 = head2;
    Node dummy = new Node(0);
    Node curr = dummy;
    int carry = 0;

    while (t1 != null || t2 != null) {
      int sum = carry;
      if (t1 != null) {
        sum += t1.data;
        t1 = t1.next;
      }
      if (t2 != null) {
        sum += t2.data;
        t2 = t2.next;
      }

      Node newNode = new Node(sum % 10);
      carry = sum / 10;
      curr.next = newNode;
      curr = curr.next;
    }

    if (carry != 0) {
      curr.next = new Node(carry);
    }

    display(dummy.next);
    return dummy.next;
  }
}

class Add2Numbers {

  public static void main(String args[]) {
    int arr[] = { 1, 2, 3 };
    int arr2[] = { 4, 5, 6 };
    MyLinkedListTwo ll1 = new MyLinkedListTwo();
    ll1.insert(arr);
    MyLinkedListTwo ll2 = new MyLinkedListTwo();
    ll2.insert(arr2);
    ll1.display();
    ll2.display();
    MyLinkedListTwo sumLL = new MyLinkedListTwo();
    sumLL.addTwoNumbers(ll1.head, ll2.head);

  }
}