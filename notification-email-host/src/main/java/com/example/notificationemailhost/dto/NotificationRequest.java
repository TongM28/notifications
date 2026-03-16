package com.example.notificationemailhost.dto;

public class NotificationRequest {
    private Channel channel;
    private String recipient;
    private String templateId;
    private String message;

    public Channel getChannel() {
        return channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getTemplateId() {
        return templateId;
    }

    public void setTemplateId(String templateId) {
        this.templateId = templateId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "NotificationRequest{" +
                "channel=" + channel +
                ", recipient='" + recipient + '\'' +
                ", templateId='" + templateId + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
