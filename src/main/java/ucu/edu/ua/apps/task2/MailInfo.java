package ucu.edu.ua.apps.task2;

import ucu.edu.ua.apps.task2.mailCode.MailCode;

public class MailInfo {
    public Client client;
    private MailCode mailCode;


    public String generate() {
        return mailCode.generate(client);
    }

}
