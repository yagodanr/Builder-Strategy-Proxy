package ucu.edu.ua.apps.task2;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

public class MailBox {
    @Getter
    private List<MailInfo> infos = new ArrayList<>();
    private MailSender mailSender;


    public MailBox addMailInfo(MailInfo mailInfo) {
        infos.add(mailInfo);
        return this;
    }

    public void sendAll() {
        for (MailInfo mailInfo : infos) {
            mailSender.sendMail(mailInfo);
        }
    }


}
