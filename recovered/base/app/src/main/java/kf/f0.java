package kf;

import cf.n5;
import cf.th;
import java.util.List;
import l0.i2;
import l0.t0;
import qf.c6;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r4.a0 f25956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f25957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f25958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(r4.a0 a0Var, t0 t0Var, t0 t0Var2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f25955a = i4;
        this.f25956b = a0Var;
        this.f25957c = t0Var;
        this.f25958d = t0Var2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f25955a) {
            case 0:
                return new f0(this.f25956b, this.f25957c, this.f25958d, cVar, 0);
            default:
                return new f0(this.f25956b, this.f25957c, this.f25958d, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f25955a) {
            case 0:
                f0 f0Var = (f0) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                f0Var.invokeSuspend(rVar);
                return rVar;
            default:
                f0 f0Var2 = (f0) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                f0Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        r4.v vVar;
        r4.v vVar2;
        r4.v vVar3;
        int i4 = this.f25955a;
        vf.r rVar = vf.r.f34459a;
        r4.a0 a0Var = this.f25956b;
        t0 t0Var = this.f25958d;
        t0 t0Var2 = this.f25957c;
        String str = null;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                i2 i2Var = h0.f25966a;
                if (((String) t0Var2.getValue()) != null) {
                    r4.k kVar = (r4.k) t0Var.getValue();
                    if (((kVar == null || (vVar2 = kVar.f31339b) == null) ? null : vVar2.C) != null) {
                        q0 q0Var = q0.f26040d;
                        List listF = th.F(q0Var.f26048a, "remote_control");
                        r4.k kVar2 = (r4.k) t0Var.getValue();
                        if (kVar2 != null && (vVar = kVar2.f31339b) != null) {
                            str = vVar.C;
                        }
                        if (!wf.m.e0(listF, str)) {
                            a0Var.i(q0Var.f26048a, new e0(0));
                        }
                    }
                }
                break;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                i2 i2Var2 = h0.f25966a;
                r4.k kVar3 = (r4.k) t0Var2.getValue();
                String str2 = (kVar3 == null || (vVar3 = kVar3.f31339b) == null) ? null : vVar3.C;
                if (((Boolean) t0Var.getValue()).booleanValue() && str2 != null) {
                    h1 h1Var = c6.f30573a;
                    Boolean bool = Boolean.FALSE;
                    h1Var.getClass();
                    h1Var.k(null, bool);
                    r0 r0Var = r0.f26043d;
                    if (!str2.equals(r0Var.f26048a)) {
                        a0Var.i(r0Var.f26048a, new e0(1));
                    }
                }
                break;
        }
        return rVar;
    }
}
