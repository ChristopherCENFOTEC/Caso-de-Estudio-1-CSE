import java.util.ArrayList;

public class pilaCE {

        //atributos
        private ArrayList<String> elementos;

        //Métodos
        //Constructor
        public pilaCE(){
            elementos = new ArrayList<>();
        }

        //Operaciones
        public boolean estaVacia(){
            return elementos.isEmpty();
        }

        public void push(String nuevoElemento){
            elementos.add(nuevoElemento);
        }

        public String pop(){
            if (estaVacia()){
                System.out.println("La pila está vacía.\n");
                return null;
            }
            return elementos.removeLast();
        }

        public String peek(){
            if (estaVacia()){
                System.out.println("La pila está vacía.\n");
                return null;
            }
            return elementos.getLast();
        }
}