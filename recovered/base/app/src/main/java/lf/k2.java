package lf;

import android.content.Context;
import cf.bd;
import cf.cd;
import cf.fd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k2 extends cg.i implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public /* synthetic */ Object F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27110a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27115f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(Context context, String str, xg.t0 t0Var, xg.f1 f1Var, kg.c cVar, kg.c cVar2, String str2, kg.c cVar3, ag.c cVar4) {
        super(2, cVar4);
        this.f27111b = context;
        this.f27112c = str;
        this.f27114e = t0Var;
        this.C = f1Var;
        this.D = cVar;
        this.E = cVar2;
        this.f27113d = str2;
        this.f27115f = cVar3;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f27110a) {
            case 0:
                return new k2((gf.z) this.F, (l0.t0) this.f27111b, (kg.a) this.f27113d, (l0.t0) this.f27112c, (l0.x0) this.f27115f, (l0.t0) this.f27114e, (l0.t0) this.C, (l0.t0) this.D, (l0.t0) this.E, cVar);
            case 1:
                return new k2((gf.j) this.F, (l0.t0) this.f27111b, (l0.t0) this.f27112c, (kg.a) this.f27113d, (l0.t0) this.f27114e, (l0.x0) this.f27115f, (l0.t0) this.C, (l0.t0) this.D, (l0.t0) this.E, cVar);
            default:
                k2 k2Var = new k2((Context) this.f27111b, (String) this.f27112c, (xg.t0) this.f27114e, (xg.f1) this.C, (kg.c) this.D, (kg.c) this.E, (String) this.f27113d, (kg.c) this.f27115f, cVar);
                k2Var.F = obj;
                return k2Var;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f27110a) {
            case 0:
                k2 k2Var = (k2) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                k2Var.invokeSuspend(rVar);
                return rVar;
            case 1:
                k2 k2Var2 = (k2) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                k2Var2.invokeSuspend(rVar2);
                return rVar2;
            default:
                return ((k2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        qf.r5 r5VarD;
        switch (this.f27110a) {
            case 0:
                l0.t0 t0Var = (l0.t0) this.C;
                bg.a aVar = bg.a.f2840a;
                cf.n5.y(obj);
                l0.t0 t0Var2 = (l0.t0) this.f27111b;
                u0.m mVar = u2.f27580a;
                cd cdVar = (cd) t0Var2.getValue();
                bd bdVar = cdVar != null ? cdVar.f3410a : null;
                int i4 = bdVar == null ? -1 : j2.f27073a[bdVar.ordinal()];
                if (i4 == 1) {
                    ((gf.z) this.F).D.j(null);
                    u2.P((kg.a) this.f27113d, (l0.t0) this.f27112c, (l0.x0) this.f27115f, (l0.t0) this.f27114e, t0Var, true);
                } else if (i4 == 2 || i4 == 3) {
                    l0.x0 x0Var = (l0.x0) this.f27115f;
                    l0.t0 t0Var3 = (l0.t0) this.f27114e;
                    cd cdVar2 = (cd) t0Var2.getValue();
                    u2.Q(x0Var, t0Var3, t0Var, (cdVar2 != null ? cdVar2.f3410a : null) == bd.f3310f ? "create_failed" : "create_cancelled", "paper_install");
                    l0.t0 t0Var4 = (l0.t0) this.D;
                    cd cdVar3 = (cd) t0Var2.getValue();
                    t0Var4.setValue(cdVar3 != null ? cdVar3.f3413d : null);
                    ((l0.t0) this.E).setValue(Boolean.FALSE);
                }
                return vf.r.f34459a;
            case 1:
                l0.t0 t0Var5 = (l0.t0) this.D;
                gf.j jVar = (gf.j) this.F;
                String str = jVar.f22493e;
                bg.a aVar2 = bg.a.f2840a;
                cf.n5.y(obj);
                l0.t0 t0Var6 = (l0.t0) this.f27111b;
                u0.m mVar2 = u2.f27580a;
                if (((Boolean) t0Var6.getValue()).booleanValue() && jVar.f22499l != null) {
                    gf.l lVar = (gf.l) ((l0.t0) this.f27112c).getValue();
                    if (lVar != null) {
                        lVar.d();
                    }
                    u2.P((kg.a) this.f27113d, (l0.t0) this.f27114e, (l0.x0) this.f27115f, (l0.t0) this.C, t0Var5, true);
                } else if (((Boolean) t0Var6.getValue()).booleanValue() && str != null && !jVar.f22498k) {
                    u2.Q((l0.x0) this.f27115f, (l0.t0) this.C, t0Var5, "create_failed", "modpack_resolve");
                    t0Var6.setValue(Boolean.FALSE);
                    ((l0.t0) this.E).setValue(str);
                }
                return vf.r.f34459a;
            default:
                ug.c0 c0Var = (ug.c0) this.F;
                bg.a aVar3 = bg.a.f2840a;
                cf.n5.y(obj);
                Object obj2 = qf.n3.f30846c;
                Context context = (Context) this.f27111b;
                String str2 = (String) this.f27112c;
                synchronized (obj2) {
                    qf.n3 n3Var = qf.n3.f30844a;
                    r5VarD = qf.c.d(context.getSharedPreferences("premium_server_tools", 0).getString(str2 + ".stats", "{}"));
                }
                qf.n3.b((Context) this.f27111b, (String) this.f27112c, r5VarD, new e4(21));
                ug.e0.D(c0Var, null, null, new af.u1((xg.t0) this.f27114e, (Context) this.f27111b, (String) this.f27112c, r5VarD, (ag.c) null, 21), 3);
                ug.e0.D(c0Var, null, null, new fd((Context) this.f27111b, (String) this.f27112c, (xg.f1) this.C, (kg.c) this.D, (kg.c) this.E, (String) this.f27113d, null), 3);
                return ug.e0.D(c0Var, null, null, new af.t1((Context) this.f27111b, (String) this.f27112c, (kg.c) this.D, (kg.c) this.E, (kg.c) this.f27115f, (ag.c) null, 11), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(gf.j jVar, l0.t0 t0Var, l0.t0 t0Var2, kg.a aVar, l0.t0 t0Var3, l0.x0 x0Var, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, ag.c cVar) {
        super(2, cVar);
        this.F = jVar;
        this.f27111b = t0Var;
        this.f27112c = t0Var2;
        this.f27113d = aVar;
        this.f27114e = t0Var3;
        this.f27115f = x0Var;
        this.C = t0Var4;
        this.D = t0Var5;
        this.E = t0Var6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(gf.z zVar, l0.t0 t0Var, kg.a aVar, l0.t0 t0Var2, l0.x0 x0Var, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, ag.c cVar) {
        super(2, cVar);
        this.F = zVar;
        this.f27111b = t0Var;
        this.f27113d = aVar;
        this.f27112c = t0Var2;
        this.f27115f = x0Var;
        this.f27114e = t0Var3;
        this.C = t0Var4;
        this.D = t0Var5;
        this.E = t0Var6;
    }
}
