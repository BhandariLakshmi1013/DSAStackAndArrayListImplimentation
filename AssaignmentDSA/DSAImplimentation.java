package AssaignmentDSA;

public class DSAImplimentation {
        public static void main(String[] args) {

            System.out.println("Stack Implementation:");
            Stack1 stack = new Stack1(5);

            stack.push(10);
            stack.push(13);
            stack.push(17);

            System.out.println("Top element: " + stack.top());
            System.out.println("Stack size: " + stack.size());
            System.out.println("Search 13: " + stack.search(13));
            System.out.println("Pop element: " + stack.pop());
            System.out.println("Top after pop: " + stack.top());
            System.out.println();


            System.out.println("ArrayList Implementation:");
            ArrayList1 list = new ArrayList1();

            list.add(10);
            list.add(20);
            list.add(30);
            list.add(1, 15);

            System.out.println("List size: " + list.size());
            System.out.println("Contains 20 or Not :" + ArrayList1.contains(20));
            list.remove(2);
            System.out.println("List size after remove: " + list.size());
        }
    }

