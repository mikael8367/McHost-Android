package t;

import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c1 f32327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f32329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0.a1 f32330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0.a1 f32331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i0 f32332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f32333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f32334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f32335i;
    public final n j;

    public b(Object obj, c1 c1Var, Object obj2) {
        this.f32327a = c1Var;
        this.f32328b = obj2;
        i iVar = new i(c1Var, obj, null, 60);
        this.f32329c = iVar;
        Boolean bool = Boolean.FALSE;
        l0.o0 o0Var = l0.o0.f26392e;
        this.f32330d = l0.p.M(bool, o0Var);
        this.f32331e = l0.p.M(obj, o0Var);
        this.f32332f = new i0();
        new k0(obj2, 3);
        n nVar = iVar.f32390c;
        boolean z2 = nVar instanceof j;
        n nVar2 = z2 ? c.f32349e : nVar instanceof k ? c.f32350f : nVar instanceof l ? c.f32351g : c.f32352h;
        this.f32333g = nVar2;
        n nVar3 = z2 ? c.f32345a : nVar instanceof k ? c.f32346b : nVar instanceof l ? c.f32347c : c.f32348d;
        this.f32334h = nVar3;
        this.f32335i = nVar2;
        this.j = nVar3;
    }

    public static final Object a(b bVar, Object obj) {
        c1 c1Var = bVar.f32327a;
        n nVar = bVar.j;
        n nVar2 = bVar.f32335i;
        if (!kotlin.jvm.internal.m.a(nVar2, bVar.f32333g) || !kotlin.jvm.internal.m.a(nVar, bVar.f32334h)) {
            n nVar3 = (n) c1Var.f32354a.invoke(obj);
            int iB = nVar3.b();
            boolean z2 = false;
            for (int i4 = 0; i4 < iB; i4++) {
                if (nVar3.a(i4) < nVar2.a(i4) || nVar3.a(i4) > nVar.a(i4)) {
                    nVar3.e(i4, l3.m(nVar3.a(i4), nVar2.a(i4), nVar.a(i4)));
                    z2 = true;
                }
            }
            if (z2) {
                return c1Var.f32355b.invoke(nVar3);
            }
        }
        return obj;
    }

    public static final void b(b bVar) {
        i iVar = bVar.f32329c;
        iVar.f32390c.d();
        iVar.f32391d = Long.MIN_VALUE;
        bVar.f32330d.setValue(Boolean.FALSE);
    }

    public static Object c(b bVar, Object obj, h hVar, ag.c cVar) {
        Object objInvoke = bVar.f32327a.f32355b.invoke(bVar.f32329c.f32390c);
        Object objD = bVar.d();
        c1 c1Var = bVar.f32327a;
        return i0.a(bVar.f32332f, new a(bVar, objInvoke, new r0(hVar, c1Var, objD, obj, (n) c1Var.f32354a.invoke(objInvoke)), bVar.f32329c.f32391d, null), cVar);
    }

    public final Object d() {
        return this.f32329c.f32389b.getValue();
    }

    public final Object e(ag.c cVar, Object obj) {
        Object objA = i0.a(this.f32332f, new gf.l0(this, obj, null, 1), cVar);
        return objA == bg.a.f2840a ? objA : vf.r.f34459a;
    }

    public /* synthetic */ b(Object obj, c1 c1Var, Object obj2, int i4) {
        this(obj, c1Var, (i4 & 4) != 0 ? null : obj2);
    }
}
