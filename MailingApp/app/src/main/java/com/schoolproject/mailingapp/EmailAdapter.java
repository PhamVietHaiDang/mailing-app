package com.schoolproject.mailingapp;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class EmailAdapter extends RecyclerView.Adapter<EmailAdapter.EmailViewHolder> {
    public List<Email> emailList;
    private boolean selectionMode = false;
    private OnEmailActionListener actionListener;

    public interface OnEmailActionListener {
        void onSelectionChanged(int selectedCount);
        void onEmailActionPerformed(String action, Email email);
    }

    public EmailAdapter(List<Email> emailList) {
        this.emailList = emailList;
    }

    public void setActionListener(OnEmailActionListener listener) {
        this.actionListener = listener;
    }

    public void setSelectionMode(boolean selectionMode) {
        if (this.selectionMode == selectionMode) return;

        this.selectionMode = selectionMode;
        if (!selectionMode) {
            clearAllSelections();
        }
        notifyDataSetChanged();
    }

    public boolean isSelectionMode() { return selectionMode; }

    public int getSelectedCount() {
        int count = 0;
        for (Email email : emailList) if (email.isSelected()) count++;
        return count;
    }

    public void selectAll() {
        for (Email email : emailList) email.setSelected(true);
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public void clearAllSelections() {
        for (Email email : emailList) email.setSelected(false);
        notifyDataSetChanged();
    }

    public void markSelectedAsRead() {
        for (Email email : emailList) {
            if (email.isSelected()) {
                email.setUnread(false);
            }
        }
        notifyDataSetChanged();
    }

    public void deleteSelected() {
        for (int i = emailList.size() - 1; i >= 0; i--) {
            if (emailList.get(i).isSelected()) {
                emailList.remove(i);
            }
        }
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public void archiveSelected() {
        for (int i = emailList.size() - 1; i >= 0; i--) {
            if (emailList.get(i).isSelected()) {
                emailList.remove(i);
            }
        }
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    private void notifySelectionChanged() {
        if (actionListener != null) {
            actionListener.onSelectionChanged(getSelectedCount());
        }
    }

    @NonNull
    @Override
    public EmailViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_email_thunderbird, parent, false);
        return new EmailViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EmailViewHolder holder, int position) {
        Email email = emailList.get(position);

        setupEmailView(holder, email);
        setupSelectionState(holder, email);
        setupClickListeners(holder, position, email);
    }

    private void setupEmailView(EmailViewHolder holder, Email email) {
        holder.textSender.setText(email.getSender());
        holder.textSubject.setText(email.getSubject());
        holder.textPreview.setText(email.getPreview());
        holder.textTime.setText(email.getTime());

        int style = email.isUnread() ? android.graphics.Typeface.BOLD : android.graphics.Typeface.NORMAL;
        holder.textSender.setTypeface(null, style);
        holder.textSubject.setTypeface(null, style);

        String[] names = email.getSender().split(" ");
        String initials = names[0].substring(0, 1).toUpperCase();
        if (names.length > 1) initials += names[1].substring(0, 1).toUpperCase();
        holder.textAvatar.setText(initials);

        boolean hasLabel = email.getLabel() != null && !email.getLabel().isEmpty();
        holder.textLabels.setText(email.getLabel());
        holder.textLabels.setVisibility(hasLabel ? View.VISIBLE : View.GONE);
    }

    private void setupSelectionState(EmailViewHolder holder, Email email) {
        holder.imageCheckmark.setVisibility(selectionMode ? View.VISIBLE : View.GONE);
        if (selectionMode) {
            int resId = email.isSelected() ? android.R.drawable.checkbox_on_background : android.R.drawable.checkbox_off_background;
            holder.imageCheckmark.setImageResource(resId);
        }

        int colorRes = (selectionMode && email.isSelected()) ? R.color.unread_background : R.color.card_background;
        holder.itemView.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), colorRes));
    }

    private void setupClickListeners(EmailViewHolder holder, int position, Email email) {
        holder.itemView.setOnClickListener(v -> {
            if (selectionMode) {
                email.setSelected(!email.isSelected());
                notifyItemChanged(position);
                notifySelectionChanged();
            } else {
                openEmailDetail(email);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (!selectionMode) {
                setSelectionMode(true);
                email.setSelected(true);
                notifyItemChanged(position);
                notifySelectionChanged();
                return true;
            }
            return false;
        });

        holder.imageCheckmark.setOnClickListener(v -> {
            if (selectionMode) {
                email.setSelected(!email.isSelected());
                notifyItemChanged(position);
                notifySelectionChanged();
            }
        });
    }

    private void openEmailDetail(Email email) {
        Intent intent = new Intent(emailAdapterContext, EmailDetailActivity.class);
        intent.putExtra("email", email);
        emailAdapterContext.startActivity(intent);
    }

    private android.content.Context emailAdapterContext;

    @Override
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        emailAdapterContext = recyclerView.getContext();
    }

    @Override
    public int getItemCount() {
        return emailList.size();
    }

    static class EmailViewHolder extends RecyclerView.ViewHolder {
        ImageView imageCheckmark;
        TextView textAvatar, textSender, textSubject, textPreview, textTime, textLabels;

        public EmailViewHolder(@NonNull View itemView) {
            super(itemView);
            imageCheckmark = itemView.findViewById(R.id.imageCheckmark);
            textAvatar = itemView.findViewById(R.id.textAvatar);
            textSender = itemView.findViewById(R.id.textSender);
            textSubject = itemView.findViewById(R.id.textSubject);
            textPreview = itemView.findViewById(R.id.textPreview);
            textTime = itemView.findViewById(R.id.textTime);
            textLabels = itemView.findViewById(R.id.textLabels);
        }
    }
}