package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rw1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final rw1 f12547d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b71 f12550c;

    static {
        rw1 rw1Var;
        if (Build.VERSION.SDK_INT >= 33) {
            a71 a71Var = new a71(4);
            for (int i4 = 1; i4 <= 10; i4++) {
                a71Var.f(Integer.valueOf(zr0.e(i4)));
            }
            rw1Var = new rw1(2, a71Var.h());
        } else {
            rw1Var = new rw1(2, 10);
        }
        f12547d = rw1Var;
    }

    public rw1(int i4, int i10) {
        this.f12548a = i4;
        this.f12549b = i10;
        this.f12550c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rw1)) {
            return false;
        }
        rw1 rw1Var = (rw1) obj;
        return this.f12548a == rw1Var.f12548a && this.f12549b == rw1Var.f12549b && Objects.equals(this.f12550c, rw1Var.f12550c);
    }

    public final int hashCode() {
        b71 b71Var = this.f12550c;
        return (((this.f12548a * 31) + this.f12549b) * 31) + (b71Var == null ? 0 : b71Var.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f12550c);
        int i4 = this.f12548a;
        int length = String.valueOf(i4).length();
        int i10 = this.f12549b;
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 38, String.valueOf(i10).length(), 15, strValueOf.length()) + 1);
        a4.a.t(sb2, "AudioProfile[format=", i4, ", maxChannelCount=", i10);
        return a4.a.j(sb2, ", channelMasks=", strValueOf, "]");
    }

    public rw1(int i4, Set set) {
        this.f12548a = i4;
        b71 b71VarK = b71.k(set);
        this.f12550c = b71VarK;
        e81 e81VarA = b71VarK.a();
        int iMax = 0;
        while (e81VarA.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) e81VarA.next()).intValue()));
        }
        this.f12549b = iMax;
    }
}
