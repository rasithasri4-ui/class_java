class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class LinkedList {
    Node head;
    void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;

    } 
    void search(int value){
        Node temp=head;
        while(temp!=null){
            if (temp.data == value) {
            System.out.println("Element Found");
            return;
        }
        temp = temp.next;

        }
         System.out.println("Element Not Found");
    }
    void delete(int data) {

    if (head == null) {
        return;
    }

    if (head.data == data) {
        head = head.next;
        return;
    }

    Node temp = head;

    while (temp.next != null) {

        if (temp.next.data == data) {
            temp.next = temp.next.next;
            return;
        }

        temp = temp.next;
    }
}


    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}

class List{
    public static void main(String[] args) {

        LinkedList list = new LinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.search(20);
        list.search(60);
        list.delete(10);
        list.display();
    }
}