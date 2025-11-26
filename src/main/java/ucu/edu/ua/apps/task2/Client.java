package ucu.edu.ua.apps.task2;

import lombok.Getter;

public class Client {
    private static int counterId = 0;
    private int id;
    @Getter
    private String name;
    private int age;
    private Gender sex;
    private String email;
    public Client(String name, int age, Gender sex, String email) {
        this.id = counterId++;
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.email = email;
    }


}
