package module1;
public class Main {
    public static void main(String[] args) {
        UserInfo userinfo1 = new UserInfo("Nikita","Bessonov",27,"123","456");
        User user1 = new User(1,userinfo1);
        user1.printUser();
        userinfo1.setAge(28);
        System.out.println("Получаем имя " + userinfo1.getFirstName().toString());
        //userinfo1.getLastName();
        System.out.println("Получаем фамилию " + userinfo1.getLastName().toString());
        userinfo1.setPass("newpass123");
        System.out.println("Новый Пароль " + userinfo1.getPass().toString());
        user1.getUserinfo().setFirstName("Владимир");
        System.out.println("Новое имя " + userinfo1.getFirstName().toString() + " (Не изменилось)");
    }
}
