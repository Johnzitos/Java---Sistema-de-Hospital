package javaapplication11;

import java.util.ArrayList;

public class Medico extends  Funcionario{

    private int CRM;
    private String h_inicio;
    private String h_fim;
    private Especialidade especialidade;
    private ArrayList<PlanoSaude> planos = new ArrayList<PlanoSaude>();

    public Medico(int CRM, String h_inicio, String h_fim, Especialidade especialidade, double salario, String nome, String endereco, String cpf, String telefone) {
        super(salario, nome, endereco, cpf, telefone);
        this.CRM = CRM;
        this.h_inicio = h_inicio;
        this.h_fim = h_fim;
        this.especialidade = especialidade;
    }


    public void getInfo() {
        System.out.println("Informações: Nome: " + getNome() + " | CRM: " + getCRM() + " | Especialidade: " + getEspecialidade().getNome() + " | Horário: " + getH_inicio() + " - " + getH_fim() + " | Salário: " + getSalario());
    }

    public void adicionarPlano(PlanoSaude plano) {
        getPlanos().add(plano);
    }

    public boolean aceitaPlano(PlanoSaude plano) {
        return getPlanos().contains(plano);
    }

    /**
     * @return the CRM
     */
    public int getCRM() {
        return CRM;
    }

    /**
     * @param CRM the CRM to set
     */
    public void setCRM(int CRM) {
        this.CRM = CRM;
    }

    /**
     * @return the h_inicio
     */
    public String getH_inicio() {
        return h_inicio;
    }

    /**
     * @param h_inicio the h_inicio to set
     */
    public void setH_inicio(String h_inicio) {
        this.h_inicio = h_inicio;
    }

    /**
     * @return the h_fim
     */
    public String getH_fim() {
        return h_fim;
    }

    /**
     * @param h_fim the h_fim to set
     */
    public void setH_fim(String h_fim) {
        this.h_fim = h_fim;
    }

    /**
     * @return the salario
     */
    public Especialidade getEspecialidade() {
        return especialidade;
    }

    /**
     * @param especialidade the especialidade to set
     */
    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    /**
     * @return the planos
     */
    public ArrayList<PlanoSaude> getPlanos() {
        return planos;
    }

    /**
     * @param planos the planos to set
     */
    public void setPlanos(ArrayList<PlanoSaude> planos) {
        this.planos = planos;
    }
}
