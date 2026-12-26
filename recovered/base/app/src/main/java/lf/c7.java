package lf;

import cf.zk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c7 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f26807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26810e;

    public /* synthetic */ c7(int i4, Object obj, Object obj2, Object obj3, boolean z2) {
        this.f26806a = i4;
        this.f26807b = z2;
        this.f26808c = obj;
        this.f26809d = obj2;
        this.f26810e = obj3;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f26806a) {
            case 0:
                bf.p3 p3Var = (bf.p3) this.f26808c;
                l0.h2 h2Var = (l0.h2) this.f26809d;
                l0.h2 h2Var2 = (l0.h2) this.f26810e;
                if (this.f26807b) {
                    List list = (List) h2Var.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        xe.g gVar = (xe.g) obj;
                        List list2 = (List) h2Var2.getValue();
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    bf.r0 r0Var = (bf.r0) it.next();
                                    if (kotlin.jvm.internal.m.a(r0Var.f2687a, gVar.f35954a) && r0Var.f2690d && !r0Var.f2692f) {
                                    }
                                    break;
                                }
                            }
                        }
                        arrayList.add(obj);
                    }
                    p3Var.b(new bf.k3(arrayList, p3Var, null));
                }
                break;
            default:
                kg.c cVar = (kg.c) this.f26808c;
                zk zkVar = (zk) this.f26809d;
                kg.a aVar = (kg.a) this.f26810e;
                if (this.f26807b) {
                    cVar.invoke(zkVar);
                } else if (aVar != null) {
                    aVar.invoke();
                }
                break;
        }
        return vf.r.f34459a;
    }
}
