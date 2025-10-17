import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o valor do Salário bruto R$:");
        double salarioBruto = sc.nextDouble();

        double inss;

        if (salarioBruto <= 1412.00) {
            inss = salarioBruto * 0.075;
        }else if (salarioBruto <= 2666.68) {
            inss = salarioBruto * 0.09 - 21.18;
        }else if (salarioBruto <= 4000.03){
            inss = salarioBruto * 0.12 - 101.18;
        }else if (salarioBruto <= 7786.02){
            inss = salarioBruto * 0.14 - 181.18;
        }else{
            inss = 908.86;
        }

        double baseIr = salarioBruto - inss;
        double irpf;

        if(baseIr <= 2259.20){
            irpf = 0.0;
        }else if(baseIr <= 2826.65){
            irpf = baseIr * 0.075 - 169.44;
        }else if(baseIr <= 3751.05){
            irpf = baseIr * 0.15 - 381.44;
        }else if(baseIr <= 4664.68){
            irpf = baseIr * 0.225 - 662.77;
        }else{
            irpf = baseIr * 0.275 - 896.00;
        }

        double salarioLiquido = salarioBruto - inss - irpf;

        double valorHoraBruto = salarioLiquido / 220;
        double valorHoraLiquido = salarioLiquido / 220;

        System.out.println("Valores");
        System.out.println("Salário Bruto R$: " + salarioBruto);
        System.out.println("Desconto Inss: " + inss);
        System.out.println("Desconto Irpf: " + irpf);
        System.out.println("Salario Liquido: " + salarioLiquido);
        System.out.println("Salario Liquido: " + valorHoraLiquido);
        System.out.println("Salario Hora Bruto: " + valorHoraBruto);
        System.out.println("Salario Hora Liquido:" + valorHoraLiquido);

    }
}
