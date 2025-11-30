package proyectosistemagestionbiblioteca;
import java.util.Scanner;
public class ProyectoSistemaGestionBiblioteca {

    public static void main(String[] args) {
        
        Libro b = new Libro();
        Revista r = new Revista();
        Tesis t = new Tesis();
    
        Scanner sc = new Scanner(System.in);
            try{
                b.registroLibro();
                r.registrarRevista();
                t.registrarTesis(); 
            }catch (Exception e) {
                System.out.println("Error: "+e.getMessage());
            }finally{}
 
        String op1;
        int op2 = 0;
        boolean continuar = true;
        do{
            System.out.println("\n_______Menu de opciones_______");
            System.out.println("1. Gestionar Libros");
            System.out.println("2. Gestionar Revistas");
            System.out.println("3. Gestionar Tesis");
            System.out.println("4. Mostrar Materiales");
            System.out.println("5. Salir");
            System.out.print("\nDigite una opcion: ");
            op2 = sc.nextInt();
            sc.nextLine();
            switch(op2){
                case 1: if(b.getEstado().equalsIgnoreCase("Disponible")){
                            System.out.print("\nEl libro esta disponible, desea prestar el libro (s/n)? ");
                            op1 = sc.nextLine();
                                if(op1.equalsIgnoreCase("s")){
                                    b.prestar();}
                        }else if(b.getEstado().equalsIgnoreCase("Prestado")){
                            System.out.print("\nEl libro esta prestado, ha sido devuelto (s/n)? ");
                            op1 = sc.nextLine();
                                if(op1.equalsIgnoreCase("n")){
                                    boolean diasValidos = false;
                                    do{
                                        try{
                                            System.out.print("Cuantos dias lleva de retraso? ");
                                            b.calcularMulta(sc.nextInt());
                                            sc.nextLine(); // limpiar buffer
                                            diasValidos = true; // solo se marca si no hay excepción
                                        }catch(Exception e){
                                            System.out.println("Error: " + e.getMessage());
                                        }}while(!diasValidos);
                            
                                    System.out.print("\nDesea pagar la multa y devolver el libro (s/n)? ");
                                    op1 = sc.nextLine();
                                        if(op1.equalsIgnoreCase("s")){
                                            b.pagarMultaL();
                                            b.devolver();
                                        }else{System.out.println("Para devolver el libro debe pagar la multa.");}
                                }else{b.devolver();}};break;

                case 2: if(r.getEstado().equalsIgnoreCase("Disponible")){
                            System.out.print("\nLa revista esta disponible, desea prestar la revista (s/n)? ");
                            op1 = sc.nextLine();
                                if(op1.equals("s")){
                                    r.prestar();}
                        }else if(r.getEstado().equalsIgnoreCase("Prestado")){
                            System.out.print("\nLa revista esta prestada, ha sido devuelta (s/n)? ");
                            op1 = sc.nextLine();
                                if(op1.equals("n")){
                                    boolean diasValidos2 = false;
                                    do{
                                        try{
                                            System.out.print("Cuantos dias lleva de retraso? ");
                                            r.calcularMulta(sc.nextInt());
                                            sc.nextLine(); // limpiar buffer
                                            diasValidos2 = true; // solo se marca si no hay excepción
                                        }catch(Exception e){
                                            System.out.println("Error: " + e.getMessage());
                                        }}while(!diasValidos2);

                                        System.out.print("\nDesea pagar la multa y devolver la revista (s/n)? ");
                                        op1 = sc.nextLine();
                                            if(op1.equalsIgnoreCase("s")){
                                            r.pagarMultaR();
                                            r.devolver();
                                        }else{System.out.println("Para devolver la revista debe pagar la multa.");}                  
                        }else{r.devolver();}};break;
        
                case 3: if(t.getEstado().equalsIgnoreCase("Disponible")){
                            System.out.print("\nLa tesis esta disponible, desea prestar la tesis (s/n)? ");
                            op1 = sc.nextLine();
                                if(op1.equals("s")){
                                    t.prestar();}
                        }else if(t.getEstado().equalsIgnoreCase("Prestado")){
                            System.out.print("\nLa tesis esta prestada, ha sido devuelta (s/n)? ");
                            op1 = sc.nextLine();
                            
                                
                                if(op1.equals("n")){
                                    boolean diasValidos3 = false;
                                    do{
                                        try{
                                            System.out.print("Cuantos dias lleva de retraso? ");
                                            t.calcularMulta(sc.nextInt());
                                            sc.nextLine(); // limpiar buffer
                                            diasValidos3 = true; // solo se marca si no hay excepción
                                        }catch(Exception e){
                                            System.out.println("Error: " + e.getMessage());
                                        }}while(!diasValidos3);
                                    System.out.print("\nDesea pagar la multa y devolver la tesis (s/n)? ");
                                    op1 = sc.nextLine();
                                        if(op1.equalsIgnoreCase("s")){
                                            t.pagarMultaT();
                                            t.devolver();
                                        }else{System.out.println("Para devolver la tesis debe pagar la multa.");}
                                }else{t.devolver();}};break;
  
                case 4: 
                    System.out.println("\n______Informacion Libro_______");
                    b.mostrarInformacion();
                    System.out.println("\n______Informacion Revista______");
                    r.mostrarInformacion();
                    System.out.println("\n______Informacion Tesis_______");
                    t.mostrarInformacion();break;
            default:
                continuar = false;break;
            }
        }while(continuar);
    }
   }

    

