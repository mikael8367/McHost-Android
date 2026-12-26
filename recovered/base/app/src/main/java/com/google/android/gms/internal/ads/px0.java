package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class px0 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11764a;

    public px0(int i4) {
        this.f11764a = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof px0) && this.f11764a == ((px0) obj).f11764a;
    }

    public final int hashCode() {
        return this.f11764a;
    }

    public final String toString() {
        int i4 = this.f11764a;
        return s.f0.m(i4, "Mp4AlternateGroup: ", new StringBuilder(String.valueOf(i4).length() + 19));
    }
}
