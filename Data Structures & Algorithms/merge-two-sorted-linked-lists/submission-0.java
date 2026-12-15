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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode cur1=list1;
        ListNode cur2=list2;

        ListNode dummy=new ListNode(-1);
        ListNode point=dummy;

        while(cur1!=null&&cur2!=null){
            if(cur1.val<cur2.val){
                point.next=cur1;
                cur1=cur1.next;
            }
            else{
                point.next=cur2;
                cur2=cur2.next;
            }
            point=point.next;
        }

        while(cur1!=null){
            point.next=cur1;               
            cur1=cur1.next;
            point =point.next;
        }

        while(cur2!=null){
            point.next=cur2;               
            cur2=cur2.next;
            point =point.next;
        }

        return dummy.next;
    }
}