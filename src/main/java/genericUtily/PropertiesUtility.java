package genericUtily;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import genericUtily.*;

public class PropertiesUtility {
	/**
	 * This generic method used to fetch data from properties file
	 * @param key
	 * @return
	 * @throws IOException
	 */
  public String getDatafromPropertiesFile(String key)throws IOException{
	FileInputStream fis = new FileInputStream(IpathUtility.Propertiespath);
   Properties prop=new Properties();
    prop.load(fis);
   // String url=prop.getProperty(key);
    return prop.getProperty(key);
  
}
}
