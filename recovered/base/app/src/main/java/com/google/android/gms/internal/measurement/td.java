package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.android.gms.internal.ads.p20;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class td implements pa.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17662c;

    public /* synthetic */ td(int i4, Object obj, Object obj2) {
        this.f17660a = i4;
        this.f17661b = obj;
        this.f17662c = obj2;
    }

    @Override // pa.z
    public final ListenableFuture apply(Object obj) throws IOException {
        switch (this.f17660a) {
            case 0:
                vd vdVar = (vd) this.f17661b;
                return ((zb) vdVar.f17725d.get()).a(new d6(vdVar, (yd) this.f17662c));
            case 1:
                List list = (List) this.f17661b;
                lf lfVar = (lf) obj;
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    throw s.f0.l(it);
                }
                ef efVar = new ef(this, arrayList, size);
                int i4 = lg.f17431a;
                int i10 = 4;
                td tdVar = new td(i10, wf.a(), efVar);
                pa.d0 d0Var = pa.d0.f29830a;
                return pa.m0.g(pa.m0.f(pa.m0.g(pa.m0.e(lfVar.f17430a.f17195e.v()), new td(i10, wf.a(), new td(3, lfVar, tdVar)), d0Var), new ka.e(), d0Var), new td(i10, wf.a(), new ef(this, size, arrayList)), d0Var);
            case 2:
                p20 p20Var = (p20) this.f17661b;
                pa.s sVar = (pa.s) this.f17662c;
                p20Var.e((Uri) pa.m0.b((ListenableFuture) p20Var.f11495b), obj);
                synchronized (p20Var.f11501h) {
                    p20Var.j = sVar;
                    break;
                }
                return pa.m0.d(obj);
            case 3:
                return ((lf) this.f17661b).f17430a.f17193c.c((td) this.f17662c, pa.d0.f29830a);
            default:
                kg kgVar = (kg) this.f17661b;
                kotlin.jvm.internal.m.c(kgVar);
                jg jgVarC = wf.c();
                kg kgVarB = wf.b(jgVarC, kgVar);
                try {
                    ListenableFuture listenableFutureApply = ((pa.z) this.f17662c).apply(obj);
                    if (listenableFutureApply == null) {
                        throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
                    }
                    wf.b(jgVarC, kgVarB);
                    return listenableFutureApply;
                } catch (Throwable th2) {
                    try {
                        vf.a(th2);
                        throw th2;
                    } catch (Throwable th3) {
                        wf.b(jgVarC, kgVarB);
                        throw th3;
                    }
                }
        }
    }

    public String toString() {
        switch (this.f17660a) {
            case 4:
                pa.z zVar = (pa.z) this.f17662c;
                StringBuilder sb2 = new StringBuilder(zVar.toString().length() + 14);
                sb2.append("propagating=[");
                sb2.append(zVar);
                sb2.append("]");
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
