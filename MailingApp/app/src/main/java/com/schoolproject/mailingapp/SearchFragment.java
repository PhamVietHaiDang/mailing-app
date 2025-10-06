package com.schoolproject.mailingapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment {

    private RecyclerView recyclerViewEmails;
    private EmailAdapter emailAdapter;
    private EditText editSearch;
    private TextView textResults;
    private List<Email> allEmails;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);
        initializeViews(view);
        setupRecyclerView();
        setupSearchListener();
        loadSampleEmails();
        return view;
    }

    private void initializeViews(View view) {
        recyclerViewEmails = view.findViewById(R.id.recyclerViewEmails);
        editSearch = view.findViewById(R.id.editSearch);
        textResults = view.findViewById(R.id.textResults);
    }

    private void setupRecyclerView() {
        recyclerViewEmails.setLayoutManager(new LinearLayoutManager(getContext()));
        emailAdapter = new EmailAdapter(new ArrayList<>());
        recyclerViewEmails.setAdapter(emailAdapter);
    }

    private void setupSearchListener() {
        editSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                performSearch(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadSampleEmails() {
        allEmails = new ArrayList<>();
    }

    private void performSearch(String query) {
        if (query.isEmpty()) {
            emailAdapter.emailList.clear();
            textResults.setText("Enter search terms above");
        } else {
            List<Email> results = new ArrayList<>();
            for (Email email : allEmails) {
                if (containsIgnoreCase(email.getSender(), query) ||
                        containsIgnoreCase(email.getSubject(), query) ||
                        containsIgnoreCase(email.getPreview(), query) ||
                        containsIgnoreCase(email.getLabel(), query)) {
                    results.add(email);
                }
            }
            emailAdapter.emailList.clear();
            emailAdapter.emailList.addAll(results);
            textResults.setText(results.size() + " results found for \"" + query + "\"");
        }
        emailAdapter.notifyDataSetChanged();
    }

    private boolean containsIgnoreCase(String source, String query) {
        return source != null && source.toLowerCase().contains(query.toLowerCase());
    }
}