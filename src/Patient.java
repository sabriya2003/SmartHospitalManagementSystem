class Patient {
    private String name;
    private int age;
    private String diagnosis;
    private String medicationHistory;

    public Patient(String name, int age, String diagnosis, String medicationHistory) {
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
        this.medicationHistory = medicationHistory;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDiagnosis() { return diagnosis; }
    public String getMedicationHistory() { return medicationHistory; }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
}