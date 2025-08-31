package lelang;

import java.util.ArrayList;

public class Masyarakat extends User {
    private ArrayList<String> pekerjaan = new ArrayList<>();

    public Masyarakat() {
        this.nama.add("Ara");
        this.alamat.add("Sawojajar");
        this.telepon.add("08123456666");
        this.pekerjaan.add("Mahasiswa");

        this.nama.add("Seokjin");
        this.alamat.add("Ijen");
        this.telepon.add("081222233344");
        this.pekerjaan.add("Artis");
    } 
    public int getJmlMasyarakat(){
        return getJmlUser();
    } 
    public String getPekerjaan(int id) {
        return this.pekerjaan.get(id);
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
