package hu.szamalk;

public class Esernyo extends NyithatoTargy{
    private boolean nyitva;

    public Esernyo() {
        this.nyitva = false;
    }

    public Esernyo(boolean nyitva) {
        this.nyitva = nyitva;
    }

    public boolean isNyitva() {
        return nyitva;
    }

    @Override
    public String toString() {
        return "Esernyo{" +
                "nyitva=" + nyitva +
                '}';
    }

    @Override
    public void kinyit() {
        if (nyitva!=true){
            System.out.println("kulcs,kilincs,kinyit");
            nyitva =true;}else {
            System.out.println("mar nyitva");
        }
    }

    @Override
    public void bezar() {
        if(nyitva!=false){
            System.out.println("zar,nar,xar");
            nyitva =false;}else {
            System.out.println("mar zarva");
        }
    }
}
