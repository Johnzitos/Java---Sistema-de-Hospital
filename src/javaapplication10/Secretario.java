package javaapplication10;

public class Secretario extends Pessoa {

    private double salario;

    public Secretario(double salario, String nome, String endereco, String cpf, String telefone) {
        super(nome, endereco, cpf, telefone);
        this.salario = salario;
    }

    public void getInfo() {
        System.out.println("Informações: Nome: " + getNome() + " | CPF: " + getCpf() + " | Telefone: " + getTelefone() + " | Salário: " + getSalario());
    }

    /**
     * @return the salario
     */
    public double getSalario() {
        return salario;
    }

    /**
     * @param salario the salario to set
     */
    public void setSalario(double salario) {
        this.salario = salario;
    }
}
