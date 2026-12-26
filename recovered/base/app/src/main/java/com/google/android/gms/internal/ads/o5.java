package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o5 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11182c;

    public /* synthetic */ o5(long j, long j10, long j11) {
        this.f11180a = j;
        this.f11181b = j10;
        this.f11182c = j11;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.f11180a, ((o5) obj).f11180a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o5)) {
            return false;
        }
        o5 o5Var = (o5) obj;
        return this.f11180a == o5Var.f11180a && this.f11181b == o5Var.f11181b && this.f11182c == o5Var.f11182c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f11180a), Long.valueOf(this.f11181b), Long.valueOf(this.f11182c));
    }
}
