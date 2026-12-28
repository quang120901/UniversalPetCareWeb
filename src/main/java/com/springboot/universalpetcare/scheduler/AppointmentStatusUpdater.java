package com.springboot.universalpetcare.scheduler;

import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.springboot.universalpetcare.service.appointment.IAppointmentService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AppointmentStatusUpdater {
    private final IAppointmentService appointmentService;

    @Scheduled(cron = "0 0/5 * 1/1 * ?")
    public void automateAppointmentStatusUpdate() {
        List<Long> appointmentIds = appointmentService.getAppointmentIds();
        for(Long appointmentId : appointmentIds) {
            appointmentService.setAppointmentStatus(appointmentId);
        }
    }
}
