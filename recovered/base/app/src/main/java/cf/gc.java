package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class gc extends cg.i implements kg.e {
    public File C;
    public File D;
    public kotlin.jvm.internal.a0 E;
    public int F;
    public int G;
    public int H;
    public long I;
    public int J;
    public /* synthetic */ Object K;
    public final /* synthetic */ k9.e L;
    public final /* synthetic */ q7 M;
    public final /* synthetic */ String N;
    public final /* synthetic */ String O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ File Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f3791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f3792f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc(k9.e eVar, q7 q7Var, String str, String str2, boolean z2, File file, ag.c cVar) {
        super(2, cVar);
        this.L = eVar;
        this.M = q7Var;
        this.N = str;
        this.O = str2;
        this.P = z2;
        this.Q = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        gc gcVar = new gc(this.L, this.M, this.N, this.O, this.P, this.Q, cVar);
        gcVar.K = obj;
        return gcVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((gc) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:106:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:110:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:113:0x0414  */
    /* JADX WARN: Code duplicated, block: B:116:0x043b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0516 A[LOOP:3: B:117:0x0510->B:119:0x0516, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x055e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0585  */
    /* JADX WARN: Code duplicated, block: B:132:0x058c  */
    /* JADX WARN: Code duplicated, block: B:135:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:136:0x060b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0635  */
    /* JADX WARN: Code duplicated, block: B:142:0x0685  */
    /* JADX WARN: Code duplicated, block: B:145:0x0698  */
    /* JADX WARN: Code duplicated, block: B:147:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:148:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:153:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:169:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:172:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:175:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:179:0x07e0 A[LOOP:1: B:173:0x07c8->B:179:0x07e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:183:0x0808  */
    /* JADX WARN: Code duplicated, block: B:185:0x080b  */
    /* JADX WARN: Code duplicated, block: B:194:0x0842  */
    /* JADX WARN: Code duplicated, block: B:196:0x0847  */
    /* JADX WARN: Code duplicated, block: B:199:0x0878  */
    /* JADX WARN: Code duplicated, block: B:202:0x088b  */
    /* JADX WARN: Code duplicated, block: B:204:0x0894  */
    /* JADX WARN: Code duplicated, block: B:206:0x089c  */
    /* JADX WARN: Code duplicated, block: B:208:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:210:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:211:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:214:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:216:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:217:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:220:0x08c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:262:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:267:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:270:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:272:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:274:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:276:0x0a92  */
    /* JADX WARN: Code duplicated, block: B:278:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:279:0x0aa3  */
    /* JADX WARN: Code duplicated, block: B:283:0x0aa9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:285:0x0aae  */
    /* JADX WARN: Code duplicated, block: B:287:0x0ab2  */
    /* JADX WARN: Code duplicated, block: B:288:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:293:0x0b05  */
    /* JADX WARN: Code duplicated, block: B:296:0x0b12  */
    /* JADX WARN: Code duplicated, block: B:298:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:300:0x0b2f  */
    /* JADX WARN: Code duplicated, block: B:301:0x0b38  */
    /* JADX WARN: Code duplicated, block: B:303:0x0b42  */
    /* JADX WARN: Code duplicated, block: B:304:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:306:0x0b56  */
    /* JADX WARN: Code duplicated, block: B:307:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:308:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:310:0x0b6c  */
    /* JADX WARN: Code duplicated, block: B:311:0x0b75 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x0b77  */
    /* JADX WARN: Code duplicated, block: B:313:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:315:0x0b8c  */
    /* JADX WARN: Code duplicated, block: B:316:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:319:0x0ba7  */
    /* JADX WARN: Code duplicated, block: B:322:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:325:0x0bbc  */
    /* JADX WARN: Code duplicated, block: B:327:0x0bc5  */
    /* JADX WARN: Code duplicated, block: B:329:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:331:0x0c08  */
    /* JADX WARN: Code duplicated, block: B:333:0x0c10  */
    /* JADX WARN: Code duplicated, block: B:335:0x0c18 A[Catch: all -> 0x0375, TRY_ENTER, TryCatch #0 {all -> 0x0375, blocks: (B:79:0x0351, B:81:0x0366, B:90:0x0379, B:92:0x0385, B:335:0x0c18, B:336:0x0c1f, B:337:0x0c20, B:338:0x0c27), top: B:345:0x0351 }] */
    /* JADX WARN: Code duplicated, block: B:337:0x0c20 A[Catch: all -> 0x0375, TryCatch #0 {all -> 0x0375, blocks: (B:79:0x0351, B:81:0x0366, B:90:0x0379, B:92:0x0385, B:335:0x0c18, B:336:0x0c1f, B:337:0x0c20, B:338:0x0c27), top: B:345:0x0351 }] */
    /* JADX WARN: Code duplicated, block: B:359:0x07dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x07dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x03d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x03c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x01d7 A[PHI: r9 r10
      0x01d7: PHI (r9v18 java.util.Iterator) = (r9v9 java.util.Iterator), (r9v19 java.util.Iterator) binds: [B:43:0x01d1, B:54:0x0238] A[DONT_GENERATE, DONT_INLINE]
      0x01d7: PHI (r10v7 java.lang.String) = (r10v2 java.lang.String), (r10v8 java.lang.String) binds: [B:43:0x01d1, B:54:0x0238] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:56:0x023b  */
    /* JADX WARN: Code duplicated, block: B:66:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:71:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:74:0x0314 A[PHI: r0 r1 r4 r10 r11
      0x0314: PHI (r0v67 java.lang.Object) = (r0v40 java.lang.Object), (r0v78 java.lang.Object) binds: [B:72:0x0310, B:14:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0314: PHI (r1v18 java.lang.String) = (r1v16 java.lang.String), (r1v19 java.lang.String) binds: [B:72:0x0310, B:14:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0314: PHI (r4v2 java.io.File) = (r4v1 java.io.File), (r4v3 java.io.File) binds: [B:72:0x0310, B:14:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0314: PHI (r10v13 java.lang.String) = (r10v5 java.lang.String), (r10v14 java.lang.String) binds: [B:72:0x0310, B:14:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0314: PHI (r11v6 boolean) = (r11v1 boolean), (r11v7 boolean) binds: [B:72:0x0310, B:14:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0347  */
    /* JADX WARN: Code duplicated, block: B:81:0x0366 A[Catch: all -> 0x0375, TryCatch #0 {all -> 0x0375, blocks: (B:79:0x0351, B:81:0x0366, B:90:0x0379, B:92:0x0385, B:335:0x0c18, B:336:0x0c1f, B:337:0x0c20, B:338:0x0c27), top: B:345:0x0351 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x036e  */
    /* JADX WARN: Code duplicated, block: B:84:0x036f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0372  */
    /* JADX WARN: Code duplicated, block: B:87:0x0373  */
    /* JADX WARN: Code duplicated, block: B:92:0x0385 A[Catch: all -> 0x0375, TRY_LEAVE, TryCatch #0 {all -> 0x0375, blocks: (B:79:0x0351, B:81:0x0366, B:90:0x0379, B:92:0x0385, B:335:0x0c18, B:336:0x0c1f, B:337:0x0c20, B:338:0x0c27), top: B:345:0x0351 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0396  */
    /* JADX WARN: Code duplicated, block: B:97:0x039f  */
    /* JADX WARN: Code duplicated, block: B:99:0x03a3  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x022a, code lost:
    
        if (r0 == r8) goto L49;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x043b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v7, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:161:0x0750 -> B:10:0x0079). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x022a -> B:50:0x022f). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r45) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3154
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.gc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
