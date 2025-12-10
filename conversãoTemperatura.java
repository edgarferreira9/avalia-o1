import java.util.Scanner;

public class conversãoTemperatura {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);

        System.out.println("Digite a temperatura em graus celsius:");
        double c =entrada.nextDouble();
        double f =(c*9/5)+32;
        double k =c+273.15;
        System.out.println("Temperatura em Celsius:"+c);
        System.out.println("Temperatura em Fahrenheit:"+f);
        System.out.println("Temperatura em kelvin"+k);

        entrada.close();
    }
}