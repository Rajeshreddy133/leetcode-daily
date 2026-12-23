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
    public ListNode insertionSortList(ListNode head) {
        for(ListNode i=head.next;i!=null;i=i.next){
            ListNode j=head;
            int key=i.val;
            while(i!=j){
                if(j.val>key){
                    int temp=j.val;
                    j.val=key;
                    key=temp;
                }
                j=j.next;
            }
            i.val=key;
        }
        return head;
    }
}