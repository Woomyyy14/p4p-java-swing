import java.util.ArrayList;

public class Case {
    private ArrayList<Integer> pions;

    public Case() {
        this.pions = new ArrayList<>();
    }

    public int getValCase(int i) {
        if ((!estVide()) && i >= 0 && i < this.pions.size())
            return this.pions.get(i);
        else
            return -1;
    }

    public int getNbPions() {
        return pions.size();
    }

    public void videCase() {
        this.pions.clear();
    }

    public boolean estVide() {
        return (this.pions.isEmpty());
    }

    public int getSommetCase() {
        if (this.pions.isEmpty()) {
            return -1; // Aucun pion
        }
        return this.pions.get(this.pions.size() - 1);
    }

    public void empilePion(int val) {
        this.pions.add(val);
    }

    public int defilePion() {
        int temp = this.pions.get(0);
        this.pions.remove(0);
        return temp;
    }

}
