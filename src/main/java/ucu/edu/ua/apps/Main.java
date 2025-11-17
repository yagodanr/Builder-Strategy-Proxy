package ucu.edu.ua.apps;

import java.util.List;

import ucu.edu.ua.apps.task1.User;
import ucu.edu.ua.apps.task3.MyImage;
import ucu.edu.ua.apps.task3.RealImage;

public class Main {
    public static void main(String[] args) {
        User user = User.builder().name("Oles").age(34)
                    .marks(List.of(13, 12, 12))
                    .mark(15)
                    .mark(60)
                    .username("man")
                    .build();
        System.out.println(user);


        MyImage img = new RealImage("/home/yagodanr/Pictures/_DSC0247.jpg");
        img.display();
    }
}