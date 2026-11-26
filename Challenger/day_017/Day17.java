package day_017;

import java.util.*;


public class Day17 {

    public static void main(String[] args) {

        GestaoFuncionario gestao = new GestaoFuncionario();

        // 1. Inserir funcionários fictícios
        gestao.inserirFuncionarios();

        System.out.println("=== CONSULTA ===");

        Funcionario funcionario = gestao.consultarFuncionario("11111111111");

        if (funcionario != null) {
            System.out.println("Nome: " + funcionario.getNome());
            System.out.println("CPF: " + funcionario.getCpf());
            System.out.println("Idade: " + funcionario.getIdade());
            System.out.println("Ocupação: " + funcionario.getOcupacao());
        }

        // 2. Inserir novo funcionário
        System.out.println("\n=== INSERÇÃO ===");

        Funcionario novoFuncionario = new Funcionario(
                "Pedro Henrique",
                "66666666666",
                Ocupacao.DESENVOLVEDOR,
                29
        );

        gestao.inserirFuncionario(novoFuncionario);

        System.out.println("Funcionário inserido!");

        // 3. Atualizar funcionário
        System.out.println("\n=== ATUALIZAÇÃO ===");

        Funcionario funcionarioAtualizado = new Funcionario(
                "Carlos Silva Atualizado",
                "11111111111",
                Ocupacao.GERENTE,
                26
        );

        boolean atualizado = gestao.atualizarFuncionario(
                "11111111111",
                funcionarioAtualizado
        );

        System.out.println(
                atualizado ? "Funcionário atualizado!" : "Funcionário não encontrado!"
        );

        // 4. Remover funcionário
        System.out.println("\n=== REMOÇÃO ===");

        boolean removido = gestao.removerFuncionario("22222222222");

        System.out.println(
                removido ? "Funcionário removido!" : "Funcionário não encontrado!"
        );

        // 5. Consultar novamente
        System.out.println("\n=== CONSULTA APÓS ATUALIZAÇÃO ===");

        Funcionario resultado = gestao.consultarFuncionario("11111111111");

        if (resultado != null) {
            System.out.println("Nome: " + resultado.getNome());
            System.out.println("Ocupação: " + resultado.getOcupacao());
        }
    }
}



class GestaoFuncionario {

    private BancoDeDadosEmCompilacao bancoDeDadosEmCompilacao =
            new BancoDeDadosEmCompilacao();

    // Inserir vários funcionários
    public void inserirFuncionarios() {

        List<Funcionario> funcionarios = MocDados.criarFuncionarios();

        for (Funcionario funcionario : funcionarios) {
            bancoDeDadosEmCompilacao.inserir(funcionario);
        }
    }

    // Inserir um funcionário
    public void inserirFuncionario(Funcionario funcionario) {

        bancoDeDadosEmCompilacao.inserir(funcionario);
    }

    // Remover funcionário
    public boolean removerFuncionario(String cpf) {

        return bancoDeDadosEmCompilacao.deletar(cpf);
    }

    // Atualizar funcionário
    public boolean atualizarFuncionario(String cpf, Funcionario funcionario) {

        if (bancoDeDadosEmCompilacao.consultar(cpf) == null) {
            return false;
        }

        bancoDeDadosEmCompilacao.atualizar(cpf, funcionario);

        return true;
    }

    // Consultar funcionário
    public Funcionario consultarFuncionario(String cpf) {

        return bancoDeDadosEmCompilacao.consultar(cpf);
    }
}


class Funcionario {
    private Integer id;
    private String nome;
    private String cpf;
    private Ocupacao ocupacao;
    private Integer idade;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Funcionario(){

    }

    public Funcionario(String nome, String cpf, Ocupacao ocupacao, Integer idade){
        this.nome = nome;
        this.cpf = cpf;
        this.ocupacao = ocupacao;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Ocupacao getOcupacao() {
        return ocupacao;
    }

    public void setOcupacao(Ocupacao ocupacao) {
        this.ocupacao = ocupacao;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }
}

enum Ocupacao {
    DESENVOLVEDOR,
    GERENTE,
    ANALISTA,
    SUPORTE,
    ESTAGIARIO
}

class BancoDeDadosEmCompilacao implements BancoDeDadosInterface {

    private Map<String, Funcionario> funcionarios = new HashMap<>();

    @Override
    public void inserir(Funcionario funcionario) {
        funcionarios.put(funcionario.getCpf(), funcionario);
    }

    @Override
    public boolean deletar(String cpf) {
        return funcionarios.remove(cpf) != null;
    }

    @Override
    public void atualizar(String cpf, Funcionario funcionario) {
        if (consultar(cpf) != null) {
            funcionarios.put(cpf, funcionario);
        }
    }

    @Override
    public Funcionario consultar(String cpf) {
        return funcionarios.get(cpf);
    }
}

interface BancoDeDadosInterface {
    void inserir(Funcionario funcionario);
    boolean deletar(String cpf);
    void atualizar(String cpf, Funcionario funcionario);
    Funcionario consultar(String cpf);

}

class MocDados {

    public static List<Funcionario> criarFuncionarios() {

        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario(
                "Carlos Silva", "11111111111", Ocupacao.DESENVOLVEDOR, 25
        ));

        funcionarios.add(new Funcionario(
                "Mariana Souza", "22222222222", Ocupacao.GERENTE, 32
        ));

        funcionarios.add(new Funcionario(
                "Joao Pedro", "33333333333", Ocupacao.ANALISTA, 28
        ));

        funcionarios.add(new Funcionario(
                "Ana Beatriz", "44444444444", Ocupacao.SUPORTE, 23
        ));

        funcionarios.add(new Funcionario(
                "Lucas Oliveira", "55555555555", Ocupacao.ESTAGIARIO, 20
        ));

        return funcionarios;
    }

    public static Funcionario criarFuncionario() {

        return  new Funcionario(
                "Carlos Silva", "11111111111", Ocupacao.DESENVOLVEDOR, 25);

    }
}



