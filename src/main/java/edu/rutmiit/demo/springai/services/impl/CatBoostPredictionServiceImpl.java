package edu.rutmiit.demo.springai.services.impl;

import ai.catboost.CatBoostError;
import ai.catboost.CatBoostModel;
import ai.catboost.CatBoostPredictions;
import edu.rutmiit.demo.springai.dtos.PredictionRequestDto;
import edu.rutmiit.demo.springai.dtos.PredictionResponseDto;
import edu.rutmiit.demo.springai.services.PredictionService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;

@Service
public class CatBoostPredictionServiceImpl implements PredictionService {

    private static final Logger logger = LoggerFactory.getLogger(CatBoostPredictionServiceImpl.class);
    private CatBoostModel model;
    private final String modelPath = "/catboost.cbm";

    @PostConstruct
    public void init() {
        try {
            model = CatBoostModel.loadModel(getClass().getResourceAsStream(modelPath));

        } catch (IOException e) {
            throw new RuntimeException("Could not load CatBoost model from " + modelPath, e);
        } catch (CatBoostError e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public PredictionResponseDto predict(PredictionRequestDto requestDto) {
        String[] catFeatures = new String[] {
                requestDto.getLocation(),
                requestDto.getWindGustDir()
        };

        float[] numFeatures = new float[] {
                (float) requestDto.getHumidity3pm(),
                (float) requestDto.getPressure3pm(),
                (float) requestDto.getSunshine(),
                (float) requestDto.getWindGustSpeed(),
                (float) requestDto.getCloud3pm(),
                (float) requestDto.getPressure9am(),
                (float) requestDto.getMaxTemp(),
                (float) requestDto.getRainfall(),
                (float) requestDto.getMinTemp(),
                (float) requestDto.getHumidity9am()
        };

        try {
            CatBoostPredictions prediction = model.predict(numFeatures, catFeatures);
            double predictedValue = prediction.get(0, 0);
            logger.info("Model returned prediction: {}", predictedValue);
            return new PredictionResponseDto(predictedValue);
        } catch (Exception e) {
            throw new RuntimeException("Failed to get prediction", e);
        }
    }
}
