package com.schoolproject.mailingapp;

import android.os.Parcel;
import android.os.Parcelable;

public class Email implements Parcelable {
    private String sender;
    private String subject;
    private String preview;
    private String time;
    private boolean unread;
    private String label;
    private boolean selected; // New field for selection
    private long id; // New field for unique identification

    public Email(String sender, String subject, String preview, String time, boolean unread, String label) {
        this.sender = sender;
        this.subject = subject;
        this.preview = preview;
        this.time = time;
        this.unread = unread;
        this.label = label;
        this.selected = false;
        this.id = System.currentTimeMillis(); // Simple ID generation
    }

    // Getters and setters
    public String getSender() { return sender; }
    public String getSubject() { return subject; }
    public String getPreview() { return preview; }
    public String getTime() { return time; }
    public boolean isUnread() { return unread; }
    public String getLabel() { return label; }
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    public long getId() { return id; }
    public void setUnread(boolean unread) { this.unread = unread; }

    // Parcelable implementation
    protected Email(Parcel in) {
        sender = in.readString();
        subject = in.readString();
        preview = in.readString();
        time = in.readString();
        unread = in.readByte() != 0;
        label = in.readString();
        selected = in.readByte() != 0;
        id = in.readLong();
    }

    public static final Creator<Email> CREATOR = new Creator<Email>() {
        @Override
        public Email createFromParcel(Parcel in) {
            return new Email(in);
        }

        @Override
        public Email[] newArray(int size) {
            return new Email[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(sender);
        dest.writeString(subject);
        dest.writeString(preview);
        dest.writeString(time);
        dest.writeByte((byte) (unread ? 1 : 0));
        dest.writeString(label);
        dest.writeByte((byte) (selected ? 1 : 0));
        dest.writeLong(id);
    }
}