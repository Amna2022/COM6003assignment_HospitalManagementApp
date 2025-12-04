package com.example.hospimanagementapp.data;

import android.util.Log;

import com.example.hospimanagementapp.model.PendingUpdate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
    Lab 4 Notes:
    - This repository stores pending updates only in memory (not in a real database).
    - Because this is not permanent storage, no sensitive data is written to the device.
    - For security, we avoid logging full patient details.
    - In a real secure system, this would be saved using a Room DAO with
      parameterised queries (safe against SQL injection).
*/
public class PendingUpdateRepository {

    // Lab 4: In-memory list = temporary, not stored on device
    private static final List<PendingUpdate> PENDING_UPDATES = new ArrayList<>();

    // Save one pending update (used by RecordVitalSignsActivity)
    public static void save(PendingUpdate update) {
        if (update == null) {
            return; // Lab 4: Safe null check
        }

        PENDING_UPDATES.add(update);

        /*
            Lab 4:
            - Log is for debugging only.
            - No sensitive information should be printed here.
        */
        Log.d("PendingUpdateRepo",
                "Saved pending update. Count = " + PENDING_UPDATES.size());

        /*
            Lab 4 (Future work idea):
            - In a real app, we would:
                * Save this into an encrypted Room database (SQLCipher)
                * Use background threads for saving
                * Sync securely with a server
        */
    }

    // Get all pending updates (for a future sync feature)
    public static List<PendingUpdate> getAll() {
        // Lab 4: Returning read-only list to avoid unexpected modifications
        return Collections.unmodifiableList(PENDING_UPDATES);
    }

    // Clear pending updates after successful sync
    public static void clear() {
        // Lab 4: Simple in-memory clear (safe, no stored data removed)
        PENDING_UPDATES.clear();
    }
}

