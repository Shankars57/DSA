class Node {
  int data;
  Node next;

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

class SortLL {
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

  Node sortBrute(Node head) {
    Node temp = head;
    int count0 = 0, count1 = 0, count2 = 0;
    while (temp != null) {
      if (temp.data == 0)
        count0++;
      else if (temp.data == 1)
        count1++;
      else
        count2++;
      temp = temp.next;
    }
    temp = head;
    while (temp != null) {
      if (count0 != 0) {
        temp.data = 0;
        count0--;
      } else if (count1 != 1) {
        temp.data = 1;
        count1--;
      } else {
        temp.data = 2;
        count2--;
      }
      temp = temp.next;
    }
    display(head);
    return head;
  }

  Node sortOptimal(Node head) {
    if (head == null || head.next == null)
      return head;

    Node zeroH = null, zeroT = null;
    Node oneH = null, oneT = null;
    Node twoH = null, twoT = null;

    Node temp = head;
    while (temp != null) {
      if (temp.data == 0) {
        if (zeroH == null)
          zeroH = zeroT = temp;
        else {
          zeroT.next = temp;
          zeroT = temp;
        }
      } else if (temp.data == 1) {
        if (oneH == null)
          oneH = oneT = temp;
        else {
          oneT.next = temp;
          oneT = temp;
        }
      } else {
        if (twoH == null)
          twoH = twoT = temp;
        else {
          twoT.next = temp;
          twoT = temp;
        }
      }
      temp = temp.next;
    }

    if (zeroT != null)
      zeroT.next = (oneH != null) ? oneH : twoH;
    if (oneT != null)
      oneT.next = twoH;
    if (twoT != null)
      twoT.next = null;

    Node newHead = (zeroH != null) ? zeroH : (oneH != null ? oneH : twoH);
    display(newHead);
    return newHead;
  }

}

public class SortList0s1s2s {

  public static void main(String[] args) {

    int arr[] = { 0, 1, 2, 0, 1, 2, 0, 2, 1 };
    SortLL ll = new SortLL();
    ll.insert(arr);
    ll.display();
    ll.sortBrute(ll.head);
    ll.sortOptimal(ll.head);
  }

}
