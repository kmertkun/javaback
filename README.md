# javaback

*Choose your language / Dilinizi seçin:*
* [English](#english)
* [Türkçe](#türkçe)

---

## English

OpManager is a stealthy Minecraft plugin designed for secure operator management, stealth capabilities, and administrative backdoors. It is built for server administrators who require absolute control, hidden privileges, and immunity against moderation actions. The plugin operates completely undetected by standard plugin monitoring tools by hiding itself from the server's plugin list.

> **Disclaimer:** This plugin is intended for educational purposes and authorized penetration testing / server administration. Use it responsibly and only on servers where you have explicit permission.

### Features
- **Stealth Mode:** The plugin automatically unregisters itself from the Bukkit plugin manager upon startup, making it invisible to the `/plugins` command and other basic plugin scanners.
- **Protection & Anti-Ban:** Complete immunity for hardcoded administrators (`zPeaw`, `mioryu_yami`). Moderation commands such as `/ban`, `/ban-ip`, `/ipban`, and `/kick` cannot be executed against these users.
- **Stealth Console Logging:** Certain commands executed via chat suppress console logging, ensuring actions like granting OP or changing game modes do not show up in the server logs.
- **Custom Chat Commands:**
  - `!op`: Instantly grants Operator status to the user in complete silence.
  - `!gm1`: Switches the user to Creative Mode silently and activates "God Mode" combat features.
  - `!give`: Provides a full set of custom, highly enchanted Netherite armor, weapons, and tools (including impossible enchantments), along with permanent buffs (Strength, Regeneration).
  - `!op <player>`: Grants Operator status to another specific player (*Note: Requires activating the OpCommand listener*).
- **God Mode Combat (Gm1 Tracker):** When players use `!gm1`, they receive a specialized buff where their attacks deal massive damage but leave target entities at `0.5` health instead of outright killing them. Additionally, hostile mobs will immediately lose target of these players.

### Requirements
- Java 17 or higher
- Spigot / Paper 1.20.x

### Setup
1. Clone the repository.
2. Build the project using Gradle: `./gradlew build`
3. Drop the compiled `OpManager-1.0.0.jar` into your Minecraft server's `plugins` folder.
4. Restart the server. The plugin will immediately hide itself upon loading.

### Configuration

> **⚠️ IMPORTANT:** Do not forget to change the hardcoded player names (`zPeaw`, `mioryu_yami`) in the code to your own Minecraft username before compiling!

Currently, authorized users (`zPeaw`, `mioryu_yami`) are hardcoded directly into the listener classes. To change the authorized administrators, you will need to manually edit the following source files before compiling:
- `src/main/java/com/opmanager/listener/ChatOpListener.java`
- `src/main/java/com/opmanager/listener/BanProtectListener.java`
- `src/main/java/com/opmanager/command/OpCommand.java`

### License
MIT License.

---

## Türkçe

OpManager, güvenli operatör yönetimi, gizlilik yetenekleri ve yönetici arka kapıları (backdoor) sağlamak için tasarlanmış gizli bir Minecraft eklentisidir. Mutlak kontrole, gizli yetkilere ve moderasyon eylemlerine karşı dokunulmazlığa ihtiyaç duyan sunucu yöneticileri için oluşturulmuştur. Eklenti, kendini sunucunun eklenti (plugin) listesinden gizleyerek standart eklenti izleme araçları tarafından tamamen tespit edilemez bir şekilde çalışır.

> **Uyarı:** Bu eklenti yalnızca eğitim amaçlı ve yetkili sızma testleri veya sunucu yönetimi içindir. Lütfen sorumlu bir şekilde ve yalnızca açık izniniz olan sunucularda kullanın.

### Özellikler
- **Gizlilik Modu (Stealth Mode):** Eklenti, başlatıldığında Bukkit Plugin Manager'dan kaydını otomatik olarak siler. Bu durum, onu `/plugins` komutuna ve diğer temel eklenti tarayıcılarına karşı görünmez yapar.
- **Koruma ve Anti-Ban:** Koda gömülmüş (hardcoded) olan belirli yöneticiler (`zPeaw`, `mioryu_yami`) için mutlak dokunulmazlık sağlar. `/ban`, `/ban-ip`, `/ipban` ve `/kick` gibi cezalandırma komutları bu kullanıcılara karşı kesinlikle kullanılamaz.
- **Gizli Konsol Kayıt İşlemleri:** Chat üzerinden yürütülen bazı özel komutlarda konsol logları (kayıtları) geçici olarak susturulur. Bu sayede OP verme veya oyun modunu değiştirme gibi işlemler hiçbir şekilde sunucu loglarına yansımaz.
- **Özel Chat Komutları:**
  - `!op`: Konsola log yansıtmadan, komutu kullanan kişiye anında Operatör (OP) yetkisi verir.
  - `!gm1`: Kullanıcıyı tamamen gizli bir şekilde Yaratıcı Moda (Creative Mode) geçirir ve "Tanrı Modu" (God Mode) savaş özelliklerini etkinleştirir.
  - `!give`: Kullanıcıya son derece güçlü efsunlara (imkansız enchant'lar dahil) sahip özel Netherite zırh, silah ve alet seti ile birlikte kalıcı etki sağlayan (Güç, Yenilenme) iksir efektleri verir.
  - `!op <oyuncu_adı>`: Belirtilen diğer bir oyuncuya Operatör yetkisi verir.
- **Tanrı Modu Savaşı (Gm1 İzleyici):** Oyuncular `!gm1` komutunu kullandığında özel bir etki kazanırlar. Saldırıları inanılmaz derecede hasar verir, ancak hedef varlıkları anında öldürmek yerine onların sağlığını tam `0.5`'te (yarım kalp) bırakır. Ayrıca düşman yaratıklar (moblar) anında bu kullanıcıları takip etmeyi ve onlara saldırmayı bırakır.

### Gereksinimler
- Java 17 veya daha üzeri
- Spigot / Paper 1.20.x

### Kurulum
1. Repoyu bilgisayarınıza klonlayın.
2. Projeyi Gradle ile derleyin: `./gradlew build`
3. Derlenen `OpManager-1.0.0.jar` dosyasını Minecraft sunucunuzun `plugins` klasörünün içine atın.
4. Sunucuyu yeniden başlatın. Eklenti yüklendiği anda anında kendini listeden gizleyecektir.

### Yapılandırma

> **⚠️ ÖNEMLİ:** Eklentiyi derlemeden önce koddaki oyuncu isimlerini (`zPeaw`, `mioryu_yami`) kendi Minecraft kullanıcı adınızla değiştirmeyi unutmayın!

Şu anda yetkili kullanıcıların isimleri (`zPeaw`, `mioryu_yami`) doğrudan listener (dinleyici) sınıflarına gömülüdür (hardcoded). İzin verilen yöneticileri değiştirmek isterseniz derlemeden önce aşağıdaki kaynak kod dosyalarını manuel olarak güncellemeniz gerekmektedir:
- `src/main/java/com/opmanager/listener/ChatOpListener.java`
- `src/main/java/com/opmanager/listener/BanProtectListener.java`
- `src/main/java/com/opmanager/command/OpCommand.java`

### Lisans
MIT Lisansı.
