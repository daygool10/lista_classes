package Exercicio4;

public class Voo {
    private int numeroVoo;
    Data data;
    private boolean[] cadeiras;

    public Voo(int numeroVoo, Data data){
        this.numeroVoo = numeroVoo;
        this.data = data;
        this.cadeiras = new boolean[100];
    }

    public int proximoLivre(){
        for(int i = 0; i < cadeiras.length; i++){
            if(!cadeiras[i]){
                return i + 1;
            }
            return -1;
        }
        return 0;
    }

    // cadeira livre
    public boolean verifica(int cadeira) {
        if(cadeira < 1 || cadeira > 100){
            return false;
        }
        return cadeiras[cadeira - 1];
    }

    // ocupa cadeira
    public boolean ocupa(int cadeira){
        if(cadeira < 1 || cadeira > 100){
            return false;
        }

        if(!cadeiras[cadeira - 1]){
            cadeiras[cadeira - 1] = true;
            return true;
        }
        return false;
    }

    // retornar vagas disponiveis
    public int vagas(){
        int livres = 0;

        for(int i = 0; i < cadeiras.length; i++){
            if(!cadeiras[i]){
                livres ++;
            }
        }
        return livres;
    }

    //getters
    public int getVoo(){
        return numeroVoo;
    }

    public Data getData(){
        return data;
    }

    //clone
    public Voo clone(){
        Voo novo = new Voo(numeroVoo, data.clone());
            for(int i = 0; i < cadeiras.length; i++){
                novo.cadeiras[i] = this.cadeiras[i];
            }
            return novo;

    }

}
