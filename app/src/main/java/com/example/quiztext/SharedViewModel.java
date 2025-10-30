
package com.example.quiztext;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SharedViewModel extends ViewModel {
    private final MutableLiveData<String> quizApiResponse = new MutableLiveData<>("");
    private final MutableLiveData<Integer> questionNumber = new MutableLiveData<>(3);
    private final MutableLiveData<Boolean> saved = new MutableLiveData<>(false);
    private final MutableLiveData<String> apiKey= new MutableLiveData<>(BuildConfig.API_KEY);

    public void setQuizApiResponse(String response , int Number) {
        questionNumber.setValue(Number);
        quizApiResponse.setValue(response);
        saved.setValue(false);

    }
    public void setSaved(boolean savedState){
        saved.setValue(savedState);
    }

    public void setApiKey (String key){
        apiKey.setValue(key);
    }
    public LiveData<String> getQuizApiResponse() {
        return quizApiResponse;
    }
    public LiveData<Integer> getQuestionNumber() {
        return questionNumber;
    }
    public LiveData<Boolean> getSavedState() {
        return saved;
    }
    public LiveData<String> getKey(){
        return apiKey;
    }



    public void doneProcessingQuizResponse() {
        quizApiResponse.setValue(null);
    }
}
