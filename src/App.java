public class App {
    public static void main(String[] args) throws Exception {
        
        View view = new View();

        int [] numeros = new int [] {19, 24, -19, -28, 5, 30, -12, 34, -9, 52, 0, 45}; 
        

        while (true) {
            view.showMenu();
            int option = view.inputOption(4);
            view.shortOrder();
            int orden = view.inputOption(2);
            view.showPasosMenu();
            int pasos = view.inputOption(2);

            switch (option) {
                case 1:
                System.out.println("========================");
                System.out.println("\n Metodo Seleccion");
                System.out.println("========================");
                SortSelection sortSelection = new SortSelection();
                sortSelection.sort(numeros, orden ==1,pasos == 1);
                
                    break;
                
                case 2:
                System.out.println("========================");
                System.out.println("\n Metodo Insercion");
                System.out.println("========================");
                SortInsertion sortInsertion = new SortInsertion();
                sortInsertion.sort(numeros, orden ==1,pasos == 1);
                    break;

                case 3:
                System.out.println("========================");
                System.out.println("\n Metodo Burbuja");
                System.out.println("========================");
                SortBubble sortBubble = new SortBubble();
                sortBubble.sort(numeros, orden ==1,pasos == 1);
                    break;
                
                case 4:
                System.out.println("========================");
                System.out.println("\n ---Adios----");
                System.out.println("========================");
                System.exit(option);
                    break;
            
                default:
                    break;
            }
        }
    }
}
