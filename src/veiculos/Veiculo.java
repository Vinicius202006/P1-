package veiculos;

public abstract class Veiculo {
    private String nomev;
    private double motor;
    private String combustivel;
    private String chassi;
    private int assentos;
    private int codigo;
    private double diaria;
    private Integer quantidade;

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getNomev() {
        return nomev;
    }

    public void setNomev(String nomev) {
        this.nomev = nomev;
    }

    public String getChassi() {
        return chassi;
    }

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getAssentos() {
        return assentos;
    }

    public void setAssentos(int assentos) {
        this.assentos = assentos;
    }

    public double getMotor() {
        return motor;
    }

    public void setMotor(double motor) {
        this.motor = motor;
    }

    public String getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(String combustivel) {
        this.combustivel = combustivel;
    }

    public double getDiaria() {
        return diaria;
    }

    public void setDiaria(double diaria) {
        this.diaria = diaria;
    }

    public void consultaVeiculo() {
        System.out.println("\nVEÍCULO:");
        System.out.println("Quantidade: " + this.getQuantidade());
        System.out.println("Modelo: " + this.getNomev());
        System.out.println("Assentos: " + this.getAssentos() + " lugares");
        System.out.println("Motor: " + this.getMotor() + "L");
        System.out.println("Combustível: " + this.getCombustivel());
        System.out.println("Chassi: " + this.getChassi());
        System.out.print("\n-------------------------\n");
    }

}




