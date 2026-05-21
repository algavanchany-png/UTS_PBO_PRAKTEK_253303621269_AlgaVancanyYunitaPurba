// Abstract class dasar semua agent
public abstract class Agent {

    protected String name; // bisa diakses subclass
    private int hp; // encapsulation, gak bisa disentuh sembarangan

    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public int getHp() {
        return hp;
    }

    // Setter dengan validasi nyawa
    public void setHp(int hp) throws DeadAgentException {
        if (hp <= 0) {
            // kalau HP habis, lempar exception
            throw new DeadAgentException(name + " sudah tewas di medan perang.");
        }
        this.hp = hp;
    }

    // skill pamungkas tiap agent beda
    public abstract void ultimateSkill();
}