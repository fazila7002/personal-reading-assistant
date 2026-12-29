import java.util.List;

// Interface IRekomendasi: aturan bahwa setiap class rekomendasi wajib punya method rekomendasi().
// ABSTRACTION: interface hanya berisi "janji" method yang wajib ada, tanpa isi.
public interface IRekomendasi {
    List<Buku> rekomendasi(Pengguna pengguna, List<Buku> katalog);
}
