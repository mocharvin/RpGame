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