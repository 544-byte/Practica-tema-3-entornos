public class Main {
    public static void main(String[] args) {
        TestArray array = new TestArray();

        System.out.println("se crea un array de 5 de longitud y se rellena");
            array.setArrayLength(5);
            array.rellenarArray();
        array.showArrayContent();
        System.out.println("ahora se añade un elemento");
            array.anyadirElemento(6);
        array.showArrayContent();
        System.out.println("ahora se han eliminado 2 elementos");
            array.quitarUltimoElemento();
            array.quitarUltimoElemento();
        array.showArrayContent();
        System.out.println("ahora se han reseteado los valores");
            array.resetArray();
        array.showArrayContent();
        array.anyadir(9,2);
        array.showArrayContent();
        System.out.println("quitamos todos los ceros");
        array.eliminarElementoTotal(0);
        array.showArrayContent();
        System.out.println("se crea un array de 5 de longitud y se rellena");
        array.setArrayLength(5);
        array.rellenarArray();
        System.out.println("ahora se añade un elemento");
        array.anyadir(6,1);
        array.showArrayContent();
        System.out.println("Ahora hacemos un array aleatorio con una longitud de 20");
        array.rellenarAleatorio(20);
        array.showArrayContent();
        System.out.println("Ahora lo ordenamos");
        array.ordenarArray();
        array.showArrayContent();

        /*
        System.out.println("Eliminamos el numero 0");
        array.eliminarElemento(0);
        array.showArrayContent();
        System.out.println("Eliminamos la posicion 1");
        array.eliminarPosicion(1);
        array.showArrayContent();

         */
    }
}
