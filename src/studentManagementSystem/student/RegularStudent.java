package studentManagementSystem.student;

public class RegularStudent extends Student {
    private static final Integer FEE = 5000;

    public RegularStudent(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    protected Integer calculateFee() {
        return FEE;
    }
    
}
