package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v4 extends a5 implements m4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f13788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a5[] f13790g;

    public v4(String str, int i4, int i10, long j, long j10, a5[] a5VarArr) {
        String str2;
        super("CHAP");
        iz.l(i4 <= i10);
        this.f13785b = str;
        this.f13786c = i4;
        this.f13787d = i10;
        int length = a5VarArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                str2 = null;
                break;
            }
            a5 a5Var = a5VarArr[i11];
            if (a5Var instanceof f5) {
                f5 f5Var = (f5) a5Var;
                v61 v61Var = f5Var.f7873c;
                if (f5Var.f6140a.equals("TIT2") && !v61Var.isEmpty()) {
                    str2 = (String) v61Var.get(0);
                    break;
                }
            }
            i11++;
        }
        if (str2 != null) {
            new iz1(null, str2);
        }
        this.f13788e = j;
        this.f13789f = j10;
        this.f13790g = a5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v4.class == obj.getClass()) {
            v4 v4Var = (v4) obj;
            if (this.f13786c == v4Var.f13786c && this.f13787d == v4Var.f13787d && this.f13788e == v4Var.f13788e && this.f13789f == v4Var.f13789f && Objects.equals(this.f13785b, v4Var.f13785b) && Arrays.equals(this.f13790g, v4Var.f13790g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13785b.hashCode() + ((((((((this.f13786c + 527) * 31) + this.f13787d) * 31) + ((int) this.f13788e)) * 31) + ((int) this.f13789f)) * 31);
    }
}
