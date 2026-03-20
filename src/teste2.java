public class teste2{
    public static void main(String[] args) {
        Funcionario f1 = new Gerente("guitop", 10000, 300);
        Funcionario f2 = new vendedor("marya", 7000, 500);
        Funcionario f3 = new tecnico("ingrid", 6000);

        System.out.println(f1.getnome() + " ganha: " + f1.CaulcularSalario());
        System.out.println(f2.getnome() + " ganha: " + f2.CaulcularSalario());
        System.out.println(f3.getnome() + " ganha: " + f3.CaulcularSalario());
    }

}