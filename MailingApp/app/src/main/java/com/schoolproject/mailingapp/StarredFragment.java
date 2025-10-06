package com.schoolproject.mailingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class StarredFragment extends Fragment {

    private RecyclerView recyclerViewEmails;
    private EmailAdapter emailAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_inbox, container, false);
        initializeViews(view);
        setupRecyclerView();
        return view;
    }

    private void initializeViews(View view) {
        recyclerViewEmails = view.findViewById(R.id.recyclerViewEmails);
    }
// lỗi,sửa sau
    private void setupRecyclerView() {
        recyclerViewEmails.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Email> emailList = new ArrayList<>();
        emailList.add(new Email("HR Dude", "Dude you got promoted", "Congrats on the promotion,got the news just recently", "2 days ago", false, "Important"));


        emailAdapter = new EmailAdapter(emailList);
        recyclerViewEmails.setAdapter(emailAdapter);
    }
}