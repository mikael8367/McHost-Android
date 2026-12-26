package u;

import com.google.android.gms.internal.ads.w00;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends cg.i implements kg.e {
    public final /* synthetic */ w00 C;
    public final /* synthetic */ kg.a D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f33159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v.u0 f33162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f33163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w.k f33164f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(v.u0 u0Var, long j, w.k kVar, w00 w00Var, kg.a aVar, ag.c cVar) {
        super(2, cVar);
        this.f33162d = u0Var;
        this.f33163e = j;
        this.f33164f = kVar;
        this.C = w00Var;
        this.D = aVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        q qVar = new q(this.f33162d, this.f33163e, this.f33164f, this.C, this.D, cVar);
        qVar.f33161c = obj;
        return qVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (r9.a(r2, r18) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c6, code lost:
    
        if (r9.a(r5, r18) == r1) goto L40;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
