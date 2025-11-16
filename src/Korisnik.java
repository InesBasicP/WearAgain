import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

public class Korisnik {

    private String ime;
    private String prezime;
    private String pol;
    private int godinaRodjenja;
    private String mestoStanovanja;
    private ArrayList<Artikal> artikli;
    private ArrayList<Artikal> listaZelja;

    public Korisnik(String ime, String prezime, String pol, int godinaRodjenja, String mestoStanovanja) {
        this.ime = ime;
        this.prezime = prezime;
        this.pol = pol;
        this.godinaRodjenja = godinaRodjenja;
        this.mestoStanovanja = mestoStanovanja;
        this.artikli = new ArrayList<>();
        this.listaZelja = new ArrayList<>();
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getPol() {
        return pol;
    }

    public void setPol(String pol) {
        this.pol = pol;
    }

    public int getGodinaRodjenja() {
        return godinaRodjenja;
    }

    public void setGodinaRodjenja(int godinaRodjenja) {
        this.godinaRodjenja = godinaRodjenja;
    }

    public String getMestoStanovanja() {
        return mestoStanovanja;
    }

    public void setMestoStanovanja(String mestoStanovanja) {
        this.mestoStanovanja = mestoStanovanja;
    }

    public ArrayList<Artikal> getArtikli() {
        return artikli;
    }

    public void setArtikli(ArrayList<Artikal> artikli) {
        this.artikli = artikli;
    }

    public void dodajArtikal(String naziv, double cena, String velicina, String materijal, String pol, String boja, String stanje){
        Artikal artikal1 = new Artikal(naziv, cena, velicina, materijal, pol, boja, stanje);
        artikli.add(artikal1);
    }

    public void izmeniArtikal(int id, Map<String, Object> skupIzmena) {
        Artikal artikalZaIzmenu = null;
        for (Artikal a : artikli) {
            if (a.getId() == id) {
                artikalZaIzmenu = a;
            }
        }

        for (Map.Entry<String, Object> par : skupIzmena.entrySet()) {
            String atributZaPromenu = par.getKey();
            String vrednostZaPromenu = par.getValue().toString();

            if (atributZaPromenu.equals("cena")) {
                artikalZaIzmenu.setCena(Double.parseDouble(vrednostZaPromenu));
            } else if (atributZaPromenu.equals("velicina")) {
                artikalZaIzmenu.setVelicina(vrednostZaPromenu);
            } else if (atributZaPromenu.equals("materijal")) {
                artikalZaIzmenu.setMaterijal(vrednostZaPromenu);
            } else if (atributZaPromenu.equals("pol")) {
                artikalZaIzmenu.setPol(vrednostZaPromenu);
            } else if (atributZaPromenu.equals("boja")) {
                artikalZaIzmenu.setBoja(vrednostZaPromenu);
            } else if (atributZaPromenu.equals("stanje")) {
                artikalZaIzmenu.setStanje(vrednostZaPromenu);
            }
        }
    }

    public void izbrisiArtikal(int id){
        for(Artikal a : artikli){
            if(a.getId() == id){
                a.obrisiArtikal();
                artikli.remove(a);
            }
        }
    }

    public void dodajNaListuZelja(Artikal a){
        listaZelja.add(a);
    }

    public void izbrisiSaListeZelja(Artikal a){
        listaZelja.remove(a);
    }


}

