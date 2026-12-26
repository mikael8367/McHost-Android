package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.android.gms.internal.ads.p20;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jf implements pa.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p20 f17369b;

    public /* synthetic */ jf(p20 p20Var, int i4) {
        this.f17368a = i4;
        this.f17369b = p20Var;
    }

    @Override // pa.y
    public final ListenableFuture call() {
        ListenableFuture listenableFutureA;
        int i4 = this.f17368a;
        p20 p20Var = this.f17369b;
        int i10 = 4;
        switch (i4) {
            case 0:
                pa.w0 w0Var = (pa.w0) p20Var.f11497d;
                try {
                    return pa.m0.d(p20Var.d((Uri) pa.m0.b((ListenableFuture) p20Var.f11495b)));
                } catch (IOException e10) {
                    ka.h hVar = (ka.h) p20Var.f11499f;
                    hVar.getClass();
                    if ((e10 instanceof ue) || (e10.getCause() instanceof ue)) {
                        return pa.m0.c(e10);
                    }
                    mf mfVar = (mf) hVar.f25515a;
                    mfVar.getClass();
                    if (e10.getCause() instanceof r1) {
                        pa.p0 p0VarD = pa.m0.d(mfVar.f17465a);
                        hf hfVar = new hf(p20Var, 2);
                        int i11 = lg.f17431a;
                        listenableFutureA = pa.m0.a(pa.m0.g(p0VarD, new td(i10, wf.a(), hfVar), w0Var), IOException.class, new gd(e10, 5), pa.d0.f29830a);
                    } else {
                        listenableFutureA = pa.m0.c(e10);
                    }
                    hf hfVar2 = new hf(p20Var, 1);
                    int i12 = lg.f17431a;
                    return pa.m0.g(listenableFutureA, new td(i10, wf.a(), hfVar2), w0Var);
                }
            default:
                hf hfVar3 = new hf(p20Var, 3);
                int i13 = lg.f17431a;
                return pa.m0.e(pa.m0.g((ListenableFuture) p20Var.f11495b, new td(i10, wf.a(), hfVar3), (pa.w0) p20Var.f11497d));
        }
    }
}
