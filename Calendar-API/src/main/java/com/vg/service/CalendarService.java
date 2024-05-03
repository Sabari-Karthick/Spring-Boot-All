package com.vg.service;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.CalendarScopes;
import com.google.api.services.calendar.model.ConferenceData;
import com.google.api.services.calendar.model.ConferenceSolutionKey;
import com.google.api.services.calendar.model.CreateConferenceRequest;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.EventAttendee;
import com.google.api.services.calendar.model.EventDateTime;

import biweekly.Biweekly;
import biweekly.ICalendar;
import biweekly.component.VEvent;
import biweekly.property.Method;
import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.mail.Address;
import jakarta.mail.BodyPart;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.util.ByteArrayDataSource;

@Component
public class CalendarService implements ApplicationRunner {

	@Autowired
	private JavaMailSender javaMailSender;

	@Value("${spring.mail.username}")
	private String fromEmail;

	private Calendar service;

	public CalendarService() throws IOException, GeneralSecurityException {
		service = initializeCalendarService();
	}

	private Calendar initializeCalendarService() throws IOException, GeneralSecurityException {
		// Load client secrets from a file (e.g., credentials.json)
		GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(JacksonFactory.getDefaultInstance(),
				new FileReader("src/main/resources/credentials.json"));

		// Set up authorization code flow
		GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(
				GoogleNetHttpTransport.newTrustedTransport(), JacksonFactory.getDefaultInstance(), clientSecrets,
				Collections.singleton(CalendarScopes.CALENDAR))
				.setDataStoreFactory(new FileDataStoreFactory(new File("tokens"))).build();
		Credential credential = new AuthorizationCodeInstalledApp(flow,
				new LocalServerReceiver.Builder().setPort(8888).build()).authorize("user");

		// Initialize the Calendar service
		return new Calendar.Builder(GoogleNetHttpTransport.newTrustedTransport(), JacksonFactory.getDefaultInstance(),
				credential).setApplicationName("ARP").build();
	}

	private Event createEventWithMeetLinkAndSendInvitation(String summary, String description, String[] attendees)
			throws IOException, MessagingException {
		Event event = new Event().setSummary(summary).setDescription(description)
				.setAttendees(createAttendeesList(attendees));
		
		Date startDate = new Date();
		
		Date endDate = new Date(startDate.getTime() + 4800000);
		
		EventDateTime startDateTime = new EventDateTime().setDateTime(new DateTime(startDate));
		event.setStart(startDateTime);

		EventDateTime endDateTime = new EventDateTime().setDateTime(new DateTime(endDate));
		event.setEnd(endDateTime);
		
		
		// Enable Google Meet for the event
		ConferenceSolutionKey solutionKey = new ConferenceSolutionKey().setType("hangoutsMeet");
		CreateConferenceRequest conferenceRequest = new CreateConferenceRequest().setRequestId("meet")
				.setConferenceSolutionKey(solutionKey);
		ConferenceData conferenceData = new ConferenceData().setCreateRequest(conferenceRequest);
		event.setConferenceData(conferenceData);
		// Insert the event into the calendar
		event = service.events().insert("primary", event).setConferenceDataVersion(1).execute();
		
		// Retrieve the Google Meet link associated with the event
		String hangoutLink = event.getHangoutLink();
		if (hangoutLink == null) {
			throw new RuntimeException("Meet Link Not Generated !!");
		}
		
		return event;
	}

	private List<EventAttendee> createAttendeesList(String[] attendees) {
		return Arrays.stream(attendees).map(email -> new EventAttendee().setEmail(email)).collect(Collectors.toList());
	}

	private void sendEmailInvitation(String subject, String description, String[] attendees)
			throws MessagingException, IOException {

		MimeMessage mimeMessage = javaMailSender.createMimeMessage();
		mimeMessage.setRecipients(Message.RecipientType.TO, getToAddress(createAttendeesList(attendees)));
		mimeMessage.setSubject(subject);
		MimeMultipart mimeMultipart = new MimeMultipart("mixed");

		mimeMultipart.addBodyPart(getAttachmentMimeBodyPart());
		Event invitation = createEventWithMeetLinkAndSendInvitation(subject, description, attendees);
		mimeMultipart.addBodyPart(createCalenderMimeBody(invitation));
		mimeMultipart.addBodyPart(getMeetLinkMimeBodyPart(invitation));
		mimeMessage.setContent(mimeMultipart);
		javaMailSender.send(mimeMessage);
//		String senderEmail = "batmanjokerjl@gmail.com";
//		String senderPassword = "otvslbztccgvaibm";
//
//		Properties props = new Properties();
//		props.put("mail.smtp.auth", "true");
//		props.put("mail.smtp.starttls.enable", "true");
//		props.put("mail.smtp.host", "smtp.gmail.com");
//		props.put("mail.smtp.port", "587");
//
//		Session session = Session.getInstance(props, new Authenticator() {
//			@Override
//			protected PasswordAuthentication getPasswordAuthentication() {
//				return new PasswordAuthentication(senderEmail, senderPassword);
//			}
//		});
//
//		try {
//			// Create a message
//			Message message = new MimeMessage(session);
//			message.setFrom(new InternetAddress(senderEmail));
//			message.setSubject(subject);
//			message.setText(description + "\n\nGoogle Meet Link: " + meetLink);
//
//			for (String attendee : attendees) {
//				message.addRecipient(Message.RecipientType.TO, new InternetAddress(attendee));
//			}
//
//			Transport.send(message);
//			System.out.println("Email invitation sent successfully.");
//		} catch (MessagingException e) {
//			e.printStackTrace();
//		}

	}

	private MimeBodyPart getAttachmentMimeBodyPart() throws IOException, MessagingException {
		File file = new File("src/main/resources/rs.rtf");
		MimeBodyPart attachmentMineBodyPart = new MimeBodyPart();
		attachmentMineBodyPart.attachFile(file);
		return attachmentMineBodyPart;
	}

	private Address[] getToAddress(List<EventAttendee> attendees) {
		return attendees.stream().map(attendee -> {
			Address address = null;
			try {
				address = new InternetAddress(attendee.getEmail());
			} catch (AddressException e) {
				e.printStackTrace();
			}
			return address;
		}).collect(Collectors.toList()).toArray(new InternetAddress[0]);
	}

	private BodyPart createCalenderMimeBody(Event event) throws IOException, MessagingException {
		MimeBodyPart calenderBody = new MimeBodyPart();

		final DataSource source = new ByteArrayDataSource(createCal(event), "text/calender; charset=UTF-8");
		calenderBody.setDataHandler(new DataHandler(source));
		calenderBody.setHeader("Content-Type", "text/calendar; charset=UTF-8; method=REQUEST");

		return calenderBody;
	}

	private BodyPart getMeetLinkMimeBodyPart(Event event) throws MessagingException {
		MimeBodyPart linkMimeBodyPart = new MimeBodyPart();
		linkMimeBodyPart.setText("Please Click the Following Link to join the meet " + event.getHangoutLink());
		return linkMimeBodyPart;
	}

	private String createCal(Event event) {

		ICalendar ical = new ICalendar();
		ical.addProperty(new Method(Method.REQUEST));
		VEvent vevent = new VEvent();
		vevent.setSummary(event.getSummary());
		vevent.setDescription(event.getDescription());
		vevent.setDateStart(getDate(LocalDateTime.parse(event.getStart().getDateTime().toString(),
				DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSXXX"))));
		vevent.setDateEnd(getDate(LocalDateTime.parse(event.getEnd().getDateTime().toString(),
				DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSXXX"))));

		ical.addEvent(vevent);
		String calendarEvent = Biweekly.write(ical).go();
		return calendarEvent;
	}

	private Date getDate(LocalDateTime eventDateTime) {
		Instant instant = eventDateTime.atZone(ZoneId.systemDefault()).toInstant();
		return Date.from(instant);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		sendEmailInvitation("Interview Schedule", "Schedule",
				new String[] { "sabariks2003@gmail.com", "sabariks2063@gmail.com" });
	}
}
