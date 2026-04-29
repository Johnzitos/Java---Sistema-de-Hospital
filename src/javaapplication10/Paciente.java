package javaapplication10;

public class Paciente extends Pessoa {

    private String dt_nascimento;
    private String profissao;

    public Paciente(String dt_nascimento, String profissao, String nome, String endereco, String cpf, String telefone) {
        super(nome, endereco, cpf, telefone);
        this.dt_nascimento = dt_nascimento;
        this.profissao = profissao;
    }

    public void getInfo() {
        System.out.println("Informações: Nome: " + getNome() + " | CPF: " + getCpf() + " | Telefone: " + getTelefone() + " | Nascimento: " + getDt_nascimento() + " | Profissão: " + getProfissao());
    }

    /**
     * @return the dt_nascimento
     */
    public String getDt_nascimento() {
        return dt_nascimento;
    }

    /**
     * @param dt_nascimento the dt_nascimento to set
     */
    public void setDt_nascimento(String dt_nascimento) {
        this.dt_nascimento = dt_nascimento;
    }

    /**
     * @return the profissao
     */
    public String getProfissao() {
        return profissao;
    }

    /**
     * @param profissao the profissao to set
     */
    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }
}
