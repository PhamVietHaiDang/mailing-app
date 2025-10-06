package com.schoolproject.mailingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;

public class InboxFragment extends BaseFragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = super.onCreateView(inflater, container, savedInstanceState);
        setupRecyclerView();
        return view;
    }

    @Override
    protected int getFragmentLayout() {
        return R.layout.fragment_base;
    }

    private void setupRecyclerView() {
        recyclerViewEmails.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Email> emailList = new ArrayList<>();
        emailList.add(new Email("Pvhd", "Email Project", "Looking forward to our discussion", "10:30 AM", true, "Work"));
        emailList.add(new Email("HR Dude", "Dude you got promoted", "Congrats on the promotion", "2 days ago", false, "Important"));
        emailList.add(new Email("Landlord", "Rent is due kiddo", "Where is the rent?", "Just now", true, "Important"));

        emailAdapter = new EmailAdapter(emailList);
        emailAdapter.setActionListener(this);
        recyclerViewEmails.setAdapter(emailAdapter);
    }
}