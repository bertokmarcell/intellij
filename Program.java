package hu.szamalk;

public class Program extends NyithatoTargy {
    private boolean nyitva;

    public Program() {
        this.nyitva = false;
    }

    public Program(boolean nyitva) {
        this.nyitva = nyitva;
    }

    public boolean isNyitva() {
        return nyitva;
    }

    @Override
    public String toString() {
        return "Program{" +
                "nyitva=" + nyitva +
                '}';
    }

    @Override
    public void kinyit() {
        if (nyitva!=true){
            System.out.println("fatásrakész");
            nyitva =true;}else {
            System.out.println("még mindig nyitva");
        }
    }

    @Override
    public void bezar() {
        if(nyitva!=false){
            System.out.println("program leáll");
            nyitva =false;}else {
            System.out.println("még meg sincs nyitva");
        }
    }
}
