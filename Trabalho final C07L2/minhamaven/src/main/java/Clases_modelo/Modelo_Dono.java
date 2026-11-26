package Clases_modelo;

public class Modelo_Dono {

    private String CPF;
    private String nome;

    public Modelo_Dono(
        String CPF, 
        String nome) 
    {
        this.CPF = CPF;
        this.nome = nome;
    }
    
    public String get_CPF() {return this.CPF;} 
    public String get_nome() {return this.nome;}
    
}

