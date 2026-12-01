public class NumerosPares {
        public static void main(String[] args) {
        int i = 0;
        int quantPares = 0;

        while (i<=50) {
            
            if (i % 2 == 0) {
                quantPares++;
            }
            System.out.println(i);
            i += 2;

        }
        quantPares = quantPares - 1; 
        System.out.println("A quantidade de Pares é igual a: " + quantPares);
    }
    
}


