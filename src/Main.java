import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String []args){

       Artikal a1 = new Artikal("Pantalone", 1500, "M", "Somot", "Muske", "Crna", "Odlicno");
       Artikal a2 = new Artikal("Haljina", 1000, "XL", "Saten", "Zenska", "Plava", "Nosena par puta");
       Artikal a3 = new Artikal("Majica", 500, "L", "Pamuk", "Unisex", "Zuta", "Novo");
       Artikal a4 = new Artikal("Atlet-majica", 350, "S", "Pamuk","Muski", "Bela", "Novo");

       Map<String, Object> recnik = new HashMap<>();
       recnik.put("boja" , "Crna");
       //Artikal.pretragaArtikla();
       ArrayList<Artikal> filtrirani = Artikal.filtrirajArtikle(recnik);
       Artikal.ispisiFiltriraneArtikle(filtrirani);


    }
}
