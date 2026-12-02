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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head = null;
        ListNode tail = null;
        int carry =0;
        // carry must be 0 not 1 in last carry!=0 clears it 
       while(l1!=null || l2!=null ||  carry != 0){
         int val1 = (l1 != null) ? l1.val : 0; // if list null then add 0 both
         int val2 = (l2 != null) ? l2.val : 0;
         
             int res = val1 + val2 + carry;
             if(head == null){
                if(res>=10){
                ListNode node = new ListNode(res%10);
                head = node;
                tail = node;
                
                }else {
                    ListNode node = new ListNode(res);
                    head = node;
                    tail = node;
                }
             }else{
                 if(res>=10){
                ListNode node = new ListNode(res%10);
               tail.next = node;
               tail = tail.next;
                
                }else {
                    ListNode node = new ListNode(res);
                   tail.next = node;
               tail = tail.next;
                }
             }
             // updating outside it is for each result if not the carry always contains 1;
             carry = res / 10;
             // checkin here bcz we use or gate in condn one becomes null and then its next cause nullpointer exception
             if(l1 != null) l1 = l1.next;
    if(l2 != null) l2 = l2.next;
       }
       return head;
    }
}