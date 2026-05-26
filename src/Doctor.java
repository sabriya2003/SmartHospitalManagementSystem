class Doctor extends HospitalStaff {
    private String specialization;
    private Patient patient;

    public Doctor(int id, String name, String shift, String specialization) {
        super(id, name, shift);
        this.specialization = specialization;
    }

    @Override
    void assignPatient(Patient patient) {
        this.patient = patient;
    }

    @Override
    void performDuty() {
        System.out.println("Doctor is diagnosing patient.");
    }

    @Override
    String generateReport() {
        return "DOCTOR REPORT\n" +
                "Name: " + name +
                "\nSpecialization: " + specialization +
                "\nPatient: " + patient.getName() +
                "\nDiagnosis: " + patient.getDiagnosis();
    }
}