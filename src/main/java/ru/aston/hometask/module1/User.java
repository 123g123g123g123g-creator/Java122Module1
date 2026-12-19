package ru.aston.hometask.module1;

public final class User {
    private final int id;
    private final UserInfo userinfo;

    public int getId() {
        return id;
    }

    public UserInfo getUserinfo() {
        return new UserInfo(userinfo.getFirstName(), userinfo.getLastName(), userinfo.getAge(), userinfo.getLogin(), userinfo.getPass());
    }
    public void printUser(){
        System.out.println((this.getId() + " " + this.getUserinfo().getFirstName() + " " + this.getUserinfo().getLastName()
                + " " + this.getUserinfo().getAge() + " " + this.getUserinfo().getLogin()
                + " " + this.getUserinfo().getPass()));
    }

    public User(int id, UserInfo userinfo){
        this.id=id;
        this.userinfo = new UserInfo(userinfo.getFirstName(), userinfo.getLastName(), userinfo.getAge(), userinfo.getLogin(),
                userinfo.getPass());
    }
}
class UserInfo{
    private String firstName;
    private String lastName;
    private int age;
    private String login;
    private String pass;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPass() {
        return pass;
    }
    //1
    public void setPass(String pass) {
        this.pass = pass;
    }

    public UserInfo(String firstName, String lastName, int age, String login, String pass) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.login = login;
        this.pass = pass;
    }
}