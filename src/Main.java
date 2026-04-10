
public class Main {

    public static void main(String[] args) {

        boolean Estuda = false;
        boolean idoso = false;
        double valor = 12.99;

        if (Estuda) {
            System.out.println("Você recebe um desconto de 5% por ser estudante!");
            valor *= 0.95;
        } else {
            valor *= 1;
        }
        if (idoso) {
            System.out.println("Você recebe um desconto de 10% por ser idoso!");
            valor *= 0.90; }

        else{
            valor *= 1;



            System.out.printf("O valor final do ingresso é igual a: $%.2f", valor);
        }
    }
}
