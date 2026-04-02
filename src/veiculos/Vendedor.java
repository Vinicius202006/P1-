package veiculos;

public class Vendedor extends Pessoa {
    private double salario;
    private Integer veiculosLocados;

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public Integer getVeiculosLocados() {
        return veiculosLocados;
    }

    public void setVeiculosLocados(Integer veiculosLocados) {
        this.veiculosLocados = veiculosLocados;
    }

//    public double calculaComissao() {
//        int quantidadetotal = (this.veiculosLocados != null) ? this.veiculosLocados : 0;
//        return (locados * 250) + getSalario();
//    }

    public void consultaVendedor() {
        System.out.println("\n-------------------------");
        System.out.println("\nVENDEDOR:");
        System.out.println("Nome: " + this.getNome());
        System.out.println("CPF: " + this.getCpf());
//        System.out.println("Salário Total: R$ " + this.calculaComissao());
        System.out.println("\n-------------------------");
    }


}