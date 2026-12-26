package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j00 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j00 f9233e = new j00(-1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9237d;

    public j00(int i4, int i10, int i11) {
        this.f9234a = i4;
        this.f9235b = i10;
        this.f9236c = i11;
        this.f9237d = zr0.d(i11) ? zr0.f(i11) * i10 : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j00)) {
            return false;
        }
        j00 j00Var = (j00) obj;
        return this.f9234a == j00Var.f9234a && this.f9235b == j00Var.f9235b && this.f9236c == j00Var.f9236c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f9234a), Integer.valueOf(this.f9235b), Integer.valueOf(this.f9236c));
    }

    public final String toString() {
        int i4 = this.f9234a;
        int length = String.valueOf(i4).length();
        int i10 = this.f9235b;
        int length2 = String.valueOf(i10).length();
        int i11 = this.f9236c;
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 38, length2, 11, String.valueOf(i11).length()) + 1);
        a4.a.t(sb2, "AudioFormat[sampleRate=", i4, ", channelCount=", i10);
        return x8.b.a(sb2, ", encoding=", i11, "]");
    }
}
