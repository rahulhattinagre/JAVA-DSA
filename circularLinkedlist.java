public class circularLinkedList{
  public void circular(ListNode linkedlist){
    ListNode slow=head;
    ListNode fast=head;
    while(fast!=null && fast.next!=null){
      slow=slow.next;
      fast=fast.next.next;
    }
    int mid = slow=head;
    int prev=head;
    while(fast!=slow){
      slow=slow.next;
      prev=fast;
      fast=fast.next;
    }
    return slow;
  }
}

    
