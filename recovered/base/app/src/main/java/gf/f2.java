package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f2 extends cg.i implements kg.e {
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public long G;
    public long H;
    public long I;
    public int J;
    public final /* synthetic */ l2 K;
    public final /* synthetic */ xe.g L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f22413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f22414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xg.q0 f22415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public xe.g f22416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22418f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(l2 l2Var, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.K = l2Var;
        this.L = gVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new f2(this.K, this.L, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:132:0x0356  */
    /* JADX WARN: Code duplicated, block: B:135:0x0360  */
    /* JADX WARN: Code duplicated, block: B:139:0x0382 A[PHI: r2 r3
      0x0382: PHI (r2v67 boolean) = (r2v45 boolean), (r2v72 boolean) binds: [B:137:0x037e, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0382: PHI (r3v68 java.lang.Object) = (r3v58 java.lang.Object), (r3v76 java.lang.Object) binds: [B:137:0x037e, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:141:0x038a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0396  */
    /* JADX WARN: Code duplicated, block: B:144:0x0399  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:149:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:156:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:157:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:160:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:164:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:166:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:168:0x03db  */
    /* JADX WARN: Code duplicated, block: B:171:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:33:0x0114  */
    /* JADX WARN: Code duplicated, block: B:35:0x0134  */
    /* JADX WARN: Code duplicated, block: B:37:0x0138  */
    /* JADX WARN: Code duplicated, block: B:39:0x0144  */
    /* JADX WARN: Code duplicated, block: B:41:0x0148  */
    /* JADX WARN: Code duplicated, block: B:43:0x0154  */
    /* JADX WARN: Code duplicated, block: B:46:0x016f A[PHI: r2 r3
      0x016f: PHI (r2v17 java.lang.Boolean) = (r2v6 java.lang.Boolean), (r2v26 java.lang.Boolean) binds: [B:44:0x016b, B:16:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r3v22 java.lang.Object) = (r3v11 java.lang.Object), (r3v25 java.lang.Object) binds: [B:44:0x016b, B:16:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0177  */
    /* JADX WARN: Code duplicated, block: B:50:0x018c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0192 A[Catch: Exception -> 0x0338, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0338, blocks: (B:14:0x00a1, B:52:0x0192), top: B:179:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0220  */
    /* JADX WARN: Code duplicated, block: B:67:0x0237 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x024c  */
    /* JADX WARN: Code duplicated, block: B:79:0x024e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x026c A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:96:0x028b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0297  */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0413, code lost:
    
        if (xg.k.p(r4, r5, r20) == r0) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e9, code lost:
    
        if (r3 == r0) goto L174;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.f2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
