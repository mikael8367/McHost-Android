package bf;

import com.mcdroid.service.ServerProcess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2714a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f2718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2719f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(c2 c2Var, ag.c cVar) {
        super(2, cVar);
        this.f2719f = c2Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f2714a) {
            case 0:
                s1 s1Var = new s1((c2) this.f2719f, cVar);
                s1Var.f2718e = obj;
                return s1Var;
            default:
                return new s1((ServerProcess) this.f2718e, (bi.c) this.f2719f, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f2714a) {
            case 0:
                break;
        }
        return ((s1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c0 A[Catch: all -> 0x00c1, TryCatch #2 {all -> 0x00c1, blocks: (B:34:0x00bc, B:145:0x026e, B:70:0x0124, B:72:0x012a, B:74:0x0133, B:76:0x0138, B:78:0x013c, B:82:0x0145, B:85:0x014b, B:87:0x014f, B:91:0x0160, B:93:0x0166, B:96:0x0171, B:97:0x0175, B:99:0x017b, B:101:0x0190, B:107:0x01a9, B:110:0x01ba, B:112:0x01c0, B:150:0x027d, B:115:0x01cd, B:116:0x01d1, B:118:0x01d7, B:120:0x01ec, B:123:0x01fd, B:125:0x0201, B:128:0x0212, B:131:0x0223, B:134:0x0235, B:136:0x0239, B:142:0x0253, B:39:0x00c8, B:148:0x0278, B:45:0x00d9, B:48:0x00e2, B:51:0x00eb, B:54:0x00f4, B:57:0x00fb, B:60:0x0105, B:67:0x0118, B:106:0x01a4, B:103:0x0194, B:62:0x010c), top: B:175:0x00af, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01d7 A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #2 {all -> 0x00c1, blocks: (B:34:0x00bc, B:145:0x026e, B:70:0x0124, B:72:0x012a, B:74:0x0133, B:76:0x0138, B:78:0x013c, B:82:0x0145, B:85:0x014b, B:87:0x014f, B:91:0x0160, B:93:0x0166, B:96:0x0171, B:97:0x0175, B:99:0x017b, B:101:0x0190, B:107:0x01a9, B:110:0x01ba, B:112:0x01c0, B:150:0x027d, B:115:0x01cd, B:116:0x01d1, B:118:0x01d7, B:120:0x01ec, B:123:0x01fd, B:125:0x0201, B:128:0x0212, B:131:0x0223, B:134:0x0235, B:136:0x0239, B:142:0x0253, B:39:0x00c8, B:148:0x0278, B:45:0x00d9, B:48:0x00e2, B:51:0x00eb, B:54:0x00f4, B:57:0x00fb, B:60:0x0105, B:67:0x0118, B:106:0x01a4, B:103:0x0194, B:62:0x010c), top: B:175:0x00af, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:125:0x0201 A[Catch: all -> 0x00c1, Exception -> 0x00ce, CancellationException -> 0x00d2, TryCatch #5 {CancellationException -> 0x00d2, blocks: (B:120:0x01ec, B:123:0x01fd, B:125:0x0201, B:128:0x0212, B:131:0x0223, B:134:0x0235, B:136:0x0239, B:39:0x00c8, B:45:0x00d9, B:48:0x00e2, B:51:0x00eb, B:54:0x00f4), top: B:175:0x00af, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0210  */
    /* JADX WARN: Code duplicated, block: B:130:0x0221  */
    /* JADX WARN: Code duplicated, block: B:139:0x024b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0279 A[LOOP:2: B:116:0x01d1->B:149:0x0279, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:194:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x012a A[Catch: all -> 0x00c1, TryCatch #2 {all -> 0x00c1, blocks: (B:34:0x00bc, B:145:0x026e, B:70:0x0124, B:72:0x012a, B:74:0x0133, B:76:0x0138, B:78:0x013c, B:82:0x0145, B:85:0x014b, B:87:0x014f, B:91:0x0160, B:93:0x0166, B:96:0x0171, B:97:0x0175, B:99:0x017b, B:101:0x0190, B:107:0x01a9, B:110:0x01ba, B:112:0x01c0, B:150:0x027d, B:115:0x01cd, B:116:0x01d1, B:118:0x01d7, B:120:0x01ec, B:123:0x01fd, B:125:0x0201, B:128:0x0212, B:131:0x0223, B:134:0x0235, B:136:0x0239, B:142:0x0253, B:39:0x00c8, B:148:0x0278, B:45:0x00d9, B:48:0x00e2, B:51:0x00eb, B:54:0x00f4, B:57:0x00fb, B:60:0x0105, B:67:0x0118, B:106:0x01a4, B:103:0x0194, B:62:0x010c), top: B:175:0x00af, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0133 A[Catch: all -> 0x00c1, TryCatch #2 {all -> 0x00c1, blocks: (B:34:0x00bc, B:145:0x026e, B:70:0x0124, B:72:0x012a, B:74:0x0133, B:76:0x0138, B:78:0x013c, B:82:0x0145, B:85:0x014b, B:87:0x014f, B:91:0x0160, B:93:0x0166, B:96:0x0171, B:97:0x0175, B:99:0x017b, B:101:0x0190, B:107:0x01a9, B:110:0x01ba, B:112:0x01c0, B:150:0x027d, B:115:0x01cd, B:116:0x01d1, B:118:0x01d7, B:120:0x01ec, B:123:0x01fd, B:125:0x0201, B:128:0x0212, B:131:0x0223, B:134:0x0235, B:136:0x0239, B:142:0x0253, B:39:0x00c8, B:148:0x0278, B:45:0x00d9, B:48:0x00e2, B:51:0x00eb, B:54:0x00f4, B:57:0x00fb, B:60:0x0105, B:67:0x0118, B:106:0x01a4, B:103:0x0194, B:62:0x010c), top: B:175:0x00af, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0138 A[Catch: all -> 0x00c1, TryCatch #2 {all -> 0x00c1, blocks: (B:34:0x00bc, B:145:0x026e, B:70:0x0124, B:72:0x012a, B:74:0x0133, B:76:0x0138, B:78:0x013c, B:82:0x0145, B:85:0x014b, B:87:0x014f, B:91:0x0160, B:93:0x0166, B:96:0x0171, B:97:0x0175, B:99:0x017b, B:101:0x0190, B:107:0x01a9, B:110:0x01ba, B:112:0x01c0, B:150:0x027d, B:115:0x01cd, B:116:0x01d1, B:118:0x01d7, B:120:0x01ec, B:123:0x01fd, B:125:0x0201, B:128:0x0212, B:131:0x0223, B:134:0x0235, B:136:0x0239, B:142:0x0253, B:39:0x00c8, B:148:0x0278, B:45:0x00d9, B:48:0x00e2, B:51:0x00eb, B:54:0x00f4, B:57:0x00fb, B:60:0x0105, B:67:0x0118, B:106:0x01a4, B:103:0x0194, B:62:0x010c), top: B:175:0x00af, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0144  */
    /* JADX WARN: Code duplicated, block: B:84:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Path cross not found for [B:112:0x01c0, B:115:0x01cd], limit reached: 197 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:143:0x026b -> B:145:0x026e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:151:0x028c -> B:70:0x0124). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.s1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(ServerProcess serverProcess, bi.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f2718e = serverProcess;
        this.f2719f = cVar;
    }
}
