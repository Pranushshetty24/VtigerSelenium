package section3;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Writingdatatoproperies {
	public void writedatatopropeties(String key,String value,String comment) throws IOException {
		FileInputStream fis =new FileInputStream("C:\\\\Users\\\\APEKSHA SHETTY\\\\Desktop\\\\New folder\\\\New Text Document.txt");
		Properties prop = new Properties();
		prop.load(fis);
		prop.setProperty("mobile", "987654321");
		FileOutputStream fos = new FileOutputStream("C:\\\\Users\\\\APEKSHA SHETTY\\\\Desktop\\\\New folder\\\\New Text Document.txt");
		prop.store(fos, "mobile number updated");
		
	}
	}