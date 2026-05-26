class Nurse extends HospitalStaff {
    private int wardNumber;
    private Patient patient;

    public Nurse(int id, String name, String shift, int wardNumber) {
        super(id, name, shift);
        this.wardNumber = wardNumber;
    }

    @Override
    void assignPatient(Patient patient) {
        this.patient = patient;
    }

    @Override
    void performDuty() {
        System.out.println("Nurse is caring for patient.");
    }

    @Override
    String generateReport() {
        return "NURSE REPORT\n" +
                "Name: " + name +
                "\nWard: " + wardNumber +
                "\nPatient: " + patient.getName() +
                "\nMedication History: " + patient.getMedicationHistory();
    }
}