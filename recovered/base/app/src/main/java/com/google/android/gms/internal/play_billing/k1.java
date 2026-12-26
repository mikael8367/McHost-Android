package com.google.android.gms.internal.play_billing;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k1 f18017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k1 f18018c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f18019a;

    static {
        if (z4.f18169d) {
            f18018c = null;
            f18017b = null;
        } else {
            f18018c = new k1(null);
            f18017b = new k1(null);
        }
    }

    public k1(CancellationException cancellationException) {
        this.f18019a = cancellationException;
    }
}
