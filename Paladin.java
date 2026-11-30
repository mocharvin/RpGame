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