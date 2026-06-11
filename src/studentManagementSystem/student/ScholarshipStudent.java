
package studentManagementSystem.student;

public class ScholarshipStudent extends Student {
    private Integer scholarshipAmount;

    public ScholarshipStudent(Integer id, String name, Integer scholarshipAmount) throws IllegalArgumentException {
        this.id = id;
        this.name = name;
        this.scholarshipAmount = scholarshipAmount;
        if(scholarshipAmount > 5000) {
            throw new IllegalArgumentException("Scholarship amount cannot exceed the total fee of 5000.");
        }
    }

    @Override
    protected Integer calculateFee() {
        return 5000 - scholarshipAmount;
    }
    
}
