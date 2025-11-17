package ucu.edu.ua.apps.task2.mailCode;

import ucu.edu.ua.apps.task2.Client;

public class MerryChristmasCode implements MailCode {
    @Override
    public String generate(Client client) {
        return "Merry Christmas , %NAME!".replace("%NAME", client.getName());
    }
}
