package ef;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x1 extends cg.i implements kg.e {
    public final /* synthetic */ z1 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f21193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f21194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f21195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f21198f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(z1 z1Var, ag.c cVar) {
        super(2, cVar);
        this.C = z1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        x1 x1Var = new x1(this.C, cVar);
        x1Var.f21198f = obj;
        return x1Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0298  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d1 A[Catch: all -> 0x0040, Exception -> 0x0043, TryCatch #4 {Exception -> 0x0043, blocks: (B:13:0x003b, B:126:0x0300, B:128:0x0306, B:18:0x0046, B:125:0x02f5, B:19:0x004d, B:122:0x02e4, B:117:0x02c4, B:119:0x02d1, B:131:0x0321, B:132:0x0325), top: B:191:0x000f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e4 A[Catch: all -> 0x0040, Exception -> 0x0043, TryCatch #4 {Exception -> 0x0043, blocks: (B:13:0x003b, B:126:0x0300, B:128:0x0306, B:18:0x0046, B:125:0x02f5, B:19:0x004d, B:122:0x02e4, B:117:0x02c4, B:119:0x02d1, B:131:0x0321, B:132:0x0325), top: B:191:0x000f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f5 A[Catch: all -> 0x0040, Exception -> 0x0043, PHI: r0
      0x02f5: PHI (r0v43 java.lang.Object) = (r0v42 java.lang.Object), (r0v102 java.lang.Object) binds: [B:123:0x02f1, B:18:0x0046] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {Exception -> 0x0043, blocks: (B:13:0x003b, B:126:0x0300, B:128:0x0306, B:18:0x0046, B:125:0x02f5, B:19:0x004d, B:122:0x02e4, B:117:0x02c4, B:119:0x02d1, B:131:0x0321, B:132:0x0325), top: B:191:0x000f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0306 A[Catch: all -> 0x0040, Exception -> 0x0043, TryCatch #4 {Exception -> 0x0043, blocks: (B:13:0x003b, B:126:0x0300, B:128:0x0306, B:18:0x0046, B:125:0x02f5, B:19:0x004d, B:122:0x02e4, B:117:0x02c4, B:119:0x02d1, B:131:0x0321, B:132:0x0325), top: B:191:0x000f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0321 A[Catch: all -> 0x0040, Exception -> 0x0043, TryCatch #4 {Exception -> 0x0043, blocks: (B:13:0x003b, B:126:0x0300, B:128:0x0306, B:18:0x0046, B:125:0x02f5, B:19:0x004d, B:122:0x02e4, B:117:0x02c4, B:119:0x02d1, B:131:0x0321, B:132:0x0325), top: B:191:0x000f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x042d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0443 A[PHI: r0
      0x0443: PHI (r0v57 java.lang.Object) = (r0v52 java.lang.Object), (r0v104 java.lang.Object) binds: [B:164:0x0440, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x044b  */
    /* JADX WARN: Code duplicated, block: B:200:0x031f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:? A[LOOP:1: B:126:0x0300->B:203:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x017c  */
    /* JADX WARN: Code duplicated, block: B:62:0x018c A[Catch: Exception -> 0x0061, TryCatch #5 {Exception -> 0x0061, blocks: (B:22:0x005a, B:92:0x022e, B:93:0x0233, B:94:0x0237, B:27:0x0068, B:77:0x01ec, B:78:0x01f2, B:80:0x01f8, B:84:0x0207, B:86:0x020b, B:88:0x0211, B:28:0x006f, B:56:0x016c, B:59:0x017d, B:60:0x0186, B:62:0x018c, B:64:0x019c, B:67:0x01a4, B:68:0x01a8, B:69:0x01b5, B:71:0x01bb, B:73:0x01cd, B:74:0x01d9, B:53:0x015c), top: B:191:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bb A[Catch: Exception -> 0x0061, TryCatch #5 {Exception -> 0x0061, blocks: (B:22:0x005a, B:92:0x022e, B:93:0x0233, B:94:0x0237, B:27:0x0068, B:77:0x01ec, B:78:0x01f2, B:80:0x01f8, B:84:0x0207, B:86:0x020b, B:88:0x0211, B:28:0x006f, B:56:0x016c, B:59:0x017d, B:60:0x0186, B:62:0x018c, B:64:0x019c, B:67:0x01a4, B:68:0x01a8, B:69:0x01b5, B:71:0x01bb, B:73:0x01cd, B:74:0x01d9, B:53:0x015c), top: B:191:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ec A[Catch: Exception -> 0x0061, PHI: r0 r7
      0x01ec: PHI (r0v94 java.util.Map) = (r0v109 java.util.Map), (r0v110 java.util.Map) binds: [B:75:0x01e8, B:27:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x01ec: PHI (r7v35 java.lang.Object) = (r7v27 java.lang.Object), (r7v38 java.lang.Object) binds: [B:75:0x01e8, B:27:0x0068] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {Exception -> 0x0061, blocks: (B:22:0x005a, B:92:0x022e, B:93:0x0233, B:94:0x0237, B:27:0x0068, B:77:0x01ec, B:78:0x01f2, B:80:0x01f8, B:84:0x0207, B:86:0x020b, B:88:0x0211, B:28:0x006f, B:56:0x016c, B:59:0x017d, B:60:0x0186, B:62:0x018c, B:64:0x019c, B:67:0x01a4, B:68:0x01a8, B:69:0x01b5, B:71:0x01bb, B:73:0x01cd, B:74:0x01d9, B:53:0x015c), top: B:191:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01f8 A[Catch: Exception -> 0x0061, TryCatch #5 {Exception -> 0x0061, blocks: (B:22:0x005a, B:92:0x022e, B:93:0x0233, B:94:0x0237, B:27:0x0068, B:77:0x01ec, B:78:0x01f2, B:80:0x01f8, B:84:0x0207, B:86:0x020b, B:88:0x0211, B:28:0x006f, B:56:0x016c, B:59:0x017d, B:60:0x0186, B:62:0x018c, B:64:0x019c, B:67:0x01a4, B:68:0x01a8, B:69:0x01b5, B:71:0x01bb, B:73:0x01cd, B:74:0x01d9, B:53:0x015c), top: B:191:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:86:0x020b A[Catch: Exception -> 0x0061, TryCatch #5 {Exception -> 0x0061, blocks: (B:22:0x005a, B:92:0x022e, B:93:0x0233, B:94:0x0237, B:27:0x0068, B:77:0x01ec, B:78:0x01f2, B:80:0x01f8, B:84:0x0207, B:86:0x020b, B:88:0x0211, B:28:0x006f, B:56:0x016c, B:59:0x017d, B:60:0x0186, B:62:0x018c, B:64:0x019c, B:67:0x01a4, B:68:0x01a8, B:69:0x01b5, B:71:0x01bb, B:73:0x01cd, B:74:0x01d9, B:53:0x015c), top: B:191:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0211 A[Catch: Exception -> 0x0061, TryCatch #5 {Exception -> 0x0061, blocks: (B:22:0x005a, B:92:0x022e, B:93:0x0233, B:94:0x0237, B:27:0x0068, B:77:0x01ec, B:78:0x01f2, B:80:0x01f8, B:84:0x0207, B:86:0x020b, B:88:0x0211, B:28:0x006f, B:56:0x016c, B:59:0x017d, B:60:0x0186, B:62:0x018c, B:64:0x019c, B:67:0x01a4, B:68:0x01a8, B:69:0x01b5, B:71:0x01bb, B:73:0x01cd, B:74:0x01d9, B:53:0x015c), top: B:191:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0227  */
    /* JADX WARN: Code duplicated, block: B:91:0x0229  */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0469, code lost:
    
        if (r0 == r4) goto L171;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ef.x1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
