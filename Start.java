public class Start {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        Node tres = new Node(3);
        Node quatro = new Node(4);
        Node cinco = new Node(5);
        Node um = new Node(1);

        Queue filaTeste = new Queue();
        filaTeste.enqueue(tres);
        filaTeste.enqueue(quatro);
        filaTeste.enqueue(cinco);
        filaTeste.enqueue(um);

        System.out.println(filaTeste);
        System.out.println("Primeiro da fila: " + filaTeste.front());

        filaTeste.dequeue();
        filaTeste.dequeue();
        filaTeste.dequeue();
        filaTeste.dequeue();
        System.out.println(filaTeste);
        System.out.println("Vazia? " +filaTeste.isEmpty());

    }

}
