package Clases_modelo;

public class Modelo_Produto {

    private int idProduto;
    private String nome;
    private String data_de_validade;
    private String marca_CNPJ;
    private int quantidade;

    public Modelo_Produto(
        int idProduto, 
        String nome, 
        String data_de_validade, 
        String marca_CNPJ, 
        int quantidade) 
    {
        this.idProduto = idProduto;
        this.nome = nome;
        this.data_de_validade = data_de_validade;
        this.marca_CNPJ = marca_CNPJ;
        this.quantidade = quantidade;
    }
    
    public int get_idProduto() {return this.idProduto;} 
    public String get_nome() {return this.nome;}
    public String get_data_de_validade() {return this.data_de_validade;}
    public String get_marca_CNPJ() {return this.marca_CNPJ;}
    public int get_quantidade() {return this.quantidade;}
    
}
