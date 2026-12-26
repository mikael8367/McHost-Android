package df;

import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j3 extends cg.i implements kg.e {
    public /* synthetic */ Object C;
    public final /* synthetic */ ServerService D;
    public final /* synthetic */ ServerProcess E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f19950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f19951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19955f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(ServerService serverService, ServerProcess serverProcess, ag.c cVar) {
        super(2, cVar);
        this.D = serverService;
        this.E = serverProcess;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        j3 j3Var = new j3(this.D, this.E, cVar);
        j3Var.C = obj;
        return j3Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j3) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(2:201|145) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:178|215|179|183|(1:185)|186|(1:188)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:203|139|140|(1:142)|143|(2:201|145)(1:146)|147) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:162|207|163|164|167|(1:169)|170|(1:172)) */
    /* JADX WARN: Code duplicated, block: B:100:0x0283  */
    /* JADX WARN: Code duplicated, block: B:102:0x0291  */
    /* JADX WARN: Code duplicated, block: B:104:0x0294  */
    /* JADX WARN: Code duplicated, block: B:106:0x0298  */
    /* JADX WARN: Code duplicated, block: B:111:0x02af  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:129:0x0307  */
    /* JADX WARN: Code duplicated, block: B:132:0x0311  */
    /* JADX WARN: Code duplicated, block: B:134:0x0314  */
    /* JADX WARN: Code duplicated, block: B:136:0x0335  */
    /* JADX WARN: Code duplicated, block: B:142:0x0378  */
    /* JADX WARN: Code duplicated, block: B:146:0x0398 A[Catch: all -> 0x03b1, TryCatch #1 {all -> 0x03b1, blocks: (B:145:0x0380, B:147:0x03ad, B:146:0x0398), top: B:201:0x0380 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:157:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:160:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:162:0x03df  */
    /* JADX WARN: Code duplicated, block: B:169:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:172:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:175:0x0410  */
    /* JADX WARN: Code duplicated, block: B:178:0x0456  */
    /* JADX WARN: Code duplicated, block: B:185:0x0467  */
    /* JADX WARN: Code duplicated, block: B:188:0x046c  */
    /* JADX WARN: Code duplicated, block: B:190:0x0493  */
    /* JADX WARN: Code duplicated, block: B:201:0x0380 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0370 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x029b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x030a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0169  */
    /* JADX WARN: Code duplicated, block: B:52:0x016b  */
    /* JADX WARN: Code duplicated, block: B:53:0x016c A[PHI: r1 r4 r13 r15
      0x016c: PHI (r1v10 com.mcdroid.service.ServerService) = (r1v4 com.mcdroid.service.ServerService), (r1v15 com.mcdroid.service.ServerService) binds: [B:52:0x016b, B:50:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x016c: PHI (r4v6 int) = (r4v3 int), (r4v9 int) binds: [B:52:0x016b, B:50:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x016c: PHI (r13v8 java.lang.Object) = (r7v0 java.lang.Object), (r13v52 java.lang.Object) binds: [B:52:0x016b, B:50:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x016c: PHI (r15v7 boolean) = (r15v54 boolean), (r15v55 boolean) binds: [B:52:0x016b, B:50:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x016f  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:81:0x0222  */
    /* JADX WARN: Code duplicated, block: B:88:0x0235  */
    /* JADX WARN: Code duplicated, block: B:90:0x024a  */
    /* JADX WARN: Code duplicated, block: B:91:0x024c  */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x03b1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03b3, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x03b6, code lost:
    
        cf.n5.i(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x03e8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x03e9, code lost:
    
        r0 = cf.n5.i(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x045e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x045f, code lost:
    
        r0 = cf.n5.i(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04b6, code lost:
    
        if (ug.e0.n(1000, r30) == r12) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0156, code lost:
    
        if (r3.c(r2, r30) == r12) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01a1, code lost:
    
        if (r0 == r12) goto L195;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:175:0x0410, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v10, types: [ag.c, ag.h, ug.d0] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36, types: [ag.c, ag.h, ug.d0] */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v35, types: [int] */
    /* JADX WARN: Type inference failed for: r15v45 */
    /* JADX WARN: Type inference failed for: r15v46 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:194:0x04b6 -> B:196:0x04b9). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.j3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
