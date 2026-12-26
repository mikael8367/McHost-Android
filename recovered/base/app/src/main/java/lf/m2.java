package lf;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m2 extends cg.i implements kg.e {
    public final /* synthetic */ l0.t0 C;
    public final /* synthetic */ l0.t0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0.x0 f27188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f27191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.x0 f27193f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(l0.x0 x0Var, l0.t0 t0Var, l0.t0 t0Var2, kg.a aVar, l0.t0 t0Var3, l0.x0 x0Var2, l0.t0 t0Var4, l0.t0 t0Var5, ag.c cVar) {
        super(2, cVar);
        this.f27188a = x0Var;
        this.f27189b = t0Var;
        this.f27190c = t0Var2;
        this.f27191d = aVar;
        this.f27192e = t0Var3;
        this.f27193f = x0Var2;
        this.C = t0Var4;
        this.D = t0Var5;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new m2(this.f27188a, this.f27189b, this.f27190c, this.f27191d, this.f27192e, this.f27193f, this.C, this.D, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        m2 m2Var = (m2) create((ug.c0) obj, (ag.c) obj2);
        vf.r rVar = vf.r.f34459a;
        m2Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        cf.n5.y(obj);
        u0.m mVar = u2.f27580a;
        l0.x0 x0Var = this.f27188a;
        if (x0Var.h() >= 0) {
            l0.t0 t0Var = this.f27189b;
            if (((List) t0Var.getValue()).size() > x0Var.h()) {
                List list = (List) t0Var.getValue();
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (kotlin.jvm.internal.m.a(((xe.g) it.next()).f35978z, "VERIFYING")) {
                        }
                    }
                    x0Var.i(-1);
                    this.f27190c.setValue(Boolean.FALSE);
                    u2.P(this.f27191d, this.f27192e, this.f27193f, this.C, this.D, true);
                } else {
                    x0Var.i(-1);
                    this.f27190c.setValue(Boolean.FALSE);
                    u2.P(this.f27191d, this.f27192e, this.f27193f, this.C, this.D, true);
                }
            }
        }
        return vf.r.f34459a;
    }
}
