/* Luis Fernando Monjaraz Briseño */
/* Como podra apreciar es ligeramente diferente al código que posiblemente subio mi compañero Daniel, 
   ya que el código que el subio es la versión realizada en la clase, mientras que este fue realizado 
   con mas calma, además de que mejore las visuales de las tablas, ya que le habia comentado en la clase cuando se lo enseñe que tenia unas muy "primitivas". */

public class ProcesoHilo extends Thread { 
    // Atributos de cada proceso: nombre, tamaño en MB y prioridad
    private String nombre;
    private int tamano;
    private int prioridad;

    // Constructor que inicializa los atributos y asigna un nombre al hilo
    public ProcesoHilo(String nombre, int tamano, int prioridad) {
        super(nombre); // Llama al constructor de Thread con el nombre del proceso
        this.nombre = nombre;
        this.tamano = tamano;
        this.prioridad = prioridad;
    }

    // Método run() que define lo que hará cada proceso al ejecutarse
    @Override
    public void run() {
        // Cada proceso se ejecuta en 5 ciclos (iteraciones)
        for (int i = 0; i < 5; i++) {
            // Imprime el estado actual del proceso en cada ciclo
            System.out.println("Proceso: " + getName() + 
                               " | Tamaño: " + tamano + "MB" + 
                               " | Prioridad: " + prioridad + 
                               " | Ciclo: " + i);

            // Si está en el ciclo 2, ejecuta yield() para ceder el turno a otro hilo
            if (i == 2) {
                System.out.println(getName() + " ejecuta yield()");
                Thread.yield();
            }

            // Si el proceso es "Spotify" y está en ciclo 3, hace un yield() adicional
            if (nombre.equals("Spotify") && i == 3) {
                System.out.println(getName() + " ejecuta yield() extra");
                Thread.yield();
            }

            // Si el proceso es "Explorer" y está en ciclo 2, duerme 800 ms
            if (nombre.equals("Explorer") && i == 2) {
                try {
                    System.out.println(getName() + " duerme 800ms en ciclo 2");
                    Thread.sleep(800); // Pausa más larga para simular mayor carga
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                // Para los demás casos, duerme 500 ms entre ciclos
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        // Al finalizar los 5 ciclos, muestra mensaje de que terminó el proceso
        System.out.println("Termina proceso " + getName());
    }

    // Método main: donde se crean y gestionan los procesos simulados
    public static void main(String[] args) {
        // Creación de los procesos simulando programas del sistema
        ProcesoHilo chrome = new ProcesoHilo("Chrome", 500, 7);
        ProcesoHilo word = new ProcesoHilo("Word", 200, 5);
        ProcesoHilo antivirus = new ProcesoHilo("Antivirus", 800, 10);
        ProcesoHilo spotify = new ProcesoHilo("Spotify", 300, 4);
        ProcesoHilo explorer = new ProcesoHilo("Explorer", 700, 8);
        ProcesoHilo backup = new ProcesoHilo("Backup", 1000, 6);

        // Muestra la tabla inicial con los datos de todos los procesos
        System.out.println("Tabla inicial de procesos:");
        System.out.println("+----------+-----------+-----------+");
        System.out.println("| Nombre   | Tamaño(MB)| Prioridad |");
        System.out.println("+----------+-----------+-----------+");
        System.out.printf("| %-8s | %9d | %9d |\n", chrome.nombre, chrome.tamano, chrome.prioridad);
        System.out.printf("| %-8s | %9d | %9d |\n", word.nombre, word.tamano, word.prioridad);
        System.out.printf("| %-7s| %9d | %9d |\n", antivirus.nombre, antivirus.tamano, antivirus.prioridad);
        System.out.printf("| %-8s | %9d | %9d |\n", spotify.nombre, spotify.tamano, spotify.prioridad);
        System.out.printf("| %-8s | %9d | %9d |\n", explorer.nombre, explorer.tamano, explorer.prioridad);
        System.out.printf("| %-8s | %9d | %9d |\n", backup.nombre, backup.tamano, backup.prioridad);
        System.out.println("+----------+-----------+-----------+");

        // Se lanzan algunos procesos de forma secuencial (uno tras otro con join)
        chrome.start();
        try { chrome.join(); } catch (InterruptedException e) { e.printStackTrace(); }

        word.start();
        try { word.join(); } catch (InterruptedException e) { e.printStackTrace(); }

        antivirus.start();
        try { antivirus.join(); } catch (InterruptedException e) { e.printStackTrace(); }

        // Se cambia la prioridad de Spotify antes de lanzarlo
        spotify.setPriority(9);

        // Spotify, Explorer y Backup se ejecutan en paralelo
        spotify.start();
        explorer.start();
        backup.start();

        // Modificación en tiempo de ejecución de los tamaños de Spotify y Explorer
        spotify.tamano = 350;
        System.out.println("Cambio: Spotify tamaño modificado a " + spotify.tamano + "MB");
        explorer.tamano = 750;
        System.out.println("Cambio: Explorer tamaño modificado a " + explorer.tamano + "MB");

        // Se imprime nuevamente la tabla después de los cambios
        System.out.println("\nTabla después de cambios:");
        System.out.println("+----------+-----------+-----------+");
        System.out.println("| Nombre   | Tamaño(MB)| Prioridad |");
        System.out.println("+----------+-----------+-----------+");
        System.out.printf("| %-8s | %9d | %9d |\n", chrome.nombre, chrome.tamano, chrome.prioridad);
        System.out.printf("| %-8s | %9d | %9d |\n", word.nombre, word.tamano, word.prioridad);
        System.out.printf("| %-7s| %9d | %9d |\n", antivirus.nombre, antivirus.tamano, antivirus.prioridad);
        System.out.printf("| %-8s | %9d | %9d |\n", spotify.nombre, spotify.tamano, spotify.getPriority());
        System.out.printf("| %-8s | %9d | %9d |\n", explorer.nombre, explorer.tamano, explorer.prioridad);
        System.out.printf("| %-8s | %9d | %9d |\n", backup.nombre, backup.tamano, backup.prioridad);
        System.out.println("+----------+-----------+-----------+");

        // Se espera a que terminen los procesos lanzados en paralelo
        try {
            spotify.join();
            explorer.join();
            backup.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Mensaje final cuando todos los procesos han terminado
        System.out.println("\nTodos los procesos han finalizado.");
        System.out.println("Todos los procesos han atendidos correctamente");
    }
}
