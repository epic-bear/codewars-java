package kata.kyu_7;

public class LinkedListAppend {
    public static void main(String[] args) {
        System.out.println();
    }

    class Node {

        int data;
        Node next = null;

        Node(final int data) {
            this.data = data;
        }

        public Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }

        public static Node append(Node listA, Node listB) {
            if (listA != null) {
                Node aLast = listA;
                while (aLast.next != null) {
                    aLast = aLast.next;
                }
                aLast.next = listB;
                return listA;
            }
            return listB;
        }
    }
}
