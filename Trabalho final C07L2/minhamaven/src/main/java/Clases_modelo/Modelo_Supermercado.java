package Clases_modelo;

public class Modelo_Supermercado {

    private String CNPJ;
    private String nome;
    private int funcionario_id;
    private String dono_CPF;

    public Modelo_Supermercado(
        String CNPJ, 
        String nome,
        int funcionario_id,
        String dono_CPF
        ) 
    {
        this.CNPJ = CNPJ;
        this.nome = nome;
        this.funcionario_id = funcionario_id;
        this. dono_CPF = dono_CPF;
    }
    
    public String get_CNPJ() {return this.CNPJ;} 
    public String get_nome() {return this.nome;}
    public int get_funcionario_id() {return this.funcionario_id;}
    public String get_dono_CPF() {return this.dono_CPF;}
    
}

