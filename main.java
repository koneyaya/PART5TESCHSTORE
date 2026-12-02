 package techstore;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Systèmes d'exploitation ===");
        for (SystemeExploitation se : SystemeExploitation.values()) {
            System.out.println(se);
        }

        OrdinateurDeBureau pcBureau = new OrdinateurDeBureau(
                1, "PC Fixe Pro", "REF-PC-01", 1800.0,
                24.0, "Intel i7", 16L, SystemeExploitation.Windows,
                1000L, "RTX 3060", "650W Bronze"
        );

        OrdinateurPortable pcPortable = new OrdinateurPortable(
                2, "Ultrabook Dev", "REF-LAP-02", 2400.0,
                15.6, "AMD Ryzen 7", 16L, SystemeExploitation.Ubuntu,
                512L, "Radeon Graphics", 56000L
        );

        Mobile smartphone = new Mobile(
                3, "Galaxy S24", "REF-MOB-03", 1450.0,
                6.2, "Snapdragon 8", 8L, SystemeExploitation.Android,
                50.0, 12.0, 2, 4000L
        );

        ComposantStockage ssd = new ComposantStockage(
                4, "SSD NVMe", "REF-STO-04", 190.0, 1000
        );

        Peripheriques souris = new Peripheriques(
                5, "Souris Sans Fil", "REF-PER-05", 65.0,
                "Bluetooth", "USB-C"
        );

        System.out.println("\n=== Articles & Garanties ===");
        System.out.println(pcBureau + " -> Garantie : " + pcBureau.garantirAppareil() + " an(s)");
        System.out.println(pcPortable + " -> Garantie : " + pcPortable.garantirAppareil() + " an(s)");
        System.out.println(smartphone + " -> Garantie : " + smartphone.garantirAppareil() + " an(s)");
        System.out.println(ssd + " -> Garantie : " + ssd.garantirAppareil() + " an(s)");
        System.out.println(souris);
    }
}