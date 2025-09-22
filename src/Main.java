
public class Main {
    public static void main(String[] args) {
        //task 1
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = " Ivanov Ivan Ivanovich";
        System.out.println("Ф.И.О. сотрудника - " + fullName);
        System.out.println("Имя сотрудника - "+ firstName);
        System.out.println("Фамилия сотрудника - "+ lastName);
        System.out.println("Отчество сотрудника - "+ middleName);
        System.out.println();
        //task 2
        String allToUpperName = fullName.toUpperCase();
        System.out.println("Данные Ф.И.О. сорудника для заполнения отчета - " + allToUpperName);

        // task 3
        fullName = "Иванов Семён Семёнович";
        String fullNewName = fullName.replace('ё', 'е').replace('Ё', 'Е');
        System.out.println("Данные Ф.И.О. сотрудника - "+ fullNewName);
    }

}
