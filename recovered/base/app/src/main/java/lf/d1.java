package lf;

import android.content.Context;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d1 implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26823a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26828f;

    public /* synthetic */ d1(Context context, gf.z zVar, List list, Map map, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, xe.g gVar, zg.d dVar) {
        this.f26828f = list;
        this.C = dVar;
        this.E = context;
        this.F = zVar;
        this.G = gVar;
        this.D = map;
        this.f26824b = t0Var;
        this.f26825c = t0Var2;
        this.f26826d = t0Var3;
        this.f26827e = t0Var4;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0412  */
    /* JADX WARN: Code duplicated, block: B:128:0x0455  */
    /* JADX WARN: Code duplicated, block: B:165:0x055c  */
    /* JADX WARN: Code duplicated, block: B:166:0x055f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0573  */
    /* JADX WARN: Code duplicated, block: B:170:0x0591  */
    /* JADX WARN: Code duplicated, block: B:42:0x0160  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v4 java.lang.Object, still in use, count: 2, list:
          (r14v4 java.lang.Object) from 0x0554: PHI (r14 I:??) = (r14v1 java.lang.Object), (r14v4 java.lang.Object) binds: [B:162:0x0553, B:198:0x0554] A[DONT_GENERATE, DONT_INLINE]
          (r14v4 java.lang.Object) from 0x0547: CHECK_CAST (cf.qj) (r14v4 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kg.e
    public final java.lang.Object invoke(java.lang.Object r46, java.lang.Object r47) {
        /*
            Method dump skipped, instruction units count: 1540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.d1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ d1(Context context, zg.d dVar, gf.z zVar, String str, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6) {
        this.f26828f = context;
        this.C = dVar;
        this.F = zVar;
        this.G = str;
        this.f26824b = t0Var;
        this.f26825c = t0Var2;
        this.f26826d = t0Var3;
        this.f26827e = t0Var4;
        this.D = t0Var5;
        this.E = t0Var6;
    }

    public /* synthetic */ d1(cf.n7 n7Var, gf.l lVar, l0.t0 t0Var, Map map, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, kg.e eVar, gf.z zVar, String str) {
        this.f26828f = n7Var;
        this.C = lVar;
        this.f26824b = t0Var;
        this.D = map;
        this.f26825c = t0Var2;
        this.f26826d = t0Var3;
        this.f26827e = t0Var4;
        this.E = eVar;
        this.F = zVar;
        this.G = str;
    }

    public /* synthetic */ d1(gf.j jVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, l0.t0 t0Var7, l0.t0 t0Var8, l0.t0 t0Var9) {
        this.f26828f = jVar;
        this.f26824b = t0Var;
        this.f26825c = t0Var2;
        this.f26826d = t0Var3;
        this.f26827e = t0Var4;
        this.C = t0Var5;
        this.D = t0Var6;
        this.E = t0Var7;
        this.F = t0Var8;
        this.G = t0Var9;
    }

    public /* synthetic */ d1(kg.a aVar, l0.t0 t0Var, zg.d dVar, ze.u uVar, l0.t0 t0Var2, l0.t0 t0Var3, List list, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6) {
        this.f26828f = aVar;
        this.C = t0Var;
        this.f26827e = dVar;
        this.D = uVar;
        this.E = t0Var2;
        this.F = t0Var3;
        this.G = list;
        this.f26824b = t0Var4;
        this.f26825c = t0Var5;
        this.f26826d = t0Var6;
    }
}
