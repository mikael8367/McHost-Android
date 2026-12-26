package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gc extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public gc(fc fcVar, ec ecVar, long j) {
        Locale locale = Locale.US;
        Long lValueOf = Long.valueOf(j);
        super(String.format(locale, qc.a("bk3t6gFTc30="), Long.valueOf(fcVar.f7978a), Long.valueOf(ecVar.f7621a), lValueOf));
        Optional.of(ecVar);
        Optional.of(lValueOf);
    }

    public gc(fc fcVar, Exception exc) {
        super(String.format(Locale.US, qc.a("bk0="), Long.valueOf(fcVar.f7978a)), exc);
        Optional.empty();
        Optional.empty();
    }
}
