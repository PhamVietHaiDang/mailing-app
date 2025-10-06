package com.schoolproject.mailingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class EmailDetailActivity extends AppCompatActivity {

    private Email currentEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_email_detail);

        setupToolbar();
        setupActionButtons();
        loadEmailData();
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar_detail);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }
    }

    private void setupActionButtons() {
        findViewById(R.id.btnReply).setOnClickListener(v -> replyToEmail(false));
        findViewById(R.id.btnReplyAll).setOnClickListener(v -> replyToEmail(true));
        findViewById(R.id.btnForward).setOnClickListener(v -> forwardEmail());
    }

    private void loadEmailData() {
        currentEmail = getIntent().getParcelableExtra("email");
        if (currentEmail == null) return;

        setTextView(R.id.textSenderDetail, currentEmail.getSender());
        setTextView(R.id.textSubjectDetail, currentEmail.getSubject());
        setTextView(R.id.textTimeDetail, currentEmail.getTime());
        setTextView(R.id.textBodyDetail, currentEmail.getPreview());

        setupAvatar();
        setupLabel();
    }

    private void setTextView(int viewId, String text) {
        ((TextView) findViewById(viewId)).setText(text);
    }

    private void setupAvatar() {
        TextView avatar = findViewById(R.id.textAvatarDetail);
        String[] names = currentEmail.getSender().split(" ");
        StringBuilder initials = new StringBuilder();

        if (names.length > 0) {
            initials.append(names[0].substring(0, 1).toUpperCase());
            if (names.length > 1) {
                initials.append(names[1].substring(0, 1).toUpperCase());
            }
        }
        avatar.setText(initials.toString());
    }

    private void setupLabel() {
        TextView label = findViewById(R.id.textLabelsDetail);
        if (currentEmail.getLabel() != null && !currentEmail.getLabel().isEmpty()) {
            label.setText(currentEmail.getLabel());
            label.setVisibility(TextView.VISIBLE);
        } else {
            label.setVisibility(TextView.GONE);
        }
    }

    private void replyToEmail(boolean replyAll) {
        Intent intent = new Intent(this, ComposeEmailActivity.class);
        intent.putExtra("reply_to", currentEmail.getSender());
        intent.putExtra("reply_subject", currentEmail.getSubject());
        startActivity(intent);
    }

    private void forwardEmail() {
        Intent intent = new Intent(this, ComposeEmailActivity.class);
        intent.putExtra("reply_subject", "Fwd: " + currentEmail.getSubject());
        intent.putExtra("reply_body", "\n\n---------- Forwarded message ---------\n" + currentEmail.getPreview());
        startActivity(intent);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}