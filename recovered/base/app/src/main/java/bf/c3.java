package bf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c3 extends kotlin.jvm.internal.n implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f2384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.z0 f2386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2388f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(List list, p3 p3Var, g3 g3Var, l0.t0 t0Var, l0.t0 t0Var2) {
        super(4);
        this.f2383a = 0;
        this.f2384b = list;
        this.f2386d = p3Var;
        this.f2388f = g3Var;
        this.f2385c = t0Var;
        this.f2387e = t0Var2;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v10 java.lang.Object, still in use, count: 2, list:
          (r2v10 java.lang.Object) from 0x011d: PHI (r2 I:??) = (r2v7 java.lang.Object), (r2v10 java.lang.Object) binds: [B:55:0x011c, B:89:0x011d] A[DONT_GENERATE, DONT_INLINE]
          (r2v10 java.lang.Object) from 0x010f: CHECK_CAST (bf.r0) (r2v10 java.lang.Object)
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
    @Override // kg.g
    public final java.lang.Object f(java.lang.Object r17, java.lang.Object r18, java.lang.Object r19, java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.c3.f(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c3(List list, l0.t0 t0Var, androidx.lifecycle.z0 z0Var, l0.t0 t0Var2, l0.t0 t0Var3, int i4) {
        super(4);
        this.f2383a = i4;
        this.f2384b = list;
        this.f2385c = t0Var;
        this.f2386d = z0Var;
        this.f2387e = t0Var2;
        this.f2388f = t0Var3;
    }
}
