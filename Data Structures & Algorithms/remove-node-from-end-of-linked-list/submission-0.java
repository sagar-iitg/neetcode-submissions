/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        
        int totalNode=count(head);
         // Handle edge case: removing the head node
        if (n == totalNode) {
            return head.next;
        }
        int rem=totalNode-n;
        ListNode ptr=head;
        while(rem>1){
            ptr=ptr.next;
            rem--;
        }

        if(ptr.next!=null)
            ptr.next=ptr.next.next;
        return head;


    }

    int count(ListNode head){
        ListNode curr=head;
        int c=0;
        while(curr!=null){
            c++;
            curr=curr.next;
        }
        return c;

    }
}
