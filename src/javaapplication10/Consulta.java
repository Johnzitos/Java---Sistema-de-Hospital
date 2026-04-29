package javaapplication10;

public class Consulta {

    private Paciente paciente;
    private Medico medico;
    private Secretario secretario;
    private String horario;
    private PlanoSaude plano;
    private double valor;
    private String sintomas;
    private String prescricao;
    private String pedidoExames;

    public Consulta(Paciente paciente, Medico medico, Secretario secretario, String horario, PlanoSaude plano, double valor) {
        this.paciente = paciente;
        this.medico = medico;
        this.secretario = secretario;
        this.horario = horario;
        this.plano = plano;
        this.valor = valor;
    }

    public void getInfo() {
        System.out.println("Informações: Paciente: " + getPaciente().getNome() + " | Médico: " + getMedico().getNome() + " | Horário: " + getHorario() + " | Plano: " + (getPlano() == null ? "Particular" : getPlano().getNome()) + " | Valor: " + getValor() + " | Sintomas: " + getSintomas() + " | Prescrição: " + getPrescricao() + " | Exames: " + getPedidoExames());
    }

    public boolean isParticular() {
        return plano == null;
    }

    public void registrarSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public void registrarPrescricao(String prescricao) {
        this.prescricao = prescricao;
    }

    public void registrarPedidoExames(String pedidoExames) {
        this.pedidoExames = pedidoExames;
    }

    /**
     * @return the paciente
     */
    public Paciente getPaciente() {
        return paciente;
    }

    /**
     * @param paciente the paciente to set
     */
    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    /**
     * @return the medico
     */
    public Medico getMedico() {
        return medico;
    }

    /**
     * @param medico the medico to set
     */
    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    /**
     * @return the secretario
     */
    public Secretario getSecretario() {
        return secretario;
    }

    /**
     * @param secretario the secretario to set
     */
    public void setSecretario(Secretario secretario) {
        this.secretario = secretario;
    }

    /**
     * @return the horario
     */
    public String getHorario() {
        return horario;
    }

    /**
     * @param horario the horario to set
     */
    public void setHorario(String horario) {
        this.horario = horario;
    }

    /**
     * @return the plano
     */
    public PlanoSaude getPlano() {
        return plano;
    }

    /**
     * @param plano the plano to set
     */
    public void setPlano(PlanoSaude plano) {
        this.plano = plano;
    }

    /**
     * @return the valor
     */
    public double getValor() {
        return valor;
    }

    /**
     * @param valor the valor to set
     */
    public void setValor(double valor) {
        this.valor = valor;
    }

    /**
     * @return the sintomas
     */
    public String getSintomas() {
        return sintomas;
    }

    /**
     * @return the prescricao
     */
    public String getPrescricao() {
        return prescricao;
    }

    /**
     * @return the pedidoExames
     */
    public String getPedidoExames() {
        return pedidoExames;
    }
}
