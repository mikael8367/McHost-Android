package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v02 extends oh {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f13733g = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x4 f13737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v1 f13738f;

    static {
        s61 s61Var = v61.f13811b;
        r71 r71Var = r71.f12346e;
        List list = Collections.EMPTY_LIST;
        r71 r71Var2 = r71.f12346e;
        k3 k3Var = k3.f9657a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new i2(uri, r71Var2);
        }
        new z();
        t6 t6Var = t6.C;
    }

    public v02(long j, long j10, boolean z2, x4 x4Var, v1 v1Var) {
        this.f13734b = j;
        this.f13735c = j10;
        this.f13736d = z2;
        x4Var.getClass();
        this.f13737e = x4Var;
        this.f13738f = v1Var;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int a() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final zg b(int i4, zg zgVar, long j) {
        iz.U(i4, 1);
        Object obj = zg.f15654m;
        zgVar.a(this.f13737e, this.f13736d, false, this.f13738f, this.f13735c);
        return zgVar;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int c() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final og d(int i4, og ogVar, boolean z2) {
        iz.U(i4, 1);
        Object obj = z2 ? f13733g : null;
        ku kuVar = ku.f9913b;
        ogVar.a(null, obj, 0, this.f13734b, false);
        return ogVar;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int e(Object obj) {
        return f13733g.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final Object f(int i4) {
        iz.U(i4, 1);
        return f13733g;
    }
}
