import java.util.Stack;
import java.util.Scanner;
public class pilha {

    public static void main(String[] args) {
        char escolha;
        int numero;
        int confirma;

        Scanner scanner = new Scanner(System.in);
        Stack<String> pilhaPalito = new Stack<>();

       while (true){
           System.out.println("informe oque vc quer fazer");
           System.out.println("a= adicionar a pilha!!!");
           System.out.println("b= remover da pilha!!!");
           System.out.println("c= ler a pilha!!!");
           System.out.println("d= sair do programa!!!");

           System.out.println("informe o que vc quer fazer");
           escolha=scanner.next().charAt(0);
           // porque não posso fazer assim (escolha=scanner.nextChar();)?

         if(escolha=='a'){
             System.out.println("informe o valor que vc deseja incerir");
             numero= scanner.nextInt();
             pilhaPalito.push(String.valueOf(numero));
         }
         if(escolha=='b'){
             pilhaPalito.pop();
         }
           if(escolha=='c'){
               System.out.println(pilhaPalito);

               System.out.println("numeros pares de pilha");

               StringBuilder pares = new StringBuilder();
               boolean encontrouPar = false;

               for (String elementoString : pilhaPalito) {
                   try {
                       int num = Integer.parseInt(elementoString);

                       if (num % 2 == 0) {
                           pares.append(num).append(" ");
                           encontrouPar = true;
                       }
                   } catch (NumberFormatException e) {
                   }
               }

               if (encontrouPar) {
                   System.out.println("-> Pares: " + pares.toString().trim());
               } else {
                   System.out.println("-> (Nenhum número par encontrado.)");
               }

               System.out.println("clique em 1 e depois clique no enter para continuar");

               if (scanner.hasNextInt()) {
                   confirma = scanner.nextInt();
               }

               scanner.nextLine();
           }
        if(escolha=='d'){
            break;
        }
       }
    }

}
