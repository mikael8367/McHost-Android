package com.google.android.recaptcha.internal;

import android.content.Context;
import v8.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzbs {
    private final f zza;

    public zzbs() {
        this.zza = f.f34210b;
    }

    public final int zza(Context context) {
        int iC = this.zza.c(context);
        return (iC == 1 || iC == 3 || iC == 9) ? 4 : 3;
    }

    public zzbs(f fVar) {
        this.zza = fVar;
    }
}
