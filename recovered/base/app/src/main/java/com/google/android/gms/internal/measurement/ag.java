package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.ur;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ag extends rf implements tf {
    public static final ur C = new ur(5);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Exception f17054f;

    public ag(UUID uuid, String str, Exception exc, jg jgVar) {
        super("<missing root>", uuid, str, jgVar);
        this.f17054f = exc;
    }

    @Override // com.google.android.gms.internal.measurement.tf
    public final bg b0(String str, gg ggVar, boolean z2, jg jgVar) {
        if (z2) {
            AtomicReference atomicReference = wf.f17763a;
        }
        return new bg(str, this, ggVar, z2, jgVar);
    }

    @Override // com.google.android.gms.internal.measurement.kg
    public final kg h0(String str, gg ggVar, jg jgVar) {
        AtomicReference atomicReference = wf.f17763a;
        return b0(str, ggVar, true, jgVar);
    }

    @Override // com.google.android.gms.internal.measurement.tf
    public final Exception zzf() {
        return this.f17054f;
    }

    @Override // com.google.android.gms.internal.measurement.kg
    public final gg zzh() {
        return fg.f17200e;
    }
}
