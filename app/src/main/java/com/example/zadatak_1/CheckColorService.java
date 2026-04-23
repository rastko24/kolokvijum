package com.example.zadatak_1;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
public class CheckColorService extends Service {
    public static boolean isRed = false;
    public static boolean shouldYellow = false;
    private Handler handler = new Handler();
    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            if (isRed) {
                sendNotif();
                shouldYellow = true;
                if(KorisniciFragment.root != null) KorisniciFragment.root.setBackgroundColor(Color.YELLOW);
            }
            handler.postDelayed(this, 60000);
        }
    };
    private void sendNotif() {
        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        String id = "ch1";
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            nm.createNotificationChannel(new NotificationChannel(id, "C", NotificationManager.IMPORTANCE_DEFAULT));
        }
        Notification n = new NotificationCompat.Builder(this, id).setContentTitle("Info").setContentText("Crveno je!").setSmallIcon(android.R.drawable.ic_dialog_info).build();
        nm.notify(1, n);
    }
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        handler.post(runnable);
        return START_STICKY;
    }
    @Override
    public IBinder onBind(Intent intent) { return null; }
}