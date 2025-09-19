package org.example.recipesmanager.DTO;

public class StepsDTO {
    private int step_number;
    private String description;

    public StepsDTO() {
        this.step_number = step_number;
        this.description = description;
    }

    public int getStepNumber() {
        return step_number;
    }

    public String getDescription() {
        return description;
    }

    public void setStepNumber(int stepNumber) {
        this.step_number = stepNumber;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
