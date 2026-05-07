package javaapplication11;

import java.util.ArrayList;

public class Clinica {

    private String nome;
    private String endereco;
    private String registroCRM;
    private String CNPJ;
    private ArrayList<Secretario> secretarios = new ArrayList<Secretario>();
    private ArrayList<Medico> medicos = new ArrayList<Medico>();
    private ArrayList<Paciente> pacientes = new ArrayList<Paciente>();
    private ArrayList<Consulta> consultas = new ArrayList<Consulta>();

    public Clinica(String nome, String endereco, String registroCRM, String CNPJ) {
        this.nome = nome;
        this.endereco = endereco;
        this.registroCRM = registroCRM;
        this.CNPJ = CNPJ;
    }

    public void cadastrarMedico(Medico m) {
        medicos.add(m);
    }

    public void cadastrarSecretario(Secretario s) {
        secretarios.add(s);
    }

    public void cadastrarPaciente(Paciente p) {
        pacientes.add(p);
    }

    public Consulta agendarConsulta(Paciente paciente, Medico medico, Secretario secretario, String horario, PlanoSaude plano, double valor) {
        Consulta c = new Consulta(paciente, medico, secretario, horario, plano, valor);
        consultas.add(c);
        return c;
    }

    public Medico buscarMedicoPorCRM(int crm) {
        for (Medico m : medicos) {
            if (m.getCRM() == crm) {
                return m;
            }
        }
        return null;
    }

    public ArrayList<Consulta> consultasPorMedico(Medico m) {
        ArrayList<Consulta> resultado = new ArrayList<>();
        for (Consulta c : consultas) {
            if (c.getMedico().equals(m)) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public ArrayList<Consulta> consultasPorPaciente(Paciente p) {
        ArrayList<Consulta> resultado = new ArrayList<>();
        for (Consulta c : consultas) {
            if (c.getPaciente().equals(p)) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the endereco
     */
    public String getEndereco() {
        return endereco;
    }

    /**
     * @param endereco the endereco to set
     */
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    /**
     * @return the registroCRM
     */
    public String getRegistroCRM() {
        return registroCRM;
    }

    /**
     * @param registroCRM the registroCRM to set
     */
    public void setRegistroCRM(String registroCRM) {
        this.registroCRM = registroCRM;
    }

    /**
     * @return the CNPJ
     */
    public String getCNPJ() {
        return CNPJ;
    }

    /**
     * @param CNPJ the CNPJ to set
     */
    public void setCNPJ(String CNPJ) {
        this.CNPJ = CNPJ;
    }

    /**
     * @return the secretarios
     */
    public ArrayList<Secretario> getSecretarios() {
        return secretarios;
    }

    /**
     * @param secretarios the secretarios to set
     */
    public void setSecretarios(ArrayList<Secretario> secretarios) {
        this.secretarios = secretarios;
    }

    /**
     * @return the medicos
     */
    public ArrayList<Medico> getMedicos() {
        return medicos;
    }

    /**
     * @param medicos the medicos to set
     */
    public void setMedicos(ArrayList<Medico> medicos) {
        this.medicos = medicos;
    }

    /**
     * @return the pacientes
     */
    public ArrayList<Paciente> getPacientes() {
        return pacientes;
    }

    /**
     * @param pacientes the pacientes to set
     */
    public void setPacientes(ArrayList<Paciente> pacientes) {
        this.pacientes = pacientes;
    }

    /**
     * @return the consultas
     */
    public ArrayList<Consulta> getConsultas() {
        return consultas;
    }

    /**
     * @param consultas the consultas to set
     */
    public void setConsultas(ArrayList<Consulta> consultas) {
        this.consultas = consultas;
    }
}
