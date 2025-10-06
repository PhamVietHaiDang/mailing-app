package com.schoolproject.mailingapp;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class ComposeEmailActivity extends AppCompatActivity {

    private EditText editTo, editSubject, editBody;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_compose_email);

        initializeViews();
        setupToolbar();
        prefillDataIfNeeded();
    }

    private void initializeViews() {
        editTo = findViewById(R.id.editTo);
        editSubject = findViewById(R.id.editSubject);
        editBody = findViewById(R.id.editBody);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar_compose);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Compose Email");
        }
    }

    private void prefillDataIfNeeded() {
        String replyTo = getIntent().getStringExtra("reply_to");
        String replySubject = getIntent().getStringExtra("reply_subject");

        if (replyTo != null) {
            editTo.setText(replyTo);
        }
        if (replySubject != null) {
            editSubject.setText("Re: " + replySubject);
        }
    }

    private void sendEmail() {
        String to = editTo.getText().toString().trim();
        String subject = editSubject.getText().toString().trim();
        String body = editBody.getText().toString().trim();

        if (to.isEmpty()) {
            Toast.makeText(this, "Please enter recipient email", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Email sent to: " + to, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.action_send) {
            sendEmail();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu_compose, menu);
        return true;
    }
}