package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w8 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s8 f14134b;

    public w8(int i4, s8 s8Var) {
        this.f14133a = i4;
        this.f14134b = s8Var;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Integer.compare(this.f14133a, ((w8) obj).f14133a);
    }
}
