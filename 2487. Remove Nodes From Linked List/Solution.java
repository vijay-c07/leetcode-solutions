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
    public ListNode removeNodes(ListNode head) {

        ListNode temp = head;
        Stack <Integer> st = new Stack<>();

        while(temp != null){
              int current = temp.val; 
            while(!st.isEmpty() && st.peek() <  current)
            {
                st.pop();
            }

            st.push(current);
            temp=temp.next;
        }
        ListNode newHead = null;
        while (!st.isEmpty()) {
            ListNode node = new ListNode(st.pop());
            node.next = newHead;
            newHead = node;
        }

        return newHead;
        }
        
    }
