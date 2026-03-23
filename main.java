 import java.util.Scanner;
       
public class main{
    public static void main(String[] args){

         Scanner sc = new Scanner(System.in);

         int numeroSecreto = 7;
         int tentativa = 0;

         while (tentativa != numeroSecreto){
            System.out.print("DIgite um número:");
            tentativa = sc.nextInt();

            if (tentativa == numeroSecreto) {
                System.out.println("Acertou!:");
             } else {
                System.out.println("Errou, tente de novo:");
             }
         }

         sc.close();

   
      

     
    }
      
    
}