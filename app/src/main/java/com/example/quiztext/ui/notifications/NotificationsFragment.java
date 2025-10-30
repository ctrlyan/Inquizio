package com.example.quiztext.ui.notifications;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.example.quiztext.MainActivity;
import com.example.quiztext.databinding.FragmentNotificationsBinding;
import com.example.quiztext.R;
import com.example.quiztext.ResponseCallback;
import com.example.quiztext.SharedViewModel;
import com.example.quiztext.Model;

import java.util.Objects;

public class NotificationsFragment extends Fragment {
    private SharedViewModel sharedViewModel;
    int[] questionAmt= new int[30];
    String[] quizzes = new String[30];
    
    int i= 0;
    private FragmentNotificationsBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        NotificationsViewModel notificationsViewModel =
                new ViewModelProvider(this).get(NotificationsViewModel.class);

        binding = FragmentNotificationsBinding.inflate(inflater, container, false);
        sharedViewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        View root = binding.getRoot();

        final TextView textView = binding.textNotifications;


        return root;
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);



        LinearLayout storageContainer = binding.storageContainer;
        EditText apiInput = view.findViewById(R.id.key_input);
        apiInput.addTextChangedListener(new TextWatcher() {
                                            @Override
                                            public void afterTextChanged(Editable editable) {
                                                sharedViewModel.setApiKey(apiInput.getText().toString());
                                            }

                                            @Override
                                            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                                            }

                                            @Override
                                            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                                            }
                                        });
                sharedViewModel.getQuizApiResponse().observe(getViewLifecycleOwner(), new Observer<String>() {
                    @Override
                    public void onChanged(@Nullable String apiResponse) {
                        if (apiResponse != null && !apiResponse.isEmpty()) {
                            Integer numQuestions = sharedViewModel.getQuestionNumber().getValue();
                            boolean saved = Boolean.TRUE.equals(sharedViewModel.getSavedState().getValue());

                            if (!saved) {
                                if (i >= 30) {
                                    i = 0;
                                }

                                quizzes[i] = apiResponse;
                                questionAmt[i] = numQuestions;
                                Button btn = new Button(requireContext());
                                btn.setTag(i);


                                btn.setText("Quiz " + (i + 1));
                                btn.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        int quizIndex = (int) v.getTag();
                                        sharedViewModel.setSaved(true);
                                        sharedViewModel.setQuizApiResponse(quizzes[quizIndex], questionAmt[quizIndex]);
                                        ((MainActivity) getActivity()).goQuiz();
                                        sharedViewModel.doneProcessingQuizResponse();


                                    }
                                });
                                storageContainer.addView(btn);
                                i++;

                            }

                            sharedViewModel.doneProcessingQuizResponse();
                        }
                    }
                });
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}