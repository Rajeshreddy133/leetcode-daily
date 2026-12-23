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
    public boolean isPalindrome(ListNode head) {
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
        int l=0,r=n-1;
        while(l<r){
            if(arr[l]!=arr[r]){
                return false;
            }
            l++;r--;
        }
        return true;    
    }
}