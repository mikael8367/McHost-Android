package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nr0 implements lr0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10978a;

    public nr0(String str) {
        this.f10978a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nr0) {
            return this.f10978a.equals(((nr0) obj).f10978a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10978a.hashCode();
    }

    public final String toString() {
        return this.f10978a;
    }
}
