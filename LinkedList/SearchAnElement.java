class Node{
  int data;
  Node next ;
  Node(int data){
    this.data = data;
    this.next = null;
  }
}

class MyLinkedList2{

  Node head;
  Node insert(int arr[]){
    for(int i : arr){
      Node newNode= new Node(i);
      if(head == null) head = newNode;
      else{
        Node tail = head;
        while(tail.next != null){
           tail = tail.next;
        }
          tail.next = newNode;
      }
    } 
      return head;
  }

  boolean searchAnElement(int val){
    Node current = head;
    while(current != null){
      if(current.data == val) return true;
      current = current.next;
    }
    return false;
  }
}


public class SearchAnElement {



  public static void main(String[] args) {

    int arr[] = {1,2,3,4,5};
    int val = 3;
    MyLinkedList2 LL = new MyLinkedList2();
    LL.insert(arr);
    System.out.println(LL.searchAnElement(val));
    
  }
  
}
