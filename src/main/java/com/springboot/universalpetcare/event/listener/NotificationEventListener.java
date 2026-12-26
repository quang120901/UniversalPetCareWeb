package com.springboot.universalpetcare.event.listener;

import jakarta.mail.MessagingException;

import java.io.UnsupportedEncodingException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import com.springboot.universalpetcare.email.EmailService;
import com.springboot.universalpetcare.event.AppointmentApprovedEvent;
import com.springboot.universalpetcare.event.AppointmentBookedEvent;
import com.springboot.universalpetcare.event.AppointmentDeclinedEvent;
import com.springboot.universalpetcare.event.RegistrationCompleteEvent;
import com.springboot.universalpetcare.model.Appointment;
import com.springboot.universalpetcare.model.User;
import com.springboot.universalpetcare.service.token.IVerificationTokenService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class NotificationEventListener implements ApplicationListener<ApplicationEvent> {
    private final EmailService emailService;
    private final IVerificationTokenService tokenService;

    @Value("${frontend.base.url}")
    private String frontendBaseUrl;

    @Override
    public void onApplicationEvent(ApplicationEvent event) {
        Object source = event.getSource();

        switch (source.getClass().getSimpleName()) {
            case "RegistrationCompleteEvent":
                if (source instanceof User) {
                    RegistrationCompleteEvent registrationCompleteEvent = (RegistrationCompleteEvent) event;
                    handleSendRegistrationVerificationEmail(registrationCompleteEvent);
                }
                break;

            case "AppointmentBookedEvent":
                if (source instanceof Appointment) {
                    AppointmentBookedEvent appointmentBookedEvent = (AppointmentBookedEvent) event;
                    try {
                        handleAppointmentBookedNotification(appointmentBookedEvent);
                    } catch (MessagingException | UnsupportedEncodingException e) {
                        throw new RuntimeException(e);
                    }
                }
                break;

            case "AppointmentApprovedEvent":
                if (source instanceof Appointment) {
                    AppointmentApprovedEvent appointmentApprovedEvent = (AppointmentApprovedEvent) event;
                    try {
                        handleAppointmentApprovedNotification(appointmentApprovedEvent);
                    } catch (MessagingException | UnsupportedEncodingException e) {
                        throw new RuntimeException(e);
                    }
                }
                break;

            case "AppointmentDeclinedEvent":
                if (source instanceof Appointment) {
                    AppointmentDeclinedEvent AppointmentDeclinedEvent = (AppointmentDeclinedEvent) event;
                    try {
                        handleAppointmentDeclineNotification(AppointmentDeclinedEvent);
                    } catch (MessagingException | UnsupportedEncodingException e) {
                        throw new RuntimeException(e);
                    }
                }
                break;

            default:
                break;
        }
    }

    /* ============== Start user registration email verification ============== */
    private void handleSendRegistrationVerificationEmail(RegistrationCompleteEvent event) {
        User user = event.getUser();
        // Generate a token for the user
        String vToken = UUID.randomUUID().toString();
        // Save the token for the user
        tokenService.saveVerificationTokenForUser(vToken, user);
        // Build the verification url
        String verificationUrl = frontendBaseUrl + "/email-verification?token=" + vToken;
        try {
            sendRegistrationVerificationEmail(user, verificationUrl);
        } catch (MessagingException | UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private void sendRegistrationVerificationEmail(User user, String url)
            throws MessagingException, UnsupportedEncodingException {
        String subject = "Verify Your Email";
        String senderName = "Universal Pet Care";
        String mailContent = "<p> Hi, " + user.getFirstName() + ", </p>" +
                "<p>Thank you for registering with us," +
                "Please, follow the link below to complete your registration.</p>" +
                "<a href=\"" + url + "\">Verify your email</a>" +
                "<p> Thank you <br> Universal Pet Care Email Verification Service";
        emailService.sendEmail(user.getEmail(), subject, senderName, mailContent);
    }
    /* ============== End user registration email verification ============== */

    /* ============== Start user registration email verification ============== */
    private void handleAppointmentBookedNotification(AppointmentBookedEvent event)
            throws MessagingException, UnsupportedEncodingException {
        Appointment appointment = event.getAppointment();
        User veterinary = appointment.getVeterinarian();
        sendAppointmentBookedNotification(veterinary, frontendBaseUrl);
    }

    private void sendAppointmentBookedNotification(User user, String url)
            throws MessagingException, UnsupportedEncodingException {
        String subject = "New Appointment Notification";
        String senderName = "Universal Pet Care";
        String mailContent = "<p> Hi, " + user.getFirstName() + ", </p>" +
                "<p>You have a new appointment schedule:</p>" +
                "<a href=\"" + url + "\">Please, check the clinic portal to view appointment details.</a> <br/>" +
                "<p> Best regards.<br> Universal Pet Care Service";
        emailService.sendEmail(user.getEmail(), subject, senderName, mailContent);
    }
    /* ============== End user registration email verification ============== */

    /* ============== Start Approve Appointment notifications ============== */
    private void handleAppointmentApprovedNotification(AppointmentApprovedEvent event)
            throws MessagingException, UnsupportedEncodingException {
        Appointment appointment = event.getAppointment();
        User patient = appointment.getPatient();
        sendAppointmentApprovedNotification(patient, frontendBaseUrl);
    }

    private void sendAppointmentApprovedNotification(User user, String url)
            throws MessagingException, UnsupportedEncodingException {
        String subject = "Appointment Approved";
        String senderName = "Universal Pet Care Notification Service";
        String mailContent = "<p> Hi, " + user.getFirstName() + "</p>" +
                "<p>Your appointment has been approved:</p>" +
                "<a href=\"" + url + "\">Please, check the clinic portal to view appointment details " +
                "and veterinarian information.</a> <br/>" +
                "<p> Best Regards.<br> Universal Pet Care";
        emailService.sendEmail(user.getEmail(), subject, senderName, mailContent);
    }
    /* ============== End Approve Appointment notifications ============== */

    /* ============== Start Decline Appointment notifications ============== */
    private void handleAppointmentDeclineNotification(AppointmentDeclinedEvent event)
            throws MessagingException, UnsupportedEncodingException {
        Appointment appointment = event.getAppointment();
        User patient = appointment.getPatient();
        sendAppointmentDeclineNotification(patient, frontendBaseUrl);
    }

    private void sendAppointmentDeclineNotification(User user, String url)
            throws MessagingException, UnsupportedEncodingException {
        String subject = "Appointment Not Approved";
        String senderName = "Universal Pet Care Notification Service";
        String mailContent = "<p> Hi, " + user.getFirstName() + "</p>" +
                "<p>We are sorry, your appointment was not approved at this time,<br/> " +
                "Please, kindly make a reschedule for another date. Thanks</p>" +
                "<a href=\"" + url + "\">Please, check the clinic portal to view appointment details.</a> <br/>" +
                "<p> Best Regards.<br> Universal Pet Care";
        emailService.sendEmail(user.getEmail(), subject, senderName, mailContent);
    }
    /* ============== End Decline Appointment notifications ============== */

}
