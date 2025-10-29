public class SortInsertion {

    public void sortInserccion(int[] numeros, boolean pasos) {
        if (pasos) {
            System.out.print("Arreglo original -> ");
            for (int n : numeros) {
                System.out.print(n + " ");
            }
            System.out.println();
        }

        for (int i = 1; i < numeros.length; i++) {
            int j = i - 1;
            int aux = numeros[i];
            if (pasos) {
                System.out.println("i: " + i + ", j: " + j + ", aux: " + aux);
            }
            while (j >= 0 && numeros[j] > aux) {
                if (pasos) {
                    System.out.println("Compara aux: " + aux + " con numeros[" + j + "]: " + numeros[j]);
                }
                numeros[j + 1] = numeros[j];
                j--;
                if (pasos) {
                    printArray(numeros);
                }
            }
            numeros[j + 1] = aux;
            if (pasos) {
                System.out.println("Insertar aux: " + aux + " en la posicion " + (j + 1));
                System.out.print("Estado actual -> ");
                printArray(numeros);
            }
        }
    }

    public void sortInserccionDescendente(int[] numeros, boolean pasos) {
        if (pasos) {
            System.out.print("Arreglo original -> ");
            for (int n : numeros) {
                System.out.print(n + " ");
            }
            System.out.println();
        }

        for (int i = 1; i < numeros.length; i++) {
            int j = i - 1;
            int aux = numeros[i];
            if (pasos) {
                System.out.println("i: " + i + ", j: " + j + ", aux: " + aux);
            }
            while (j >= 0 && numeros[j] < aux) {
                if (pasos) {
                    System.out.println("Compara aux: " + aux + " con numeros[" + j + "]: " + numeros[j]);
                }
                numeros[j + 1] = numeros[j];
                j--;
                if (pasos) {
                    printArray(numeros);
                }
            }
            numeros[j + 1] = aux;
            if (pasos) {
                System.out.println("Insertar aux: " + aux + " en la posicion " + (j + 1));
                System.out.print("Estado actual -> ");
                printArray(numeros);
            }
        }
    }

    public void printArray(int[] numeros) {
        System.out.print("[");
        for (int i = 0; i < numeros.length; i++) {
            if (i == numeros.length - 1) {
                System.out.print(numeros[i]);
            } else {
                System.out.print(numeros[i] + ", ");
            }
        }
        System.out.println("]");
    }

    public void sort(int[] numeros, boolean orden, boolean pasos) {
        if (orden) {
            sortInserccion(numeros, pasos);
        } else {
            sortInserccionDescendente(numeros, pasos);
        }
        printArray(numeros);
    }
}
