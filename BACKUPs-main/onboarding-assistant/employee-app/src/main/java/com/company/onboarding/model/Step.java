package com.company.onboarding.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Step {
    private int number;
    private String title;
    private String shortDescription;
    private String content;
    private List<String> bulletPoints;
    private String image;
    private String type;
    private List<Map<String, String>> links;
    private List<String> tips;
    private Map<String, Object> warningBox;
    private List<SubStep> subSteps;
    
    // Getters and Setters
    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getShortDescription() { return shortDescription; }
    public void setShortDescription(String shortDescription) { this.shortDescription = shortDescription; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public List<String> getBulletPoints() { return bulletPoints; }
    public void setBulletPoints(List<String> bulletPoints) { this.bulletPoints = bulletPoints; }
    
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public List<Map<String, String>> getLinks() { return links; }
    public void setLinks(List<Map<String, String>> links) { this.links = links; }
    
    public List<String> getTips() { return tips; }
    public void setTips(List<String> tips) { this.tips = tips; }
    
    public Map<String, Object> getWarningBox() { return warningBox; }
    public void setWarningBox(Map<String, Object> warningBox) { this.warningBox = warningBox; }
    
    public List<SubStep> getSubSteps() { return subSteps; }
    public void setSubSteps(List<SubStep> subSteps) { this.subSteps = subSteps; }
}
