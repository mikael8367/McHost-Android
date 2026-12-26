package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o2 extends RuntimeException {
    public o2() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final r1 a() {
        return new r1(getMessage());
    }
}
