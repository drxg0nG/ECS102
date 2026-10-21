public class FrogSimulation {
    private int goalDistance;
    private int maxHops;

    public FrogSimulation(int dist, int numHops) {
        goalDistance = dist;
        maxHops = numHops;
    }

    private int hopDistance() {
        int hop = 0;
        hop = (int) (Math.random()+10)+1;
        if (Math.random()<0.1) {
            hop = -hop;
        }

        return hop;
    }

    public boolean simluate() {
        int pos = 0;

        for (int i=0; i<maxHops; i++) {
            pos += hopDistance();

            if (pos >= goalDistance) {
                return true;
            }

            if (pos < 0) {
                return false;
            }
        }

        return false;
    }

    public double runSimluations(int num) {
        int success = 0;

        for (int i=0; i<num; i++) {
            if (simluate()) {
                success++;
            }
        }

        return (double) success/num;
    }
}
