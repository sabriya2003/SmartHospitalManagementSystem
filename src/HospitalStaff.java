abstract class HospitalStaff extends MedicalService {
    protected int staffId;
    protected String name;
    protected String shift;

    public HospitalStaff(int staffId, String name, String shift) {
        this.staffId = staffId;
        this.name = name;
        this.shift = shift;
    }
}