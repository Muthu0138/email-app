public class email_acc {

    String firstname;
    String lastname;
    String department;
    String email;

    email_acc(String firstname, String lastname, String department) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.department = department;
        this.email= firstname + "." + lastname + "@" + department + ".company.com";
    }

    String getmail(){
        return email;
    }

    void password_generation() {
                
    }

}
