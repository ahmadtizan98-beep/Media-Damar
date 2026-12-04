package com.example.data.content

object CanvaAndHtmlExporter {

    /**
     * Menghasilkan dokumen web satu file (HTML + CSS + JavaScript) siap jalan
     * yang berisi ringkasan materi Media Damar, simulasi cepat, dan latihan kuis interaktif.
     */
    fun generateSingleFileHtml(studentName: String, levelLabel: String): String {
        val safeName = studentName.ifBlank { "Siswa Media Damar" }
            .replace("<", "&lt;").replace(">", "&gt;")
        return """
<!DOCTYPE html>
<html lang="id">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Media Damar - Ringkasan & Kuis Interaktif</title>
<style>
  body { font-family: system-ui, sans-serif; margin: 0; background: #f8fafc; color: #0f172a; line-height: 1.6; }
  header { background: linear-gradient(135deg, #1e40af, #0d9488); color: #fff; padding: 24px; }
  main { max-width: 860px; margin: 20px auto; padding: 0 16px; }
  .card { background: #fff; border-radius: 16px; padding: 20px; margin-bottom: 16px; box-shadow: 0 4px 14px rgba(15,23,42,.06); }
  button { background: #1e40af; color: #fff; border: 0; padding: 10px 16px; border-radius: 10px; cursor: pointer; font-weight: 600; }
  .ok { color: #15803d; font-weight: 700; }
</style>
</head>
<body>
<header>
  <h1>Media Damar — Media Belajar Interaktif</h1>
  <p>Siswa: $safeName • Jenjang: $levelLabel</p>
</header>
<main>
  <div class="card">
    <h2>Ringkasan Materi Inti</h2>
    <ul>
      <li><strong>Matematika:</strong> y = mx + c | Teorema Pythagoras a² + b² = c²</li>
      <li><strong>Fisika:</strong> Hukum II Newton F = m × a | Hukum Ohm V = I × R</li>
      <li><strong>Biologi:</strong> Fotosintesis 6CO₂ + 6H₂O → C₆H₁₂O₆ + 6O₂</li>
      <li><strong>Kimia:</strong> Skala pH &lt; 7 Asam, pH = 7 Netral, pH &gt; 7 Basa</li>
      <li><strong>Informatika:</strong> Sistem Biner 8-Bit (0–255) & Gerbang Logika</li>
    </ul>
  </div>
  <div class="card">
    <h2>Mini Kuis Respon Cepat</h2>
    <p>Berapa sisi miring segitiga siku-siku dengan sisi 6 cm dan 8 cm?</p>
    <button onclick="jawab(10)">10 cm</button>
    <button onclick="jawab(14)">14 cm</button>
    <p id="hasil"></p>
  </div>
</main>
<script>
function jawab(n) {
  const el = document.getElementById('hasil');
  el.innerHTML = n === 10
    ? '<span class="ok">Benar! √(6² + 8²) = √100 = 10 cm.</span>'
    : 'Belum tepat, coba gunakan rumus a² + b² = c².';
}
</script>
</body>
</html>
        """.trimIndent()
    }
}
