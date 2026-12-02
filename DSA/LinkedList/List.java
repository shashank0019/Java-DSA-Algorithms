
package LinkedList;

public class List {

    public static void main(String[] args) {

        SinglyLinkedList singleList = new SinglyLinkedList();
        SinglyLinkedList luckyNumbers = new SinglyLinkedList();

        SinglyLinkedList sortedList1 = new SinglyLinkedList();
        SinglyLinkedList sortedList2 = new SinglyLinkedList();


     /*    singleList.printAllNodes();

        singleList.insertAtStart(101);
        singleList.printAllNodes();

        singleList.insertAtStart(102);
        singleList.printAllNodes();

        singleList.insertAtStart(103);
        singleList.printAllNodes();


        luckyNumbers.insertAtStart(10);
        luckyNumbers.printAllNodes();

        luckyNumbers.insertAtStart(20);
        luckyNumbers.printAllNodes();

        luckyNumbers.insertAtStart(30);
        luckyNumbers.printAllNodes();

        luckyNumbers.insertAtStart(40);
        luckyNumbers.printAllNodes();

        luckyNumbers.insertAtEnd(1);
        luckyNumbers.printAllNodes();

        luckyNumbers.insertAtPostion(50, 2);
        luckyNumbers.printAllNodes();

        luckyNumbers.insertAtPostion(70, 6);
        luckyNumbers.printAllNodes();

        luckyNumbers.insertAtPostion(80, 3);
        luckyNumbers.printAllNodes();


        luckyNumbers.search(1);
        luckyNumbers.printAllNodes();


        luckyNumbers.deleteAtStart();
        luckyNumbers.printAllNodes();

        luckyNumbers.deleteAtEnd();
        luckyNumbers.printAllNodes();

        // luckyNumbers.deleteAtPosition();
        luckyNumbers.printAllNodes();


        // luckyNumbers.skipElemenst();
        luckyNumbers.skipElemenstss();


        luckyNumbers.createLoop();

        boolean result = luckyNumbers.isLoop();
        System.out.println(result);*/


        sortedList1.insertAtStart(100);
        sortedList1.insertAtStart(90);
        sortedList1.insertAtStart(80);
        sortedList1.insertAtStart(70);
        sortedList1.insertAtStart(60);
        sortedList1.insertAtStart(50);

        sortedList1.printAllNodes();


        sortedList2.insertAtStart(95);
        sortedList2.insertAtStart(85);
        sortedList2.insertAtStart(75);
        sortedList2.insertAtStart(65);

        sortedList2.printAllNodes();


        SinglyLinkedList obj = new SinglyLinkedList();

        SinglyLinkedList merge = obj.mergeList(sortedList1, sortedList2);

        merge.printAllNodes();

    }
}
