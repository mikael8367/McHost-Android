package y;

import androidx.datastore.preferences.protobuf.l1;
import com.unity3d.services.UnityAdsConstants;
import l0.a1;
import l0.o0;
import lf.k1;
import t.d1;
import u.x0;
import ug.e0;
import v.i1;
import z.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v implements i1 {
    public static final u0.m A = l1.p(s.f36345a, p.f36314d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f36354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.common.api.internal.j f36355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oj.a f36356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a1 f36357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w.k f36358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f36359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m2.b f36360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v.p f36361i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f36362k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z.x f36363l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f36364m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.ui.node.a f36365n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final t f36366o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final z.b f36367p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final nb.c f36368q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final n1.g f36369r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f36370s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final z.w f36371t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a1 f36372u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a1 f36373v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a1 f36374w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final oj.a f36375x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public zg.d f36376y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public t.i f36377z;

    public v(int i4, int i10) {
        com.google.android.gms.common.api.internal.j jVar = new com.google.android.gms.common.api.internal.j();
        jVar.f6008b = l0.p.K(i4);
        jVar.f6009c = l0.p.K(i10);
        jVar.f6011e = new z.u(i4);
        this.f36355c = jVar;
        this.f36356d = new oj.a(this, 20);
        q qVar = y.f36379b;
        o0 o0Var = o0.f26390c;
        this.f36357e = l0.p.M(qVar, o0Var);
        this.f36358f = new w.k();
        this.f36360h = new m2.c(1.0f, 1.0f);
        this.f36361i = new v.p(new u.c(this, 13));
        this.j = true;
        this.f36362k = -1;
        this.f36366o = new t(this);
        this.f36367p = new z.b();
        this.f36368q = new nb.c();
        this.f36369r = new n1.g(2);
        this.f36370s = cf.v.b(0, 0, 15);
        this.f36371t = new z.w();
        Boolean bool = Boolean.FALSE;
        o0 o0Var2 = o0.f26392e;
        this.f36372u = l0.p.M(bool, o0Var2);
        this.f36373v = l0.p.M(bool, o0Var2);
        this.f36374w = l0.p.M(vf.r.f34459a, o0Var);
        this.f36375x = new oj.a((char) 0, 22);
        this.f36377z = new t.i(d1.f32361a, Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), new t.j(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static Object l(v vVar, int i4, cg.i iVar) {
        vVar.getClass();
        Object objE = vVar.e(x0.f33182a, new k1(vVar, i4, (ag.c) null), iVar);
        return objE == bg.a.f2840a ? objE : vf.r.f34459a;
    }

    @Override // v.i1
    public final boolean a() {
        return this.f36361i.a();
    }

    @Override // v.i1
    public final boolean b() {
        return ((Boolean) this.f36373v.getValue()).booleanValue();
    }

    @Override // v.i1
    public final boolean c() {
        return ((Boolean) this.f36372u.getValue()).booleanValue();
    }

    @Override // v.i1
    public final float d(float f10) {
        return this.f36361i.d(f10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r8.e(r6, r7, r0) == r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // v.i1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(u.x0 r6, kg.e r7, cg.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof y.u
            if (r0 == 0) goto L13
            r0 = r8
            y.u r0 = (y.u) r0
            int r1 = r0.f36352f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36352f = r1
            goto L18
        L13:
            y.u r0 = new y.u
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f36350d
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f36352f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            cf.n5.y(r8)
            goto L69
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            cg.i r6 = r0.f36349c
            r7 = r6
            kg.e r7 = (kg.e) r7
            u.x0 r6 = r0.f36348b
            y.v r2 = r0.f36347a
            cf.n5.y(r8)
            goto L57
        L3f:
            cf.n5.y(r8)
            r0.f36347a = r5
            r0.f36348b = r6
            r8 = r7
            cg.i r8 = (cg.i) r8
            r0.f36349c = r8
            r0.f36352f = r4
            z.b r8 = r5.f36367p
            java.lang.Object r8 = r8.f(r0)
            if (r8 != r1) goto L56
            goto L68
        L56:
            r2 = r5
        L57:
            v.p r8 = r2.f36361i
            r2 = 0
            r0.f36347a = r2
            r0.f36348b = r2
            r0.f36349c = r2
            r0.f36352f = r3
            java.lang.Object r6 = r8.e(r6, r7, r0)
            if (r6 != r1) goto L69
        L68:
            return r1
        L69:
            vf.r r6 = vf.r.f34459a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: y.v.e(u.x0, kg.e, cg.c):java.lang.Object");
    }

    public final Object f(int i4, int i10, cg.i iVar) {
        m2.b bVar = this.f36360h;
        float f10 = z.j.f36838a;
        oj.a aVar = this.f36356d;
        Object objE = ((v) aVar.f28842b).e(x0.f33182a, new z.i(i4, bVar, aVar, i10, null), iVar);
        bg.a aVar2 = bg.a.f2840a;
        vf.r rVar = vf.r.f34459a;
        if (objE != aVar2) {
            objE = rVar;
        }
        if (objE != aVar2) {
            objE = rVar;
        }
        return objE == aVar2 ? objE : rVar;
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final void g(q qVar, boolean z2, boolean z8) {
        r rVar = qVar.f36316a;
        if (!z2 && this.f36353a) {
            this.f36354b = qVar;
            return;
        }
        boolean z10 = true;
        if (z2) {
            this.f36353a = true;
        }
        com.google.android.gms.common.api.internal.j jVar = this.f36355c;
        ag.c cVar = null;
        if (z8) {
            int i4 = qVar.f36317b;
            if (i4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                jVar.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i4 + ')').toString());
            }
            ((l0.x0) jVar.f6009c).i(i4);
        } else {
            jVar.getClass();
            ?? r13 = qVar.f36322g;
            jVar.f6010d = rVar != null ? rVar.j : null;
            if (jVar.f6007a || qVar.j > 0) {
                jVar.f6007a = true;
                int i10 = qVar.f36317b;
                if (i10 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i10 + ')').toString());
                }
                jVar.g(rVar != null ? rVar.f36327a : 0, i10);
            }
            if (this.f36362k != -1 && !r13.isEmpty()) {
                if (this.f36362k != (this.f36364m ? ((r) wf.m.t0(r13)).f36327a + 1 : ((r) wf.m.k0(r13)).f36327a - 1)) {
                    this.f36362k = -1;
                    z.x xVar = this.f36363l;
                    if (xVar != null) {
                        xVar.cancel();
                    }
                    this.f36363l = null;
                }
            }
        }
        if ((rVar != null ? rVar.f36327a : 0) == 0 && qVar.f36317b == 0) {
            z10 = false;
        }
        this.f36373v.setValue(Boolean.valueOf(z10));
        this.f36372u.setValue(Boolean.valueOf(qVar.f36318c));
        this.f36359g -= qVar.f36319d;
        this.f36357e.setValue(qVar);
        if (z2) {
            float f10 = qVar.f36320e;
            if (f10 <= this.f36360h.W(y.f36378a)) {
                return;
            }
            v0.g gVarH = v0.m.h((v0.g) v0.m.f33946a.l(), null, false);
            try {
                v0.g gVarJ = gVarH.j();
                try {
                    float fFloatValue = ((Number) this.f36377z.f32389b.getValue()).floatValue();
                    t.i iVar = this.f36377z;
                    if (iVar.f32393f) {
                        this.f36377z = t.c.h(iVar, fFloatValue - f10);
                        zg.d dVar = this.f36376y;
                        if (dVar != null) {
                            e0.D(dVar, null, null, new k1(this, cVar, 3), 3);
                        }
                    } else {
                        this.f36377z = new t.i(d1.f32361a, Float.valueOf(-f10), null, 60);
                        zg.d dVar2 = this.f36376y;
                        if (dVar2 != null) {
                            e0.D(dVar2, null, null, new k1(this, cVar, 4), 3);
                        }
                    }
                    v0.g.p(gVarJ);
                    gVarH.c();
                } catch (Throwable th2) {
                    v0.g.p(gVarJ);
                    throw th2;
                }
            } catch (Throwable th3) {
                gVarH.c();
                throw th3;
            }
        }
    }

    public final int h() {
        return ((l0.x0) this.f36355c.f6008b).h();
    }

    public final int i() {
        return ((l0.x0) this.f36355c.f6009c).h();
    }

    public final q j() {
        return (q) this.f36357e.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.util.List] */
    public final void k(float f10, q qVar) {
        z.x yVar;
        z.x xVar;
        if (this.j && !qVar.f36322g.isEmpty()) {
            boolean z2 = f10 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            int i4 = z2 ? ((r) wf.m.t0(qVar.f36322g)).f36327a + 1 : ((r) wf.m.k0(qVar.f36322g)).f36327a - 1;
            if (i4 == this.f36362k || i4 < 0 || i4 >= qVar.j) {
                return;
            }
            if (this.f36364m != z2 && (xVar = this.f36363l) != null) {
                xVar.cancel();
            }
            this.f36364m = z2;
            this.f36362k = i4;
            long j = this.f36370s;
            z zVar = (z) this.f36375x.f28842b;
            if (zVar != null) {
                yVar = new z.y(i4, j);
                zVar.f36883e.b(yVar);
                if (!zVar.D) {
                    zVar.D = true;
                    zVar.f36882d.post(zVar);
                }
            } else {
                yVar = z.e.f36815a;
            }
            this.f36363l = yVar;
        }
    }
}
