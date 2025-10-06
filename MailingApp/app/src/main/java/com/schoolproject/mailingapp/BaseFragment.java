package com.schoolproject.mailingapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

public abstract class BaseFragment extends Fragment implements EmailAdapter.OnEmailActionListener {

    protected RecyclerView recyclerViewEmails;
    protected EmailAdapter emailAdapter;
    protected LinearLayout selectionToolbar;
    protected TextView textSelectionCount;
    protected Button btnArchive, btnDelete, btnMarkRead;
    protected ImageButton btnCancel;

    public BaseFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(getFragmentLayout(), container, false);
        initializeViews(view);
        setupSelectionToolbar(view);
        return view;
    }

    protected void initializeViews(View view) {
        recyclerViewEmails = view.findViewById(R.id.recyclerViewEmails);
    }

    protected void setupSelectionToolbar(View view) {
        selectionToolbar = view.findViewById(R.id.selectionToolbar);
        textSelectionCount = view.findViewById(R.id.textSelectionCount);
        btnArchive = view.findViewById(R.id.btnArchive);
        btnDelete = view.findViewById(R.id.btnDelete);
        btnMarkRead = view.findViewById(R.id.btnMarkRead);
        btnCancel = view.findViewById(R.id.btnCancel);

        if (selectionToolbar != null) {
            setupSelectionActions();
        }
    }

    protected void setupSelectionActions() {
        btnArchive.setOnClickListener(v -> {
            if (emailAdapter != null && emailAdapter.getSelectedCount() > 0) {
                emailAdapter.archiveSelected();
            }
        });

        btnDelete.setOnClickListener(v -> {
            if (emailAdapter != null && emailAdapter.getSelectedCount() > 0) {
                emailAdapter.deleteSelected();
            }
        });

        btnMarkRead.setOnClickListener(v -> {
            if (emailAdapter != null && emailAdapter.getSelectedCount() > 0) {
                emailAdapter.markSelectedAsRead();
            }
        });

        btnCancel.setOnClickListener(v -> {
            if (emailAdapter != null) {
                emailAdapter.setSelectionMode(false);
                selectionToolbar.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public void onSelectionChanged(int selectedCount) {
        if (selectionToolbar != null && textSelectionCount != null) {
            if (selectedCount > 0) {
                selectionToolbar.setVisibility(View.VISIBLE);
                textSelectionCount.setText(selectedCount + " selected");
            } else {
                selectionToolbar.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void onEmailActionPerformed(String action, Email email) {
        // Handle email
    }

    protected abstract int getFragmentLayout();
}