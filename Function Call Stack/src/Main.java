//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CallStack stack1 = new CallStack();
        stack1.push("ayşe");
        stack1.push("fatma");
        stack1.push("betül");
        stack1.push("zeynep");
        stack1.push("burcin");
        System.out.println();
        stack1.printList();
        stack1.pop();
        stack1.printList();
        System.out.println("The top eleman is: " + stack1.peek());

    }
}