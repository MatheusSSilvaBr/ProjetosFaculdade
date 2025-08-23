package pilhasimples;

/**
 *
 * @author silvamat
 */
public class PilhaSimples {
 
    public static void main(String[] args) {
    	simularPilha();
    }
 
    public static void simularPilha() {
    	int[] pilha = new int[10];
        int topo = -1;
        
        // Empilhe: 5, 8, 4, 7 (nesta ordem)
        topo = empilhar(pilha, topo, 5);
        topo = empilhar(pilha, topo, 8);
        topo = empilhar(pilha, topo, 4);
        topo = empilhar(pilha, topo, 7);
    	
    	// // Desempilhe duas vezes
        topo = desempilhar(pilha, topo);
        topo = desempilhar(pilha, topo);
        
    	// // Consulte o topo
        mostrarTopo(pilha, topo);
        
    	// // Desempilhe mais duas vezes
        topo = desempilhar(pilha, topo);
        desempilhar(pilha, topo);
	}
    
    public static int empilhar(int[] pilha, int topo , int valor){
        if (pilhaCheia(pilha, topo)) {
            return topo;
        }
        pilha[++topo] = valor;
        return topo;
    }
        
    
    public static int desempilhar(int[] pilha, int topo){
         if (pilhaVazia(topo)) {
            return topo;
        }
        pilha[topo] = 0; 
        return --topo;
       }

    public static boolean pilhaVazia(int topo){
        if (topo == -1){
            System.out.println("Pilha vazia!");
            return true;
          }
        return false;
    }
        
    
    public static boolean pilhaCheia(int[] pilha, int topo){
        if (topo == pilha.length - 1) {
            System.out.println("Pilha cheia!");
            return true;
        }
        return false;
        
    }
    
    public static void mostrarTopo(int[] pilha, int topo){
         if (!pilhaVazia(topo)) {
            int elementoTopo = pilha[topo];
            System.out.println("O elemento do topo é " + elementoTopo);
        }
       
        
    }
}