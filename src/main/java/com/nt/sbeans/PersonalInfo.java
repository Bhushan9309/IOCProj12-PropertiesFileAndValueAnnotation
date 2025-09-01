package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("pInfo")
public class PersonalInfo 
{
	//injecting the values of properties file to Spring bean properties 
	@Value("${per.id}")
	//@Value("4852")
      private Integer pid;
      @Value("${per.name}")
      private String name;
      @Value("${per.addrs}")
      private String addrs;
      @Value("${per.email}")
      private String mail;
      @Value("${per.ms}")
      private Boolean ms;
      
      // inject the System properties values
      @Value("${user.name}")
      private String uname;
      @Value("${os.name}")
      private String osname;
      @Value("${os.version}")
      private String osversion;
      // injecting the values of Environment Variables
      @Value("${Path}")  //Path is Case Sensitive
      private String pathData;
      
      //toString(alter+shift+s,s)
	@Override
	public String toString() {
		return "PersonalInfo [pid=" + pid + ", name=" + name + ", addrs=" + addrs + ", mail=" + mail + ", ms=" + ms
				+ ", uname=" + uname + ", osname=" + osname + ", osversion=" + osversion + ", pathData=" + pathData
				+ "]";
	}
      
     
      
	
      
     
      
}
