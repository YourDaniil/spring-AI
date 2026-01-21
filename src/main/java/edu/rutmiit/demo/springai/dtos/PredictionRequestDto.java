package edu.rutmiit.demo.springai.dtos;

public class PredictionRequestDto {

    public double Humidity3pm;
    public double Pressure3pm;
    public double Sunshine;
    public double WindGustSpeed;
    public double Cloud3pm;
    public double Pressure9am;
    public String Location;
    public double MaxTemp;
    public double Rainfall;
    public double MinTemp;
    public double Humidity9am;
    public String WindGustDir;

    protected PredictionRequestDto() {}

    public double getHumidity3pm() {
        return Humidity3pm;
    }

    public double getPressure3pm() {
        return Pressure3pm;
    }

    public double getSunshine() {
        return Sunshine;
    }

    public double getWindGustSpeed() {
        return WindGustSpeed;
    }

    public double getCloud3pm() {
        return Cloud3pm;
    }

    public double getPressure9am() {
        return Pressure9am;
    }

    public String getLocation() {
        return Location;
    }

    public double getMaxTemp() {
        return MaxTemp;
    }

    public double getRainfall() {
        return Rainfall;
    }

    public double getMinTemp() {
        return MinTemp;
    }

    public double getHumidity9am() {
        return Humidity9am;
    }

    public String getWindGustDir() {
        return WindGustDir;
    }

    @Override
    public String toString() {
        return "PredictionRequestDto{" +
                ", Location='" + Location + '\'' +
                ", WindGustDir='" + WindGustDir + '\'' +
                ", MinTemp=" + MinTemp +
                ", MaxTemp=" + MaxTemp +
                ", Sunshine=" + Sunshine +
                ", WindGustSpeed=" + WindGustSpeed +
                ", Humidity9am=" + Humidity9am +
                ", Humidity3pm=" + Humidity3pm +
                ", Pressure9am=" + Pressure9am +
                ", Pressure3pm=" + Pressure3pm +
                ", Cloud3pm=" + Cloud3pm +
                '}';
    }
}