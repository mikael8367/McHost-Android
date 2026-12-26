package com.google.android.gms.common.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class e extends Exception {

    @Deprecated
    protected final Status mStatus;

    public e(Status status) {
        int i4 = status.f5938a;
        String str = status.f5939b;
        str = str == null ? "" : str;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 2 + String.valueOf(str).length());
        sb2.append(i4);
        sb2.append(": ");
        sb2.append(str);
        super(sb2.toString());
        this.mStatus = status;
    }

    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.f5938a;
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.f5939b;
    }
}
