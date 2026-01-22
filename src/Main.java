import Data.AlmacenMagdalenas;
import beans.Magdalena;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Magdalena miMagdalena1 = new Magdalena("Pistacho Boom!");
        Magdalena miMagdalena2 = new Magdalena ("Chocolate Sexy!");
        System.out.println(miMagdalena2.getNombre());

        //También podría darle
        AlmacenMagdalenas miAlmacenMagdalenas1 =
                new AlmacenMagdalenas();
        miAlmacenMagdalenas1.addMagdalena(miMagdalena1);
        miAlmacenMagdalenas1.addMagdalena(miMagdalena2);
        miAlmacenMagdalenas1.addMagdalena(miMagdalena1);
        miAlmacenMagdalenas1.addMagdalena(miMagdalena2);
        miAlmacenMagdalenas1.addMagdalena(miMagdalena1);
        // AlmacenMagdalenas miAlmacenMagdalenas2 =
            //new  AlmacenMagdalenas (miMagdalena1);
    }
}