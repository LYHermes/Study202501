package com.yuanyuan.dayone;

/**
 * ClassName: algorithm01
 * Project: JavaSECode
 * Description:
 *
 * @Author 圆圆
 * @Create 2025/10/27 0:14
 * @Version 1.0
 */

/*
给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。

示例 1：
输入：head = [1,2,3,4,5]
输出：[5,4,3,2,1]

示例 2：
输入：head = [1,2]
输出：[2,1]

示例 3：
输入：head = []
输出：[]


提示：

链表中节点的数目范围是 [0, 5000]
-5000 <= Node.val <= 5000
*/
public class Algorithm01 {

    public static void main(String[] args) {


    }


}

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
class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class Solution {
    public ListNode reverseList(ListNode head) {
        /*
           思路整理
           翻转链表：
           1.临时变量保存当前节点current的next
           2.将current的指针指向前节点，
           3.将前节点移动到current: prev = currnt，current移动到next: current =next
           */
        //head为空时不需要处理
        // if ( head == null){
        //     return head;
        // }
        // ListNode prev = null;//前节点
        // ListNode current = head;//当前节点
        // while (current != null) {
        //     //1.临时变量保存当前节点的指针
        //     ListNode next = current.next;
        //     //2.将当前节点的指针指向前节点prev
        //     current.next = prev;
        //     //3.将前节点移动到current: prev = currnt，current移动到next: current =next
        //     prev = current;
        //     current = next;
        // }
        // return prev;
        return reverseList(head, null);
    }

    //递归写法
    public ListNode reverseList(ListNode current, ListNode prev) {
        if (current == null) return prev;
        //1.临时变量保存当前节点的指针
        ListNode next = current.next;
        //2.将当前节点的指针指向前节点prev
        current.next = prev;
        //3.将前节点移动到current: prev = currnt，current移动到next: current =next
        return reverseList(next, current);
    }


}

