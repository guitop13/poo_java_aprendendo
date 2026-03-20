public class Gerente extends Funcionario {
    double bonus;
    public Gerente (String nome, double salario_base, double bonus){
        super(nome, salario_base);
        this.bonus = bonus;
    }
    @Override
    public double CaulcularSalario(){
        return getsalario_base() + bonus;
    }
}