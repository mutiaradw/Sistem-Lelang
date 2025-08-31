package lelang;

import java.util.ArrayList;

public class Petugas extends User {
    private ArrayList<Integer> lamaBertugas = new ArrayList<>();

    public Petugas() {
        this.nama.add("Gyu");
        this.alamat.add("Soekarno Hatta");
        this.telepon.add("081112223333");
        this.lamaBertugas.add(2);
    }

    public int getJmlPetugas() {
        return getJmlUser();
    }

    public int getLamaBertugas (int id) {
        return this.lamaBertugas.get(id);
    }

    @Override
    public String getNama(int id) {
        return super.getNama(id);
    }

    @Override
    public String getAlamat(int id) {
        return super.getAlamat(id);
    }

    @Override
    public String getTelepon(int id) {
        return super.getTelepon(id);
    }
    
}
