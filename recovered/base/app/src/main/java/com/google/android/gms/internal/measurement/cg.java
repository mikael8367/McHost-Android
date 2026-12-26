package com.google.android.gms.internal.measurement;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cg extends uf {
    public static final cg C;

    static {
        UUID uuidRandomUUID = UUID.randomUUID();
        C = new cg("<skip trace>", uuidRandomUUID, rf.k(uuidRandomUUID), fg.f17200e, wf.c());
    }

    @Override // com.google.android.gms.internal.measurement.kg
    public final kg h0(String str, gg ggVar, jg jgVar) {
        throw new IllegalStateException("Can't create child trace for no trace!");
    }

    @Override // com.google.android.gms.internal.measurement.kg
    public final gg zzl() {
        return fg.f17200e;
    }
}
