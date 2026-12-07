class Solution {
    // Function to merge two sorted lists
    private ListNode mergeTwo(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (a != null && b != null) {
            if (a.val <= b.val) { tail.next = a; a = a.next; }
            else { tail.next = b; b = b.next; }
            tail = tail.next;
        }

        tail.next = (a != null) ? a : b;
        return dummy.next;
    }

    // Function to merge k sorted lists
    public ListNode mergeKSortedLists(java.util.List<ListNode> heads) {
        if (heads == null || heads.size() == 0) return null;
        int n = heads.size();

        for (int step = 1; step < n; step <<= 1) {
            for (int i = 0; i + step < n; i += (step << 1)) {
                heads.set(i, mergeTwo(heads.get(i), heads.get(i + step)));
            }
        }
        return heads.get(0);
    }
}