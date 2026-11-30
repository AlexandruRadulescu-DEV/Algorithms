package SingleLinkedList;

public class SwappingNodesInALinkedList {

    static void main() {
        SwappingNodesInALinkedList sol = new SwappingNodesInALinkedList();
        int[][][] teste = {
                // { lista, {k}, output așteptat }
                {{1, 2, 3, 4, 5}, {2}, {1, 4, 3, 2, 5}},                                  // exemplul 1
                {{7, 9, 6, 6, 7, 8, 3, 0, 9, 5}, {5}, {7, 9, 6, 6, 8, 7, 3, 0, 9, 5}},    // exemplul 2
                {{1}, {1}, {1}},                                                        // un singur nod
                {{1, 2}, {1}, {2, 1}},                                                  // două noduri, k = 1
                {{1, 2}, {2}, {2, 1}},                                                  // două noduri, k = n
                {{1, 2, 3, 4, 5}, {1}, {5, 2, 3, 4, 1}},                                // primul cu ultimul
                {{1, 2, 3, 4, 5}, {5}, {5, 2, 3, 4, 1}},                                // k = n, tot primul cu ultimul
                {{1, 2, 3, 4, 5}, {3}, {1, 2, 3, 4, 5}},                                // nodul din mijloc cu el însuși
                {{1, 2, 3}, {2}, {1, 2, 3}},                                            // mijloc, listă scurtă
                {{1, 2, 3, 4}, {2}, {1, 3, 2, 4}},                                      // noduri vecine, număr par
                {{1, 2, 3, 4}, {3}, {1, 3, 2, 4}},                                      // k după mijloc
                {{1, 2, 3, 4, 5, 6}, {4}, {1, 2, 4, 3, 5, 6}},                          // k după mijloc, listă pară
                {{5, 5, 5}, {1}, {5, 5, 5}},                                            // valori identice
                {{-1, 0, 1}, {1}, {1, 0, -1}},                                          // valori negative
        };

        int ok = 0;
        for (int[][] t : teste) {
            int[] input = t[0];
            int k = t[1][0];
            int[] asteptat = t[2];

            String rezultatStr;
            boolean pass;
            try {
                int[] rezultat = SinglyList.toArray(sol.swapNodes(SinglyList.build(input), k));
                pass = java.util.Arrays.equals(rezultat, asteptat);
                rezultatStr = java.util.Arrays.toString(rezultat);
            } catch (Exception e) {
                pass = false;
                rezultatStr = e.getClass().getSimpleName();
            }
            if (pass) ok++;
            System.out.println((pass ? "PASS" : "FAIL") + "  " + java.util.Arrays.toString(input) + ", k=" + k
                    + " -> " + rezultatStr
                    + (pass ? "" : "  (așteptat " + java.util.Arrays.toString(asteptat) + ")"));
        }
        System.out.println("\n" + ok + "/" + teste.length + " teste trecute");
    }

    public ListNode swapNodes(ListNode head, int k) {
        ListNode dummy = head;
        int size = 0;
        int counterSecond = 0;
        while (dummy != null) {
            size++;
            dummy = dummy.next;
        }
        dummy = head;
        while (counterSecond < k-1) {
            counterSecond++;
            dummy = dummy.next;

        }

        ListNode dummyReversel = head;
        while (size - k > 0) {
            size--;
            dummyReversel = dummyReversel.next;
        }
        int aux_dummyReverselVal = dummyReversel.val;

        dummyReversel.val = dummy.val;
        dummy.val = aux_dummyReverselVal;



        return head;
    }
}
