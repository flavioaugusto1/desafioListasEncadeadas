import java.text.Collator;
import java.util.Comparator;
import java.util.LinkedList;

public class Ordenar {
    private LinkedList<Ninja> listaDeNinjas;

    public Ordenar(LinkedList<Ninja> listaDeNinjas) {
        this.listaDeNinjas = listaDeNinjas;
    }

    public LinkedList<Ninja> getListaDeNinjas() {
        return listaDeNinjas;
    }

    public void porNome() {
        listaDeNinjas.sort(new Comparator<Ninja>() {
            @Override
            public int compare(Ninja ninjaNome1, Ninja ninjaNome2) {
                return Collator.getInstance().compare(ninjaNome1.getName(), ninjaNome2.getName());
            }
        });

        for (Ninja ninja : getListaDeNinjas()) {
            System.out.println(ninja.getName());
        }
    }

    public void porIdade(){
        listaDeNinjas.sort(Comparator.comparingInt(Ninja::getIdade));
        for (Ninja ninja : getListaDeNinjas()) {
            System.out.println(ninja.getName() + " - " + ninja.getIdade());
        }
    }

    public void porAldeia(){
        listaDeNinjas.sort(new Comparator<Ninja>() {
            @Override
            public int compare(Ninja ninjaAldeia1, Ninja ninjaAldeia2) {
                return Collator.getInstance().compare(ninjaAldeia1.getAldeia(), ninjaAldeia2.getAldeia());
            }
        });

        for (Ninja ninja : getListaDeNinjas()) {
            System.out.println(ninja.getName() + " - " + ninja.getAldeia());
        }
    }
}
