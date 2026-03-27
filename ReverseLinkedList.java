package leetcode;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        // There is nothing to reverse if it is empty or has a single element
        if (head == null || head.next == null)
            return head;

        ListNode prevNode = null;
        ListNode currNode = head;
        // Iterate through the list and update next pointers to the previous node
        while (currNode != null) {
            ListNode newCurr = currNode.next;
            currNode.next = prevNode;
            prevNode = currNode;
            currNode = newCurr;
        }

        return prevNode;

    }
}