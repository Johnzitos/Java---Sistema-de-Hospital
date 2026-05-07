/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication11;


public abstract class Funcionario extends Pessoa{
    private double salario;

    public Funcionario(double salario, String nome, String endereco, String cpf, String telefone) {
        super(nome, endereco, cpf, telefone);
        this.salario = salario;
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
