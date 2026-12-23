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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode temp=head;
        int n=0;
        while(temp!=null){
            n++;
            temp=temp.next;
        }
        temp=head;
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=temp.val;
            temp=temp.next;
        }
        left=left-1;
        right=right-1;
        while(left<=right){
            int p=arr[left];
            arr[left]=arr[right];
            arr[right]=p;
            left++;right--;
        }
        temp=head;
        for(int i=0;i<n;i++){
            temp.val=arr[i];
            temp=temp.next;
        }
        return head;
    }
}