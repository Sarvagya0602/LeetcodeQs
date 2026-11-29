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
    static ListNode Mergetwo(ListNode l1,ListNode l2){
        if(l1==null) return l2;
        if(l2==null) return l1;
        if(l1.val<=l2.val){
            l1.next=Mergetwo(l1.next,l2);
            return l1;
        } else{
            l2.next=Mergetwo(l1,l2.next);
            return l2;
        }
    }

    static void Merge(ListNode[] lists,int start,int mid){
        ListNode l=lists[start],r=lists[mid+1];
        lists[start]=Mergetwo(l,r);
    }

    static void Mergesort(ListNode[] lists,int start,int end){
        if(start<end){
            int mid=(start+end)/2;
            Mergesort(lists,start,mid);
            Mergesort(lists,mid+1,end);
            Merge(lists,start,mid);
        }
    }
    
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0) return null;
        if(lists.length==1) return lists[0];
        Mergesort(lists,0,lists.length-1);
        return lists[0];
    }
}