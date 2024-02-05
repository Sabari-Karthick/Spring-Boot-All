package com.batman.notes;
/**
 * @author _karthick
 *
 *1. Add the following dependancies
<dependency>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-mail</artifactId>
</dependency>
2. Required Bean JavaMailSender will be autoconfigured
3. Create a Service class
public interface IPurchaseOrder {
public String purchase(String[] items,double [] prices,String[] toEmails)
throws Exception;
}
@Service("service")
public class PurchaseOrderImpl implements IPurchaseOrder {
@Autowired
private JavaMailSender sender;

@Value("${spring.mail.username}")
private String fromEmail;
@Override
public String purchase(String[] items, double[] prices, String[] toEmails)
throws Exception {

double amt = 0.0;
for (double price : prices) {
amt = amt + price;
}
String msg = Arrays.toString(items) + "with price :: " +

Arrays.toString(prices)

+ " are purchase with billamout :: " + amt;

String status = sendMail(msg, toEmails);
return msg + "---> " + status;
}
private String sendMail(String msg, String[] toEmails) throws Exception {
System.out.println("Sender implementation class is :: " +

sender.getClass().getName());

MimeMessage message = sender.createMimeMessage();
MimeMessageHelper helper = new MimeMessageHelper(message, true);
helper.setFrom(fromEmail);
helper.setCc(toEmails);
helper.setSubject("Open it to konw it");
helper.setSentDate(new Date());
helper.setText(msg);
helper.addAttachment("ineuron.jpg", new

ClassPathResource("ineuron.jpg"));
sender.send(message);
return "mail-sent";
}
}
4. Set up application.properties
#Properties to tell the mail protocol vendor
spring.mail.host=smtp.gmail.com
spring.mail.port=587
#Actual username,password of sender
spring.mail.username=setusername
spring.mail.password=setpassword
#Property to trigger smtp
spring.mail.properties.mail.smtp.auth=false
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.starttls.required = true
5. Build main app and run the application

@SpringBootApplication
public class SpringBootMailAppApplication {
public static void main(String[] args) {
ApplicationContext context =

SpringApplication.run(SpringBootMailAppApplication.class, args);

IPurchaseOrder order = context.getBean(IPurchaseOrder.class);
try {
String msg = order.purchase(new String[] { "Fossil-Chronography",

"USPOLO-Tshirt", "LouisPhilippe-Shoes" },

new double[] { 12000.0, 5000.0, 6000.0 }, new

String[] { "attrayaghoshdas@gmail.com",

"nithinvanga01@gmail.com",

"nilesh7345kaka@gmail.com" });

System.out.println(msg);
} catch (Exception e) {
e.printStackTrace();
}
((ConfigurableApplicationContext) context).close();
}
}
Note: Before running app
a. login to sender email account(like gmail login),go to account letter/image
b. go to manage settings -> security -> change less secure apps access to ON
 *
 *
 *Sending Email using Spring Boot
===============================
Steps to develop Spring boot application to send Email
1. Create spring boot application with below dependancies

a. spring-boot-starter-web
b. spring-boot-starter-mail

2. Configure below properties
server.port
smtp properties

note: Here we are using gmail SMTP properties for practise purpose,In company they
will share SMTP properites for use.
3. Enable Less Secure Apps for the mail which is configure in SMTP properties for
Authentication.

1. Enable 2 step verification
2. Open 2 step verification page, go to the bottom and Click on

App passwords.

3. Generate app password with type as ‘Others’(copy the password

and keep in applicatin.properties)
4. Create EmailService Class with the required methods to send mail(we will use
Spring Provided JavaMailSender to send emails)
5. Create RestController method to accept the request(This method will call
EmailService class method to send mail)
6. Run boot application and Test it.
application.properties
======================
#Properties to tell the mail protocol vendor
spring.mail.host=smtp.gmail.com
spring.mail.port=587
#Actual username,password of sender
spring.mail.username=username
spring.mail.password=(password generated)
#Property to trigger smtp
spring.mail.properties.mail.smtp.auth=false
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.starttls.required = true
 *
 *
 *
 *
 */
public class Spring_Boot_Mail {

}
