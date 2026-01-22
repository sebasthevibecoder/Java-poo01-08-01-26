package Data;
import beans.Magdalena;

public class AlmacenMagdalenas {
    //Para almacenar varios tipos de magdalenas distintos, puedo usar un Array!

    //1º) ATRIBUTOS
    private static final int SIZE = 5;
    private Magdalena[] lstMagdalenas = new Magdalena [SIZE];
    private static int contMagdalenas = -1;
    // 2º) CONSTRUCTOR
    public AlmacenMagdalenas(Magdalena magdalena) {
        this.lstMagdalenas[contMagdalenas] = magdalena;
        contMagdalenas++;

    }
    public AlmacenMagdalenas(String nombreMagdalena) {

    }
    public AlmacenMagdalenas() {

    }
    public void addMagdalena (Magdalena miMagdalena) {
        contMagdalenas++;
        this.lstMagdalenas[contMagdalenas] = miMagdalena;

    }

}
