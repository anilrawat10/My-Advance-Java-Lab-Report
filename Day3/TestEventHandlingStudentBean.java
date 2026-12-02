package Day3;

public class TestEventHandlingStudentBean {
    public static void main(String[] args) {
        EventHandlingStudentBean bean = new EventHandlingStudentBean();
        bean.setName("Anil Rawat");
        System.out.println("Name: " + bean.getName());

        bean.setName("Hackrer Anil");
        System.out.println("Updated Name: " + bean.getName());
    }
    
}
