package hu.szamalk;

public abstract class NyithatoTargy implements Nyithato{
    private boolean nyitva;

    public void setNyitva(boolean nyitva) {
        this.nyitva = nyitva;
    }

    public boolean isNyitva() {
        return nyitva;
    }

    @Override
    public void kinyit() {

    }

    @Override
    public void bezar() {

    }
}
