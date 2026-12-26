package bf;

import android.app.Activity;
import df.l4;
import df.v3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends cg.i implements kg.e {
    public Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2762a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f2767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(c2 c2Var, String str, ag.c cVar) {
        super(2, cVar);
        this.f2766e = c2Var;
        this.C = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f2762a) {
            case 0:
                v1 v1Var = new v1((c2) this.f2766e, (String) this.C, cVar);
                v1Var.f2767f = obj;
                return v1Var;
            case 1:
                return new v1((v3) this.f2767f, (l4) this.C, cVar);
            default:
                return new v1((gf.l2) this.f2765d, (String) this.f2766e, (Activity) this.f2767f, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f2762a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((v1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x024c  */
    /* JADX WARN: Code duplicated, block: B:124:0x025d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0262  */
    /* JADX WARN: Code duplicated, block: B:128:0x0263  */
    /* JADX WARN: Code duplicated, block: B:131:0x0276 A[Catch: all -> 0x002c, TryCatch #8 {all -> 0x002c, blocks: (B:10:0x0027, B:115:0x0241, B:122:0x0259, B:125:0x025e, B:121:0x0255, B:129:0x0264, B:131:0x0276, B:132:0x027e, B:136:0x028a, B:71:0x0155, B:73:0x015f, B:82:0x018a, B:84:0x0192, B:85:0x01ae, B:87:0x01b2, B:90:0x01dd, B:92:0x01e1, B:96:0x021e, B:97:0x0224, B:118:0x024f), top: B:181:0x001d, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0287  */
    /* JADX WARN: Code duplicated, block: B:135:0x0289 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:185:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x008b A[Catch: all -> 0x005e, Exception -> 0x0062, CancellationException -> 0x0067, TRY_ENTER, TRY_LEAVE, TryCatch #18 {Exception -> 0x0062, blocks: (B:30:0x0058, B:45:0x008b, B:50:0x00e5, B:56:0x00fa, B:59:0x00ff, B:62:0x0104, B:55:0x00f6), top: B:187:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00df A[Catch: all -> 0x005e, CancellationException -> 0x0067, Exception -> 0x0230, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0230, blocks: (B:43:0x0083, B:48:0x00df, B:65:0x0118), top: B:179:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5 A[Catch: all -> 0x005e, Exception -> 0x0062, CancellationException -> 0x0067, TRY_ENTER, TRY_LEAVE, TryCatch #18 {Exception -> 0x0062, blocks: (B:30:0x0058, B:45:0x008b, B:50:0x00e5, B:56:0x00fa, B:59:0x00ff, B:62:0x0104, B:55:0x00f6), top: B:187:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:61:0x0103  */
    /* JADX WARN: Code duplicated, block: B:65:0x0118 A[Catch: all -> 0x005e, CancellationException -> 0x0067, Exception -> 0x0230, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0230, blocks: (B:43:0x0083, B:48:0x00df, B:65:0x0118), top: B:179:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0155 A[Catch: all -> 0x002c, Exception -> 0x002f, CancellationException -> 0x0033, PHI: r0 r1 r2 r7
      0x0155: PHI (r0v75 java.lang.Object) = (r0v51 java.lang.Object), (r0v107 java.lang.Object) binds: [B:69:0x0151, B:22:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0155: PHI (r1v11 bf.v1) = (r1v10 bf.v1), (r1v0 bf.v1) binds: [B:69:0x0151, B:22:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0155: PHI (r2v30 java.lang.String) = (r2v22 java.lang.String), (r2v45 java.lang.String) binds: [B:69:0x0151, B:22:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0155: PHI (r7v23 int) = (r7v19 int), (r7v34 int) binds: [B:69:0x0151, B:22:0x0045] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #8 {all -> 0x002c, blocks: (B:10:0x0027, B:115:0x0241, B:122:0x0259, B:125:0x025e, B:121:0x0255, B:129:0x0264, B:131:0x0276, B:132:0x027e, B:136:0x028a, B:71:0x0155, B:73:0x015f, B:82:0x018a, B:84:0x0192, B:85:0x01ae, B:87:0x01b2, B:90:0x01dd, B:92:0x01e1, B:96:0x021e, B:97:0x0224, B:118:0x024f), top: B:181:0x001d, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x015f A[Catch: all -> 0x002c, Exception -> 0x002f, CancellationException -> 0x0033, TRY_LEAVE, TryCatch #8 {all -> 0x002c, blocks: (B:10:0x0027, B:115:0x0241, B:122:0x0259, B:125:0x025e, B:121:0x0255, B:129:0x0264, B:131:0x0276, B:132:0x027e, B:136:0x028a, B:71:0x0155, B:73:0x015f, B:82:0x018a, B:84:0x0192, B:85:0x01ae, B:87:0x01b2, B:90:0x01dd, B:92:0x01e1, B:96:0x021e, B:97:0x0224, B:118:0x024f), top: B:181:0x001d, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x018a A[Catch: all -> 0x002c, Exception -> 0x002f, CancellationException -> 0x0033, TRY_ENTER, TryCatch #8 {all -> 0x002c, blocks: (B:10:0x0027, B:115:0x0241, B:122:0x0259, B:125:0x025e, B:121:0x0255, B:129:0x0264, B:131:0x0276, B:132:0x027e, B:136:0x028a, B:71:0x0155, B:73:0x015f, B:82:0x018a, B:84:0x0192, B:85:0x01ae, B:87:0x01b2, B:90:0x01dd, B:92:0x01e1, B:96:0x021e, B:97:0x0224, B:118:0x024f), top: B:181:0x001d, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0192 A[Catch: all -> 0x002c, Exception -> 0x002f, CancellationException -> 0x0033, TryCatch #8 {all -> 0x002c, blocks: (B:10:0x0027, B:115:0x0241, B:122:0x0259, B:125:0x025e, B:121:0x0255, B:129:0x0264, B:131:0x0276, B:132:0x027e, B:136:0x028a, B:71:0x0155, B:73:0x015f, B:82:0x018a, B:84:0x0192, B:85:0x01ae, B:87:0x01b2, B:90:0x01dd, B:92:0x01e1, B:96:0x021e, B:97:0x0224, B:118:0x024f), top: B:181:0x001d, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ae A[Catch: all -> 0x002c, Exception -> 0x002f, CancellationException -> 0x0033, TryCatch #8 {all -> 0x002c, blocks: (B:10:0x0027, B:115:0x0241, B:122:0x0259, B:125:0x025e, B:121:0x0255, B:129:0x0264, B:131:0x0276, B:132:0x027e, B:136:0x028a, B:71:0x0155, B:73:0x015f, B:82:0x018a, B:84:0x0192, B:85:0x01ae, B:87:0x01b2, B:90:0x01dd, B:92:0x01e1, B:96:0x021e, B:97:0x0224, B:118:0x024f), top: B:181:0x001d, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b2 A[Catch: all -> 0x002c, Exception -> 0x002f, CancellationException -> 0x0033, TryCatch #8 {all -> 0x002c, blocks: (B:10:0x0027, B:115:0x0241, B:122:0x0259, B:125:0x025e, B:121:0x0255, B:129:0x0264, B:131:0x0276, B:132:0x027e, B:136:0x028a, B:71:0x0155, B:73:0x015f, B:82:0x018a, B:84:0x0192, B:85:0x01ae, B:87:0x01b2, B:90:0x01dd, B:92:0x01e1, B:96:0x021e, B:97:0x0224, B:118:0x024f), top: B:181:0x001d, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01dd A[Catch: all -> 0x002c, Exception -> 0x002f, CancellationException -> 0x0033, TryCatch #8 {all -> 0x002c, blocks: (B:10:0x0027, B:115:0x0241, B:122:0x0259, B:125:0x025e, B:121:0x0255, B:129:0x0264, B:131:0x0276, B:132:0x027e, B:136:0x028a, B:71:0x0155, B:73:0x015f, B:82:0x018a, B:84:0x0192, B:85:0x01ae, B:87:0x01b2, B:90:0x01dd, B:92:0x01e1, B:96:0x021e, B:97:0x0224, B:118:0x024f), top: B:181:0x001d, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e1 A[Catch: all -> 0x002c, Exception -> 0x002f, CancellationException -> 0x0033, TryCatch #8 {all -> 0x002c, blocks: (B:10:0x0027, B:115:0x0241, B:122:0x0259, B:125:0x025e, B:121:0x0255, B:129:0x0264, B:131:0x0276, B:132:0x027e, B:136:0x028a, B:71:0x0155, B:73:0x015f, B:82:0x018a, B:84:0x0192, B:85:0x01ae, B:87:0x01b2, B:90:0x01dd, B:92:0x01e1, B:96:0x021e, B:97:0x0224, B:118:0x024f), top: B:181:0x001d, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x021c  */
    /* JADX WARN: Code duplicated, block: B:96:0x021e A[Catch: all -> 0x002c, Exception -> 0x002f, CancellationException -> 0x0033, TryCatch #8 {all -> 0x002c, blocks: (B:10:0x0027, B:115:0x0241, B:122:0x0259, B:125:0x025e, B:121:0x0255, B:129:0x0264, B:131:0x0276, B:132:0x027e, B:136:0x028a, B:71:0x0155, B:73:0x015f, B:82:0x018a, B:84:0x0192, B:85:0x01ae, B:87:0x01b2, B:90:0x01dd, B:92:0x01e1, B:96:0x021e, B:97:0x0224, B:118:0x024f), top: B:181:0x001d, inners: #12 }] */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d8, code lost:
    
        if (r3.O(r1, r2, r4, r5, r0) == r12) goto L89;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x01e1, please report this as an issue */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.v1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(v3 v3Var, l4 l4Var, ag.c cVar) {
        super(2, cVar);
        this.f2767f = v3Var;
        this.C = l4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(gf.l2 l2Var, String str, Activity activity, ag.c cVar) {
        super(2, cVar);
        this.f2765d = l2Var;
        this.f2766e = str;
        this.f2767f = activity;
    }
}
