package SingleLinkedList;

import java.util.HashSet;
import java.util.Set;

// Intersection of Two Linked Lists
//Easy
//Topics
//premium lock icon
//Companies
//Given the heads of two singly linked-lists headA and headB, return the node at which the two lists intersect. If the two linked lists have no intersection at all, return null.
//
//For example, the following two linked lists begin to intersect at node c1:
//
//
//The test cases are generated such that there are no cycles anywhere in the entire linked structure.
//
//Note that the linked lists must retain their original structure after the function returns.
//
//Custom Judge:
//
//The inputs to the judge are given as follows (your program is not given these inputs):
//
//intersectVal - The value of the node where the intersection occurs. This is 0 if there is no intersected node.
//listA - The first linked list.
//listB - The second linked list.
//skipA - The number of nodes to skip ahead in listA (starting from the head) to get to the intersected node.
//skipB - The number of nodes to skip ahead in listB (starting from the head) to get to the intersected node.
//The judge will then create the linked structure based on these inputs and pass the two heads, headA and headB to your program. If you correctly return the intersected node, then your solution will be accepted
public class IntersectionOfTwoLinkedList {
    static void main() {
        IntersectionOfTwoLinkedList sol = new IntersectionOfTwoLinkedList();
        int[][][] teste = {
                // { listA, listB, {skipA, skipB} }
                // skipA == listA.length înseamnă că listele NU se intersectează
                // altfel: listB își ia primele skipB noduri proprii, apoi se lipește de nodul listA[skipA]
                {{4, 1, 8, 4, 5}, {5, 6, 1, 8, 4, 5}, {2, 3}},   // exemplul 1 -> nodul 8 (atenție: și 1 apare în ambele!)
                {{1, 9, 1, 2, 4}, {3, 2, 4}, {3, 1}},            // exemplul 2 -> nodul 2
                {{2, 6, 4}, {1, 5}, {3, 2}},                     // exemplul 3 -> null
                {{1}, {1}, {0, 0}},                              // headA == headB, un singur nod
                {{1, 2, 3}, {3}, {2, 0}},                        // listB e doar ultimul nod din A
                {{1, 2, 3}, {1, 2, 3}, {3, 3}},                  // aceleași valori, dar noduri diferite -> null
                {{1, 2, 3}, {5, 6, 1, 2, 3}, {0, 2}},            // intersecția e chiar headA
                {{7, 7, 7}, {7, 7}, {1, 0}},                     // toate valorile egale -> al doilea nod din A
                {{1}, {2}, {1, 1}},                              // un nod fiecare, fără intersecție
                {{1, 2, 3, 4, 5, 9, 10}, {9, 10}, {5, 0}},       // A mult mai lungă decât B
                {{5}, {1, 2, 3, 4, 5}, {0, 4}},                  // B mult mai lungă decât A
        };

        int ok = 0;
        for (int[][] t : teste) {
            int[] listA = t[0];
            int[] listB = t[1];
            int skipA = t[2][0], skipB = t[2][1];

            // construiesc structura: B se lipește de nodul de pe poziția skipA din A
            ListNode headA = SinglyList.build(listA);
            ListNode asteptat = headA;
            for (int i = 0; i < skipA && asteptat != null; i++) asteptat = asteptat.next;

            ListNode headB;
            if (asteptat == null) {
                headB = SinglyList.build(listB);                 // fără intersecție: liste separate
            } else {
                ListNode dummy = new ListNode(0);
                ListNode cur = dummy;
                for (int i = 0; i < skipB; i++) {
                    cur.next = new ListNode(listB[i]);
                    cur = cur.next;
                }
                cur.next = asteptat;                             // lipirea de lista A
                headB = dummy.next;
            }

            String rezultatStr;
            boolean pass;
            try {
                ListNode rezultat = sol.getIntersectionNodeV2(headA, headB);
                pass = rezultat == asteptat;                     // același NOD, nu doar aceeași valoare
                rezultatStr = rezultat == null ? "null" : "nodul " + rezultat.val;
            } catch (Exception e) {
                pass = false;
                rezultatStr = e.getClass().getSimpleName();
            }
            if (pass) ok++;
            String asteptatStr = asteptat == null ? "null" : "nodul " + asteptat.val + " (poziția " + skipA + " din A)";
            System.out.println((pass ? "PASS" : "FAIL") + "  A=" + java.util.Arrays.toString(listA)
                    + " B=" + java.util.Arrays.toString(listB)
                    + " -> " + rezultatStr
                    + (pass ? "" : "  (așteptat " + asteptatStr + ")"));
        }
        System.out.println("\n" + ok + "/" + teste.length + " teste trecute");
    }

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        if (headA == null || headB == null) return null;
        ListNode dummyA = headA;
        ListNode dummyB = headB;
        ListNode result = null;
        while (dummyA != null) {
            dummyB = headB;
            while (dummyB != null) {
                if (dummyA == dummyB) {
                    result = dummyA;
                    break;
                }
                dummyB = dummyB.next;
            }
            if (result != null) {
                break;
            } else {
                dummyA = dummyA.next;

            }
        }
        return result;

    }

    public ListNode getIntersectionNodeV2(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;
        ListNode dummyA = headA;
        ListNode dummyB = headB;
        int counterA = 0;
        int counterB = 0;
        while (dummyA != null) {
            counterA++;
            dummyA = dummyA.next;
        }
        while (dummyB != null) {
            counterB++;
            dummyB = dummyB.next;
        }
        dummyA = headA;
        dummyB = headB;

        while (counterA > counterB) {
            dummyA = dummyA.next;
            counterA--;
        }
        while (counterB > counterA) {
            dummyB = dummyB.next;
            counterB--;
        }

        while (dummyA != dummyB) {
            dummyA = dummyA.next;
            dummyB = dummyB.next;
        }
        return dummyA;
    }

}
