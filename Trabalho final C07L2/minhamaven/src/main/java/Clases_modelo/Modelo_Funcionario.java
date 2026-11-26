package Clases_modelo;

public class Modelo_Funcionario {

    private int ID;
    private String nome;
    private String funcao;
    private float salario;

    public Modelo_Funcionario(
        int ID, 
        String nome, 
        String funcao, 
        float salario) 
    {
        this.ID = ID;
        this.nome = nome;
        this.funcao = funcao;
        this.salario = salario;
    }
    
    public int get_ID() {return this.ID;} 
    public String get_nome() {return this.nome;}
    public String get_funcao() {return this.funcao;}
    public float get_salario() {return this.salario;}
    
}

