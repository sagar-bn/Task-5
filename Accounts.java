public class Accounts {
    private int AccountNo;
    private String Name;
    private int Balance;
    private int Age;
    private String Gender;
    private String Address;
    private String Email;
    private String Mobile;
    private int pin;

    public Accounts(int accountNo, String name, int age, int balance,
                    String gender, String address, String email, String mobile, int pin) {
        AccountNo = accountNo;
        Name = name;
        Age = age;
        Balance = balance;
        Gender = gender;
        Address = address;
        Email = email;
        Mobile = mobile;
        this.pin = pin;
    }

    public Accounts() {
    }

    public int getAccountNo() {
        return AccountNo;
    }

    public void setAccountNo(int accountNo) {
        AccountNo = accountNo;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getBalance() {
        return Balance;
    }

    public void setBalance(int balance) {
        Balance = balance;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int age) {
        Age = age;
    }

    public String getGender() {
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getMobile() {
        return Mobile;
    }

    public void setMobile(String mobile) {
        Mobile = mobile;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    @Override
    public String toString() {
        return "Accounts{" +
                "AccountNo=" + AccountNo +
                ", Name='" + Name + '\'' +
                ", Balance=" + Balance +
                ", Age=" + Age +
                ", Gender='" + Gender + '\'' +
                ", Address='" + Address + '\'' +
                ", Email='" + Email + '\'' +
                ", Mobile='" + Mobile + '\'' +
                '}';
    }
}

