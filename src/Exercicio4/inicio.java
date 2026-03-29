import Exercicio4.Data;
import Exercicio4.Voo;

void main() {
    Data data = new Data(29, 3, 2026);
    Voo voo = new Voo(123, data);

    System.out.println("Próxima livre: " + voo.proximoLivre());

    voo.ocupa(1);
    voo.ocupa(2);

    System.out.println("Cadeira 1 ocupada? " + voo.verifica(1));
    System.out.println("Vagas disponíveis: " + voo.vagas());

    Voo copia = voo.clone();
    System.out.println("Clone - vagas: " + copia.vagas());
}
