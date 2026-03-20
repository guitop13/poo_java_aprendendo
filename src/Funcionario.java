
public abstract class Funcionario{
    private String nome;
    private double salario_base;
    public Funcionario (String nome, double salario_base){
        this.nome = nome;
        this.salario_base = salario_base;
    }
    public abstract double CaulcularSalario();
    public String getnome(){return nome;}
    public double getsalario_base(){return salario_base;}
    public void setnome(String nome){this.nome=nome;}
    public void setsalario_base(double salario_base){this.salario_base = salario_base;}

}
