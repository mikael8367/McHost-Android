package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class af implements me {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17053a;

    static {
        new AtomicInteger();
    }

    @Override // com.google.android.gms.internal.measurement.me
    public final Object a(le leVar) throws IOException {
        if (this.f17053a) {
            if (leVar.f17427b.isEmpty()) {
                return leVar.f17426a.c(leVar.f17429d);
            }
            throw new androidx.datastore.preferences.protobuf.l("Short circuit would skip transforms.");
        }
        Closeable closeableD = b1.d(leVar);
        try {
            if (!(closeableD instanceof te)) {
                throw new IOException("Not convertible and fallback to pipe is disabled.");
            }
            File fileZza = ((te) closeableD).zza();
            if (closeableD != null) {
                closeableD.close();
            }
            return fileZza;
        } catch (Throwable th2) {
            if (closeableD != null) {
                try {
                    closeableD.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }
}
