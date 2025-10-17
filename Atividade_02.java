import java.util.Scanner;

public class Atividade_02 {
    public static void main(String[] arge) {
        Scanner input = new Scanner(System.in);
        //entrada
        Double celsius = input.nextDouble();
//processamento
        Double fahrenhe = (celsius * 9) / 5 + 32;
        Double Kelvin = celsius + 273.15;

        //Saida
        System.out.printf("Temperatura em Celsius: %.1f °C", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.1f °F", fahrenhe);
        System.out.printf("Temperatura em Kelvin: %.2f K",Kelvin);


    }
}