package in.Newgen.LA_Students_Mgmt_Appli.Service;

import jakarta.mail.internet.MimeMessage;
import org.apache.logging.log4j.message.SimpleMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;

@Service  //This class is creating for the mail send
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String subject, String body, String to){  //This class is for the simple plane mail
        try {
            SimpleMailMessage msg =new SimpleMailMessage();
            msg.setSubject(subject);
            msg.setText(body);
            msg.setTo(to);

            mailSender.send(msg);

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void sendEmail1(String subject, String body, String to){         //This class is for the mimemessage wihch consoists link or the attachmend
        try {
          MimeMessage mimeMessage= mailSender.createMimeMessage();
          MimeMessageHelper helper=new MimeMessageHelper(mimeMessage,true); //Mimemessage needs two para to send any file
            helper.setSubject(subject);
            helper.setText(body,true); //Here true is for if your body has some html tags then it will work that tags
            helper.setTo(to);
            helper.addAttachment("Notes",new File("G:\\From_RohitC\\SQL case statement questions.pdf")); //Local machine attachment link
            mailSender.send(mimeMessage);

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
