// App.java
package com.example.hospimanagementapp.util;

import android.app.Application;
import android.util.Log;

import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.example.hospimanagementapp.sync.SyncWorker;

import java.util.concurrent.TimeUnit;

// app class to schedule background sync
public class

App extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        // small log to see app start
        Log.d("App", "Application started");

        // create periodic work: run sync every 15 minutes
        PeriodicWorkRequest syncRequest =
                new PeriodicWorkRequest.Builder(
                        SyncWorker.class,
                        15, TimeUnit.MINUTES
                ).build();

        // enqueue unique work so we do not create many workers
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
                "ehr_sync_work",
                ExistingPeriodicWorkPolicy.KEEP,
                syncRequest
        );
    }
}
