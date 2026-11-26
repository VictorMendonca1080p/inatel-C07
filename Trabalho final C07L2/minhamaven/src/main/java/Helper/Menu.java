package Helper;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import Clases_DAO.Dao_Dono;
import Clases_DAO.Dao_Funcionario;
import Clases_DAO.Dao_Marca;
import Clases_DAO.Dao_Produto;
import Clases_DAO.Dao_Relatorios;
import Clases_DAO.Dao_Supermercado;
import Clases_modelo.Modelo_Dono;
import Clases_modelo.Modelo_Funcionario;
import Clases_modelo.Modelo_Marca;
import Clases_modelo.Modelo_Produto;
import Clases_modelo.Modelo_Supermercado;

public class Menu {

    static private Scanner entrada = new Scanner(System.in);

    static private Dao_Marca marca_dao = new Dao_Marca();
    static private Dao_Produto produto_dao = new Dao_Produto();
    static private Dao_Funcionario funcionario_dao = new Dao_Funcionario();
    static private Dao_Dono dono_dao = new Dao_Dono();
    static private Dao_Supermercado supermercado_dao = new Dao_Supermercado();
    static private Dao_Relatorios relatorios_dao = new Dao_Relatorios();


    // Lê um número inteiro; devolve -1 se o usuário digitar algo inválido.
    // Usar nextLine() evita o problema do "enter" que sobra depois do nextInt().
    private static int lerInt() {
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static float lerFloat() {
        try {
            return Float.parseFloat(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Aceita AAAA-MM-DD ou DD/MM/AAAA e devolve AAAA-MM-DD (formato do MySQL), ou null se inválida.
    private static String lerData(String texto) {
        texto = texto.trim();
        try {
            if (texto.contains("/")) {
                return LocalDate.parse(texto, DateTimeFormatter.ofPattern("dd/MM/yyyy")).toString();
            }
            return LocalDate.parse(texto).toString();
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private static void imprimirMarcas(List<Modelo_Marca> marcas) {
        if (marcas.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
            return;
        }
        for (Modelo_Marca m : marcas) {
            System.out.println(m.getCNPJ() + " | " + m.getnome() + " | " + m.getdta_de_fundacao());
        }
    }

    private static void imprimirProdutos(List<Modelo_Produto> produtos) {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
            return;
        }
        for (Modelo_Produto p : produtos) {
            System.out.println(p.get_idProduto() + " | " + p.get_nome() + " | " + p.get_data_de_validade() + " | " + p.get_marca_CNPJ() + " | " + p.get_quantidade());
        }
    }

    private static void imprimirFuncionarios(List<Modelo_Funcionario> funcionarios) {
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
            return;
        }
        for (Modelo_Funcionario p : funcionarios) {
            System.out.println(p.get_ID() + " | " + p.get_nome() + " | " + p.get_funcao() + " | " + p.get_salario());
        }
    }

    private static void imprimirDonos(List<Modelo_Dono> donos) {
        if (donos.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
            return;
        }
        for (Modelo_Dono d : donos) {
            System.out.println(d.get_CPF() + " | " + d.get_nome());
        }
    }

    private static void imprimirSupermercados(List<Modelo_Supermercado> supermercados) {
        if (supermercados.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
            return;
        }
        for (Modelo_Supermercado sm : supermercados) {
            System.out.println(sm.get_CNPJ() + " | " + sm.get_nome() + " | " + sm.get_funcionario_id() + " | " + sm.get_dono_CPF());
        }
    }

    private static void imprimirRelacao(String titulo, String colunas, List<String> linhas) {
        System.out.println("\n" + titulo);
        System.out.println(colunas);
        if (linhas.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
            return;
        }
        for (String linha : linhas) {
            System.out.println(linha);
        }
    }

    public static void Start() {
        int opcao_entidade;

        do {
            System.out.println("\nSelecione a entidade a ser modificada:");
            System.out.println("1 - Marca");
            System.out.println("2 - Produto");
            System.out.println("3 - Funcionario");
            System.out.println("4 - Dono");
            System.out.println("5 - Supermercado");
            System.out.println("6 - Relacao Supermercado x Dono (1:1)");
            System.out.println("7 - Relacao Supermercado x Funcionario (1:N)");
            System.out.println("8 - Relacao Produto x Supermercado via Prateleiras (N:N)");
            System.out.println("0 - sair");

            opcao_entidade = lerInt();

            switch (opcao_entidade) {
                case 1:
                    Menu_operacao_Marca();
                    break;
                case 2:
                    Menu_operacao_Produto();
                    break;
                case 3:
                    Menu_operacao_Funcionario();
                    break;
                case 4:
                    Menu_operacao_Dono();
                    break;
                case 5:
                    Menu_operacao_Supermercado();
                    break;
                case 6:
                    imprimirRelacao("Supermercado x Dono (1:1)",
                            "Supermercado | Dono",
                            relatorios_dao.supermercadoComDono());
                    break;
                case 7:
                    imprimirRelacao("Supermercado x Funcionario (1:N)",
                            "Supermercado | Funcionario | Funcao",
                            relatorios_dao.supermercadoComFuncionarios());
                    break;
                case 8:
                    imprimirRelacao("Produto x Supermercado via Prateleiras (N:N)",
                            "Produto | Supermercado",
                            relatorios_dao.produtosPorSupermercado());
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao_entidade != 0);
    }

    public static void Menu_operacao_Marca() {
        int opcao_operacao;

        do {
            System.out.println("\nSelecione a operacao");
            System.out.println("1 - INSERT");
            System.out.println("2 - SELECT geral");
            System.out.println("3 - SELECT com filtro");
            System.out.println("4 - UPDATE");
            System.out.println("5 - DELETE");
            System.out.println("0 - voltar");

            opcao_operacao = lerInt();

            switch (opcao_operacao) {
                case 1: {
                    System.out.println("Digite o CNPJ a ser inserido");
                    String newCNPJ;
                    do {
                        newCNPJ = entrada.nextLine();
                        if(newCNPJ == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newCNPJ == null);



                    System.out.println("Digite o nome a ser inserido");
                    String newNome;
                    do {
                        newNome = entrada.nextLine();
                        if(newNome == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newNome == null);



                    System.out.println("Digite a data de fundacao (AAAA-MM-DD ou DD/MM/AAAA)");
                    String newDataFundacao;
                    do {
                        newDataFundacao = lerData(entrada.nextLine());
                        if(newDataFundacao == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newDataFundacao == null);

                    Modelo_Marca marca_modelo = new Modelo_Marca(newCNPJ, newNome, newDataFundacao);
                    if (marca_dao.INSERT(marca_modelo)) {
                        System.out.println("Marca inserida com sucesso.");
                    }
                    break;
                }

                case 2:
                    imprimirMarcas(marca_dao.SELECTgeral());
                    break;

                case 3: {
                    System.out.println("digite o atributo a ser buscado:");
                    System.out.println("CNPJ");
                    System.out.println("nome");
                    System.out.println("data_de_fundacao");
                    String atributoSelect = entrada.nextLine().trim();

                    System.out.println("digite o filtro");
                    String filtroSelect = entrada.nextLine();

                    imprimirMarcas(marca_dao.SELECTfiltro(atributoSelect, filtroSelect));
                    break;
                }

                case 4: {
                    System.out.println("digite o atributo a ser atualizado");
                    System.out.println("CNPJ");
                    System.out.println("nome");
                    System.out.println("data_de_fundacao");
                    String atributo1 = entrada.nextLine().trim();

                    System.out.println("digite o novo valor do atributo");
                    String NewAtributo = entrada.nextLine();

                    System.out.println("digite o atributo do filtro");
                    System.out.println("CNPJ");
                    System.out.println("nome");
                    System.out.println("data_de_fundacao");
                    String atributo2 = entrada.nextLine().trim();

                    System.out.println("digite o filtro");
                    String filtro = entrada.nextLine();

                    if (marca_dao.UPDATE(atributo1, NewAtributo, atributo2, filtro)) {
                        System.out.println("Marca atualizada com sucesso.");
                    } else {
                        System.out.println("Nenhum registro foi atualizado.");
                    }
                    break;
                }

                case 5: {
                    System.out.println("digite o CNPJ a ser deletado");
                    String id = entrada.nextLine();

                    if (marca_dao.DELETE(id)) {
                        System.out.println("Marca deletada com sucesso.");
                    } else {
                        System.out.println("Nenhum registro foi deletado.");
                    }
                    break;
                }

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao_operacao != 0);
    }

    public static void Menu_operacao_Produto() {
        int opcao_operacao;

        do {
            System.out.println("\nSelecione a operacao");
            System.out.println("1 - INSERT");
            System.out.println("2 - SELECT geral");
            System.out.println("3 - SELECT com filtro");
            System.out.println("4 - UPDATE");
            System.out.println("5 - DELETE");
            System.out.println("0 - voltar");

            opcao_operacao = lerInt();

            switch (opcao_operacao) {
                case 1: {
                    System.out.println("Digite o idProduto a ser inserido");
                    int newidProduto;
                    do {
                        newidProduto = lerInt();
                        if(newidProduto == -1)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newidProduto == -1);
                    


                    System.out.println("Digite o nome a ser inserido");
                    String newNome;
                    do {
                        newNome = entrada.nextLine();
                        if(newNome == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newNome == null);



                    System.out.println("Digite a data_de_validade (AAAA-MM-DD ou DD/MM/AAAA)");
                    String newdata_de_validade;
                    do {
                        newdata_de_validade = lerData(entrada.nextLine());
                        if(newdata_de_validade == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newdata_de_validade == null);

            

                    System.out.println("Digite a marca_CNPJ a ser inserida");
                    String newmarca_CNPJ;
                    do {
                        newmarca_CNPJ = entrada.nextLine();
                        if(newmarca_CNPJ == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newmarca_CNPJ == null);


                    System.out.println("Digite a quantidade a ser inserida");
                    int newquantidade;
                    do {
                        newquantidade = lerInt();
                        if(newquantidade == -1)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newquantidade == -1);

                    
                    Modelo_Produto produto_modelo = new Modelo_Produto(newidProduto, newNome, newdata_de_validade, newmarca_CNPJ, newquantidade);
                    if (produto_dao.INSERT(produto_modelo)) {
                        System.out.println("Produto inserida com sucesso.");
                    }

                    break;
                }

                case 2:
                    imprimirProdutos(produto_dao.SELECTgeral());
                    break;

                case 3: {
                    System.out.println("digite o atributo a ser buscado:");
                    System.out.println("idProduto");
                    System.out.println("nome");
                    System.out.println("data_de_validade");
                    System.out.println("marca_CNPJ");
                    System.out.println("quantidade");
                    String atributoSelect = entrada.nextLine().trim();

                    System.out.println("digite o filtro");
                    String filtroSelect = entrada.nextLine();

                    imprimirProdutos(produto_dao.SELECTfiltro(atributoSelect, filtroSelect));
                    break;
                }

                case 4: {
                    System.out.println("digite o atributo a ser atualizado");
                    System.out.println("idProduto");
                    System.out.println("nome");
                    System.out.println("data_de_validade");
                    System.out.println("marca_CNPJ");
                    System.out.println("quantidade");
                    String atributo1 = entrada.nextLine().trim();

                    System.out.println("digite o novo valor do atributo");
                    String NewAtributo = entrada.nextLine();

                    System.out.println("digite o atributo do filtro");
                    System.out.println("idProduto");
                    System.out.println("nome");
                    System.out.println("data_de_validade");
                    System.out.println("marca_CNPJ");
                    System.out.println("quantidade");
                    String atributo2 = entrada.nextLine().trim();

                    System.out.println("digite o filtro");
                    String filtro = entrada.nextLine();

                    if (produto_dao.UPDATE(atributo1, NewAtributo, atributo2, filtro)) {
                        System.out.println("Produto atualizado com sucesso.");
                    } else {
                        System.out.println("Nenhum registro foi atualizado.");
                    }
                    break;
                }

                case 5: {
                    System.out.println("digite o idProduto a ser deletado");
                    int id = lerInt();

                    if (produto_dao.DELETE(id)) {
                        System.out.println("Produto deletado com sucesso.");
                    } else {
                        System.out.println("Nenhum registro foi deletado.");
                    }
                    break;
                }

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao_operacao != 0);
    }

    public static void Menu_operacao_Funcionario() {
        int opcao_operacao;

        do {
            System.out.println("\nSelecione a operacao");
            System.out.println("1 - INSERT");
            System.out.println("2 - SELECT geral");
            System.out.println("3 - SELECT com filtro");
            System.out.println("4 - UPDATE");
            System.out.println("5 - DELETE");
            System.out.println("0 - voltar");

            opcao_operacao = lerInt();

            switch (opcao_operacao) {
                case 1: {
                    System.out.println("Digite o ID a ser inserido");
                    int newID;
                    do {
                        newID = lerInt();
                        if(newID == -1)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newID == -1);
                    


                    System.out.println("Digite o nome a ser inserido");
                    String newNome;
                    do {
                        newNome = entrada.nextLine();
                        if(newNome == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newNome == null);

            

                    System.out.println("Digite a funcao a ser inserida");
                    String newfuncao;
                    do {
                        newfuncao = entrada.nextLine();
                        if(newfuncao == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newfuncao == null);


                    System.out.println("Digite o salario a ser inserido");
                    float newsalario;
                    do {
                        newsalario = lerFloat();
                        if(newsalario == -1)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newsalario == -1);

                    
                    Modelo_Funcionario funcionario_modelo = new Modelo_Funcionario(newID, newNome, newfuncao, newsalario);
                    if (funcionario_dao.INSERT(funcionario_modelo)) {
                        System.out.println("Funcionario inserido com sucesso.");
                    }

                    break;
                }

                case 2:
                    imprimirFuncionarios(funcionario_dao.SELECTgeral());
                    break;

                case 3: {
                    System.out.println("digite o atributo a ser buscado:");
                    System.out.println("ID");
                    System.out.println("nome");
                    System.out.println("funcao");
                    System.out.println("salario");
                    String atributoSelect = entrada.nextLine().trim();

                    System.out.println("digite o filtro");
                    String filtroSelect = entrada.nextLine();

                    imprimirFuncionarios(funcionario_dao.SELECTfiltro(atributoSelect, filtroSelect));
                    break;
                }

                case 4: {
                    System.out.println("digite o atributo a ser atualizado");
                    System.out.println("ID");
                    System.out.println("nome");
                    System.out.println("funcao");
                    System.out.println("salario");
                    String atributo1 = entrada.nextLine().trim();

                    System.out.println("digite o novo valor do atributo");
                    String NewAtributo = entrada.nextLine();

                    System.out.println("digite o atributo do filtro");
                    System.out.println("ID");
                    System.out.println("nome");
                    System.out.println("funcao");
                    System.out.println("salario");
                    String atributo2 = entrada.nextLine().trim();

                    System.out.println("digite o filtro");
                    String filtro = entrada.nextLine();

                    if (funcionario_dao.UPDATE(atributo1, NewAtributo, atributo2, filtro)) {
                        System.out.println("Funcionario atualizado com sucesso.");
                    } else {
                        System.out.println("Nenhum registro foi atualizado.");
                    }
                    break;
                }

                case 5: {
                    System.out.println("digite o idProduto a ser deletado");
                    int id = lerInt();

                    if (funcionario_dao.DELETE(id)) {
                        System.out.println("Produto deletado com sucesso.");
                    } else {
                        System.out.println("Nenhum registro foi deletado.");
                    }
                    break;
                }

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao_operacao != 0);
    }

    public static void Menu_operacao_Dono() {
        int opcao_operacao;

        do {
            System.out.println("\nSelecione a operacao");
            System.out.println("1 - INSERT");
            System.out.println("2 - SELECT geral");
            System.out.println("3 - SELECT com filtro");
            System.out.println("4 - UPDATE");
            System.out.println("5 - DELETE");
            System.out.println("0 - voltar");

            opcao_operacao = lerInt();

            switch (opcao_operacao) {
                case 1: {
                    System.out.println("Digite o CPF a ser inserido");
                    String newCPF;
                    do {
                        newCPF = entrada.nextLine();
                        if(newCPF == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newCPF == null);

                    System.out.println("Digite o nome a ser inserido");
                    String newNome;
                    do {
                        newNome = entrada.nextLine();
                        if(newNome == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newNome == null);

                    Modelo_Dono dono_modelo = new Modelo_Dono(newCPF, newNome);
                    if (dono_dao.INSERT(dono_modelo)) {
                        System.out.println("Dono inserido com sucesso.");
                    }
                    break;
                }

                case 2:
                    imprimirDonos(dono_dao.SELECTgeral());
                    break;

                case 3: {
                    System.out.println("digite o atributo a ser buscado:");
                    System.out.println("CPF");
                    System.out.println("nome");
                    String atributoSelect = entrada.nextLine().trim();

                    System.out.println("digite o filtro");
                    String filtroSelect = entrada.nextLine();

                    imprimirDonos(dono_dao.SELECTfiltro(atributoSelect, filtroSelect));
                    break;
                }

                case 4: {
                    System.out.println("digite o atributo a ser atualizado");
                    System.out.println("CPF");
                    System.out.println("nome");
                    String atributo1 = entrada.nextLine().trim();

                    System.out.println("digite o novo valor do atributo");
                    String NewAtributo = entrada.nextLine();

                    System.out.println("digite o atributo do filtro");
                    System.out.println("CPF");
                    System.out.println("nome");
                    String atributo2 = entrada.nextLine().trim();

                    System.out.println("digite o filtro");
                    String filtro = entrada.nextLine();

                    if (dono_dao.UPDATE(atributo1, NewAtributo, atributo2, filtro)) {
                        System.out.println("Dono atualizado com sucesso.");
                    } else {
                        System.out.println("Nenhum registro foi atualizado.");
                    }
                    break;
                }

                case 5: {
                    System.out.println("digite o CPF a ser deletado");
                    String id = entrada.nextLine();

                    if (dono_dao.DELETE(id)) {
                        System.out.println("Dono deletado com sucesso.");
                    } else {
                        System.out.println("Nenhum registro foi deletado.");
                    }
                    break;
                }

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao_operacao != 0);
    }

    public static void Menu_operacao_Supermercado() {
        int opcao_operacao;

        do {
            System.out.println("\nSelecione a operacao");
            System.out.println("1 - INSERT");
            System.out.println("2 - SELECT geral");
            System.out.println("3 - SELECT com filtro");
            System.out.println("4 - UPDATE");
            System.out.println("5 - DELETE");
            System.out.println("0 - voltar");

            opcao_operacao = lerInt();

            switch (opcao_operacao) {
                case 1: {
                    System.out.println("Digite o CNPJ a ser inserido");
                    String newCNPJ;
                    do {
                        newCNPJ = entrada.nextLine();
                        if(newCNPJ == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newCNPJ == null);

                    System.out.println("Digite o nome a ser inserido");
                    String newNome;
                    do {
                        newNome = entrada.nextLine();
                        if(newNome == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newNome == null);

                    System.out.println("Digite o funcionario_id a ser inserido");
                    int newfuncionario_id;
                    do {
                        newfuncionario_id = lerInt();
                        if(newfuncionario_id == -1)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newfuncionario_id == -1);

                    System.out.println("Digite o dono_CPF a ser inserido");
                    String newdono_CPF;
                    do {
                        newdono_CPF = entrada.nextLine();
                        if(newdono_CPF == null)
                        {
                            System.out.println("entrada invalida digite novamente");
                        }
                    } while (newdono_CPF == null);

                    Modelo_Supermercado supermercado_modelo = new Modelo_Supermercado(newCNPJ, newNome, newfuncionario_id, newdono_CPF);
                    if (supermercado_dao.INSERT(supermercado_modelo)) {
                        System.out.println("Supermercado inserido com sucesso.");
                    }
                    break;
                }

                case 2:
                    imprimirSupermercados(supermercado_dao.SELECTgeral());
                    break;

                case 3: {
                    System.out.println("digite o atributo a ser buscado:");
                    System.out.println("CNPJ");
                    System.out.println("nome");
                    System.out.println("funcionario_id");
                    System.out.println("dono_CPF");
                    String atributoSelect = entrada.nextLine().trim();

                    System.out.println("digite o filtro");
                    String filtroSelect = entrada.nextLine();

                    imprimirSupermercados(supermercado_dao.SELECTfiltro(atributoSelect, filtroSelect));
                    break;
                }

                case 4: {
                    System.out.println("digite o atributo a ser atualizado");
                    System.out.println("CNPJ");
                    System.out.println("nome");
                    System.out.println("funcionario_id");
                    System.out.println("dono_CPF");
                    String atributo1 = entrada.nextLine().trim();

                    System.out.println("digite o novo valor do atributo");
                    String NewAtributo = entrada.nextLine();

                    System.out.println("digite o atributo do filtro");
                    System.out.println("CNPJ");
                    System.out.println("nome");
                    System.out.println("funcionario_id");
                    System.out.println("dono_CPF");
                    String atributo2 = entrada.nextLine().trim();

                    System.out.println("digite o filtro");
                    String filtro = entrada.nextLine();

                    if (supermercado_dao.UPDATE(atributo1, NewAtributo, atributo2, filtro)) {
                        System.out.println("Supermercado atualizado com sucesso.");
                    } else {
                        System.out.println("Nenhum registro foi atualizado.");
                    }
                    break;
                }

                case 5: {
                    System.out.println("digite o CNPJ a ser deletado");
                    String id = entrada.nextLine();

                    if (supermercado_dao.DELETE(id)) {
                        System.out.println("Supermercado deletado com sucesso.");
                    } else {
                        System.out.println("Nenhum registro foi deletado.");
                    }
                    break;
                }

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao_operacao != 0);
    }

}
