package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ga extends cg.i implements kg.c {
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f3775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f3776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public we.b f3777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wa f3780f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(ag.c cVar, wa waVar, String str, String str2) {
        super(1, cVar);
        this.f3780f = waVar;
        this.C = str;
        this.D = str2;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new ga(cVar, this.f3780f, this.C, this.D);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((ga) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0216  */
    /* JADX WARN: Code duplicated, block: B:106:0x0236  */
    /* JADX WARN: Code duplicated, block: B:108:0x0256 A[LOOP:5: B:107:0x0254->B:108:0x0256, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x0277  */
    /* JADX WARN: Code duplicated, block: B:113:0x027c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0290  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d2 A[LOOP:7: B:122:0x02d0->B:123:0x02d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x0308 A[LOOP:8: B:125:0x0306->B:126:0x0308, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x0337  */
    /* JADX WARN: Code duplicated, block: B:132:0x0348  */
    /* JADX WARN: Code duplicated, block: B:136:0x035a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0371  */
    /* JADX WARN: Code duplicated, block: B:139:0x0374  */
    /* JADX WARN: Code duplicated, block: B:141:0x0377  */
    /* JADX WARN: Code duplicated, block: B:144:0x0381  */
    /* JADX WARN: Code duplicated, block: B:147:0x038b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0046 A[PHI: r0 r5 r11
      0x0046: PHI (r0v7 java.io.File) = (r0v6 java.io.File), (r0v103 java.io.File) binds: [B:32:0x00a8, B:13:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r5v2 java.lang.Object) = (r5v1 java.lang.Object), (r5v16 java.lang.Object) binds: [B:32:0x00a8, B:13:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r11v4 xe.g) = (r11v3 xe.g), (r11v60 xe.g) binds: [B:32:0x00a8, B:13:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:150:0x0395  */
    /* JADX WARN: Code duplicated, block: B:152:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:159:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:161:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:165:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:167:0x0408  */
    /* JADX WARN: Code duplicated, block: B:168:0x040c  */
    /* JADX WARN: Code duplicated, block: B:171:0x041f  */
    /* JADX WARN: Code duplicated, block: B:183:0x043f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0444  */
    /* JADX WARN: Code duplicated, block: B:187:0x0447  */
    /* JADX WARN: Code duplicated, block: B:189:0x044a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0452  */
    /* JADX WARN: Code duplicated, block: B:198:0x0466  */
    /* JADX WARN: Code duplicated, block: B:201:0x047c A[LOOP:14: B:196:0x0460->B:201:0x047c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x0490 A[LOOP:15: B:203:0x048e->B:204:0x0490, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:208:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:210:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:213:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:216:0x04da  */
    /* JADX WARN: Code duplicated, block: B:221:0x0509  */
    /* JADX WARN: Code duplicated, block: B:223:0x0512  */
    /* JADX WARN: Code duplicated, block: B:225:0x0530  */
    /* JADX WARN: Code duplicated, block: B:227:0x0557  */
    /* JADX WARN: Code duplicated, block: B:241:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0170 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x02b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x034b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x03b9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x03e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x045c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x010c  */
    /* JADX WARN: Code duplicated, block: B:58:0x012f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155  */
    /* JADX WARN: Code duplicated, block: B:72:0x0192  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d9 A[Catch: all -> 0x01f4, TryCatch #2 {all -> 0x01f4, blocks: (B:83:0x01cc, B:85:0x01d9, B:87:0x01eb, B:90:0x01f6, B:91:0x01fe), top: B:233:0x01cc }] */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x04f8, code lost:
    
        if (ug.e0.P(r0, r9, r30) == r2) goto L218;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v53, types: [wf.t] */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r22v2 */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.ga.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
