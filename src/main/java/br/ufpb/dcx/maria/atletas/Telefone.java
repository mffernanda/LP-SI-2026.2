package br.ufpb.dcx.maria.atletas;

public class Telefone {
    private String DDD;
    private String numero;
    private String tipo;

    public Telefone(String DDD, String numero, String tipo) {
        this.DDD = DDD;
        this.numero = numero;
        this.tipo = tipo;
    } //… outros métodos da classe

    public String toString(){
        return "("+this.DDD+") "+ this.numero;
    }

}