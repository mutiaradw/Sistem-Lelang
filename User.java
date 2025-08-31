package lelang;

import java.util.ArrayList;

public class User {
    protected ArrayList<String> nama = new ArrayList<>();
    protected ArrayList<String> alamat = new ArrayList<>();
    protected ArrayList<String> telepon = new ArrayList<>();

    public void setNama(String nama) {
        this.nama.add(nama);
    }

    public void setAlamat(String alamat) {
        this.alamat.add(alamat);
    }

    public void setTelepon(String telepon) {
        this.telepon.add(telepon);
    }

    public String getNama(int id) {
        return this.nama.get(id);
    }

    public String getAlamat(int id) {
        return this.alamat.get(id);
    }

    public String getTelepon(int id) {
        return this.telepon.get(id);
    }
    public int getJmlUser() {
        return this.nama.size();
    }

}
