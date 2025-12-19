import java.util.Random;

/**
 * Personaje
 * Esta clase representa a uno de los personajes que van a ser usados posteriormente en el combate
 *
 * @author 544-byte
 * @version 1.0
 */
public class Personaje {
    private String nombre;
    /**
     * Cadena de texto que le da nombre al personaje
     */
    private int pv, atq, def, nivel; /** Atributos del personaje */

    /**
     * Constructor por defecto de Personaje que asigna a las cadenas de texto una cadena vacía y los atributos a 0
     */
    public Personaje() {
        nombre = "";
        pv = 0;
        atq = 0;
        def = 0;
        nivel = 0;
    }

    /**
     * Getter de nombre
     *
     * @return nombre devuelve el atributo nombre del Personaje.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Getter de pv
     *
     * @return pv devuelve el atributo pv del Personaje.
     */
    public int getPv() {
        return pv;
    }

    /**
     * Getter de atq
     *
     * @return atq devuelve el atributo atq del Personaje.
     */
    public int getAtq() {
        return atq;
    }
    /**
     * Getter de def
     *
     * @return def devuelve el atributo def del Personaje.
     */
    public int getDef() {
        return def;
    }
    /**
     * Getter de nivel
     *
     * @return nivel devuelve el atributo nivel del Personaje.
     */
    public int getNivel() {
        return nivel;
    }

    public void setNombre(String n) {
        if (n.isBlank() || n.equals("GM") || n.length() < 2) {
            System.err.println("Introduce un nombre válido");
        } else {
            nombre = n;
        }
    }

    public void setPv(int PV) {
        if (PV < 0) {
            System.err.println("Los puntos de vida de " + nombre + " no pueden ser menor de 0");
        } else if ((PV + atq + def) > 100) {
            pv = 100 - (atq + def);
            System.err.println("La suma total de los atributos básicos de " + nombre + " debe ser inferior a 100");
            System.out.println("Se le ha asignado el valor máximo posible que es " + pv);
        } else {
            pv = PV;
        }
    }
    public void setAtq(int ATQ) {
        if (ATQ < 0) {
            System.err.println("Los puntos de ataque de " + nombre + " no pueden ser menor de 0");
        } else if ((pv + ATQ + def) > 100) {
            atq = 100 - (pv + def);
            System.err.println("La suma total de los atributos básicos de " + nombre + " debe ser inferior a 100");
            System.out.println("Se le ha asignado el valor máximo posible que es " + atq);
        } else {
            atq = ATQ;
        }
    }

    public void setDef(int DEF) {
        if (DEF < 0) {
            System.err.println("Los puntos de defensa de " + nombre + " no pueden ser menor de 0");
        } else if ((pv + atq + DEF) > 100) {
            def = 100 - (atq + pv);
            System.err.println("La suma total de los atributos básicos de " + nombre + " debe ser inferior a 100");
            System.out.println("Se le ha asignado el valor máximo posible que es " + def);
        } else {
            def = DEF;
        }
    }

    public void setNivel(int lvl) {
        if (lvl < 1 || lvl > 100) {
            System.err.println("Introduce un nivel válido para" + nombre);
        } else {
            nivel = lvl;
        }
    }

    public void ataca(Personaje p) {
        if (atq - p.getDef() <= 0) {
            System.out.println(p.getNombre() + " es tan vigoroso que " + nombre + " ha sido incapaz de penetrar su defensa.");
        } else {
            if (p.getPv() - (atq - p.getDef()) <= 0) {
                p.setPv(0);
                System.out.println("¡" + p.getNombre() + " ha muerto!");
            } else {
                p.setPv(p.getPv() - (atq - p.getDef()));
                System.out.println(nombre + " ha inflingido " + (atq - p.getDef()) + " puntos de daño a " + p.getNombre() + " dejándolo con " + p.getPv() + " puntos de vida.");
            }
        }

    }

    public void beberPocion(int pocion) {
        if (pv <= 30) {
            pv += pocion;
        }
    }

    public void inspirar(int cantidad, String tipo) {
        if (tipo.equals("ataque")) {
            atq += cantidad;
        } else if (tipo.equals("defensa")) {
            def += cantidad;
        } else if (tipo.equals("vida")) {
            System.err.println("Para eso usa la poción papanatas.");
        } else {
            System.err.println("Introduce un tipo válido");
        }
    }

    public void subirNivel() {
        Random r = new Random();
        int x = r.nextInt(3);
        nivel += 1;
        switch (x) {
            case 0:
                pv += 1;
                break;
            case 1:
                atq += 1;
                break;
            case 2:
                def += 1;
                break;
        }
    }

    public boolean estaMuerto() {
        if (pv <= 0) {
            return true;
        } else {
            return false;
        }
    }

    public void caerTrampa(Trampa t) {
        String trampaCategoria = t.getCategoria();
        if (t.activaTrampa() != 0) {
            switch (trampaCategoria) {
                case "Pinchos":
                    System.out.println("Estacas afiladas salen de las superficies cercanas y atraviesan a " + nombre + " por " + t.getPerjuicio() + " puntos de daño.");
                    pv -= t.getPerjuicio();
                    break;
                case "Brea":
                    System.out.println("Aceite viscoso cae de pronto sobre " + nombre + " impidiéndole moverse con libertad.");
                    def -= t.getPerjuicio();
                    break;
                case "Serpientes":
                    System.out.println("Un nido de víboras y culebras aparece frente a " + nombre + ". La visión es tan terrorífica que pierde las ganas de continuar.");
                    atq -= t.getPerjuicio();
                    break;
            }
        } else {
            switch (trampaCategoria) {
                case "Pinchos":
                    System.out.println("Estacas afiladas salen de las superficies cercanas, pero " + nombre + " es muy avispado y las sortea, inspirandose con " + t.getPerjuicio() + " puntos de vida.");
                    pv += t.getPerjuicio();
                    break;
                case "Brea":
                    System.out.println("Aceite viscoso cae de pronto justo delante de " + nombre + " esta suerte le da tanto alivio que aumenta su defensa en " + t.getPerjuicio() + " puntos.");
                    def += t.getPerjuicio();
                    break;
                case "Serpientes":
                    System.out.println("Un nido de víboras y culebras aparece frente a " + nombre + ". Por suerte quieren ayudarle y recorren sus brazos para hacer " + t.getPerjuicio() + " puntos de daño extra.");
                    atq += t.getPerjuicio();
                    break;
            }
        }
    }
}
