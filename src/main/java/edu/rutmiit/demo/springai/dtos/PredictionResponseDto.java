package edu.rutmiit.demo.springai.dtos;

public class PredictionResponseDto {

    private double predictedValue;

    public PredictionResponseDto(double predictedValue) {
        this.predictedValue = predictedValue;
    }

    public PredictionResponseDto() {}

    public double getPredictedValue() {
        return predictedValue;
    }

    public void setPredictedValue(double predictedValue) {
        this.predictedValue = predictedValue;
    }
}