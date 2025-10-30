package com.example.quiztext;

import com.google.ai.client.generativeai.GenerativeModel;
import com.google.ai.client.generativeai.java.GenerativeModelFutures;
import com.google.ai.client.generativeai.type.Content;
import com.google.ai.client.generativeai.type.GenerateContentResponse;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;

import java.util.concurrent.Executor;

public class Model {

    String format = "Format:\n"
            + "Question #: <question>\n"
            + "A: <option A>\n"
            + "B: <option B>\n"
            + "C: <option C>\n"
            + "D: <option D>\n" +
            "Correct Answer: <correct answer>";

    private GenerativeModelFutures getModels(String key) {
        String apiKey;

        GenerativeModel gm = new GenerativeModel(
                "gemini-2.0-flash",
                key
        );
        return GenerativeModelFutures.from(gm);

    }
    public void onGenerateClick(String key, int num,String text, ResponseCallback callback){
        GenerativeModelFutures generativeModel = getModels(key);

        String prompt = "Generate " + num + " different multiple choice quiz questions with 4 options (A, B, C, D) " +
                "and indicate the correct answer for each question based on the following text. " +
                "Format each question according to this:" + format + " \n\nText:"   + text;

        Content content = new Content.Builder().addText(prompt).build();
        Executor executor = Runnable::run;
        ListenableFuture<GenerateContentResponse> response = generativeModel.generateContent(content);
        Futures.addCallback(response, new FutureCallback<GenerateContentResponse>() {
            @Override
            public void onSuccess(GenerateContentResponse result) {
                String generatedText = result.getText();

                callback.getResponse(generatedText);
            }

            @Override
            public void onFailure(Throwable t) {
                t.printStackTrace();

                callback.getError(t.getMessage());
            }
        }, executor);
    }
}
