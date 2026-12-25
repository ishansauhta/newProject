import java.util.*;

public class LList {
    Node head;
    class Node {
        String data;
        Node next;

        Node(String data){
            this.data = data;
            this.next = null;
        }
    }

    public void addFirst(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void addLast(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return ;
        }
        Node currNode = head;
        while(currNode.next != null){
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }

    public void printList(){
        if(head == null){
            System.out.println("The list is empty");
            return ;
        }
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data+" -> ");
            currNode = currNode.next;
        }
        System.out.println(" NULL");
        
    }

    public int size(){
        if(head == null){
            return 0; 
        }
        Node current = head;
        int count = 0;
        while (current != null) {
            current = current.next;
            count++;
        }
        return count;
    }

    public void deleteFirst(){
        if(head == null){
            System.out.println("Empty Linked list");
            return ;
        }
        head = head.next;
    }
    
    public void deleteLast(){
        if(head == null){
            System.out.println("Empty Linked list");
            return;
        }
        
        if(head.next == null){
            head =null;
            return ;
        }

        Node secLastNode = head;
        Node lastNode = head.next;
        while (lastNode.next != null) {
            lastNode = lastNode.next;
            secLastNode = secLastNode.next;
        }
        secLastNode.next = null ;
    }

    public void reverseList(){
        Node prevNode = head;
        Node currNode = head.next;

         if(head == null || head.next == null){
            return;
        }

        if(currNode.next == null){
            currNode.next = prevNode;
            head = currNode;
            return ;
        }
        
        while(currNode != null){
            Node nextNode = currNode.next;
            currNode.next = prevNode;

            prevNode = currNode;
            currNode = nextNode;           
        }
        head.next = null;
        head = prevNode;
    }
    
    public static void main(String[] args) {
        LList list = new LList();

        list.addFirst("a");
        list.addFirst("z");
        list.printList();

        System.out.println(list.size());
        
        list.addLast("B");
        list.printList();
        
        // list.deleteLast();
        // list.printList();
        // list.deleteFirst();
        // list.printList();

        //reverse 
        list.reverseList();
        System.out.println("ReVERSed list-> ");
        list.printList();


        // collection framework - linked list       (in-built)
        LinkedList<String> collList = new LinkedList<>();
        collList.add("1");
        collList.addFirst("0");
        System.out.println(collList);
        collList.add("2");
        collList.add("3");        

        // traversing linked list
        for(int i=0; i<collList.size(); i++){
            System.out.print(collList.get(i)+" -> ");
        }
        System.out.println("null");

        collList.remove();
        System.out.println(collList);
        collList.reversed();                // returns a reversed linkedList (original doesn't change)
        System.out.println(collList);        
        Collections.reverse(collList);      // reverse original linkedList

    }

}
