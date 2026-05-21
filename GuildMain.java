public class GuildMain {

    public static void main(String[] args) {

        System.out.println("=== ARENA BATTLE ===\n");

        Agent[] agents = new Agent[] {
            new Hacker("ZeroGhost", 100),
            new Cyborg("Titan-X", 120)
        };

        for (Agent a : agents) {

            System.out.println("Agent : " + a.name);

            a.ultimateSkill();

            if (a instanceof Hackable) {
                Hackable h = (Hackable) a;
                h.bypassFirewall();
            }

            System.out.println();
        }

        System.out.println("=== SIMULASI DAMAGE ===");

        try {
            // sengaja bikin HP jadi negatif
            agents[0].setHp(-50);

        } catch (DeadAgentException e) {
            System.out.println("ERROR : ZeroGhost telah tumbang! HP = -50");
        }
    }
}