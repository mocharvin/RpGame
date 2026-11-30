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