package com.example.quiztext.ui.home;// In your HomeFragment.java
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.example.quiztext.BuildConfig;
import com.example.quiztext.MainActivity;
import com.example.quiztext.R;
import com.example.quiztext.ResponseCallback;
import com.example.quiztext.SharedViewModel;
import com.example.quiztext.Model;

public class HomeFragment extends Fragment {

    private SharedViewModel sharedViewModel;
    private int x;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        sharedViewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);



        EditText n = view.findViewById(R.id.editTextNumber);
        EditText text = view.findViewById(R.id.editTextText);
        Button btn = view.findViewById(R.id.buttonGenerate);

        n.setText("3");
        x = 3;
        n.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {
                if (!(n.getText().toString().isEmpty())) {
                    if (Integer.parseInt(editable.toString()) > 10) {
                        n.setText("10");
                    } else if (Integer.parseInt(editable.toString()) < 1) {
                        n.setText("1");
                    }
                    x = Integer.parseInt(n.getText().toString());
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });


        btn.setOnClickListener(v -> {
            Model model = new Model();
            String inputText = text.getText().toString();
            String apiKey = sharedViewModel.getKey().getValue();
            btn.setEnabled(false);

            model.onGenerateClick(apiKey,x, inputText, new ResponseCallback() {
                @Override
                public void getResponse(String response) {
                    if (getActivity() != null) {
                        getActivity().runOnUiThread(() -> {
                            sharedViewModel.setQuizApiResponse(response, x);
                            btn.setEnabled(true);
                            ((MainActivity) getActivity()).goQuiz();
                        });
                    }
                }

                @Override
                public void getError(String error) {
                    if (getActivity() != null) {
                        getActivity().runOnUiThread(() -> {
                            Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
                            btn.setEnabled(true);
                        });
                    }
                }
            });
        });
    }
}
