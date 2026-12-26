package v;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t.j f33673f = new t.j(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t.e1 f33674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f33675b = Long.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t.j f33676c = f33673f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33678e;

    public b2(t.h hVar) {
        this.f33674a = hVar.a(t.d1.f32361a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007c A[Catch: all -> 0x00e9, PHI: r0 r2 r13 r14 r15
      0x007c: PHI (r0v9 ??) = (r0v3 ??), (r0v15 ??) binds: [B:30:0x0075, B:39:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x007c: PHI (r2v4 v.z1) = (r2v2 v.z1), (r2v5 v.z1) binds: [B:30:0x0075, B:39:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x007c: PHI (r13v7 float) = (r13v4 float), (r13v8 float) binds: [B:30:0x0075, B:39:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x007c: PHI (r14v7 kg.c) = (r14v4 kg.c), (r14v8 kg.c) binds: [B:30:0x0075, B:39:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x007c: PHI (r15v16 v.b2) = (r15v8 v.b2), (r15v17 v.b2) binds: [B:30:0x0075, B:39:0x00b1] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x00e9, blocks: (B:37:0x00ac, B:31:0x007c, B:34:0x008e), top: B:60:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089 A[PHI: r0 r2 r14 r15
      0x0089: PHI (r0v4 ??) = (r0v16 ??), (r0v17 ??) binds: [B:32:0x0087, B:39:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r2v3 v.z1) = (r2v4 v.z1), (r2v5 v.z1) binds: [B:32:0x0087, B:39:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r14v5 kg.c) = (r14v7 kg.c), (r14v8 kg.c) binds: [B:32:0x0087, B:39:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r15v10 v.b2) = (r15v16 v.b2), (r15v17 v.b2) binds: [B:32:0x0087, B:39:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x008e A[Catch: all -> 0x00e9, TryCatch #2 {all -> 0x00e9, blocks: (B:37:0x00ac, B:31:0x007c, B:34:0x008e), top: B:60:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:47:0x00dd, B:41:0x00b4, B:44:0x00bf), top: B:58:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac A[EXC_TOP_SPLITTER, PHI: r0 r2 r13 r14 r15
      0x00ac: PHI (r0v10 ??) = (r0v14 ??), (r0v11 ??) binds: [B:35:0x00a9, B:21:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r2v5 v.z1) = (r2v4 v.z1), (r2v8 v.z1) binds: [B:35:0x00a9, B:21:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r13v8 float) = (r13v7 float), (r13v12 float) binds: [B:35:0x00a9, B:21:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r14v8 kg.c) = (r14v7 kg.c), (r14v14 kg.c) binds: [B:35:0x00a9, B:21:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r15v17 v.b2) = (r15v16 v.b2), (r15v19 v.b2) binds: [B:35:0x00a9, B:21:0x004f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [kg.a] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v9, types: [kg.a] */
    /* JADX WARN: Type inference failed for: r13v11, types: [kg.a] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v6, types: [vf.a] */
    /* JADX WARN: Type inference failed for: r14v0, types: [s1.f0] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [v.b2] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [v.b2] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00a9 -> B:60:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(b1.e r13, s1.f0 r14, cg.c r15) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.b2.a(b1.e, s1.f0, cg.c):java.lang.Object");
    }
}
