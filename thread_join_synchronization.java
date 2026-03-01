public class HilosJoin extends Thread {
    // Atributos del hilo: tipo (categoría del proceso) y prioridad (nivel de importancia)
    private String tipo;
    private int prioridad;

    // Constructor que recibe nombre del hilo, tipo y prioridad
    public HilosJoin(String nombre, String tipo, int prioridad) {
        super(nombre); // Se asigna el nombre al hilo mediante el constructor de Thread
        this.tipo = tipo;
        this.prioridad = prioridad;
    }

    // Método run(): lo que ejecutará cada hilo cuando se inicie
    @Override
    public void run() {
        // Cada proceso realiza 4 ciclos
        for (int i = 0; i < 4; i++) {
            // Imprime información del proceso en cada ciclo
            System.out.println("Proceso: " + getName() + " | Tipo: " + tipo + " | Prioridad: " + prioridad + " | Ciclo: " + i);
            try {
                // El hilo se pausa 400 ms entre ciclos, simulando trabajo
                Thread.sleep(400);
            } catch (InterruptedException e) {
                e.printStackTrace(); // Captura si ocurre una interrupción
            }
        }
        // Cuando termina los 4 ciclos, imprime mensaje final
        System.out.println("Termina proceso " + getName());
    }

    // Método main: punto de entrada del programa
    public static void main(String[] args) {
        // Creación de hilos simulando aplicaciones, servicios y sistema
        HilosJoin chrome = new HilosJoin("Chrome", "Aplicacion", 8);
        HilosJoin word = new HilosJoin("Word", "Aplicacion", 7);
        HilosJoin antivirus = new HilosJoin("Antivirus", "Servicio", 10);   
        HilosJoin notepad = new HilosJoin("Notepad", "Aplicacion ligera", 5);
        HilosJoin explorer = new HilosJoin("Explorer", "Sistema", 9);

        // Se lanza primero Chrome y se espera (join) a que termine antes de seguir
        chrome.start();
        try {
            chrome.join(); // Espera a que Chrome finalice antes de continuar
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Luego se ejecuta Word y también se espera a que termine
        word.start();
        try {
            word.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Luego se ejecuta Antivirus y se espera a que termine
        antivirus.start();
        try {
            antivirus.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Finalmente se ejecutan Notepad y Explorer de forma paralela (sin join)
        notepad.start();
        explorer.start();

        // El hilo principal (main) muestra este mensaje mientras los otros siguen corriendo
        System.out.println("Termina thread main");
    }
}
