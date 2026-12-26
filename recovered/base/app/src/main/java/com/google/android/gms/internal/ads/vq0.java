package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hq0 f13970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jq0 f13971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt0 f13972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ut0 f13973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qs0 f13974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w30 f13975f;

    public vq0(wt0 wt0Var, ut0 ut0Var, hq0 hq0Var, jq0 jq0Var, w30 w30Var, qs0 qs0Var) {
        this.f13970a = hq0Var;
        this.f13971b = jq0Var;
        this.f13972c = wt0Var;
        this.f13973d = ut0Var;
        this.f13975f = w30Var;
        this.f13974e = qs0Var;
    }

    public final void a(ArrayList arrayList, j80 j80Var) {
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            String str = (String) obj;
            hq0 hq0Var = this.f13970a;
            if (hq0Var.f8744i0) {
                String str2 = this.f13971b.f9467b;
                ut0 ut0Var = this.f13973d;
                ut0Var.getClass();
                u7.k.C.f33316k.getClass();
                sb sbVar = new sb(2, System.currentTimeMillis(), str2, str);
                ji0 ji0Var = ut0Var.f13676a;
                ji0Var.getClass();
                ji0Var.k(new u50(7, (Object) ji0Var, (Object) sbVar, false));
            } else {
                qs0 qs0Var = this.f13974e;
                this.f13972c.b(str, hq0Var.f8773x0, qs0Var, j80Var);
            }
        }
    }

    public final void b(int i4, ArrayList arrayList) {
        ListenableFuture listenableFutureF;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String str = (String) obj;
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Nb)).booleanValue() && w30.b(str)) {
                listenableFutureF = this.f13975f.a(str, v7.p.f34156g.f34161e);
            } else {
                listenableFutureF = r41.f(str);
            }
            a8.g gVar = new a8.g(this, i4, 8);
            listenableFutureF.a(new ka1(0, listenableFutureF, gVar), ky.f9963a);
        }
    }
}
