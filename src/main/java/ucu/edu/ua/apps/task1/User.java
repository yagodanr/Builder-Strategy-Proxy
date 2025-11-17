package ucu.edu.ua.apps.task1;

import java.util.List;

import lombok.Singular;
import lombok.ToString;
import lombok.experimental.SuperBuilder;


@SuperBuilder
@ToString(callSuper = true)
public class User extends Human {
    String username;
    @Singular
    List<Integer> marks;
}