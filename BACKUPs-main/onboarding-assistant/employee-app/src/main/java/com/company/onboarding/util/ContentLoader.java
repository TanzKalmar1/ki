package com.company.onboarding.util;

import com.company.onboarding.model.SetupGuide;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;

public class ContentLoader {
    
    private static final ObjectMapper mapper = new ObjectMapper();
    
    public static SetupGuide loadSetupGuide(String jsonFileName) {
        try {
            // Try to load from resources/content/ folder
            String resourcePath = "/content/" + jsonFileName;
            System.out.println("Attempting to load: " + resourcePath);
            
            InputStream inputStream = ContentLoader.class.getResourceAsStream(resourcePath);
            
            if (inputStream == null) {
                System.err.println("⚠️ Could not find content file: " + resourcePath);
                System.err.println("Make sure the file exists at: src/main/resources/content/" + jsonFileName);
                return null;
            }
            
            SetupGuide guide = mapper.readValue(inputStream, SetupGuide.class);
            System.out.println("✅ Successfully loaded: " + guide.getTitle());
            return guide;
            
        } catch (Exception e) {
            System.err.println("❌ Error loading setup guide from " + jsonFileName);
            System.err.println("Error details: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
