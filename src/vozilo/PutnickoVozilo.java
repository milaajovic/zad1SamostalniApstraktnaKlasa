package vozilo;

import vozilo.izuzeci.VoziloException;

public class PutnickoVozilo extends Vozilo{
    private int brojSedista;

    public int getBrojSedista() {
        return brojSedista;
    }

    public void setBrojSedista(int brojSedista) throws VoziloException {
        if(brojSedista<2 || brojSedista>9){
            throw new VoziloException("GRESKA BROJ SEDISTA");
        }
        this.brojSedista = brojSedista;
    }

    @Override
    public void setPredjenaKilometraza(double km) throws VoziloException {
        if(km<0 || km>50000){
            throw new VoziloException("GRESKA PREDJENA KILOMETRAZA PUTNICKO");
        }
        this.predjenaKilometraza=km;
    }
}
