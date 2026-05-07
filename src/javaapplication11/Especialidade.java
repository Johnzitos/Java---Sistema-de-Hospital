package javaapplication11;

public class Especialidade {

    private String nome;
    private int numeroCRM;

    public Especialidade(String nome, int numeroCRM) {
        this.nome = nome;
        this.numeroCRM = numeroCRM;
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
     * @return the numeroCRM
     */
    public int getNumeroCRM() {
        return numeroCRM;
    }

    /**
     * @param numeroCRM the numeroCRM to set
     */
    public void setNumeroCRM(int numeroCRM) {
        this.numeroCRM = numeroCRM;
    }
}
