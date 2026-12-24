package isyro_backend.otp_service;

public interface OtpDeliveryService {

    boolean supports(Channel channel);

    void send(String destination, String otp);

    enum Channel { EMAIL }
}
