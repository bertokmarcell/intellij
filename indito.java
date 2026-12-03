package hu.szamalk;

public class indito {
    public static <math> void main(String[] args) {
        Ajto ajto =new Ajto(1);
        Esernyo esernyo = new Esernyo();
        Nyithato[] nyithatok = new Nyithato[4];

        nyithatok[0] = ajto;
        nyithatok[1] = esernyo;
        nyithatok[2] = new Ajto(2);
        nyithatok[3] = new Esernyo();
        for (Nyithato nyithato : nyithatok) {
            nyithato.kinyit();
        }

        int db =(int)(Math.random()*nyithatok.length);
        for (Nyithato nyithato : nyithatok) {
            if(nyithato instanceof Ajto){
                Ajto a = (Ajto)nyithato;
                if (a.isNyitva()){
                    System.out.println(a);
                }
            }else if (nyithato instanceof Esernyo){
                if(((Esernyo)nyithato).isNyitva()){
                    System.out.println(nyithato);
                }
            }

        }
        System.out.println("1 ajto " + ajto);
        nyithatok[0].kinyit();
        nyithatok[0].kinyit();
        nyithatok[0].bezar();
        nyithatok[0].bezar();
        System.out.println("2 ajto " + nyithatok[2]);
        Nyithato ny = new Ajto(3);
        /*-----------*/
        /*
        Nyithato[] group = new Nyithato[40];
        for (int i = 0; i < group.length; i += 4) {
            group[i] = new Ajto(i);
            group[i + 1] = new Program();
            group[i + 2] = new Ablak();
            group[i + 3] = new Esernyo();
        }

        System.out.println(group.length);

        for (Nyithato nyithato : group) {
            if (nyithato != null) {
                System.out.println(nyithato); // toString() önmagában csak visszaadja a szöveget, nem írja ki
            }
        }*/
    }
}
