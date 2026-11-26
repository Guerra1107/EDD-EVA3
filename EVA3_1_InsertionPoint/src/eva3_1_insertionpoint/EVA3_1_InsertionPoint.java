package eva3_1_insertionpoint;

/**
 *
 * @author Guerra
 */
public class EVA3_1_InsertionPoint {

    public static void main(String[] args) {
        int[] original, selection, insertion, bubble, quick;
        original = new int[10];
        llenar(original);
        
        System.out.println("++++++++++++++ Original Array ++++++++++++++");
        imprimir(original);

        System.out.println("..................Selection Sort..................");
        selection = copiar(original);
        long iniS = System.nanoTime();
        selectionSort(selection);
        long finS = System.nanoTime();
        imprimir(selection);
        System.out.println("Selection Sort = " + (finS - iniS) + " ns");

        System.out.println("..................Insertion Sort..................");
        insertion = copiar(original);
        long iniI = System.nanoTime();
        insertionSort(insertion);
        long finI = System.nanoTime();
        imprimir(insertion);
        System.out.println("Insertion Sort = " + (finI - iniI) + " ns");

      
        System.out.println("..................Bubble Sort..................");
        bubble = copiar(original);
        long iniB = System.nanoTime();
        bubbleSort(bubble);
        long finB = System.nanoTime();
        imprimir(bubble);
        System.out.println("Bubble Sort = " + (finB - iniB) + " ns");

   
        System.out.println("..................QuickSort..................");
        quick = copiar(original);
        long iniQ = System.nanoTime();
        quicksort(quick);
        long finQ = System.nanoTime();
        imprimir(quick);
        System.out.println("QuickSort = " + (finQ - iniQ) + " ns");
    }

    public static void llenar(int[] arreglo){
        for(int i = 0; i < arreglo.length; i++){
            arreglo[i] = ((int) (Math.random() * 100));
        }
    }
    
    public static void imprimir(int[] arreglo){
        for(int i = 0; i < arreglo.length; i++){
            System.out.print("[" + arreglo[i] + "]");
        }
        System.out.println("");
    }
    
    public static int[] copiar(int[] arreglo){
        int[] copiar = new int[arreglo.length];        
        for(int i = 0; i < arreglo.length; i++){
            copiar[i] = arreglo[i];      
        }
        return copiar;
    }
   
    public static void selectionSort(int[] arreglo){
        for(int i = 0; i < arreglo.length; i++){  
            int min = i;
            for(int j = i + 1; j < arreglo.length; j++){
                if(arreglo[min] > arreglo[j]){
                    min = j;
                }
            }
            int temp = arreglo[min];
            arreglo[min] = arreglo[i];
            arreglo[i] = temp;
        }
    }

    public static void insertionSort(int[] arreglo) {
        for (int i = 1; i < arreglo.length; i++) {
            int actual = arreglo[i]; 
            int j = i - 1;            
            while (j >= 0 && arreglo[j] > actual) {
                arreglo[j + 1] = arreglo[j]; 
                j--;
            }
            arreglo[j + 1] = actual; 
        }
    }


    public static void bubbleSort(int[] arreglo){
        for(int i = 0; i < arreglo.length - 1; i++){
            for(int j = 0; j < arreglo.length - 1 - i; j++){
                if(arreglo[j] > arreglo[j + 1]){
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
    }

    public static void quicksort(int[] arreglo) {
        quickSortRec(arreglo, 0, arreglo.length - 1);
    }

    private static void quickSortRec(int[] arreglo, int ini, int fin) {
        if (ini < fin) { 
            int pivote = ini;
            int tooBig = ini + 1;
            int tooSmall = fin;

            while (tooBig <= tooSmall) {
                
                while (tooBig <= fin && arreglo[tooBig] <= arreglo[pivote]) {
                    tooBig++;
                }
               
                while (tooSmall > ini && arreglo[tooSmall] >= arreglo[pivote]) {
                    tooSmall--;
                }
                
                if (tooBig < tooSmall) {
                    int temp = arreglo[tooBig];
                    arreglo[tooBig] = arreglo[tooSmall];
                    arreglo[tooSmall] = temp;
                }
            }
            int temp = arreglo[pivote];
            arreglo[pivote] = arreglo[tooSmall];
            arreglo[tooSmall] = temp;
            quickSortRec(arreglo, ini, tooSmall - 1);
            quickSortRec(arreglo, tooSmall + 1, fin);
        }
    }
}