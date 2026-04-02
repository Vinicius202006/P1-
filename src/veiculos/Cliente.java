package veiculos;

public class Cliente extends Pessoa {
        private Integer periodo;

        public Integer getPeriodo() {
                return periodo;
        }

        public void setPeriodo(Integer periodo) {
                this.periodo = periodo;
        }


        public void consultaCliente() {
                System.out.println("\n=========================");
                System.out.println("\nCLIENTE:");
                System.out.println("Nome: " + this.getNome());
                System.out.println("CPF:" + this.getCpf());

                //s


        }
}