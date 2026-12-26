package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qj0 implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f12075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f12076f;

    public /* synthetic */ qj0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4) {
        this.f12071a = i4;
        this.f12072b = obj;
        this.f12073c = obj2;
        this.f12074d = obj3;
        this.f12075e = obj4;
        this.f12076f = obj5;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) {
        iv0 iv0Var;
        boolean z2;
        w81 w81Var;
        lr0 lr0Var;
        Object obj2 = null;
        switch (this.f12071a) {
            case 0:
                rj0 rj0Var = (rj0) this.f12072b;
                Uri uri = (Uri) this.f12073c;
                nq0 nq0Var = (nq0) this.f12074d;
                hq0 hq0Var = (hq0) this.f12075e;
                jq0 jq0Var = (jq0) this.f12076f;
                try {
                    Intent intent = (Intent) new com.google.android.gms.common.api.internal.z(11).a().f16406b;
                    intent.setData(uri);
                    y7.e eVar = new y7.e(intent, null);
                    my myVar = new my();
                    y20 y20Var = (y20) rj0Var.f12428c;
                    x20 x20Var = new x20(y20Var.f14722b, y20Var.f14723c, new zq0(nq0Var, hq0Var, (String) null), new oa0(28, new zq0(23, rj0Var, myVar, hq0Var, false), obj2));
                    myVar.b(new AdOverlayInfoParcel(eVar, null, (i80) x20Var.G0.zzb(), null, new a8.a(0, 0, false), null, null, jq0Var.f9467b));
                    ((gq0) rj0Var.f12430e).c(2, 3);
                    return r41.f(x20Var.T());
                } catch (Throwable th2) {
                    int i4 = z7.z.f37050b;
                    a8.m.d("Error in CustomTabsAdRenderer", th2);
                    throw th2;
                }
            default:
                fj fjVar = (fj) this.f12072b;
                bc0 bc0Var = (bc0) this.f12073c;
                ip0 ip0Var = (ip0) this.f12074d;
                qp0 qp0Var = (qp0) this.f12075e;
                c70 c70Var = (c70) this.f12076f;
                kp0 kp0Var = (kp0) obj;
                if (kp0Var != null) {
                    qp0 qp0Var2 = ip0Var.f9120a;
                    bc0 bc0Var2 = ip0Var.f9121b;
                    v7.b3 b3Var = ip0Var.f9122c;
                    String str = ip0Var.f9123d;
                    Executor executor = ip0Var.f9124e;
                    v7.h3 h3Var = ip0Var.f9125f;
                    lr0 lr0Var2 = kp0Var.f9899a;
                    ip0 ip0Var2 = new ip0(qp0Var2, bc0Var2, b3Var, str, executor, h3Var, lr0Var2);
                    kr0 kr0Var = kp0Var.f9901c;
                    if (kr0Var != null) {
                        fjVar.f8025e = null;
                        u uVar = (u) fjVar.f8023c;
                        synchronized (uVar) {
                            ((ArrayDeque) uVar.f13385d).add(ip0Var2);
                        }
                        return fjVar.n(kr0Var, bc0Var);
                    }
                    u uVar2 = (u) fjVar.f8023c;
                    synchronized (uVar2) {
                        try {
                            uVar2.f13382a = 2;
                            synchronized (uVar2) {
                                try {
                                    iv0Var = (iv0) uVar2.f13386e;
                                    z2 = iv0Var == null;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                            if (w81Var != null) {
                                fjVar.f8025e = null;
                                return r41.T(w81Var, new mq(fjVar, 11), (Executor) fjVar.f8026f);
                            }
                            synchronized (uVar2) {
                                ((ArrayDeque) uVar2.f13385d).add(ip0Var2);
                            }
                            bc0Var = new bc0(9, (pp0) bc0Var.f6536c, kp0Var.f9900b, false);
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    if (z2) {
                        w81Var = null;
                    } else {
                        synchronized (iv0Var) {
                            try {
                                if (iv0Var.f9184b || iv0Var.f9183a || (lr0Var = ((ip0) iv0Var.f9185c).f9126g) == null || !lr0Var.equals(lr0Var2)) {
                                    w81Var = null;
                                } else {
                                    iv0Var.f9183a = true;
                                    w81Var = (w81) iv0Var.f9186d;
                                }
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                    if (w81Var != null) {
                        fjVar.f8025e = null;
                        return r41.T(w81Var, new mq(fjVar, 11), (Executor) fjVar.f8026f);
                    }
                    synchronized (uVar2) {
                        ((ArrayDeque) uVar2.f13385d).add(ip0Var2);
                        bc0Var = new bc0(9, (pp0) bc0Var.f6536c, kp0Var.f9900b, false);
                    }
                }
                ListenableFuture listenableFutureU = ((u50) fjVar.f8021a).u(bc0Var, qp0Var, c70Var);
                fjVar.f8025e = c70Var;
                return listenableFutureU;
        }
    }
}
