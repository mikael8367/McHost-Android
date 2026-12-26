package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e6 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l4 f17143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w7 f17144b;

    public e6(l4 l4Var, w7 w7Var) {
        this.f17143a = l4Var;
        this.f17144b = w7Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        x5 x5Var = (x5) obj;
        x5 x5Var2 = (x5) obj2;
        if (x5Var instanceof b6) {
            return !(x5Var2 instanceof b6) ? 1 : 0;
        }
        if (x5Var2 instanceof b6) {
            return -1;
        }
        l4 l4Var = this.f17143a;
        return l4Var == null ? x5Var.zzc().compareTo(x5Var2.zzc()) : (int) qg.l(l4Var.c(this.f17144b, Arrays.asList(x5Var, x5Var2)).zzd().doubleValue());
    }
}
