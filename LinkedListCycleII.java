
class ListNode {
    int val;
    ListNode next;
    ListNode(int x) { val = x; next = null; }
}

class LinkedListCycleII {
    public static ListNode detectCycle(ListNode head) {
        ListNode slow = head, fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                ListNode entry = head;
                while (entry != slow) {
                    entry = entry.next;
                    slow = slow.next;
                }
                return entry;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        ListNode a = new ListNode(3);
        ListNode b = new ListNode(2);
        ListNode c = new ListNode(0);
        ListNode d = new ListNode(-4);

        a.next = b; b.next = c; c.next = d; d.next = b;

        ListNode res = detectCycle(a);
        System.out.println(res != null ? res.val : "No cycle");
    }
}
