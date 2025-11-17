package ucu.edu.ua.apps.task2.mailCode;

import ucu.edu.ua.apps.task2.Client;

public class HappyBirthdayCode implements MailCode {
    @Override
    public String generate(Client client) {
        return "Happy Birthday, %NAME!".replace("%NAME", client.getName());
    }
}
