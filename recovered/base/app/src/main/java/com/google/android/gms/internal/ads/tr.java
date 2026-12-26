package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tr implements br, rr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rr f13302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f13303b = new HashSet();

    public tr(fr frVar) {
        this.f13302a = frVar;
    }

    @Override // com.google.android.gms.internal.ads.rr
    public final void f(String str, tp tpVar) {
        this.f13302a.f(str, tpVar);
        this.f13303b.remove(new AbstractMap.SimpleEntry(str, tpVar));
    }

    @Override // com.google.android.gms.internal.ads.rr
    public final void g(String str, tp tpVar) {
        this.f13302a.g(str, tpVar);
        this.f13303b.add(new AbstractMap.SimpleEntry(str, tpVar));
    }

    @Override // com.google.android.gms.internal.ads.br, com.google.android.gms.internal.ads.gr
    public final void zza(String str) {
        this.f13302a.zza(str);
    }
}
