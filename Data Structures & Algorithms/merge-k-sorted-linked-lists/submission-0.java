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
    public ListNode mergeKLists(ListNode[] lists) {


        if(lists==null || lists.length==0) return null;
        ListNode first=lists[0];
        //ListNode second;
        for(int i=1;i<lists.length;i++){
            first=mergeTwoList(first,lists[i]);
        }
        return first;
    }
    ListNode mergeTwoList(ListNode first,ListNode second){
        
        ListNode dummy=new ListNode(-1);
        ListNode current=dummy;
        
        while(first!=null && second!=null){

            if(first.val<second.val){
                current.next=first;
                first=first.next;
                current=current.next;
            }else{
                current.next=second;
                second=second.next;
                current=current.next;
            }
        }

        while(first!=null ){
            current.next=first;
                first=first.next;
                current=current.next;
        }
        while(second!=null){
            current.next=second;
            second=second.next;
            current=current.next;
        }

        return dummy.next;
    }
}
