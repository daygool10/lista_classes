package Exercicio4;

class VooDividido extends Voo {

    private int totalVagas;
    private int vagasFumantes;

    // Construtor (agora recebe Data também!)
    public VooDividido(int numeroVoo, Data data, int totalVagas, int vagasFumantes) {
        super(numeroVoo, data);
        this.totalVagas = totalVagas;
        this.vagasFumantes = vagasFumantes;
    }

    // número máximo de cadeiras
    public int maxVagas() {
        return totalVagas;
    }

    // quantidade de cadeiras fumantes
    public int cadeirasFumantes() {
        return vagasFumantes;
    }

    // tipo da cadeira
    public char tipo(int cadeira) {
        if (cadeira < 1 || cadeira > totalVagas) {
            return 'X'; // inválida
        }

        if (cadeira > (totalVagas - vagasFumantes)) {
            return 'F'; // fumantes (últimas cadeiras)
        } else {
            return 'N'; // não fumantes
        }
    }

    // verifica se está ocupada (respeitando limite novo)
    @Override
    public boolean verifica(int cadeira) {
        if (cadeira < 1 || cadeira > totalVagas) {
            return false;
        }
        return super.verifica(cadeira);
    }

    // ocupa cadeira (respeitando limite novo)
    @Override
    public boolean ocupa(int cadeira) {
        if (cadeira < 1 || cadeira > totalVagas) {
            return false;
        }
        return super.ocupa(cadeira);
    }

    // próxima cadeira livre dentro do novo limite
    @Override
    public int proximoLivre() {
        for (int i = 1; i <= totalVagas; i++) {
            if (!super.verifica(i)) {
                return i;
            }
        }
        return -1;
    }

    // vagas disponíveis dentro do novo limite
    @Override
    public int vagas() {
        int livres = 0;

        for (int i = 1; i <= totalVagas; i++) {
            if (!super.verifica(i)) {
                livres++;
            }
        }

        return livres;
    }
}
