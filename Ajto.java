package hu.szamalk;

public class Ajto extends NyithatoTargy{
    private byte sorszam;
    private boolean nyitva;

    public Ajto(int sorszam) {
        this.sorszam = (byte)sorszam;
        nyitva =false;
    }

    public int getSorszam() {
        return sorszam;
    }

    public boolean isNyitva() {
        return nyitva;
    }

    @Override
    public String toString() {
        return "Ajto{" +
                "sorszam=" + sorszam +
                ", nyitva=" + nyitva +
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
