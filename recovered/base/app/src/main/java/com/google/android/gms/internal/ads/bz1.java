package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bz1 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cz1 f6718a;

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        HashMap map = dz1.f7480a;
        cz1 cz1Var = this.f6718a;
        return cz1Var.zza(obj2) - cz1Var.zza(obj);
    }
}
