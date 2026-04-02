package veiculos;

public class Locacao {
    public void gerarRecibo(Cliente c, Veiculo v, Vendedor ven) {
        double total = c.getPeriodo() * v.getDiaria();

        System.out.println("\n======= RECIBO DE LOCAÇÃO =======");
        System.out.println("VENDEDOR: " + ven.getNome());
        System.out.println("CLIENTE: " + c.getNome() + " (CPF: " + c.getCpf() + ")");
        System.out.println("VEÍCULO: " + v.getNomev() + " (Cód: " + v.getCodigo() + ")");
        System.out.println("PERÍODO: " + c.getPeriodo() + " dias");
        System.out.println("VALOR TOTAL: R$ " + total);
        System.out.println("=================================");
    }
}