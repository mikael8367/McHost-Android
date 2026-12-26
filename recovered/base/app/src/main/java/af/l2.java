package af;

import android.content.Context;
import cf.kj;
import cf.n5;
import cf.p4;
import com.fatfrog.mchost.R;
import df.l4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l2 extends cg.i implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f665a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f670f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(n2 n2Var, xe.g gVar, boolean z2, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f669e = n2Var;
        this.f667c = gVar;
        this.f668d = z2;
        this.f670f = t0Var;
        this.C = t0Var2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f665a) {
            case 0:
                return new l2((n2) this.f669e, (xe.g) this.f667c, this.f668d, (l0.t0) this.f670f, (l0.t0) this.C, cVar);
            case 1:
                return new l2((l4) this.f669e, (Context) this.f670f, (xe.g) this.f667c, this.f668d, (kotlin.jvm.internal.c0) this.C, cVar);
            case 2:
                l2 l2Var = new l2(this.f668d, (androidx.room.m0) this.f670f, cVar, (androidx.room.c0) this.C);
                l2Var.f667c = obj;
                return l2Var;
            default:
                return new l2((gf.l2) this.C, (xe.g) this.f667c, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f665a) {
            case 0:
                return ((l2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((l2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((l2) create((androidx.room.c1) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((l2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x0172  */
    /* JADX WARN: Code duplicated, block: B:70:0x017c  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        l2 l2Var;
        androidx.room.b1 b1Var;
        androidx.room.c1 c1Var;
        androidx.room.b1 b1Var2;
        androidx.room.c1 c1Var2;
        androidx.room.c1 c1Var3;
        Boolean boolC;
        Object obj2;
        boolean zP;
        boolean z2;
        kj kjVar;
        boolean z8;
        p4 p4Var;
        Context context;
        Object objO;
        Context context2;
        Object obj3 = null;
        switch (this.f665a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f666b;
                try {
                    try {
                        if (i4 == 0) {
                            n5.y(obj);
                            c.w((l0.t0) this.f670f, true);
                            x xVar = ((n2) this.f669e).f709a;
                            xe.g gVar = (xe.g) this.f667c;
                            boolean z10 = this.f668d;
                            this.f666b = 1;
                            if (xVar.l(gVar, z10, this) == aVar) {
                                return aVar;
                            }
                        } else {
                            if (i4 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            n5.y(obj);
                        }
                        ((l0.t0) this.C).setValue(null);
                        break;
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception unused) {
                        l0.t0 t0Var = (l0.t0) this.C;
                        String str = "Could not save Live Map settings.";
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI = context3.getString(R.string.t_27f22d27b1);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            if (!(objI instanceof vf.h)) {
                                obj3 = objI;
                            }
                            String str2 = (String) obj3;
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                        t0Var.setValue(str);
                        break;
                    }
                    c.w((l0.t0) this.f670f, false);
                    return vf.r.f34459a;
                } catch (Throwable th3) {
                    c.w((l0.t0) this.f670f, false);
                    throw th3;
                }
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f666b;
                if (i10 == 0) {
                    n5.y(obj);
                    l4 l4Var = (l4) this.f669e;
                    Context context4 = (Context) this.f670f;
                    xe.g gVar2 = (xe.g) this.f667c;
                    boolean z11 = this.f668d;
                    xe.l lVarU = l4.u(l4Var);
                    this.f666b = 1;
                    obj = l4Var.E(context4, gVar2, z11, lVarU, this);
                    l2Var = this;
                    if (obj == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    l2Var = this;
                }
                ((kotlin.jvm.internal.c0) l2Var.C).f26126a = (df.u3) obj;
                return obj;
            case 2:
                androidx.room.c0 c0Var = (androidx.room.c0) this.C;
                androidx.room.m0 m0Var = (androidx.room.m0) this.f670f;
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f666b;
                if (i11 != 0) {
                    if (i11 == 1) {
                        b1Var = (androidx.room.b1) this.f669e;
                        c1Var = (androidx.room.c1) this.f667c;
                        n5.y(obj);
                    } else if (i11 == 2) {
                        b1Var2 = (androidx.room.b1) this.f669e;
                        c1Var2 = (androidx.room.c1) this.f667c;
                        n5.y(obj);
                        w wVar = new w((ag.c) null, c0Var);
                        this.f667c = c1Var2;
                        this.f669e = null;
                        this.f666b = 3;
                        obj = c1Var2.a(b1Var2, wVar, this);
                        if (obj == aVar3) {
                            return aVar3;
                        }
                        c1Var3 = c1Var2;
                        this.f667c = obj;
                        this.f666b = 4;
                        boolC = c1Var3.c(this);
                        if (boolC == aVar3) {
                            return aVar3;
                        }
                        obj2 = obj;
                        obj = boolC;
                    } else if (i11 == 3) {
                        c1Var3 = (androidx.room.c1) this.f667c;
                        n5.y(obj);
                        this.f667c = obj;
                        this.f666b = 4;
                        boolC = c1Var3.c(this);
                        if (boolC == aVar3) {
                            return aVar3;
                        }
                        obj2 = obj;
                        obj = boolC;
                    } else {
                        if (i11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object obj4 = this.f667c;
                        n5.y(obj);
                        obj2 = obj4;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        return obj2;
                    }
                    androidx.room.j invalidationTracker = m0Var.getInvalidationTracker();
                    invalidationTracker.f1641c.e(invalidationTracker.f1644f, invalidationTracker.f1645g);
                    return obj2;
                }
                n5.y(obj);
                androidx.room.c1 c1Var4 = (androidx.room.c1) this.f667c;
                if (!this.f668d) {
                    kotlin.jvm.internal.m.d(c1Var4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return c0Var.invoke(((b5.e0) c1Var4).b());
                }
                b1Var = androidx.room.b1.f1574b;
                this.f667c = c1Var4;
                this.f669e = b1Var;
                this.f666b = 1;
                Boolean boolC2 = c1Var4.c(this);
                if (boolC2 == aVar3) {
                    return aVar3;
                }
                c1Var = c1Var4;
                obj = boolC2;
                if (!((Boolean) obj).booleanValue()) {
                    androidx.room.j invalidationTracker2 = m0Var.getInvalidationTracker();
                    this.f667c = c1Var;
                    this.f669e = b1Var;
                    this.f666b = 2;
                    if (invalidationTracker2.a(this) == aVar3) {
                        return aVar3;
                    }
                }
                b1Var2 = b1Var;
                c1Var2 = c1Var;
                w wVar2 = new w((ag.c) null, c0Var);
                this.f667c = c1Var2;
                this.f669e = null;
                this.f666b = 3;
                obj = c1Var2.a(b1Var2, wVar2, this);
                if (obj == aVar3) {
                    return aVar3;
                }
                c1Var3 = c1Var2;
                this.f667c = obj;
                this.f666b = 4;
                boolC = c1Var3.c(this);
                if (boolC == aVar3) {
                    return aVar3;
                }
                obj2 = obj;
                obj = boolC;
                if (!((Boolean) obj).booleanValue()) {
                    return obj2;
                }
                androidx.room.j invalidationTracker3 = m0Var.getInvalidationTracker();
                invalidationTracker3.f1641c.e(invalidationTracker3.f1644f, invalidationTracker3.f1645g);
                return obj2;
            default:
                vf.r rVar = vf.r.f34459a;
                xe.g gVar3 = (xe.g) this.f667c;
                String serverId = gVar3.f35954a;
                gf.l2 l2Var2 = (gf.l2) this.C;
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f666b;
                if (i12 == 0) {
                    n5.y(obj);
                    df.u0 u0Var = df.u0.f20196a;
                    df.u0.e(l2Var2.f22556a, serverId);
                    p4 p4Var2 = l2Var2.f22583k;
                    Context context5 = l2Var2.f22556a;
                    p4Var2.getClass();
                    zP = p4.p(context5, gVar3);
                    if (!zP) {
                        l2Var2.i("[McHost] Server files could not be deleted. The server was kept in the list.");
                        return rVar;
                    }
                    bf.c2 c2Var = l2Var2.f22589m;
                    this.f668d = zP;
                    this.f666b = 1;
                    if (c2Var.e(serverId, this) != aVar4) {
                    }
                    return aVar4;
                }
                if (i12 == 1) {
                    zP = this.f668d;
                    n5.y(obj);
                } else {
                    if (i12 == 2) {
                        z2 = this.f668d;
                        n5.y(obj);
                        kjVar = l2Var2.f22586l;
                        this.f668d = z2;
                        this.f666b = 3;
                        if (kjVar.a(gVar3, this) != aVar4) {
                            z8 = z2;
                            Context c10 = l2Var2.f22556a;
                            kotlin.jvm.internal.m.f(c10, "c");
                            kotlin.jvm.internal.m.f(serverId, "serverId");
                            c10.getSharedPreferences("premium_motd_badge", 0).edit().remove(serverId).apply();
                            p4Var = l2Var2.f22583k;
                            context = l2Var2.f22556a;
                            b5.l lVarB = l2Var2.f22586l.b();
                            this.f669e = p4Var;
                            this.f670f = context;
                            this.f668d = z8;
                            this.f666b = 4;
                            objO = xg.k.o(lVarB, this);
                            if (objO != aVar4) {
                                context2 = context;
                                obj = objO;
                            }
                        }
                        return aVar4;
                    }
                    if (i12 == 3) {
                        z8 = this.f668d;
                        n5.y(obj);
                        Context c11 = l2Var2.f22556a;
                        kotlin.jvm.internal.m.f(c11, "c");
                        kotlin.jvm.internal.m.f(serverId, "serverId");
                        c11.getSharedPreferences("premium_motd_badge", 0).edit().remove(serverId).apply();
                        p4Var = l2Var2.f22583k;
                        context = l2Var2.f22556a;
                        b5.l lVarB2 = l2Var2.f22586l.b();
                        this.f669e = p4Var;
                        this.f670f = context;
                        this.f668d = z8;
                        this.f666b = 4;
                        objO = xg.k.o(lVarB2, this);
                        if (objO != aVar4) {
                            context2 = context;
                            obj = objO;
                        }
                        return aVar4;
                    }
                    if (i12 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    context2 = (Context) this.f670f;
                    p4Var = (p4) this.f669e;
                    n5.y(obj);
                }
                p4Var.getClass();
                p4.o(context2, (List) obj);
                return rVar;
                x xVar2 = l2Var2.f22592n;
                this.f668d = zP;
                this.f666b = 2;
                if (xVar2.c(serverId, this) != aVar4) {
                    z2 = zP;
                    kjVar = l2Var2.f22586l;
                    this.f668d = z2;
                    this.f666b = 3;
                    if (kjVar.a(gVar3, this) != aVar4) {
                        z8 = z2;
                        Context c12 = l2Var2.f22556a;
                        kotlin.jvm.internal.m.f(c12, "c");
                        kotlin.jvm.internal.m.f(serverId, "serverId");
                        c12.getSharedPreferences("premium_motd_badge", 0).edit().remove(serverId).apply();
                        p4Var = l2Var2.f22583k;
                        context = l2Var2.f22556a;
                        b5.l lVarB3 = l2Var2.f22586l.b();
                        this.f669e = p4Var;
                        this.f670f = context;
                        this.f668d = z8;
                        this.f666b = 4;
                        objO = xg.k.o(lVarB3, this);
                        if (objO != aVar4) {
                            context2 = context;
                            obj = objO;
                            p4Var.getClass();
                            p4.o(context2, (List) obj);
                            return rVar;
                        }
                    }
                }
                return aVar4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(l4 l4Var, Context context, xe.g gVar, boolean z2, kotlin.jvm.internal.c0 c0Var, ag.c cVar) {
        super(2, cVar);
        this.f669e = l4Var;
        this.f670f = context;
        this.f667c = gVar;
        this.f668d = z2;
        this.C = c0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(gf.l2 l2Var, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.C = l2Var;
        this.f667c = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(boolean z2, androidx.room.m0 m0Var, ag.c cVar, androidx.room.c0 c0Var) {
        super(2, cVar);
        this.f668d = z2;
        this.f670f = m0Var;
        this.C = c0Var;
    }
}
