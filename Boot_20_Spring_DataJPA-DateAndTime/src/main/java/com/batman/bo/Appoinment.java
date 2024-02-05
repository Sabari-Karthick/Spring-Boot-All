package com.batman.bo;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Appoinment implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer appoinmentID;
	@Column(name = "adt")
	private LocalDateTime appointmentTime;
	@Column(name = "acd")
	private LocalDate appointmentCancellationDate;
	@Column(name = "aet")
	private LocalTime appointmentExpiryTime;
	@Override
	public String toString() {
		return "Appoinment [appoinmentID=" + appoinmentID + ", appointmentTime=" + appointmentTime
				+ ", appointmentCancellationDate=" + appointmentCancellationDate + ", appointmentExpiryTime="
				+ appointmentExpiryTime + "]";
	}
	public Integer getAppoinmentID() {
		return appoinmentID;
	}
	public void setAppoinmentID(Integer appoinmentID) {
		this.appoinmentID = appoinmentID;
	}
	public LocalDateTime getAppointmentTime() {
		return appointmentTime;
	}
	public void setAppointmentTime(LocalDateTime appointmentTime) {
		this.appointmentTime = appointmentTime;
	}
	public LocalDate getAppointmentCancellationDate() {
		return appointmentCancellationDate;
	}
	public void setAppointmentCancellationDate(LocalDate appointmentCancellationDate) {
		this.appointmentCancellationDate = appointmentCancellationDate;
	}
	public LocalTime getAppointmentExpiryTime() {
		return appointmentExpiryTime;
	}
	public void setAppointmentExpiryTime(LocalTime appointmentExpiryTime) {
		this.appointmentExpiryTime = appointmentExpiryTime;
	}
	public Appoinment(LocalDateTime appointmentTime, LocalDate appointmentCancellationDate,
			LocalTime appointmentExpiryTime) {
		this.appointmentTime = appointmentTime;
		this.appointmentCancellationDate = appointmentCancellationDate;
		this.appointmentExpiryTime = appointmentExpiryTime;
	}
	public Appoinment() {
	}
	

}
