public class vendedor extends Funcionario {
    double comissao;
    public vendedor (String nome, double salario_base, double comissao){
        super(nome, salario_base);
        this.comissao = comissao;
    }
    @Override
    public double CaulcularSalario(){
        return getsalario_base() + comissao;
    }
}
