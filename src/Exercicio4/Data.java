package Exercicio4;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano){
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public Data clone(){
        return new Data(this.dia, this.mes, this.ano);
    }

    public String toString(){
        return dia + "/" + mes + "/" + ano;
    }
}
