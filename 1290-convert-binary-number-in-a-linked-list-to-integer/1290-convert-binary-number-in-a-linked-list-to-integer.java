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
    public int getDecimalValue(ListNode head) {
        ListNode temp=head;
        StringBuilder sb=new StringBuilder();
        while(temp!=null){
            sb.append(temp.val);
            temp=temp.next;
        }
        int val=1;int res=0;
        for(int i=sb.length()-1;i>=0;i--){
            if(sb.charAt(i)=='1'){
                res=res+val;
            }
            val=val*2;
        }
        return res;
    }
}