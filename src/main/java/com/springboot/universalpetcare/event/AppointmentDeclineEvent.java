package com.springboot.universalpetcare.event;

import org.springframework.context.ApplicationEvent;

import com.springboot.universalpetcare.model.Appointment;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppointmentDeclineEvent extends ApplicationEvent{
    private final Appointment appointment;

    public AppointmentDeclineEvent(Appointment appointment) {
        super(appointment);
        this.appointment = appointment;
    }
}
