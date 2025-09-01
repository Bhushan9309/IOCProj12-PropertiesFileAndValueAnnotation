package com.nt.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.nt.sbeans")
@PropertySource({"com/nt/commons/myfile.properties","com/nt/commons/myfile1.properties"}) //Lastly configured properties file in @PropertySource Annotation key i.e. Value of id taken from  myfile1.properties - which is lastly configured properties file(in @ PropertySource Annotation)
public class AppConfig 
{

}
