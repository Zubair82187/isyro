package isyro_backend.otp_service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(name = "app.otp.email.enabled", havingValue = "true")
public class EmailOtpDeliveryService implements OtpDeliveryService {

    private final JavaMailSender mailSender;
    private final String fromAddress;

    public EmailOtpDeliveryService(JavaMailSender mailSender,
                                   @org.springframework.beans.factory.annotation.Value("${app.otp.email.from}") String fromAddress) {
        this.mailSender = mailSender;
        this.fromAddress = fromAddress;
    }

    @Override
    public boolean supports(Channel channel) {
        return channel == Channel.EMAIL;
    }

    @Override
    public void send(String destination, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromAddress);
        message.setTo(destination);
        message.setSubject("Your Isyro verification code");
        message.setText("Your verification code is " + otp + ". It expires in 10 minutes.");
        mailSender.send(message);
    }
}
