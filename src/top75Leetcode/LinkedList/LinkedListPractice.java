package top75Leetcode.LinkedList;

public class LinkedListPractice {

    static void main() {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(6);


        ListNode list1 = head, l2 = head;
//        while(head.val != 4) {
//            list1 = list1.next;
//        }

        list1.next = list1.next.next;

        while(l2.next != null) {
            System.out.println(l2.val);
            l2 = l2.next;
        }

    }
}
