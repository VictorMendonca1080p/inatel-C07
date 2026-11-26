package Clases_modelo;

public class Modelo_Marca {

    private String CNPJ;
    private String nome;
    private String data_de_fundacao;

    public Modelo_Marca(String CNPJ, String nome, String dataDeFundacao) {
        this.CNPJ = CNPJ;
        this.nome = nome;
        this.data_de_fundacao = dataDeFundacao;
    }

    public String getCNPJ() { return this.CNPJ; }
    public String getnome() { return this.nome; }
    public String getdta_de_fundacao() { return this.data_de_fundacao; }
}
