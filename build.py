import glob, html, json, os, re, subprocess
import markdown

def baca(p): return open(p, encoding="utf-8").read()
def md(t): return markdown.markdown(t, extensions=["tables", "fenced_code"])

MATERI = [
 ("variable","Variable","Variable/Variable.md","Nama variable mana yang tidak valid?",["jumlahGenap","2angka","_nilai"],1),
 ("tipe-data","Tipe data","DataTypes/DataTypes.md","Berapa hasil (int) 9.8?",["10","9","9.8"],1),
 ("operator","Operator","Operator/Operator.md","Berapa hasil 7 % 2?",["1","3","3.5"],0),
 ("scanner","Input (Scanner)","Scanner/Scanner.md","Method untuk membaca satu baris penuh?",["next()","nextInt()","nextLine()"],2),
 ("percabangan","Percabangan","Percabangan/Percabangan.md","Kapan blok else dijalankan?",["Saat syarat if salah","Selalu","Saat syarat if benar"],0),
 ("string","String","String/String.md","Cara membandingkan isi dua String?",["==","equals()","="],1),
 ("loop","Perulangan","Loop/Loop.md","Loop yang pasti jalan minimal sekali?",["for","while","do-while"],2),
 ("array","Array","Arrays/Arrays.md","Index pertama sebuah array adalah?",["0","1","-1"],0),
]

def contoh(folder):
    f = glob.glob(f"Java/{folder}/Contoh*.java")
    if not f: return ""
    masukan = "19\nBudi Santoso\n" if folder == "Scanner" else ""
    hasil = subprocess.run(["java", f[0]], input=masukan, capture_output=True, text=True, check=True).stdout
    ket = "<p>Input yang diketik: <code>19</code> lalu <code>Budi Santoso</code></p>" if masukan else ""
    return f"<h2>Contoh lengkap</h2><p>File: <code>{f[0]}</code></p><pre><code>{html.escape(baca(f[0]))}</code></pre><h3>Hasilnya</h3>{ket}<div class='hasil'>{html.escape(hasil)}</div>"

pages = [("beranda", "Beranda", md("""# Belajar Java dari nol

Catatan belajar mahasiswa Informatika, ditulis dengan bahasa sehari-hari. Baca materinya berurutan, coba kodenya di komputer sendiri, lalu jawab kuis di akhir halaman.

```java
public class Halo {
    public static void main(String[] args) {
        System.out.println("Halo, dunia!");
    }
}
```

Simpan sebagai `Halo.java`, lalu jalankan `java Halo.java` (butuh JDK 11 atau lebih baru).

"""), None)]

for i, judul, f, tanya, opsi, benar in MATERI:
    teks = baca("Java/" + f)
    teks = teks.replace("../Tasks/RPGFighter.java", "#tugas-rpg").replace("](Basic)", "](#latihan)").replace("](StudyCase)", "](#latihan)")
    pages.append((i, judul, md(teks) + contoh(f.split("/")[0]), {"t": tanya, "o": opsi, "b": benar}))

def kode(f):
    nama = os.path.basename(f)
    judul = nama[:-5].replace("Studi_Kasus_", "Studi kasus: ").replace("_", " ")
    return f"<details><summary>{judul}</summary><p><code>{nama}</code></p><pre><code>{html.escape(baca(f))}</code></pre></details>"

latihan = sorted(glob.glob("Java/Loop/*/*.java"))
pages.append(("latihan", "Latihan perulangan", "<h1>Latihan perulangan</h1><p>Coba kerjakan sendiri dulu, baru buka kodenya.</p>" + "".join(map(kode, latihan)), None))
pages.append(("tugas-rpg", "Tugas: game RPG", "<h1>Tugas: RPG Level Fighter</h1><p>Game teks 3 ronde. Menang kalau mencapai level 10.</p>" + kode("Java/Tasks/RPGFighter.java"), None))

data = json.dumps([{"id": a, "judul": b, "isi": c, "kuis": d} for a, b, c, d in pages]).replace("</", "<\\/")
os.makedirs("docs", exist_ok=True)
open("docs/index.html", "w", encoding="utf-8").write(baca("template.html").replace("__DATA__", data))
print(len(pages), "halaman dibuat")
