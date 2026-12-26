package com.google.android.gms.internal.measurement;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bg extends uf implements tf {
    public final Exception C;
    public final boolean D;

    /* JADX WARN: Multi-variable type inference failed */
    public bg(String str, tf tfVar, gg ggVar, boolean z2, jg jgVar) {
        super("<missing root>:".concat(str), (rf) tfVar, gg.a(ggVar, fg.f17201f), jgVar);
        this.C = tfVar.zzf();
        this.D = z2;
    }

    @Override // com.google.android.gms.internal.measurement.tf
    public final bg b0(String str, gg ggVar, boolean z2, jg jgVar) {
        boolean z8 = this.D;
        if (z2 && !z8) {
            AtomicReference atomicReference = wf.f17763a;
        }
        boolean z10 = true;
        if ((!z2 || z8) && !z8) {
            z10 = false;
        }
        return new bg(str, this, ggVar, z10, jgVar);
    }

    @Override // com.google.android.gms.internal.measurement.kg
    public final kg h0(String str, gg ggVar, jg jgVar) {
        AtomicReference atomicReference = wf.f17763a;
        return b0(str, ggVar, true, jgVar);
    }

    @Override // com.google.android.gms.internal.measurement.tf
    public final Exception zzf() {
        return this.C;
    }

    @Override // com.google.android.gms.internal.measurement.kg
    public final gg zzl() {
        return fg.f17200e;
    }

    public bg(UUID uuid, String str, String str2, gg ggVar, Exception exc, jg jgVar) {
        super("<missing root>:".concat(str2), uuid, str, gg.a(ggVar, fg.f17201f), jgVar);
        this.C = exc;
        this.D = false;
    }
}
