package com.company.onboarding.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SubStep {
    private String title;
    private String icon;
    private List<String> basicSteps;
    private String detailedGuide;
    private List<Map<String, String>> links;
    private String videoUrl;
    private List<String> tips;
    private String warning;  // ✅ FIXED: Changed from Map to String
    
    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    
    public List<String> getBasicSteps() { return basicSteps; }
    public void setBasicSteps(List<String> basicSteps) { this.basicSteps = basicSteps; }
    
    public String getDetailedGuide() { return detailedGuide; }
    public void setDetailedGuide(String detailedGuide) { this.detailedGuide = detailedGuide; }
    
    public List<Map<String, String>> getLinks() { return links; }
    public void setLinks(List<Map<String, String>> links) { this.links = links; }
    
    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
    
    public List<String> getTips() { return tips; }
    public void setTips(List<String> tips) { this.tips = tips; }
    
    public String getWarning() { return warning; }  // ✅ Returns String
    public void setWarning(String warning) { this.warning = warning; }  // ✅ Takes String
}
