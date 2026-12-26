package gf;

import android.content.Context;
import android.content.SharedPreferences;
import cf.h7;
import cf.mk;
import cf.n5;
import cf.qk;
import cf.th;
import cf.v8;
import com.fatfrog.mchost.R;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends cg.i implements kg.e {
    public final /* synthetic */ int C;
    public final /* synthetic */ v8 D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ List F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xe.g f22406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f22408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xe.g f22410f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(z zVar, String str, xe.g gVar, int i4, v8 v8Var, boolean z2, List list, ag.c cVar) {
        super(2, cVar);
        this.f22408d = zVar;
        this.f22409e = str;
        this.f22410f = gVar;
        this.C = i4;
        this.D = v8Var;
        this.E = z2;
        this.F = list;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new f0(this.f22408d, this.f22409e, this.f22410f, this.C, this.D, this.E, this.F, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0271  */
    /* JADX WARN: Code duplicated, block: B:104:0x0275  */
    /* JADX WARN: Code duplicated, block: B:112:0x0287  */
    /* JADX WARN: Code duplicated, block: B:115:0x028c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0113  */
    /* JADX WARN: Code duplicated, block: B:52:0x0189  */
    /* JADX WARN: Code duplicated, block: B:83:0x023e  */
    /* JADX WARN: Code duplicated, block: B:88:0x024e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0260  */
    /* JADX WARN: Code duplicated, block: B:99:0x0265  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objO;
        int i4;
        Object objH;
        Context context;
        String str;
        Object objI;
        Context context2;
        String str2;
        Object objI2;
        Object objK;
        boolean zBooleanValue;
        xe.g gVar;
        xe.g gVar2;
        xe.g gVarG;
        Object objP;
        xe.g gVar3;
        String str3;
        Object objI3;
        bg.a aVar = bg.a.f2840a;
        int i10 = this.f22407c;
        if (i10 == 0) {
            n5.y(obj);
            b5.l lVarB = this.f22408d.f22865a.b();
            this.f22407c = 1;
            objO = xg.k.o(lVarB, this);
            if (objO != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            n5.y(obj);
            objO = obj;
        } else {
            if (i10 == 2) {
                i4 = this.f22405a;
                n5.y(obj);
                objH = obj;
                if (i4 < ((Number) objH).intValue()) {
                    context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_b9f59727c7);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "No server slot available.";
                        }
                    } else {
                        str = "No server slot available.";
                    }
                    throw new IllegalArgumentException(str.toString());
                }
                if (!sg.k.s0(sg.k.V0(this.f22409e).toString()) || this.f22409e.length() > 80) {
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_15bc1a807c);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "Enter a server name (up to 80 characters).";
                        }
                    } else {
                        str2 = "Enter a server name (up to 80 characters).";
                    }
                    throw new IllegalArgumentException(str2.toString());
                }
                ve.d0 d0Var = this.f22408d.f22873i;
                this.f22407c = 3;
                objK = d0Var.k();
                if (objK != aVar) {
                    zBooleanValue = ((Boolean) objK).booleanValue();
                    z zVar = this.f22408d;
                    gVar = this.f22410f;
                    if (gVar == null) {
                        String string = sg.k.V0(this.f22409e).toString();
                        xe.k kVar = xe.k.f35996b;
                        int i11 = this.C;
                        xe.f fVar = xe.f.f35949a;
                        gVar2 = new xe.g(null, string, kVar, i11, 0, 0, xe.f.d(zBooleanValue), null, null, null, false, false, false, null, null, null, null, null, null, null, null, -595, 63);
                    } else {
                        gVar2 = gVar;
                    }
                    gVarG = z.g(zVar, xe.g.a(gVar2, sg.k.V0(this.f22409e).toString(), 0L, 0L, null, this.C, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -67, 63), zBooleanValue);
                    z zVar2 = this.f22408d;
                    List list = this.F;
                    qk qkVar = zVar2.f22867c;
                    boolean z2 = gVarG.f35966n;
                    this.f22406b = gVarG;
                    this.f22405a = 0;
                    this.f22407c = 4;
                    qkVar.getClass();
                    bh.e eVar = ug.p0.f33590a;
                    objP = ug.e0.P(bh.d.f2868b, new mk(list, null, z2, qkVar, null), this);
                    if (objP != aVar) {
                        gVar3 = gVarG;
                    }
                }
                return aVar;
            }
            if (i10 == 3) {
                n5.y(obj);
                objK = obj;
                zBooleanValue = ((Boolean) objK).booleanValue();
                z zVar3 = this.f22408d;
                gVar = this.f22410f;
                if (gVar == null) {
                    String string2 = sg.k.V0(this.f22409e).toString();
                    xe.k kVar2 = xe.k.f35996b;
                    int i12 = this.C;
                    xe.f fVar2 = xe.f.f35949a;
                    gVar2 = new xe.g(null, string2, kVar2, i12, 0, 0, xe.f.d(zBooleanValue), null, null, null, false, false, false, null, null, null, null, null, null, null, null, -595, 63);
                } else {
                    gVar2 = gVar;
                }
                gVarG = z.g(zVar3, xe.g.a(gVar2, sg.k.V0(this.f22409e).toString(), 0L, 0L, null, this.C, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -67, 63), zBooleanValue);
                z zVar4 = this.f22408d;
                List list2 = this.F;
                qk qkVar2 = zVar4.f22867c;
                boolean z8 = gVarG.f35966n;
                this.f22406b = gVarG;
                this.f22405a = 0;
                this.f22407c = 4;
                qkVar2.getClass();
                bh.e eVar2 = ug.p0.f33590a;
                objP = ug.e0.P(bh.d.f2868b, new mk(list2, null, z8, qkVar2, null), this);
                if (objP != aVar) {
                    gVar3 = gVarG;
                }
                return aVar;
            }
            if (i10 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xe.g gVar4 = this.f22406b;
            n5.y(obj);
            objP = obj;
            gVar3 = gVar4;
        }
        xe.g gVarA = xe.g.a(gVar3, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, (String) objP, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -32769, 63);
        v8 e0Var = this.f22410f == null ? this.D : new e0(this.D, gVarA);
        if (this.E) {
            qf.t.p(this.f22408d.f22874k);
        }
        z zVar5 = this.f22408d;
        h7 h7Var = zVar5.f22872h;
        Context ctx = zVar5.f22874k;
        kotlin.jvm.internal.m.f(ctx, "ctx");
        SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("mchost_eula", 0);
        kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
        if (h7Var.c(gVarA, e0Var, sharedPreferences.getBoolean("accepted", false) && kotlin.jvm.internal.m.a(sharedPreferences.getString("version", null), "2026-10"))) {
            return gVarA.f35954a;
        }
        Context context3 = qf.c.f30553c;
        if (context3 != null) {
            try {
                objI3 = context3.getString(R.string.t_5707ba8fac);
            } catch (Throwable th4) {
                objI3 = n5.i(th4);
            }
            str3 = (String) (objI3 instanceof vf.h ? null : objI3);
            if (str3 == null) {
                str3 = "Installation is already active.";
            }
        } else {
            str3 = "Installation is already active.";
        }
        throw new IllegalStateException(str3.toString());
        Iterable<xe.g> iterable = (Iterable) objO;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            i4 = 0;
        } else {
            int i13 = 0;
            for (xe.g config : iterable) {
                kotlin.jvm.internal.m.f(config, "config");
                if (xe.h.a(config) && (i13 = i13 + 1) < 0) {
                    th.M();
                    throw null;
                }
            }
            i4 = i13;
        }
        ve.d0 d0Var2 = this.f22408d.f22873i;
        this.f22405a = i4;
        this.f22407c = 2;
        objH = d0Var2.h(this);
        if (objH != aVar) {
            if (i4 < ((Number) objH).intValue()) {
                context = qf.c.f30553c;
                if (context != null) {
                    objI = context.getString(R.string.t_b9f59727c7);
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "No server slot available.";
                    }
                } else {
                    str = "No server slot available.";
                }
                throw new IllegalArgumentException(str.toString());
            }
            if (sg.k.s0(sg.k.V0(this.f22409e).toString())) {
            }
            context2 = qf.c.f30553c;
            if (context2 != null) {
                objI2 = context2.getString(R.string.t_15bc1a807c);
                str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str2 == null) {
                    str2 = "Enter a server name (up to 80 characters).";
                }
            } else {
                str2 = "Enter a server name (up to 80 characters).";
            }
            throw new IllegalArgumentException(str2.toString());
        }
        return aVar;
    }
}
