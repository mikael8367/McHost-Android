package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class am0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6277b;

    public /* synthetic */ am0(Object obj, int i4) {
        this.f6276a = i4;
        this.f6277b = obj;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        switch (this.f6276a) {
            case 0:
                return r41.f(new bm0(0, u2.b.a((Context) this.f6277b, "com.google.android.gms.permission.AD_ID") == 0));
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((Set) this.f6277b).iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
                return r41.f(new mm0(0, arrayList));
            case 2:
                return r41.f(new bm0(1, ((rq0) this.f6277b).f12502q));
            case 3:
                jp0 jp0Var = (jp0) this.f6277b;
                String str = null;
                if (jp0Var == null) {
                    return r41.f(new im0(str, 2));
                }
                String str2 = jp0Var.f9459a;
                return b9.c.b(str2) ? r41.f(new im0(str, 2)) : r41.f(new im0(str2, 2));
            case 4:
                return r41.f(new tn0((gq0) this.f6277b, 0));
            case 5:
                return r41.f(new nm0(2, (Bundle) this.f6277b));
            case 6:
                return r41.f(new im0((String) this.f6277b, 4));
            default:
                return r41.V(r41.R(r41.f(new Bundle()), ((Long) v7.r.f34166e.f34169c.a(yl.f15215t5)).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.f6277b), k6.f9710q, ky.f9963a);
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        switch (this.f6276a) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                return 58;
            case 3:
                return 15;
            case 4:
                return 25;
            case 5:
                return 30;
            case 6:
                return 31;
            default:
                return 49;
        }
    }
}
