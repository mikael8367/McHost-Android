package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ka extends cg.i implements kg.c {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4135a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f4137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f4138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4140f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(String str, xe.g gVar, xe.g gVar2, File file, wa waVar, ag.c cVar) {
        super(1, cVar);
        this.f4138d = str;
        this.f4140f = gVar;
        this.C = gVar2;
        this.f4139e = file;
        this.D = waVar;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f4135a) {
            case 0:
                return new ka(this.f4138d, (xe.g) this.f4140f, (xe.g) this.C, (File) this.f4139e, (wa) this.D, cVar);
            default:
                return new ka((ug.i1) this.f4140f, (gf.z) this.C, this.f4137c, (ug.i1) this.D, this.f4138d, cVar);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f4135a) {
            case 0:
                break;
        }
        return ((ka) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:105:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x0095 A[PHI: r2
      0x0095: PHI (r2v19 java.lang.Object) = (r2v18 java.lang.Object), (r2v27 java.lang.Object) binds: [B:31:0x0092, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d3, code lost:
    
        if (r3 == r0) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10, types: [ug.c0] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v26, types: [ug.c0] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.ka.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(ug.i1 i1Var, gf.z zVar, File file, ug.i1 i1Var2, String str, ag.c cVar) {
        super(1, cVar);
        this.f4140f = i1Var;
        this.C = zVar;
        this.f4137c = file;
        this.D = i1Var2;
        this.f4138d = str;
    }
}
