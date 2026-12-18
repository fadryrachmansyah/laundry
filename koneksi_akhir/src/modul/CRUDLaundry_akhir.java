package modul;

import java.util.ArrayList;

public interface CRUDLaundry_akhir {
    // Menyimpan data laundry
    public void simpan(laundry_akhir laundry);

    // Mengubah data laundry
    public void ubah(laundry_akhir laundry);

    // Menghapus data laundry
    public void hapus(int idTransaksi);

    // Mencari data laundry berdasarkan ID
    public laundry_akhir cari(int idTransaksi);

    // Menampilkan seluruh data laundry
    public ArrayList<laundry_akhir> tampilSemua();
}