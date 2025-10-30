package com.example.quiztext.ui.dashboard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.quiztext.R;
import com.example.quiztext.SharedViewModel;
import com.example.quiztext.databinding.FragmentDashboardBinding;

public class DashboardFragment extends Fragment {
    private SharedViewModel sharedViewModel;
    private FragmentDashboardBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        DashboardViewModel dashboardViewModel =
                new ViewModelProvider(this).get(DashboardViewModel.class);

        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        sharedViewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        View root = binding.getRoot();
        sharedViewModel.getQuizApiResponse().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(@Nullable String apiResponse ) {

                if (apiResponse != null && !apiResponse.isEmpty()) {
                    Integer numQuestions = sharedViewModel.getQuestionNumber().getValue();
                    if (numQuestions == null) {
                        numQuestions = 3;
                    }

                    createQuiz(root, apiResponse, numQuestions );
                }
            }
        });


        return root;
    }
    public void createQuiz(View view, String text, int numQuestions) {
        LinearLayout quizcontainer = binding.quizContainer;
        if (quizcontainer == null) return;

        quizcontainer.removeAllViews();

        String segmentedtext = "";


        for(int i = 0; i < numQuestions; i++){
            String startMarker = "Question " + (i + 1);
            String endMarker = "Question " + (i + 2);

            int startIndex = text.indexOf(startMarker);
            if (startIndex == -1) continue;

            int endIndex = text.indexOf(endMarker);


            if (endIndex == -1) {
                segmentedtext = text.substring(startIndex);
            } else {
                segmentedtext = text.substring(startIndex, endIndex);
            }

            String CorrectAnswer = segmentedtext.substring(segmentedtext.indexOf("Correct Answer:")+16);
            TextView question = new TextView(requireContext());
            question.setId(View.generateViewId());
            question.setText("Question " + (i+1) + ": " + segmentedtext.substring(segmentedtext.indexOf(": ") + 2, segmentedtext.indexOf("\n")));

            quizcontainer.addView(question);
            for(int j = 0; j < 4; j++){
                String opt= "";
                String end= "";
                String optext;
                if(j == 0){
                    opt = "A";
                    end = "B";
                }
                else if(j == 1) {
                    opt = "B";
                    end = "C";
                }
                else if(j == 2) {
                    opt = "C";
                    end = "D";
                }
                else opt = "D";

                Button option = new Button(requireContext());
                option.setId(View.generateViewId());
                option.setText("Option " + opt);

                if(opt.equals("D")){
                    optext = segmentedtext.substring(segmentedtext.indexOf(opt+ ": "), segmentedtext.indexOf("Correct Answer:"));
                }
                else {
                    optext = segmentedtext.substring(segmentedtext.indexOf(opt + ": "), segmentedtext.indexOf(end + ": "));
                }
                option.setText("Option " + optext);
                if (CorrectAnswer.startsWith(opt)){
                    option.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            option.setBackgroundColor(getResources().getColor(R.color.green));
                        }
                    });
                }
                else{
                    option.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            option.setBackgroundColor(getResources().getColor(R.color.red));
                        }
                    });
                }
                quizcontainer.addView(option);

            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}