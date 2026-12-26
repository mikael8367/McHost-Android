package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t90 extends xo1 implements ei {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f13179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f13180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hq0 f13181d;

    public t90(Context context, Set set, hq0 hq0Var) {
        super(set);
        this.f13179b = new WeakHashMap(1);
        this.f13180c = context;
        this.f13181d = hq0Var;
    }

    public final synchronized void A1(View view) {
        try {
            WeakHashMap weakHashMap = this.f13179b;
            fi fiVar = (fi) weakHashMap.get(view);
            if (fiVar == null) {
                fi fiVar2 = new fi(this.f13180c, view);
                fiVar2.H.add(this);
                fiVar2.d(3);
                weakHashMap.put(view, fiVar2);
                fiVar = fiVar2;
            }
            if (this.f13181d.X) {
                ul ulVar = yl.f15029i2;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    long jLongValue = ((Long) rVar.f34169c.a(yl.f15013h2)).longValue();
                    ta taVar = fiVar.E;
                    synchronized (taVar.f13184c) {
                        taVar.f13182a = jLongValue;
                    }
                    return;
                }
                throw th;
            }
            ta taVar2 = fiVar.E;
            long j = fi.K;
            synchronized (taVar2.f13184c) {
                taVar2.f13182a = j;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.ei
    public final synchronized void s(di diVar) {
        v1(new ry0(diVar, 18));
    }
}
