package lf;

import android.content.Context;
import cf.al;
import cf.ge;
import cf.zk;
import com.fatfrog.mchost.R;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n2 extends cg.i implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27226a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gf.z f27228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l0.t0 f27229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27231f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(ge geVar, kg.c cVar, gf.z zVar, String str, kg.c cVar2, Map map, kg.c cVar3, List list, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar4) {
        super(2, cVar4);
        this.f27231f = geVar;
        this.C = cVar;
        this.f27228c = zVar;
        this.D = str;
        this.E = cVar2;
        this.F = map;
        this.G = cVar3;
        this.H = list;
        this.f27229d = t0Var;
        this.f27230e = t0Var2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f27226a) {
            case 0:
                return new n2((zk) this.H, this.f27228c, this.f27230e, (l0.t0) this.f27231f, (l0.t0) this.C, (l0.t0) this.D, (l0.t0) this.E, (l0.t0) this.F, (l0.t0) this.G, cVar);
            default:
                return new n2((ge) this.f27231f, (kg.c) this.C, this.f27228c, (String) this.D, (kg.c) this.E, (Map) this.F, (kg.c) this.G, (List) this.H, this.f27229d, this.f27230e, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f27226a) {
            case 0:
                break;
        }
        return ((n2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        l0.t0 t0Var;
        Object objI2;
        Object obj2 = null;
        switch (this.f27226a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f27227b;
                try {
                    try {
                        if (i4 == 0) {
                            cf.n5.y(obj);
                            l0.t0 t0Var2 = this.f27230e;
                            u0.m mVar = u2.f27580a;
                            t0Var2.setValue(null);
                            ((l0.t0) this.f27231f).setValue(null);
                            ((l0.t0) this.C).setValue(Boolean.valueOf(((zk) this.H).a()));
                            if (((zk) this.H).a()) {
                                ((l0.t0) this.D).setValue(Boolean.TRUE);
                                ((l0.t0) this.E).setValue(Boolean.FALSE);
                                u2.B((l0.t0) this.F, false);
                                l0.t0 t0Var3 = this.f27230e;
                                gf.z zVar = this.f27228c;
                                zk zkVar = (zk) this.H;
                                this.f27229d = t0Var3;
                                this.f27227b = 1;
                                Object objS = zVar.s(zkVar, this);
                                if (objS == aVar) {
                                    return aVar;
                                }
                                t0Var = t0Var3;
                                obj = objS;
                            }
                            return vf.r.f34459a;
                        }
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        t0Var = this.f27229d;
                        cf.n5.y(obj);
                        u0.m mVar2 = u2.f27580a;
                        t0Var.setValue((al) obj);
                        l0.t0 t0Var4 = (l0.t0) this.G;
                        al alVar = (al) this.f27230e.getValue();
                        kotlin.jvm.internal.m.c(alVar);
                        t0Var4.setValue(alVar.f3262b);
                        break;
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception e11) {
                        l0.t0 t0Var5 = (l0.t0) this.f27231f;
                        String message = e11.getMessage();
                        if (message == null) {
                            message = "Could not prepare this world preset.";
                            Context context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI = context.getString(R.string.t_da8989f578);
                                } catch (Throwable th2) {
                                    objI = cf.n5.i(th2);
                                }
                                if (!(objI instanceof vf.h)) {
                                    obj2 = objI;
                                }
                                String str = (String) obj2;
                                if (str != null) {
                                    message = str;
                                }
                            }
                        }
                        u0.m mVar3 = u2.f27580a;
                        t0Var5.setValue(message);
                        break;
                    }
                    ((l0.t0) this.C).setValue(Boolean.FALSE);
                    return vf.r.f34459a;
                } catch (Throwable th3) {
                    l0.t0 t0Var6 = (l0.t0) this.C;
                    u0.m mVar4 = u2.f27580a;
                    t0Var6.setValue(Boolean.FALSE);
                    throw th3;
                }
            default:
                vf.r rVar = vf.r.f34459a;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f27227b;
                try {
                    try {
                        if (i10 == 0) {
                            cf.n5.y(obj);
                            this.f27229d.setValue(((ge) this.f27231f).f3799a);
                            ((kg.c) this.C).invoke(Boolean.TRUE);
                            this.f27230e.setValue(null);
                            gf.z zVar2 = this.f27228c;
                            String str2 = ((ge) this.f27231f).f3799a;
                            String str3 = (String) this.D;
                            this.f27227b = 1;
                            Object objH = zVar2.f22871g.H(str2, str3, this);
                            if (objH != aVar2) {
                                objH = rVar;
                            }
                            if (objH == aVar2) {
                                return aVar2;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            cf.n5.y(obj);
                        }
                        kg.c cVar = (kg.c) this.E;
                        Map map = (Map) this.F;
                        ge geVar = (ge) this.f27231f;
                        cVar.invoke(wf.z.u0(map, new vf.g(geVar.f3799a, geVar.f3801c)));
                        ((kg.c) this.G).invoke(wf.m.f0(wf.m.B0((List) this.H, ((ge) this.f27231f).f3799a)));
                        break;
                    } catch (CancellationException e12) {
                        throw e12;
                    } catch (Exception e13) {
                        l0.t0 t0Var7 = this.f27230e;
                        String message2 = e13.getMessage();
                        if (message2 == null) {
                            message2 = "No compatible release.";
                            Context context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI2 = context2.getString(R.string.t_3f42f487ba);
                                } catch (Throwable th4) {
                                    objI2 = cf.n5.i(th4);
                                }
                                if (objI2 instanceof vf.h) {
                                    objI2 = null;
                                }
                                String str4 = (String) objI2;
                                if (str4 != null) {
                                    message2 = str4;
                                }
                            }
                        }
                        t0Var7.setValue(message2);
                        break;
                    }
                    this.f27229d.setValue(null);
                    ((kg.c) this.C).invoke(Boolean.FALSE);
                    return rVar;
                } catch (Throwable th5) {
                    this.f27229d.setValue(null);
                    ((kg.c) this.C).invoke(Boolean.FALSE);
                    throw th5;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(zk zkVar, gf.z zVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, l0.t0 t0Var7, ag.c cVar) {
        super(2, cVar);
        this.H = zkVar;
        this.f27228c = zVar;
        this.f27230e = t0Var;
        this.f27231f = t0Var2;
        this.C = t0Var3;
        this.D = t0Var4;
        this.E = t0Var5;
        this.F = t0Var6;
        this.G = t0Var7;
    }
}
