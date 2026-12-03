package hu.szamalk;

public interface Nyithato {
    void kinyit();
    void bezar();
    default void m(){
        System.out.println("yo mama");
    }
}
