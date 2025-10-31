package com.example.multwinapp;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;

public class MyPushNotification {
    private static final String CHANNEL_ID = "BaseChannel"; // Без пробелов!
    private static final String CHANNEL_NAME = "Base Notifications";
    private static final String CHANNEL_DESCRIPTION = "It's a base channel";
    private static final int NOTIFY_ID = 123;

    private final NotificationManager notificationManager;
    private final Context context;

    public MyPushNotification(Context context, NotificationManager manager) {
        this.context = context;
        this.notificationManager = manager;
        createNotificationChannel();
    }

    public void sendNotify(String title, String text) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setContentTitle(title)
                .setContentText(text)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setPriority(NotificationCompat.PRIORITY_HIGH);
        notificationManager.notify(NOTIFY_ID, builder.build());
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_DEFAULT);
            channel.setDescription(CHANNEL_DESCRIPTION);
            notificationManager.createNotificationChannel(channel);
        }
    }
}