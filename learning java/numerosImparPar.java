public class numerosImparPar {

    public static void main(String[] args) {
        int i = 1;
        int quantImpar = 0;
        int quantPar = 0;
        while (i<=50) {
        
            if( i % 2 == 0) {
                quantPar++;
            } else {
             quantImpar++;
            }
            System.out.println(i); 
            i++;
            
        } 
        System.out.println("quantidade impares: " +   quantImpar );
        System.out.println(" quantidade de Pares: " + quantPar);
    }

}
