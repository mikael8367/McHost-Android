package df;

import com.mcdroid.service.ServerProcess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 extends cg.i implements kg.e {
    public long C;
    public long D;
    public int E;
    public final /* synthetic */ ServerProcess F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bi.c f19828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n3 f19829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q3 f19830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f19833f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(ServerProcess serverProcess, ag.c cVar) {
        super(2, cVar);
        this.F = serverProcess;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new e2(this.F, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x02da A[PHI: r11 r15
      0x02da: PHI (r11v8 bi.c) = (r11v7 bi.c), (r11v7 bi.c), (r11v7 bi.c), (r11v7 bi.c), (r11v11 bi.c) binds: [B:95:0x021e, B:97:0x0224, B:99:0x022a, B:101:0x0230, B:149:0x02d9] A[DONT_GENERATE, DONT_INLINE]
      0x02da: PHI (r15v2 int) = (r15v1 int), (r15v1 int), (r15v1 int), (r15v1 int), (r15v8 int) binds: [B:95:0x021e, B:97:0x0224, B:99:0x022a, B:101:0x0230, B:149:0x02d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:152:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:163:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:165:0x0304  */
    /* JADX WARN: Code duplicated, block: B:185:0x0394  */
    /* JADX WARN: Code duplicated, block: B:205:0x040d A[PHI: r2 r3 r5 r7 r11 r13
      0x040d: PHI (r2v33 int) = (r2v29 int), (r2v29 int), (r2v29 int), (r2v29 int), (r2v36 int), (r2v36 int) binds: [B:184:0x0392, B:186:0x0396, B:188:0x039c, B:190:0x03a2, B:204:0x03fe, B:197:0x03e0] A[DONT_GENERATE, DONT_INLINE]
      0x040d: PHI (r3v19 int) = (r3v15 int), (r3v15 int), (r3v15 int), (r3v15 int), (r3v22 int), (r3v22 int) binds: [B:184:0x0392, B:186:0x0396, B:188:0x039c, B:190:0x03a2, B:204:0x03fe, B:197:0x03e0] A[DONT_GENERATE, DONT_INLINE]
      0x040d: PHI (r5v10 long) = (r5v7 long), (r5v7 long), (r5v7 long), (r5v7 long), (r5v11 long), (r5v11 long) binds: [B:184:0x0392, B:186:0x0396, B:188:0x039c, B:190:0x03a2, B:204:0x03fe, B:197:0x03e0] A[DONT_GENERATE, DONT_INLINE]
      0x040d: PHI (r7v30 bi.c) = (r7v26 bi.c), (r7v26 bi.c), (r7v26 bi.c), (r7v26 bi.c), (r7v31 bi.c), (r7v31 bi.c) binds: [B:184:0x0392, B:186:0x0396, B:188:0x039c, B:190:0x03a2, B:204:0x03fe, B:197:0x03e0] A[DONT_GENERATE, DONT_INLINE]
      0x040d: PHI (r11v21 long) = (r11v18 long), (r11v18 long), (r11v18 long), (r11v18 long), (r11v23 long), (r11v23 long) binds: [B:184:0x0392, B:186:0x0396, B:188:0x039c, B:190:0x03a2, B:204:0x03fe, B:197:0x03e0] A[DONT_GENERATE, DONT_INLINE]
      0x040d: PHI (r13v21 long) = (r13v18 long), (r13v18 long), (r13v18 long), (r13v18 long), (r13v22 long), (r13v22 long) binds: [B:184:0x0392, B:186:0x0396, B:188:0x039c, B:190:0x03a2, B:204:0x03fe, B:197:0x03e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:207:0x0411  */
    /* JADX WARN: Code duplicated, block: B:221:0x045d  */
    /* JADX WARN: Code duplicated, block: B:222:0x0465  */
    /* JADX WARN: Code duplicated, block: B:224:0x047b  */
    /* JADX WARN: Code duplicated, block: B:225:0x047d  */
    /* JADX WARN: Code duplicated, block: B:227:0x0480  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bd A[PHI: r2 r4 r6 r8 r11 r17
      0x01bd: PHI (r2v16 long) = (r2v7 long), (r2v7 long), (r2v17 long) binds: [B:72:0x0193, B:78:0x01b9, B:11:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x01bd: PHI (r4v3 long) = (r4v1 long), (r4v1 long), (r4v4 long) binds: [B:72:0x0193, B:78:0x01b9, B:11:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x01bd: PHI (r6v1 int) = (r6v0 int), (r6v0 int), (r6v2 int) binds: [B:72:0x0193, B:78:0x01b9, B:11:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x01bd: PHI (r8v9 df.n3) = (r8v7 df.n3), (r8v7 df.n3), (r8v10 df.n3) binds: [B:72:0x0193, B:78:0x01b9, B:11:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x01bd: PHI (r11v3 bi.c) = (r11v1 bi.c), (r11v1 bi.c), (r11v4 bi.c) binds: [B:72:0x0193, B:78:0x01b9, B:11:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x01bd: PHI (r17v1 long) = (r17v0 long), (r17v0 long), (r17v2 long) binds: [B:72:0x0193, B:78:0x01b9, B:11:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x0207  */
    /* JADX WARN: Code duplicated, block: B:96:0x0220  */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03ce, code lost:
    
        if (r3 == r0) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01e6, code lost:
    
        if (ug.e0.n(r17, r30) == r0) goto L215;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x02d3 -> B:148:0x02d4). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.e2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
