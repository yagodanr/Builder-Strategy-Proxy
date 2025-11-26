package ucu.edu.ua.apps.task2;

import lombok.AllArgsConstructor;
import ucu.edu.ua.apps.task2.mailCode.MailCode;

@AllArgsConstructor
public class MailInfo {
    public Client client;
    private MailCode mailCode;


    public String generate() {
        return mailCode.generate(client);
    }

}
