class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return; // Nothing to reorder
        }

        // Step 1: Find the middle of the list
        ListNode middle = findMiddle(head);
        ListNode second = reverse(middle.next);
        middle.next = null; // Break the list into two halves

        // Step 2: Merge the two halves
        ListNode first = head;
        while (first != null && second != null) {
            // Save the next nodes
            ListNode temp1 = first.next;
            ListNode temp2 = second.next;

            // Reorder nodes
            first.next = second;
            second.next = temp1;

            // Move pointers forward
            first = temp1;
            second = temp2;
        }
    }

    // Finds the middle node of the list
    private ListNode findMiddle(ListNode head) {
        ListNode slow = head, fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Reverses a linked list
    private ListNode reverse(ListNode head) {
        ListNode prev = null, curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
