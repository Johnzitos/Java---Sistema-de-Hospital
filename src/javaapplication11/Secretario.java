package javaapplication11;

public class Secretario extends Funcionario {

    private String sx;

    public Secretario(String sx, double salario, String nome, String endereco, String cpf, String telefone) {
        super(salario, nome, endereco, cpf, telefone);
        this.sx = sx;
    }

    public void getInfo(){
        System.out.println("GêNERO:" + getSx());
    }
    public String getSx() {
        return sx;
    }

    /**
     * @param sx the sx to set
     */
    public void setSx(String sx) {
        this.sx = sx;
    }

    
}
