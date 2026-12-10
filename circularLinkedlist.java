
public class CircularLinkedList {

    public void removeCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        // Step 1: Detect cycle
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                break;
            }
        }

        // Step 2: No cycle
        if (fast == null || fast.next == null) {
            return;
        }

        // Step 3: Find cycle starting point
        slow = head;

        if (slow == fast) {
            // Cycle starts at head
            while (fast.next != slow) {
                fast = fast.next;
            }
        } else {
            while (slow.next != fast.next) {
                slow = slow.next;
                fast = fast.next;
            }
        }

        // Step 4: Remove cycle
        fast.next = null;
    }
}
