class Solution {
    public int pairSum(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;
        while (fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = reverse(slow.next);
        ListNode temp1 = head;
        ListNode temp2 = second;
        int sum = Integer.MIN_VALUE;
        while (temp2 != null) {
            sum = Math.max(sum, temp1.val + temp2.val);
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return sum;
    }
    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}