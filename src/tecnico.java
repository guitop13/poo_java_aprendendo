public class tecnico extends Funcionario  {
    public tecnico (String nome, double salario_base){
        super(nome, salario_base);
    }
    @Override 
    public double CaulcularSalario(){
        return getsalario_base();
    }
}
