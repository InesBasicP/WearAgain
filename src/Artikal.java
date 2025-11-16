import java.util.*;

public class Artikal {

    private int id;
    private String naziv;
    private double cena;
    private String velicina;
    private String materijal;
    private String pol;
    private String boja;
    private String stanje;
    public static ArrayList<Artikal> sviArtikli = new ArrayList<>();

    public Artikal(String naziv, double cena, String velicina, String materijal, String pol, String boja, String stanje) {
        this.naziv = naziv;
        this.id = sviArtikli.size();
        this.cena = cena;
        this.velicina = velicina;
        this.materijal = materijal;
        this.pol = pol;
        this.boja = boja;
        this.stanje = stanje;
        sviArtikli.add(this);
    }

    public String getNaziv(){
        return naziv;
    }

    public void setNaziv(String naziv){
        this.naziv = naziv;
    }

    public int getId() {
        return id;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public String getVelicina() {
        return velicina;
    }

    public void setVelicina(String velicina) {
        this.velicina = velicina;
    }

    public String getMaterijal() {
        return materijal;
    }

    public void setMaterijal(String materijal) {
        this.materijal = materijal;
    }

    public String getPol() {
        return pol;
    }

    public void setPol(String pol) {
        this.pol = pol;
    }

    public String getBoja() {
        return boja;
    }

    public void setBoja(String boja) {
        this.boja = boja;
    }

    public String getStanje() {
        return stanje;
    }

    public void setStanje(String stanje) {
        this.stanje = stanje;
    }

    public void obrisiArtikal(){
        sviArtikli.remove(this);
    }

    public void ispisiPodatke(){
        System.out.println("ID: " + this.id);
        System.out.println("Naziv: " + this.naziv);
        System.out.println("Cena: " + this.cena);
        System.out.println("Velicina: " + this.velicina);
        System.out.println("Materijal: " + this.materijal);
        System.out.println("Pol: " + this.pol);
        System.out.println("Boja: " + this.boja);
        System.out.println("Stanje: " + this.stanje);
        System.out.println("-----------------------------");
    }

    public static void sortiranjeArtikalaPoCeni(ArrayList<Artikal> rezultat){
        rezultat.sort(Comparator.comparing(Artikal::getCena));
    }

    public static void sortiranjeArtikalaPoNazivu(ArrayList<Artikal> rezultat){
        rezultat.sort(Comparator.comparing(Artikal::getNaziv, String.CASE_INSENSITIVE_ORDER));
    }

    public static void pretragaArtikla(){
        ArrayList<Artikal> rezultatPretrage = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Pretrazite artikle: ");
        String unos = sc.nextLine().toLowerCase();
        for(Artikal a: sviArtikli){
            if(a.getNaziv().toLowerCase().contains(unos)){
                rezultatPretrage.add(a);
            }
        }
        sortiranjeArtikalaPoCeni(rezultatPretrage);

        for(Artikal a:rezultatPretrage){
            a.ispisiPodatke();
        }
    }

    public static ArrayList<Artikal> filtrirajArtikle(Map<String, Object> kriterijumi){
        ArrayList<Artikal> filtriraniArtikli = new ArrayList<>();
        boolean odgovaraKristerijumima = true;
        for(Artikal a: sviArtikli){
            for (String kljuc : kriterijumi.keySet()) {
                if(Objects.equals(kljuc, "boja")){
                    if(a.boja != kriterijumi.get(kljuc))
                        odgovaraKristerijumima = false;
                }
                if(Objects.equals(kljuc, "pol")){
                    if(a.pol != kriterijumi.get(kljuc))
                        odgovaraKristerijumima = false;
                }
                if(Objects.equals(kljuc, "velicina")){
                    if(a.velicina != kriterijumi.get(kljuc))
                        odgovaraKristerijumima = false;
                }
                if(Objects.equals(kljuc, "materijal")){
                    if(a.materijal != kriterijumi.get(kljuc))
                        odgovaraKristerijumima = false;
                }
                if(Objects.equals(kljuc, "stanje")){
                    if(a.stanje != kriterijumi.get(kljuc))
                        odgovaraKristerijumima = false;
                }
            }
            if (odgovaraKristerijumima){
                filtriraniArtikli.add(a);
            }
        }
        return filtriraniArtikli;
    }

    public static void ispisiFiltriraneArtikle(ArrayList<Artikal> lista){
        for(Artikal a:lista){
            a.ispisiPodatke();
        }
    }
}
