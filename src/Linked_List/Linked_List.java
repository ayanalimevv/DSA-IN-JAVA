package Linked_List;

public class Linked_List {
    public static void main(String[] args) {
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        first.next = second;
        second.next = third;

        printList(first);
        System.out.println(listLength(first));
    }

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static void printList(Node head){
        Node newNode = head;

        while(newNode!=null){
            System.out.println(newNode.data);
            newNode = newNode.next;
        }
    }

    public static int listLength(Node head){
        int count = 0;
        Node newNode = head;
        while(newNode!=null){
            count++;
            newNode = newNode.next;
        }
        return count;
    }

    public static Node insertAtBegin(Node head,int val){
        Node newNode = new Node(val);
        if(head == null) return newNode;

        newNode.next = head;
        head = newNode;

        return head;
    }

    public static Node insertAtPos(Node head,int pos,int val){
        if(pos<0 || pos>listLength(head)) return head;

        if(pos == 0) return insertAtBegin(head,val);

        int count = 0;
        Node newNode = new Node(val);
        Node temp = head;
        while(count!=pos-1){
            temp = temp.next;
            count++;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }

    public static Node insertAtEnd(Node head,int val){
        Node newNode = new Node(val);

        if(head==null) return newNode;

        Node temp = head;

        while(temp.next!=null){
            temp = temp.next;
        }

        temp.next = newNode;

        return head;
    }

    public static Node DeleteNode(Node head,int pos){
        if(pos == 0){
            Node temp = head;
            head = head.next;
            temp=null;

            return head;
        }
        Node prev = head;
        for(int i=0;prev!=null && i < pos - 1;i++){
            prev = prev.next;
        }

        if(prev==null || prev.next == null){
            return head;
        }

        Node toDel = prev.next;
        prev.next = prev.next.next;
        toDel = null;


        return head;
    }
}
