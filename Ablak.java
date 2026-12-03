package hu.szamalk;

public class Ablak extends NyithatoTargy {


    public Ablak() {
        super.setNyitva(false);
    }

    public Ablak(boolean nyitva) {
        super.setNyitva(nyitva);
    }

    public boolean isNyitva() {
        return super.isNyitva();
    }

    @Override
    public String toString() {
        return "Ablak{" +
                "nyitva=" + super.isNyitva() +
                '}';
    }

    @Override
    public void kinyit() {
        if (super.isNyitva()!=true){
            System.out.println("huzat");
            super.setNyitva(true);}else {
            System.out.println("még mindig csintva.... és huzat van");
        }
    }

    @Override
    public void bezar() {
        if(super.isNyitva()!=false){
            System.out.println("becsuk");
            super.setNyitva(false);}else {
            System.out.println("még mindig csukva");
        }
    }
}
