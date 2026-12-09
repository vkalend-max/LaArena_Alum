package edu.masanz.da.prog.ut4.la;

import java.util.Random;

/**
 * Representa a cualquier personaje que puede combatir en La Arena.
 * Cada luchador tiene un nombre, unos puntos de vida y un inventario (composición)
 * con dos armas y una poción de vida.
 *
 * @author Examen UT4
 * @version 2.0
 */
public class Luchador implements Imprimible
{
    /** Contador de luchadores creados (miembro de clase). */
    private static int totalLuchadores = 0;

    private String nombre;
    private int puntosVida;
    private Inventario inventario;

    /**
     * Constructor completo.
     *
     * @param nombre     nombre del luchador
     * @param puntosVida puntos de vida iniciales (si son negativos se ajustan a 0)
     * @param inventario inventario del luchador (si es null se crea uno por defecto)
     */
    public Luchador(String nombre, int puntosVida, Inventario inventario)
    {
        // TODO Ejercicio 3.1
        this.nombre = nombre;
        this.puntosVida = puntosVida;
        this.inventario = inventario;
        totalLuchadores++;
        setPuntosVida(puntosVida);
        boolean tieneInvent = this.inventario == null;
        if (tieneInvent){
            setInventario(inventario);
        }
    }

    /**
     * Constructor sobrecargado: crea un luchador con un inventario por defecto
     * (dos armas por defecto y la poción de vida).
     *
     * @param nombre     nombre del luchador
     * @param puntosVida puntos de vida iniciales (si son negativos se ajustan a 0)
     */
    public Luchador(String nombre, int puntosVida)
    {
        // TODO Ejercicio 3.1
        this(nombre , puntosVida, new Inventario());
    }

    /**
     * Constructor sobrecargado: crea un luchador con un inventario nuevo
     * formado por las dos armas recibidas.
     *
     * @param nombre     nombre del luchador
     * @param puntosVida puntos de vida iniciales (si son negativos se ajustan a 0)
     * @param arma1      arma con la que empieza a luchar
     * @param arma2      arma de repuesto
     */
    public Luchador(String nombre, int puntosVida, Arma arma1, Arma arma2)
    {
        // TODO Ejercicio 3.1
        this(nombre, puntosVida, new Inventario(arma1, arma2));
    }

    /**
     * Resta la cantidad indicada a los puntos de vida (la vida nunca baja de 0)
     * y muestra la vida que le queda al luchador.
     *
     * @param cantidad daño recibido
     */
    public void recibirDano(int cantidad)
    {
        // TODO Ejercicio 3.2
        setPuntosVida(puntosVida - cantidad);
        System.out.printf("%s recibe %d de daño. Vida restante: %d.", nombre , cantidad, puntosVida);
    }

    /**
     * @return true si el luchador conserva puntos de vida
     */
    public boolean estaVivo()
    {
        // TODO Ejercicio 3.2 (sustituye el return false)
        return puntosVida > 0;
    }

    /**
     * Ataca a un enemigo con el daño calculado por el arma en uso (tirada de dado).
     *
     * @param enemigo luchador que recibe el ataque
     */
    public void atacar(Luchador enemigo)
    {
        // TODO Ejercicio 3.3
        int dano = inventario.getArmaEnUso().calcularDano();
        System.out.printf("%s ataca a %s con %s (%d de daño).",
                nombre, enemigo.getNombre() ,
                inventario.getArmaEnUso().getNombre(),
                dano);
        enemigo.recibirDano(dano);
    }

    /**
     * Ataque sobrecargado: ataca al enemigo sumando un daño extra
     * al daño calculado por el arma en uso (tirada de dado).
     *
     * @param enemigo   luchador que recibe el ataque
     * @param danoExtra daño adicional que se suma al del arma
     */
    public void atacar(Luchador enemigo, int danoExtra)
    {
        // TODO Ejercicio 3.3
        int dano = inventario.getArmaEnUso().calcularDano();
        int danoTotal = dano + danoExtra;
        System.out.printf("%s ataca a %s con %s (%d + %d = %d de daño).",
                nombre, enemigo.getNombre() ,
                inventario.getArmaEnUso().getNombre(),
                dano, danoExtra,
                danoTotal);
        enemigo.recibirDano(danoTotal);
    }

    /**
     * Cambia el arma en uso por la otra arma del inventario y lo anuncia.
     */
    public void cambiarArma()
    {
        // TODO Ejercicio 3.4
        String cambiarArma = inventario.cambiarArma().getNombre();
        System.out.printf("%s cambia de arma y empuña %s (daño %d).",
                nombre, cambiarArma , inventario.getArmaEnUso().calcularDano());
    }

    /**
     * Bebe la poción de vida del inventario, si queda, y suma a los puntos de vida
     * lo que indique la tirada del dado. Si ya no queda poción, lo avisa.
     */
    public void tomarPocion()
    {
        // TODO Ejercicio 3.4
        if (inventario.tienePocionVida()){
            int numeroVidaAntaes = puntosVida;
            inventario.usarPocion();
            int puntosRecuperados = puntosVida - numeroVidaAntaes;
            System.out.printf("%s bebe la poción de vida y recupera %d puntos de vida (vida: %d).",
                    nombre, puntosRecuperados, puntosVida);
        }else{
            System.out.printf("%s busca en su inventario, pero ya no le queda poción de vida.", nombre);
        }
    }

    /**
     * Muestra el nombre, los puntos de vida y el arma en uso del luchador
     * y, en la línea siguiente, el contenido de su inventario.
     */
    // TODO Ejercicio 3.5 (no olvides la anotación adecuada)
    public void mostrarEstado()
    {
        // TODO Ejercicio 3.5

        System.out.printf(" %s | Vida: %d | Arma: %s (daño %d)\n", nombre , puntosVida
                , inventario.getArmaEnUso().getNombre() , inventario.getArmaEnUso().getDanoBase());
        System.out.printf("Inventario: *%s (%d) / %s (%d) | Poción de vida: %b",
                inventario.getArma1().getNombre(), inventario.getArma1().getDanoBase(),
                inventario.getArma2().getNombre(), inventario.getArma2().getDanoBase(),
                inventario.tienePocionVida());
    }

    /**
     * @return número total de luchadores creados
     */
    public static int getTotalLuchadores()
    {
        return totalLuchadores;
    }

    /**
     * @return el nombre del luchador
     */
    public String getNombre()
    {
        return nombre;
    }

    /**
     * @param nombre nuevo nombre del luchador
     */
    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    /**
     * @return los puntos de vida actuales
     */
    public int getPuntosVida()
    {
        return puntosVida;
    }

    /**
     * Establece los puntos de vida. Los valores negativos se ajustan a 0.
     *
     * @param puntosVida nuevos puntos de vida
     */
    public void setPuntosVida(int puntosVida)
    {
        if (puntosVida < 0) {
            this.puntosVida = 0;
        }
        else {
            this.puntosVida = puntosVida;
        }
    }

    /**
     * @return el inventario del luchador
     */
    public Inventario getInventario()
    {
        return inventario;
    }

    /**
     * Cambia el inventario. Si se recibe null, se crea un inventario por defecto.
     *
     * @param inventario nuevo inventario
     */
    public void setInventario(Inventario inventario)
    {
        if (inventario != null) {
            this.inventario = inventario;
        }
        else {
            this.inventario = new Inventario();
        }
    }
}
