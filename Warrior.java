//CONCRETE CLASSES
class Warrior extends Karakter {
    public Warrior(String nama, int hp, int baseDamage) {
        super(nama, hp, baseDamage);
    }

    @Override
    public void serang(Karakter target) {
        System.out.println(nama + " menebas " + target.nama + " dengan pedang berat!");
        target.terimaDamage(baseDamage);
    }
}

class Mage extends Karakter implements SeranganArea {
    public Mage(String nama, int hp, int baseDamage) {
        super(nama, hp, baseDamage);
    }

    @Override
    public void serang(Karakter target) {
        System.out.println(nama + " menembakkan Fireball ke " + target.nama + "!");
        target.terimaDamage(baseDamage);
    }

    @Override
    public void serangAoE(Karakter[] daftarMusuh) {
        System.out.println(nama + " merapal Meteor Storm (Serangan Area)!");
        int aoeDamage = (int) (baseDamage * 0.7);
        for (Karakter musuh : daftarMusuh) {
            musuh.terimaDamage(aoeDamage);
        }
    }
}

class Paladin extends Karakter implements Penyembuh, SeranganArea {
    public Paladin(String nama, int hp, int baseDamage) {
        super(nama, hp, baseDamage);
    }

    @Override
    public void serang(Karakter target) {
        System.out.println(nama + " menghantam " + target.nama + " dengan palu suci!");
        target.terimaDamage(baseDamage);
    }

    @Override
    public void serangAoE(Karakter[] daftarMusuh) {
        System.out.println(nama + " melepaskan gelombang cahaya suci (Area)!");
        for (Karakter musuh : daftarMusuh) {
            musuh.terimaDamage(15);
        }
    }

    @Override
    public void sembuhkan(Karakter target) {
        System.out.println(nama + " menggunakan Holy Light pada " + target.nama + "!");
        target.terimaHeal(25);
    }
}