public class Main {
    public static void main(String[] args) {

        Patient p1 = new Patient("Rahim", 45, "Diabetes", "Metformin, Insulin");

        Doctor d1 = new Doctor(101, "Dr. Hasan", "Day", "Cardiology");
        Nurse n1 = new Nurse(201, "Nurse Ayesha", "Night", 3);
        Pharmacist ph1 = new Pharmacist(301, "Pharmacist Karim", "Day", "Section A");

        d1.assignPatient(p1);
        n1.assignPatient(p1);
        ph1.assignPatient(p1);

        d1.performDuty();
        n1.performDuty();
        ph1.performDuty();

        System.out.println("\n======================\n");

        System.out.println(d1.generateReport());
        System.out.println("\n----------------------\n");
        System.out.println(n1.generateReport());
        System.out.println("\n----------------------\n");
        System.out.println(ph1.generateReport());
    }
}