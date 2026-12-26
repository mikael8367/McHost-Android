package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qf0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ab.g f12044b = new ab.g(5);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12046d;

    public qf0(Object obj) {
        this.f12043a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qf0.class != obj.getClass()) {
            return false;
        }
        return this.f12043a.equals(((qf0) obj).f12043a);
    }

    public final int hashCode() {
        return this.f12043a.hashCode();
    }
}
