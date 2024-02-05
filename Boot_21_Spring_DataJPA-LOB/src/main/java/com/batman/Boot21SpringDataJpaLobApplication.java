package com.batman;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
//import java.time.LocalDate;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.bo.MarriageSeeker;
import com.batman.service.IMatrimonyServiceMgmt;

@SpringBootApplication
public class Boot21SpringDataJpaLobApplication {

	public static void main(String[] args) throws IOException {
		ApplicationContext context = SpringApplication.run(Boot21SpringDataJpaLobApplication.class, args);
		IMatrimonyServiceMgmt bean = context.getBean(IMatrimonyServiceMgmt.class);
		
		String photPath = "C:\\Users\\karthick\\OneDrive\\Pictures\\f0cea2afc42ab037cb3823e4ee644268.jpg";
		FileInputStream fileInputStream = new FileInputStream(photPath);
		byte[] photo = new byte[fileInputStream.available()];
		fileInputStream.read(photo);
		
		String filePath="D:\\Skills\\Docs\\Sabari Karthick Resume.pdf";
		File file = new File(filePath);
		FileReader fileReader = new FileReader(file);
		char[] bioData = new char[(int) file.length()];
		fileReader.read(bioData);
	//	MarriageSeeker marriageSeeker = new MarriageSeeker("Zack", photo, LocalDate.of(2003, 6, 20),bioData, true);
	//	System.out.println(bean.registerUser(marriageSeeker));
		System.out.println("*******************************************************************");
		Optional<MarriageSeeker> seekerById = bean.searchSeekerById(1L);
		if(seekerById.isPresent()) {
			MarriageSeeker seeker = seekerById.get();
			System.out.println(seeker.getId()+" "+seeker.getName()+" "+seeker.getDob()+" "+" "+seeker.getIndian());
			FileOutputStream fos = new FileOutputStream("profile.jpeg");
			fos.write(seeker.getPhoto());
			fos.flush();
			
			FileWriter fileWriter = new FileWriter("resume.txt");
			fileWriter.write(seeker.getBioData());
			fileWriter.flush();
			
			fos.close();
			fileWriter.close();
			System.out.println("RETRIEVED !!");
		}else {
			System.out.println("RECORD NOT FOUND!!");
		}
		
		
		fileInputStream.close();
		fileReader.close();
		((ConfigurableApplicationContext) context).close();
	}

}
