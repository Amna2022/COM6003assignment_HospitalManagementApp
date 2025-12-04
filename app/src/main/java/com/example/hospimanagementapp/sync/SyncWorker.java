// SyncWorker.java
package com.example.hospimanagementapp.sync;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.example.hospimanagementapp.data.PendingUpdateRepository;
import com.example.hospimanagementapp.model.PendingUpdate;
import com.example.hospimanagementapp.util.NetworkUtils;

import java.util.List;
import java.util.concurrent.TimeUnit;

// background worker to send queued updates
public class SyncWorker extends Worker {

    public static final String UNIQUE_WORK_NAME = "pending_updates_sync";

    public SyncWorker(@NonNull Context context,
                      @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    // this method runs in background thread
    @NonNull
    @Override
    public Result doWork() {
        Log.d("SyncWorker", "doWork() started");

        // 1) check network connection
        if (!NetworkUtils.isInternetAvailable(getApplicationContext())) {
            Log.d("SyncWorker", "No internet -> retry later");
            // tell WorkManager to try again later
            return Result.retry();
        }

        // 2) get all queued updates
        List<PendingUpdate> updates = PendingUpdateRepository.getAll();

        if (updates.isEmpty()) {
            Log.d("SyncWorker", "No pending updates to sync");
            return Result.success();
        }

        // 3) "send" each update (here we only log for the lab)
        for (PendingUpdate update : updates) {
            Log.d(
                    "SyncWorker",
                    "Sync update -> localId=" + update.getLocalId()
                            + ", type=" + update.getType()
                            + ", payload=" + update.getPayload()
            );
            // in a real app you would call a web API here
        }

        // 4) clear queue after successful "sync"
        PendingUpdateRepository.clear();
        Log.d("SyncWorker", "Sync completed, queue cleared");

        return Result.success();
    }

    // helper method to schedule periodic sync from App class
    public static void schedulePeriodicSync(Context context) {
        PeriodicWorkRequest request =
                new PeriodicWorkRequest.Builder(
                        SyncWorker.class,
                        15, TimeUnit.MINUTES // minimum interval for WorkManager
                ).build();

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                UNIQUE_WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                request
        );
    }
}

