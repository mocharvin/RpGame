// ABSTRACT CLASS
abstract class Karakter {
    protected String nama;
    protected int hp;
    protected int baseDamage;

    public Karakter(String nama, int hp, int baseDamage) {
        this.nama = nama;
        this.hp = hp;
        this.baseDamage = baseDamage;
    }

    public void terimaDamage(int damage) {
        this.hp = Math.max(0, this.hp - damage);
        System.out.println("  -> " + nama + " terkena " + damage + " damage! (Sisa HP: " + hp + ")");
    }

    public void terimaHeal(int jumlahHeal) {
        this.hp += jumlahHeal;
        System.out.println("  -> " + nama + " dipulihkan +" + jumlahHeal + " HP! (HP sekarang: " + hp + ")");
    }

    public void tampilkanStatus() {
        System.out.println("[" + this.getClass().getSimpleName() + "] " + nama + " | HP: " + hp);
    }

    // Method abstrak: tiap job wajib punya gaya serangan sendiri
    public abstract void serang(Karakter target);
}