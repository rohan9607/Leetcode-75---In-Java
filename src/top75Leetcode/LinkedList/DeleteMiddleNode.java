package top75Leetcode.LinkedList;


class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
public class DeleteMiddleNode {
    public ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        int size = 0;
        ListNode p1 = head, p2 = head;
        while(p1 != null){
            size++;
            p1 = p1.next;
        }
        int middle = size / 2;
        int count = 0;
        while(count < middle - 1){
            count++;
            p2 = p2.next;
        }
        p2.next = p2.next.next;

        return head;
    }
    static void main() {
        System.out.println(7 / 2);
    }
}
