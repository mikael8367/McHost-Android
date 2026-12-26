package com.google.android.gms.internal.measurement;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class uf extends rf {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final gg f17688f;

    public uf(String str, rf rfVar, gg ggVar, jg jgVar) {
        super(str, rfVar, jgVar);
        cf.th.i(ggVar.f17258c);
        this.f17688f = ggVar;
    }

    @Override // com.google.android.gms.internal.measurement.kg
    public final gg zzh() {
        return gg.a(this.f17688f, zzl());
    }

    public uf(String str, UUID uuid, String str2, gg ggVar, jg jgVar) {
        super(str, uuid, str2, jgVar);
        cf.th.i(ggVar.f17258c);
        this.f17688f = ggVar;
    }
}
