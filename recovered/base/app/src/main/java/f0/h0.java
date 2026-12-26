package f0;

import ug.t1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends cg.h implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21321b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f21323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f21324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f21325f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(ag.c cVar, t1 t1Var) {
        super(2, cVar);
        this.C = t1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f21321b) {
            case 0:
                h0 h0Var = new h0((m) this.f21324e, (com.google.android.gms.common.api.internal.j0) this.f21325f, (d0.h1) this.C, cVar);
                h0Var.f21323d = obj;
                return h0Var;
            default:
                h0 h0Var2 = new h0(cVar, (t1) this.C);
                h0Var2.f21323d = obj;
                return h0Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f21321b) {
            case 0:
                return ((h0) create((n1.z) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((h0) create((rg.k) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:56:0x0103  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0074 -> B:26:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.h0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(m mVar, com.google.android.gms.common.api.internal.j0 j0Var, d0.h1 h1Var, ag.c cVar) {
        super(2, cVar);
        this.f21324e = mVar;
        this.f21325f = j0Var;
        this.C = h1Var;
    }
}
