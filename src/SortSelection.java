public class SortSelection {

    public SortSelection() {

    }

    public void sortAscendente(int[] numeros, boolean pasos) {
        if (pasos) {
            System.out.print("Arreglo original -> ");
            for (int n : numeros) {
                System.out.print(n + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < numeros.length - 1; i++) {
            int posMenor = i;
            for (int j = i + 1; j < numeros.length; j++) {
                if (numeros[j] < numeros[posMenor]) {
                    posMenor = j;
                }
            }

            if (posMenor != i) {
                if (pasos) {
                    System.out.println("Comparación " + (i + 1) + ": valor mínimo encontrado " + numeros[posMenor] + " en posición " + posMenor);
                    System.out.println("Intercambio: " + numeros[i] + " <-> " + numeros[posMenor]);
                }
                int aux = numeros[posMenor];
                numeros[posMenor] = numeros[i];
                numeros[i] = aux;

                if (pasos) {
                    System.out.print("Estado actual -> ");
                    for (int n : numeros) {
                        System.out.print(n + " ");
                    }
                    System.out.println();
                }
            }
        }
    }

    public void sortDescendente(int[] numeros, boolean pasos) {
        if (pasos) {
            System.out.print("Arreglo original -> ");
            for (int n : numeros) {
                System.out.print(n + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < numeros.length - 1; i++) {
            int posMayor = i;
            for (int j = i + 1; j < numeros.length; j++) {
                if (numeros[j] > numeros[posMayor]) {
                    posMayor = j;
                }
            }

            if (posMayor != i) {
                if (pasos) {
                    System.out.println("Comparación " + (i + 1) + ": valor máximo encontrado " + numeros[posMayor] + " en posición " + posMayor);
                    System.out.println("Intercambio: " + numeros[i] + " <-> " + numeros[posMayor]);
                }
                int aux = numeros[posMayor];
                numeros[posMayor] = numeros[i];
                numeros[i] = aux;

                if (pasos) {
                    System.out.print("Estado actual -> ");
                    for (int n : numeros) {
                        System.out.print(n + " ");
                    }
                    System.out.println();
                }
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
            sortAscendente(numeros, pasos);
        } else {
            sortDescendente(numeros, pasos);
        }
        printArray(numeros);
    }
}
