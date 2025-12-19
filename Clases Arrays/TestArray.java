import java.util.Random;

public class TestArray {
    /** Es el array con el que vamos a trabajar para hacer las pruebas */
    private int x[];
    /** INT que contiene el valor de la longitud del array. */
    private int arrayLength;

    /**
     * Constructor por defecto del array, inicializado a 5 espacios
     */
    public TestArray() {
        x = new int[5];
        arrayLength = x.length;
    }

    /**
     * Getter del arrayLength
     * @return devuelve el valor int del atributo arrayLength
     */
    public int getArrayLength() {
        return arrayLength;
    }

    /**
     * Setter de la longitud del array. <br>
     * Recibe por parametros un valor que se le asignará al atributo arrayLength y luego se reiniciará el array con este valor.
     * @param arrayLengthSetter El valor que se le va a asignar a la longitud del array
     */
    public void setArrayLength(int arrayLengthSetter) {
        arrayLength = arrayLengthSetter;
        x = new int[arrayLength];
    }

    /**
     * Cambia el valor de una posición concreta del array
     * @param arrayValue Es el valor por el cual se va a sustituir.
     * @param arrayPos Es la posicion del array en la cual se va a hacer la sustitución.
     */
    public void setArrayValue(int arrayValue, int arrayPos) {
        x[arrayPos] = arrayValue;
        //System.out.println("Se ha guardado el valor " + arrayValue + " en la posición " + arrayPos);
    }

    /**
     * Resetea el array a 0 con el mismo número de espacios.
     */
    public void resetArray() {
        x = new int[arrayLength];
    }

    /**
     * Rellena el array con números del 1 en adelante. Haciendo que la posicion 0 sea 1, la 1 sea 2,... <br>
     * Así en adelante hasta que termine el array.
     */
    public void rellenarArray() {
        for (int i = 0; i < arrayLength; i++) {
            x[i] = i + 1;
        }
    }

    /**
     * Recorre todo  el array mostrando en cada iteración el valor que hay en qué posición
     */
    public void showArrayContent() {
        for (int i = 0; i < arrayLength; i++) {
            System.out.println("En la posición " + i + " está el valor " + x[i]);
        }
    }

    /**
     * Devuelve el valor de la posición introducida por parametros. <br>
     * Comprueba que la posición especificada esté dentro del rango posible.
     * @param arrayPos Indica la posición del array que queremos recuperar.
     * @return Devuelve el valor de la posición del array en caso contrario devuelve -1
     */
    public int recuperarElemento(int arrayPos) {
        if (arrayPos >= arrayLength) {
            System.err.println("La posición " + arrayPos + " está fuera del rango.");
            return -1;
        }
        return x[arrayPos];
    }

    /**
     * Añade al final del array un nuevo espacio con el valor del elemento recibido por parametros.
     * @param arrayValue El valor que se va a añadir al array.
     */
    public void anyadirElemento(int arrayValue) {
        int[] auxArray = new int[arrayLength];
        for (int i = 0; i < arrayLength; i++) {
            auxArray[i] = recuperarElemento(i);
        }
        setArrayLength(arrayLength + 1);
        for (int i = 0; i < arrayLength - 1; i++) {
            x[i] = auxArray[i];
        }
        setArrayValue(arrayValue, arrayLength - 1);
    }

    /**
     * Quita el último espacio del array.
     */
    public void quitarUltimoElemento() {
        int[] auxArray = new int[arrayLength];
        for (int i = 0; i < arrayLength; i++) {
            auxArray[i] = recuperarElemento(i);
        }
        setArrayLength(arrayLength - 1);
        for (int i = 0; i < arrayLength; i++) {
            x[i] = auxArray[i];
        }
    }

    /**
     * Añade un valor en la posición indicada empujando el valor que había esa casilla a una posición más y así hasta terminar el array con una posición extra.
     * @param arrayValue El valor que se va a añadir al array
     * @param arrayPos La posición en la que se va a añadir
     */
    public void anyadir(int arrayValue, int arrayPos) {
        int[] auxArray = new int[arrayLength];
        for (int i = 0; i < arrayLength; i++) {
            auxArray[i] = recuperarElemento(i);
        }
        setArrayLength(arrayLength + 1);
        for (int i = 0; i < arrayPos; i++) {
            x[i] = auxArray[i];
        }
        setArrayValue(arrayValue, arrayPos);
        for (int i = arrayPos + 1; i < arrayLength; i++) {
            x[i] = auxArray[i - 1];
        }
    }

    /**
     * Elimina la primera instancia que encuentre del valor pasado por parametros.
     * @param arrayValue El valor a eliminar
     */
    public void eliminarElemento(int arrayValue) {
        int[] auxArray = new int[arrayLength];
        for (int i = 0; i < arrayLength; i++) {
            auxArray[i] = recuperarElemento(i);
        }
        int posicion = -1;
        for (int i = 0; i < arrayLength || i == posicion; i++) {
            if (x[i] == arrayValue) {
                posicion = i;
            }
        }
        if (posicion == -1) {
            System.out.println("No había ninguna posición con ese valor");
        } else {
            setArrayLength(arrayLength - 1);
            for (int i = 0; i < posicion; i++) {
                x[i] = auxArray[i];
            }
            for (int i = posicion; i < arrayLength; i++) {
                x[i] = auxArray[i + 1];
            }
        }
    }

    /**
     * Elimina una posición concreta del array disminuyéndolo y reduciendo la posición de las posiciones superiores en 1
     * @param arrayPos La posición que se quiere eliminar.
     */
    public void eliminarPosicion(int arrayPos) {
        int[] auxArray = new int[arrayLength];
        for (int i = 0; i < arrayLength; i++) {
            auxArray[i] = recuperarElemento(i);
        }
        setArrayLength(arrayLength - 1);
        for (int i = 0; i < arrayPos; i++) {
            x[i] = auxArray[i];
        }
        for (int i = arrayPos; i < arrayLength; i++) {
            x[i] = auxArray[i + 1];
        }
    }

    /**
     * Comprueba si el número introducido por parámetro se encuentra en el array.
     * @param arrayValue El valor a comprobar.
     * @return Devuelve true en caso de que el array esté y false en caso contrario.
     */
    public boolean numPresente(int arrayValue) {
        for (int i = 0; i < arrayLength; i++) {
            if (recuperarElemento(i) == arrayValue) {
                return true;
            }
        }
        return false;
    }

    /**
     * Elimina todas las posiciones que contengan el valor recibido por parámetro.
     * @param arrayValue El valor a exterminar.
     */
    public void eliminarElementoTotal(int arrayValue) {
        do {
            eliminarElemento(arrayValue);
        } while (numPresente(arrayValue));
    }

    /**
     * Resetea el array con la longitud introducida por parámetros y le asigna un valor aleatorio entre 1 y 99 a cada posición
     * @param arrayLengthSet la longitud que se le va a asignar al array.
     */
    public void rellenarAleatorio(int arrayLengthSet) {
        Random r = new Random();
        setArrayLength(arrayLengthSet);
        for (int i = 0; i < arrayLength; i++) {
            x[i] = r.nextInt(1, 100);
        }
    }

    /**
     * Ordena el array de menor a mayor con un algoritmo básico.
     */
    public void ordenarArray() {
        int smallestValue = x[0];
        int smallestPos = -1;
        for (int i = 0; i < arrayLength; i++) {
            for (int j = i; j < arrayLength; j++) {
                if (x[j] < smallestValue) {
                    smallestValue = x[j];
                    smallestPos = j;
                }
            }
            eliminarPosicion(smallestPos);
            anyadir(smallestValue,i);
            if (i < arrayLength-1) {
                smallestValue += x[i + 1];
            }
        }


    }
}

