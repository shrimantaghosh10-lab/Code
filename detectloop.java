class Node{
    int val;
    Node next;

    Node(int val){
        this.val=val;
        this.next=null; 

    }
}



public   class detectloop {
    public  static boolean loopdetect(Node head){
        if(head==null||head.next==null){
            return false;
        }
        Node slow=head;
        Node fast=head;
         while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
         }
         if(slow==fast){
            return true;
         }
          return false;
        
    }

    public static void main(String [] args){
        Node head= new Node(5);
        head.next=new Node(3);
        head.next.next=new Node(2);
        head.next.next.next=new Node(7);
          head.next.next.next.next=head.next;



System.out.print( detectloop.loopdetect(head));

    }
   
}
