package veiculos;

public class TesteVeiculos {

    public static void main(String[] args) {



        Vendedor ve = new Vendedor();

        ve.setNome("Felipe Antunes");
        ve.setCpf("792.301.010-28");
        ve.setSalario(2400.00);

        Vendedor ve2 = new Vendedor();

        ve2.setNome("Carlos Borges");
        ve2.setCpf("792.301.010-28");
        ve2.setSalario(2400.00);

        Cliente cl = new Cliente();

        cl.setNome("José Paulo");
        cl.setCpf("603.899.060-77");
        cl.setPeriodo(15);

        Cliente cl2 = new Cliente();

        cl2.setNome("Fred Henrique");
        cl2.setCpf("644.752.360-61");
        cl2.setPeriodo(30);

        Cliente cl3 = new Cliente();

        cl3.setNome("Henrique Nakamura");
        cl3.setCpf("361.381.960-07");
        cl3.setPeriodo(365);

        Cliente cl4 = new Cliente();

        cl4.setNome("Senor Abravanel");
        cl4.setCpf("695.930.960-35");
        cl4.setPeriodo(90);

        Carro cr = new Carro();

        cr.setNomev("Spin");
        cr.setAssentos(7);
        cr.setMotor(1.8);
        cr.setCombustivel("Flex");
        cr.setPortaMala(556);
        cr.setChassi("BD 111060T 5 0 123456");
        cr.setCodigo(32);
        cr.setDiaria(84);
        cr.setQuantidade(5);

        Van vn = new Van();

        vn.setNomev("Ducato");
        vn.setAssentos(15);
        vn.setMotor(2.2);
        vn.setCombustivel("Diesel");
        vn.setChassi("BD 111060T 5 0 123456");
        vn.setTipo("Executiva");
        vn.setCodigo(212);
        vn.setDiaria(300);
        vn.setQuantidade(2);

        Caminhao cm = new Caminhao();

        cm.setNomev("Accelo");
        cm.setAssentos(3);
        cm.setMotor(4.8);
        cm.setCargaMaxima("9T");
        cm.setCombustivel("Diesel");
        cm.setChassi("BD 111060T 5 0 123456");
        cm.setCodigo(321);
        cm.setDiaria(400);
        cm.setQuantidade(1);

        Onibus ob = new Onibus();

        ob.setNomev("Volare W9");
        ob.setAssentos(34);
        ob.setMotor(3.8);
        ob.setQuantidadeEixo(2);
        ob.setCombustivel("Diesel");
        ob.setChassi("BD 111060T 5 0 123456");
        ob.setCodigo(225);
        ob.setDiaria(1.800);
        ob.setQuantidade(3);

        //VENDA 01
        System.out.println("\n=========================");
        System.out.println("\nVENDA 01:");

        cl.consultaCliente();

        ve2.consultaVendedor();

        cm.consultaVeiculo();
        System.out.print("\nORÇAMENTO");
        System.out.println("\nValor da Diária: " + "R$"+ cm.getDiaria());
        System.out.println("Quantidade de dias: " + cl.getPeriodo() + " dias");
        System.out.println("VALOR TOTAL: " + "R$"+ cl.getPeriodo() * cm.getDiaria() * cm.getQuantidade());

        //VENDA 02
        System.out.println("\n=========================");
        System.out.println("\nVENDA 02:");


        cl2.consultaCliente();

        ve2.consultaVendedor();

        vn.consultaVeiculo();
        System.out.print("\nORÇAMENTO");
        System.out.println("\nValor da Diária: " + "R$"+ vn.getDiaria());
        System.out.println("Quantidade de dias: " + cl2.getPeriodo() + " dias");
        System.out.println("VALOR TOTAL: " + "R$"+ cl2.getPeriodo() * vn.getDiaria()* vn.getQuantidade());

        //VENDA 03
        System.out.println("\n=========================");
        System.out.println("\nVENDA 03:");
        cl3.consultaCliente();

        ve.consultaVendedor();

        ob.consultaVeiculo();
        System.out.print("\nORÇAMENTO");
        System.out.println("\nValor da Diária: " + "R$"+ ob.getDiaria());
        System.out.println("Quantidade de dias: " + cl3.getPeriodo() + " dias");
        System.out.println("VALOR TOTAL: " + "R$"+ cl3.getPeriodo() * ob.getDiaria()* ob.getQuantidade());

        //VENDA 04
        System.out.println("\n=========================");
        System.out.println("\nVENDA 04:");

        cl4.consultaCliente();
       ve.consultaVendedor();

        cr.consultaVeiculo();

        System.out.print("\nORÇAMENTO");
        System.out.println("\nValor da Diária: " + "R$"+ cr.getDiaria());
        System.out.println("Quantidade de dias: " + cl3.getPeriodo() + " dias");
        System.out.println("VALOR TOTAL: " + "R$"+ cl3.getPeriodo() * cr.getDiaria()* cr.getQuantidade());

        //salarios:
        System.out.println("\n=========================\n");
        System.out.println("Salários");
        System.out.println("\n=========================\n");
        System.out.println("O salário total do vendedor " + ve.getNome() + " foi de: ");
        System.out.println(ve.getSalario() + ((cr.getQuantidade() + ob.getQuantidade()) * 250) );

        System.out.println("\n---------------------------\n");
        System.out.println("O salário total do vendedor " + ve2.getNome() + " foi de: ");
        System.out.println(ve.getSalario() + ((cm.getQuantidade() + vn.getQuantidade()) * 250) );
        System.out.println("\n=========================\n");
    }
}
