package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k60 implements r80, z90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y7 f9721a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rs0 f9724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a8.a f9725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f9726f;
    public boolean C = false;
    public boolean D = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f9722b = new AtomicBoolean();

    public k60(Context context, rs0 rs0Var, a8.a aVar, jy jyVar) {
        this.f9723c = context;
        this.f9724d = rs0Var;
        this.f9725e = aVar;
        this.f9726f = jyVar;
    }

    @Override // com.google.android.gms.internal.ads.z90
    public final void a(h8.m mVar) {
        b();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    public final void b() {
        y7 y7Var;
        ListenableFuture listenableFutureA;
        int i4;
        xr xrVarL;
        boolean andSet = this.f9722b.getAndSet(true);
        Executor executor = this.f9726f;
        if (!andSet) {
            if (((Boolean) cn.f6939o.o()).booleanValue()) {
                i4 = 2;
            } else {
                i4 = 3;
                if (!((Boolean) cn.f6940p.o()).booleanValue()) {
                    if (((Boolean) cn.f6938n.o()).booleanValue()) {
                        try {
                            String strOptString = new JSONObject(u7.k.C.f33314h.g().n().f6375e).optString("local_flag_write");
                            if (TextUtils.equals(strOptString, "client")) {
                                i4 = 2;
                            } else if (!TextUtils.equals(strOptString, "service")) {
                                i4 = 1;
                            }
                        } catch (JSONException unused) {
                        }
                    } else {
                        i4 = 1;
                    }
                }
            }
            int i10 = i4 - 1;
            rs0 rs0Var = this.f9724d;
            Context context = this.f9723c;
            if (i10 == 1) {
                xrVarL = u7.k.C.f33323r.l(context, a8.a.e(), rs0Var);
            } else if (i10 == 2) {
                xrVarL = u7.k.C.f33323r.b(context, a8.a.e(), rs0Var);
            }
            mr mrVar = bp1.f6648c;
            this.f9721a = new y7(context, xrVarL.a("google.afma.sdkConstants.getSdkConstants", mrVar, mrVar), this.f9725e, executor);
            this.C = true;
        }
        if (this.C && (y7Var = this.f9721a) != null) {
            if (!((Boolean) cn.f6926a.o()).booleanValue()) {
                listenableFutureA = y7Var.a();
            } else if (((AtomicBoolean) y7Var.f14789f).compareAndSet(false, true)) {
                ListenableFuture listenableFutureA2 = y7Var.a();
                listenableFutureA2.a(new g(y7Var, 17), ky.f9970h);
                listenableFutureA = listenableFutureA2;
            } else {
                listenableFutureA = na1.f10830b;
            }
            if (!this.D && ((Boolean) wm.f14253i.o()).booleanValue()) {
                listenableFutureA.a(new g40(this, 4), executor);
            }
            s80.p(listenableFutureA, "persistFlagsClient", ky.f9970h);
        }
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
        b();
    }

    @Override // com.google.android.gms.internal.ads.z90
    public final void n(String str) {
        b();
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void h(nq0 nq0Var) {
    }
}
