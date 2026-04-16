import PILHAS.Pilha;

void main() {
    Pilha p = new Pilha();

    p.push('A');
    p.push('B');
    p.push('C');

    System.out.println("Topo: " + p.top());

    System.out.println("Removido: " + p.pop());

    System.out.println("Novo topo: " + p.top());
}

