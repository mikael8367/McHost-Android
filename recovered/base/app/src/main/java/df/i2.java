package df;

import com.mcdroid.service.ServerService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i2 extends cg.i implements kg.e {
    public Object C;
    public final /* synthetic */ Object D;
    public /* synthetic */ Object E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19923a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f19927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f19928f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(int i4, ag.c cVar, ServerService serverService) {
        super(2, cVar);
        this.D = serverService;
        this.f19926d = i4;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19923a) {
            case 0:
                i2 i2Var = new i2(this.f19926d, cVar, (ServerService) this.D);
                i2Var.E = obj;
                return i2Var;
            default:
                return new i2((List) this.f19928f, (y.v) this.C, this.f19926d, (l0.t0) this.D, (l0.t0) this.E, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f19923a) {
            case 0:
                break;
        }
        return ((i2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x019f  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable, java.lang.Object] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v17 java.lang.Object, still in use, count: 2, list:
          (r10v17 java.lang.Object) from 0x00aa: PHI (r10 I:??) = (r10v14 java.lang.Object), (r10v17 java.lang.Object) binds: [B:36:0x00a9, B:129:0x00aa] A[DONT_GENERATE, DONT_INLINE]
          (r10v17 java.lang.Object) from 0x009e: CHECK_CAST (y.r) (r10v17 java.lang.Object)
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
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.i2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(List list, y.v vVar, int i4, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f19928f = list;
        this.C = vVar;
        this.f19926d = i4;
        this.D = t0Var;
        this.E = t0Var2;
    }
}
