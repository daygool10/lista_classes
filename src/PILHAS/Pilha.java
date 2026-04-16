package PILHAS;

public class Pilha {
    private static final int MAX = 50;
    private int topo;
    private char[] valor;


    public Pilha() {
        topo = -1;
        valor = new char[MAX];
    }

    public boolean isFull() {
        return topo == MAX - 1;
    }


    public boolean isEmpty() {
        return topo == -1;
    }


    public void push(char x) {
        if (!isFull()) {
            valor[++topo] = x;
        } else {
            System.out.println("Pilha cheia!");
        }
    }


    public char pop() {
        if (!isEmpty()) {
            return valor[topo--];
        } else {
            System.out.println("Pilha vazia!");
            return '\0';
        }
    }


    public char top() {
        if (!isEmpty()) {
            return valor[topo];
        } else {
            System.out.println("Pilha vazia!");
            return '\0';
        }
    }
}

