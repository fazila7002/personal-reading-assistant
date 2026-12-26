import java.util.List;

public interface IRekomendasi {
    List<Buku> rekomendasi(Pengguna pengguna, List<Buku> katalog);
}
