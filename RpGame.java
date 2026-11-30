// INTERFACE
interface Penyembuh {
    void sembuhkan(Karakter target);
}

interface SeranganArea {
    void serangAoE(Karakter[] daftarMusuh);
}

public class RpGame {
    public static void main(String[] args) {
        Warrior arthur = new Warrior("Arthur", 150, 30);
        Mage merlin = new Mage("Merlin", 100, 40);
        Paladin uther = new Paladin("Uther", 140, 20);

        System.out.println("=== STATUS AWAL ===");
        arthur.tampilkanStatus();
        merlin.tampilkanStatus();
        uther.tampilkanStatus();

        System.out.println("\n=== GILIRAN BERTARUNG ===");
        // Serangan biasa (Abstract method)
        arthur.serang(merlin);

        // Serangan area (Interface SeranganArea)
        Karakter[] targetAoE = {arthur, uther};
        merlin.serangAoE(targetAoE);

        // Penyembuhan (Interface Penyembuh)
        uther.sembuhkan(arthur);

        System.out.println("\n=== STATUS AKHIR ===");
        arthur.tampilkanStatus();
        merlin.tampilkanStatus();
        uther.tampilkanStatus();
    }
}