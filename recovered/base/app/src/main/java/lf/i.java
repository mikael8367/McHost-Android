package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f27020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27021e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str, ag.c cVar) {
        super(2, cVar);
        this.f27020d = jVar;
        this.f27021e = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new i(this.f27020d, this.f27021e, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004b A[Catch: CancellationException -> 0x0045, Exception -> 0x005c, TRY_ENTER, TryCatch #5 {CancellationException -> 0x0045, Exception -> 0x005c, blocks: (B:26:0x004b, B:29:0x0055, B:21:0x003f), top: B:80:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055 A[Catch: CancellationException -> 0x0045, Exception -> 0x005c, PHI: r4
      0x0055: PHI (r4v12 java.lang.Object) = (r4v15 java.lang.Object), (r4v20 java.lang.Object) binds: [B:27:0x0051, B:22:0x0042] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #5 {CancellationException -> 0x0045, Exception -> 0x005c, blocks: (B:26:0x004b, B:29:0x0055, B:21:0x003f), top: B:80:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x005f A[Catch: CancellationException -> 0x003d, Exception -> 0x0072, TRY_ENTER, TryCatch #4 {CancellationException -> 0x003d, Exception -> 0x0072, blocks: (B:33:0x005f, B:36:0x006b, B:17:0x0037), top: B:82:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b A[Catch: CancellationException -> 0x003d, Exception -> 0x0072, PHI: r4 r12
      0x006b: PHI (r4v10 ??) = (r4v24 ??), (r4v25 ??) binds: [B:34:0x0067, B:18:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r12v7 java.lang.Object) = (r12v10 java.lang.Object), (r12v15 java.lang.Object) binds: [B:34:0x0067, B:18:0x003a] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {CancellationException -> 0x003d, Exception -> 0x0072, blocks: (B:33:0x005f, B:36:0x006b, B:17:0x0037), top: B:82:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079 A[PHI: r4
      0x0079: PHI (r4v4 ??) = (r4v8 ??), (r4v11 ??) binds: [B:39:0x0073, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x007d A[Catch: CancellationException -> 0x0032, Exception -> 0x00a0, TRY_ENTER, TryCatch #6 {CancellationException -> 0x0032, Exception -> 0x00a0, blocks: (B:12:0x002b, B:47:0x0099, B:44:0x007d), top: B:78:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099 A[Catch: CancellationException -> 0x0032, Exception -> 0x00a0, PHI: r4 r12 r13
      0x0099: PHI (r4v19 int) = (r4v7 int), (r4v22 int) binds: [B:45:0x0095, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r12v14 ??) = (r12v17 ??), (r12v18 ??) binds: [B:45:0x0095, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r13v15 java.lang.Object) = (r13v3 java.lang.Object), (r13v18 java.lang.Object) binds: [B:45:0x0095, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #6 {CancellationException -> 0x0032, Exception -> 0x00a0, blocks: (B:12:0x002b, B:47:0x0099, B:44:0x007d), top: B:78:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7 A[PHI: r4 r12
      0x00a7: PHI (r4v2 int) = (r4v7 int), (r4v18 int) binds: [B:43:0x007b, B:50:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x00a7: PHI (r12v1 ??) = (r12v4 ??), (r12v13 ??) binds: [B:43:0x007b, B:50:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11, types: [int] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v16, types: [int] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [int] */
    /* JADX WARN: Type inference failed for: r4v21, types: [int] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x00f9 -> B:26:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
