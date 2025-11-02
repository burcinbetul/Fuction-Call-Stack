public class CallStack {
    public Node head;

    public CallStack(){
        this.head = null;
    }
    public boolean isEmpty(){
        return head == null;
    }
    public void push(String data){
        Node newNode = new Node(data);
        if(isEmpty()){
            head = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        System.out.println(newNode.data);
    }
    public String pop(){
        if(isEmpty()){
            System.out.println("List is empty.");
            return null;
        }
        String temp = head.data;
        head = head.next;

        System.out.println("The top elaman is deleted. Top elaman is: " + temp);
        return temp;
    }
    public String peek(){
        if(isEmpty()){
            return "The list is empty";
        }
        return head.data;
    }
    public void printList(){

        if(isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
            }

        System.out.println();


    }
}
