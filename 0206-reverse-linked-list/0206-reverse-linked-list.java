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
    public ListNode reverseList(ListNode head) {
        ListNode temp=head;
        int n=0;
        while(temp!=null){
            temp=temp.next;
            n++;
        }
        int arr[]=new int[n];
        temp=head;
        for(int i=0;i<n;i++){
            arr[i]=temp.val;
            temp=temp.next;
        }

         temp=head;
        for(int i=n-1;i>=0;i--){
            temp.val=arr[i];
            temp=temp.next;
        }
        return head;
    }
}