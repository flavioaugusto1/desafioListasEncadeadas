public class Ninja {
    private String name;
    private int idade;
    private String aldeia;

    public Ninja(String name, int idade, String aldeia) {
        this.name = name;
        this.idade = idade;
        this.aldeia = aldeia;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getAldeia() {
        return aldeia;
    }

    public void setAldeia(String aldeia) {
        this.aldeia = aldeia;
    }

    @Override
    public String toString() {
        return "Nome do Ninja " + this.name + " - idade: " + this.idade + " - aldeia: " + this.aldeia;
    }
}
