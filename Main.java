import java.util.Scanner;
public class Main{
    public static void main (String[] args) {
           
        Scanner scanner = new Scanner(System.in);

        int cont = 1;
        int quantidade;
        byte moeda;
        double real, valor;
        double dolar = 5.33;
        double euro = 6.05;


        System.out.println("|--------------------------------------|");
        System.out.println("|----SISTEMA DE CONVERSÃO DE MOEDAS----|");
        System.out.println("|--------------------------------------|");
        System.out.println("|----Quanta conversões quer fazer?-----|");
        quantidade = scanner.nextInt();

        while (cont <= quantidade) {
              
             cont ++;   
            
            System.out.println("\n|-----QUAL VALOR EM REAIS QUE DESEJA CONVERTER:----|");
            real = scanner.nextDouble();     

            System.out.println("\n|----ESCOLHA A MOEDA EM QUE DESEJA CONVERTER:----|");
            System.out.println("|----(1) DOLÁR----");
            System.out.println("|----(2) EURO----");
            System.out.println("|----(3) SAIR----");
            moeda = scanner.nextByte();

            switch (moeda) {
                case 1:
                    valor = real / dolar;
                    System.out.printf("\n R$ " + real + " em dolár é: " + "%.2f",valor);
                    break;
            
                case 2:
                    valor = real / euro;
                    System.out.printf("\n R$ " + real + " em euro é: " + "%.2f", valor);
                    break;

                case 3:
                    return;
                    
            }
        } System.out.println("\n|--------O SCM AGRADE SUA VISITA!-------|");
          System.out.println("\n|---------------------------------------|");
          scanner.close();
          



    }
}
