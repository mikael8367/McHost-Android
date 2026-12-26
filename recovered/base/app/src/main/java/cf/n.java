package cf;

import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends cg.i implements kg.e {
    public int C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ String F;
    public final /* synthetic */ OkHttpClient G;
    public final /* synthetic */ kg.c H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f4361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OkHttpClient f4362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kg.c f4363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f4364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4366f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, OkHttpClient okHttpClient, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.F = str;
        this.G = okHttpClient;
        this.H = cVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        n nVar = new n(this.F, this.G, this.H, cVar);
        nVar.E = obj;
        return nVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0089  */
    /* JADX WARN: Code duplicated, block: B:22:0x00f4 A[Catch: all -> 0x014e, TRY_LEAVE, TryCatch #7 {all -> 0x014e, blocks: (B:20:0x00de, B:22:0x00f4, B:30:0x010e, B:32:0x0112, B:34:0x011c), top: B:88:0x00de }] */
    /* JADX WARN: Code duplicated, block: B:28:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0160 A[Catch: all -> 0x015e, TryCatch #6 {all -> 0x015e, blocks: (B:47:0x0155, B:48:0x015d, B:51:0x0160, B:53:0x0168, B:61:0x018f, B:62:0x01ab), top: B:87:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0168 A[Catch: all -> 0x015e, TRY_LEAVE, TryCatch #6 {all -> 0x015e, blocks: (B:47:0x0155, B:48:0x015d, B:51:0x0160, B:53:0x0168, B:61:0x018f, B:62:0x01ab), top: B:87:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x018c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x018f A[Catch: all -> 0x015e, TRY_ENTER, TryCatch #6 {all -> 0x015e, blocks: (B:47:0x0155, B:48:0x015d, B:51:0x0160, B:53:0x0168, B:61:0x018f, B:62:0x01ab), top: B:87:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01d2 A[PHI: r5
      0x01d2: PHI (r5v4 java.lang.Object) = (r5v3 java.lang.Object), (r5v12 java.lang.Object), (r5v21 java.lang.Object) binds: [B:72:0x01d0, B:56:0x0189, B:37:0x013b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x013b, code lost:
    
        if (ug.e0.l(r4, r18) == r5) goto L73;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x018f, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x013b -> B:39:0x013f). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
