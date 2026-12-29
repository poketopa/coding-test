public class Main {
    public static void main(String[] args) {
        String fmt = "%-15s%-15s%-11s%-10s%n";
        System.out.printf(fmt, "SHI\u0050 NAME", "\u0043LASS", "DE\u0050LOYMENT", "IN SERVI\u0043E");
        System.out.printf(fmt, "N2 Bomber", "Heavy Fighter", "Limited", "21");
        System.out.printf(fmt, "J-Type 327", "Light \u0043ombat", "Unlimited", "1");
        System.out.printf(fmt, "NX \u0043ruiser", "Medium Fighter", "Limited", "18");
        System.out.printf(fmt, "N1 Starfighter", "Medium Fighter", "Unlimited", "25");
        System.out.printf(fmt, "Royal \u0043ruiser", "Light \u0043ombat", "Limited", "4");
    }
}