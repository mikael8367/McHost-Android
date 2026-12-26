package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class og {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ku f11314f = ku.f9913b;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public final void a(Object obj, Object obj2, int i4, long j, boolean z2) {
        ku kuVar = ku.f9913b;
        this.f11309a = obj;
        this.f11310b = obj2;
        this.f11311c = i4;
        this.f11312d = j;
        this.f11314f = kuVar;
        this.f11313e = z2;
    }

    public final long b(int i4, int i10) {
        a aVarA = this.f11314f.a(i4);
        if (aVarA.f6069a != -1) {
            return aVarA.f6073e[i10];
        }
        return -9223372036854775807L;
    }

    public final void c(int i4) {
        this.f11314f.a(i4).getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !og.class.equals(obj.getClass())) {
            return false;
        }
        og ogVar = (og) obj;
        return Objects.equals(this.f11309a, ogVar.f11309a) && Objects.equals(this.f11310b, ogVar.f11310b) && this.f11311c == ogVar.f11311c && this.f11312d == ogVar.f11312d && this.f11313e == ogVar.f11313e && Objects.equals(this.f11314f, ogVar.f11314f);
    }

    public final int hashCode() {
        Object obj = this.f11309a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f11310b;
        int iHashCode2 = ((((iHashCode + 217) * 31) + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f11311c;
        long j = this.f11312d;
        return this.f11314f.hashCode() + (((((iHashCode2 * 31) + ((int) (j ^ (j >>> 32)))) * 961) + (this.f11313e ? 1 : 0)) * 31);
    }
}
