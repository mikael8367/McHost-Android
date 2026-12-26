package af;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f816e;

    public /* synthetic */ s0(Activity activity, Context context, l0.t0 t0Var, l0.t0 t0Var2) {
        this.f812a = 4;
        this.f815d = activity;
        this.f816e = context;
        this.f813b = t0Var;
        this.f814c = t0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0465  */
    /* JADX WARN: Code duplicated, block: B:129:0x0470  */
    /* JADX WARN: Code duplicated, block: B:131:0x047a  */
    /* JADX WARN: Code duplicated, block: B:133:0x047e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0490  */
    /* JADX WARN: Code duplicated, block: B:144:0x0495  */
    /* JADX WARN: Code duplicated, block: B:145:0x0498  */
    /* JADX WARN: Code duplicated, block: B:147:0x049c  */
    /* JADX WARN: Code duplicated, block: B:155:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:158:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:163:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:166:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:168:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:170:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:173:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:175:0x066a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v6 java.lang.Object, still in use, count: 2, list:
          (r8v6 java.lang.Object) from 0x0461: PHI (r8 I:??) = (r8v2 java.lang.Object), (r8v6 java.lang.Object) binds: [B:125:0x0460, B:205:0x0461] A[DONT_GENERATE, DONT_INLINE]
          (r8v6 java.lang.Object) from 0x0453: CHECK_CAST (xe.g) (r8v6 java.lang.Object)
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
    @Override // kg.f
    public final java.lang.Object invoke(java.lang.Object r37, java.lang.Object r38, java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 1866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.s0.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ s0(Object obj, Object obj2, l0.t0 t0Var, l0.t0 t0Var2, int i4) {
        this.f812a = i4;
        this.f813b = obj;
        this.f814c = obj2;
        this.f815d = t0Var;
        this.f816e = t0Var2;
    }

    public /* synthetic */ s0(l0.t0 t0Var, l0.t0 t0Var2, n2 n2Var, l0.t0 t0Var3) {
        this.f812a = 0;
        this.f813b = t0Var;
        this.f814c = t0Var2;
        this.f816e = n2Var;
        this.f815d = t0Var3;
    }

    public /* synthetic */ s0(l0.h2 h2Var, bf.g3 g3Var, bf.p3 p3Var, l0.t0 t0Var) {
        this.f812a = 1;
        this.f814c = h2Var;
        this.f815d = g3Var;
        this.f816e = p3Var;
        this.f813b = t0Var;
    }
}
