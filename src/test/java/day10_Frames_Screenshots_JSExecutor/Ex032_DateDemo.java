package day10_Frames_Screenshots_JSExecutor;

import java.util.Date;

public class Ex032_DateDemo {

	public static void main(String[] args) {
		Date d=new Date();
		String fileName=d.toString().replace(" ","_").replace(":","_")+".png";
		System.out.println(d);
		System.out.println(fileName);

	}

}
