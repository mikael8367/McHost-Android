package com.google.android.gms.internal.ads;

import android.net.NetworkCapabilities;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wg extends bh {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final vf f14199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f14200i;
    public final long j;

    public wg(hg hgVar, zd zdVar, int i4, vf vfVar, long j, long j10) {
        super(hgVar, "doPNhtWFgjK86AYDqjLnkjmRU6pVmlnTYvKAFVlvd1J+haSnVQfplqwhHFumdMPj", "JZhG+MCqbcF5vZPXuiPwkxfhXvLZOSaUPhCvw50g47U=", zdVar, i4, 11);
        this.f14199h = vfVar;
        this.f14200i = j;
        this.j = j10;
    }

    @Override // com.google.android.gms.internal.ads.bh
    public final void a() {
        vf vfVar = this.f14199h;
        if (vfVar != null) {
            String str = (String) this.f6570e.invoke(null, (NetworkCapabilities) vfVar.f13881b, Long.valueOf(this.f14200i), Long.valueOf(this.j));
            tf tfVar = new tf();
            HashMap mapV = yv0.v(str);
            if (mapV != null) {
                tfVar.f13222p0 = (Long) mapV.get(0);
                tfVar.f13223q0 = (Long) mapV.get(1);
                tfVar.f13224r0 = (Long) mapV.get(2);
            }
            zd zdVar = this.f6569d;
            synchronized (zdVar) {
                try {
                    long jLongValue = tfVar.f13222p0.longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).O0(jLongValue);
                    if (((Long) tfVar.f13223q0).longValue() >= 0) {
                        long jLongValue2 = ((Long) tfVar.f13223q0).longValue();
                        zdVar.c();
                        ((ne) zdVar.f6964b).n0(jLongValue2);
                    }
                    if (((Long) tfVar.f13224r0).longValue() >= 0) {
                        long jLongValue3 = ((Long) tfVar.f13224r0).longValue();
                        zdVar.c();
                        ((ne) zdVar.f6964b).o0(jLongValue3);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
