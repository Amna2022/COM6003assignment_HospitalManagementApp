// PendingUpdate.java
package com.example.hospimanagementapp.model;

// one queued update for offline sync
public class PendingUpdate {

    private int localId;       // local id in queue
    private String type;       // e.g. "VITAL_SIGN"
    private String payload;    // simple string payload
    private boolean sent;      // true when sync done

    public PendingUpdate(int localId,

                         String type,
                         String payload,
                         boolean sent) {
        this.localId = localId;
        this.type = type;
        this.payload = payload;
        this.sent = sent;
    }

    public int getLocalId() {
        return localId;
    }

    public String getType() {
        return type;
    }

    public String getPayload() {
        return payload;
    }

    public boolean isSent() {
        return sent;
    }

    public void setSent(boolean sent) {
        this.sent = sent;
    }
}
