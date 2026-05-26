class Pharmacist extends HospitalStaff {
    private String section;
    private Patient patient;

    public Pharmacist(int id, String name, String shift, String section) {
        super(id, name, shift);
        this.section = section;
    }

    @Override
    void assignPatient(Patient patient) {
        this.patient = patient;
    }

    @Override
    void performDuty() {
        System.out.println("Pharmacist is preparing medicines.");
    }

    @Override
    String generateReport() {
        return "PHARMACIST REPORT\n" +
                "Name: " + name +
                "\nSection: " + section +
                "\nPatient: " + patient.getName() +
                "\nStatus: Medicines dispensed successfully";
    }
}