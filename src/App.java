public class App { 
    public static void main(String[] args) throws Exception { 
        DoubleLinkedList doubleList = new DoubleLinkedList();

        doubleList.printforward(); 
        doubleList.add(1);
        doubleList.add(2);
        doubleList.add(3);
        doubleList.add(4);
        doubleList.add(5);

        System.out.println("Lista original:");
        doubleList.printforward();

        System.out.println("Eliminando el 3");
        doubleList.remove(3);

        System.out.println("Lista despues de eliminar:");
        doubleList.printforward();

        System.out.println("Eliminando el 9");
        doubleList.remove(9);

        System.out.println("Eliminando el 1 ");
        doubleList.remove(1);
        doubleList.printforward();

        System.out.println("Eliminando el 5");
        doubleList.remove(5);
        doubleList.printforward();

        System.out.println("Lista hacia atras:");
        doubleList.printBackWard();
    }
}
