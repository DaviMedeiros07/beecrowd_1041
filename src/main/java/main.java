import java.util.Scanner;

public class main {

    public static void main(String[] args) {


    Scanner leitor = new Scanner(System.in);

        double x = 0, y = 0;
        
        // Entrada
        x = leitor.nextDouble();
        y = leitor.nextDouble();
        
    //Processamento
            if (x == 0.0 && y == 0.0) {
                System.out.println("Origem");
        } else {
            if (x == 0.0) {
                //Saida
                System.out.println("Eixo Y");
            } else {
                if (y == 0.0) {
                    //Saide
                    System.out.println("Eixo X");
                } else {
                    if ( x > 0.0 && y > 0.0) {
                        //Saida
                        System.out.println("Q1");
                    } else {
                        if ( x <  0.0 && y > 0.0) {
                            //Saida 
                            System.out.println("Q2");
                        } else {
                            if ( x < 0.0 && y < 0.0){
                            //Saida
                            System.out.println("Q3");
                        } else {
                            if ( x > 0.0 && y < 0.0) {
                                //Saida 
                                System.out.println("Q4");
                            }
                        }
                    }
                }
            }
            }
            }
    }
}
          
            


