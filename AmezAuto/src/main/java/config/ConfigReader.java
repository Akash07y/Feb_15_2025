package config;


import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class ConfigReader {

    public static RootConfig config;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("envConfig.json");
            config = mapper.readValue(is, RootConfig.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static EnvironmentConfig getActiveEnvironment() {
        String runtimeEnv = System.getProperty("env");
        String selectedEnv ;
        // Ternary operator ?
        // (condition) ? data if true : data if false 
        
        selectedEnv = (runtimeEnv != null ) ? runtimeEnv : config.getActiveEnv()  ;
        		
        // OR
//		if(runtimeEnv != null )
//		{
//			selectedEnv = runtimeEnv;
//		}
//		else{
//			selectedEnv = config.getActiveEnv() ;
//		}
        
        System.out.println("Selected environment is : " + selectedEnv);
        return config.getEnvironments().get(selectedEnv);
    }
}
