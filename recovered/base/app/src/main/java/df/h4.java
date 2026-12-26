package df;

import android.content.Context;
import cf.n5;
import java.io.File;
import java.util.List;
import okhttp3.MediaType;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h4 extends cg.i implements kg.e {
    public List C;
    public List D;
    public List E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final /* synthetic */ l4 J;
    public final /* synthetic */ File K;
    public final /* synthetic */ boolean L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ xe.g N;
    public final /* synthetic */ Context O;
    public final /* synthetic */ ug.c0 P;
    public final /* synthetic */ boolean Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f19908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f19909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u3 f19910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f19911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f19912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f19913f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(l4 l4Var, File file, boolean z2, boolean z8, xe.g gVar, Context context, ug.c0 c0Var, boolean z10, ag.c cVar) {
        super(2, cVar);
        this.J = l4Var;
        this.K = file;
        this.L = z2;
        this.M = z8;
        this.N = gVar;
        this.O = context;
        this.P = c0Var;
        this.Q = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object j(z0 z0Var, u3 u3Var, l4 l4Var, Context context, String str, String str2, int i4, cg.c cVar) throws Exception {
        g4 g4Var;
        String str3;
        String strG;
        String str4;
        String str5;
        z0 z0Var2;
        int i10;
        u3 u3Var2;
        String str6;
        if (cVar instanceof g4) {
            g4Var = (g4) cVar;
            int i11 = g4Var.F;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                g4Var.F = i11 - Integer.MIN_VALUE;
            } else {
                g4Var = new g4(cVar);
            }
        } else {
            g4Var = new g4(cVar);
        }
        Object obj = g4Var.E;
        Object obj2 = bg.a.f2840a;
        int i12 = g4Var.F;
        if (i12 == 0) {
            n5.y(obj);
            str3 = u3Var.f20215a;
            String str7 = u3Var.f20219e;
            MediaType mediaType = l4.K;
            l4Var.getClass();
            strG = l4.G(context);
            g4Var.f19888a = u3Var;
            g4Var.f19889b = str;
            str4 = str2;
            g4Var.f19890c = str4;
            g4Var.f19891d = z0Var;
            g4Var.f19892e = str3;
            g4Var.f19893f = str7;
            g4Var.C = strG;
            g4Var.D = i4;
            g4Var.F = 1;
            Object objH = l4Var.H(g4Var);
            if (objH != obj2) {
                str5 = str;
                z0Var2 = z0Var;
                i10 = i4;
                u3Var2 = u3Var;
                str6 = str7;
                obj = objH;
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        int i13 = g4Var.D;
        strG = g4Var.C;
        String str8 = g4Var.f19893f;
        str3 = g4Var.f19892e;
        z0 z0Var3 = g4Var.f19891d;
        str4 = g4Var.f19890c;
        String str9 = g4Var.f19889b;
        u3Var2 = g4Var.f19888a;
        n5.y(obj);
        i10 = i13;
        z0Var2 = z0Var3;
        str5 = str9;
        str6 = str8;
        String str10 = str4;
        String str11 = str3;
        String str12 = (String) obj;
        String str13 = u3Var2.f20216b.f36009d;
        g4Var.f19888a = null;
        g4Var.f19889b = null;
        g4Var.f19890c = null;
        g4Var.f19891d = null;
        g4Var.f19892e = null;
        g4Var.f19893f = null;
        g4Var.C = null;
        g4Var.D = i10;
        g4Var.F = 2;
        z0Var2.getClass();
        bh.e eVar = ug.p0.f33590a;
        Object objP = ug.e0.P(bh.d.f2868b, new x0(str11, str6, strG, str12, str10, i10, str5, z0Var2, str13, null), g4Var);
        return objP == obj2 ? obj2 : objP;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new h4(this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h4) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0287 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:103:0x029e  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x02cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x02f2 A[Catch: all -> 0x002e, Exception -> 0x05c5, TRY_LEAVE, TryCatch #8 {all -> 0x002e, blocks: (B:7:0x0028, B:13:0x0045, B:20:0x0070, B:127:0x0330, B:114:0x02ce, B:119:0x02dd, B:121:0x02f2, B:123:0x0314, B:76:0x0224), top: B:241:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x032c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0387  */
    /* JADX WARN: Code duplicated, block: B:134:0x0389  */
    /* JADX WARN: Code duplicated, block: B:141:0x03af  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c5 A[Catch: all -> 0x03a3, Exception -> 0x03a8, TryCatch #2 {all -> 0x03a3, blocks: (B:151:0x043d, B:157:0x0450, B:158:0x045f, B:160:0x0468, B:164:0x0479, B:165:0x047f, B:167:0x0488, B:171:0x0499, B:174:0x049f, B:178:0x04a6, B:179:0x04ad, B:180:0x04ae, B:181:0x04b2, B:183:0x04bb, B:187:0x04cc, B:190:0x04d2, B:193:0x04d8, B:147:0x0404, B:135:0x0394, B:143:0x03c5, B:129:0x0340, B:131:0x0346), top: B:242:0x0340 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:146:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:150:0x0437  */
    /* JADX WARN: Code duplicated, block: B:156:0x0448  */
    /* JADX WARN: Code duplicated, block: B:160:0x0468 A[Catch: all -> 0x03a3, Exception -> 0x0443, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x03a3, blocks: (B:151:0x043d, B:157:0x0450, B:158:0x045f, B:160:0x0468, B:164:0x0479, B:165:0x047f, B:167:0x0488, B:171:0x0499, B:174:0x049f, B:178:0x04a6, B:179:0x04ad, B:180:0x04ae, B:181:0x04b2, B:183:0x04bb, B:187:0x04cc, B:190:0x04d2, B:193:0x04d8, B:147:0x0404, B:135:0x0394, B:143:0x03c5, B:129:0x0340, B:131:0x0346), top: B:242:0x0340 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0488 A[Catch: all -> 0x03a3, Exception -> 0x0443, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x03a3, blocks: (B:151:0x043d, B:157:0x0450, B:158:0x045f, B:160:0x0468, B:164:0x0479, B:165:0x047f, B:167:0x0488, B:171:0x0499, B:174:0x049f, B:178:0x04a6, B:179:0x04ad, B:180:0x04ae, B:181:0x04b2, B:183:0x04bb, B:187:0x04cc, B:190:0x04d2, B:193:0x04d8, B:147:0x0404, B:135:0x0394, B:143:0x03c5, B:129:0x0340, B:131:0x0346), top: B:242:0x0340 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x049d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x049f A[Catch: all -> 0x03a3, Exception -> 0x0443, TRY_ENTER, TryCatch #2 {all -> 0x03a3, blocks: (B:151:0x043d, B:157:0x0450, B:158:0x045f, B:160:0x0468, B:164:0x0479, B:165:0x047f, B:167:0x0488, B:171:0x0499, B:174:0x049f, B:178:0x04a6, B:179:0x04ad, B:180:0x04ae, B:181:0x04b2, B:183:0x04bb, B:187:0x04cc, B:190:0x04d2, B:193:0x04d8, B:147:0x0404, B:135:0x0394, B:143:0x03c5, B:129:0x0340, B:131:0x0346), top: B:242:0x0340 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:177:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:178:0x04a6 A[Catch: all -> 0x03a3, Exception -> 0x0443, TryCatch #2 {all -> 0x03a3, blocks: (B:151:0x043d, B:157:0x0450, B:158:0x045f, B:160:0x0468, B:164:0x0479, B:165:0x047f, B:167:0x0488, B:171:0x0499, B:174:0x049f, B:178:0x04a6, B:179:0x04ad, B:180:0x04ae, B:181:0x04b2, B:183:0x04bb, B:187:0x04cc, B:190:0x04d2, B:193:0x04d8, B:147:0x0404, B:135:0x0394, B:143:0x03c5, B:129:0x0340, B:131:0x0346), top: B:242:0x0340 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x04bb A[Catch: all -> 0x03a3, Exception -> 0x0443, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x03a3, blocks: (B:151:0x043d, B:157:0x0450, B:158:0x045f, B:160:0x0468, B:164:0x0479, B:165:0x047f, B:167:0x0488, B:171:0x0499, B:174:0x049f, B:178:0x04a6, B:179:0x04ad, B:180:0x04ae, B:181:0x04b2, B:183:0x04bb, B:187:0x04cc, B:190:0x04d2, B:193:0x04d8, B:147:0x0404, B:135:0x0394, B:143:0x03c5, B:129:0x0340, B:131:0x0346), top: B:242:0x0340 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:192:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:197:0x04eb A[Catch: all -> 0x04fe, Exception -> 0x0501, TryCatch #18 {all -> 0x04fe, blocks: (B:234:0x060a, B:231:0x05d9, B:208:0x057b, B:195:0x04e3, B:197:0x04eb, B:204:0x050a, B:227:0x05cd, B:228:0x05d4), top: B:241:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0508 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:207:0x0578 A[PHI: r0 r1 r2 r3 r6 r21
      0x0578: PHI (r0v76 ??) = (r0v67 ??), (r0v67 ??), (r0v67 ??), (r0v79 ??) binds: [B:202:0x0506, B:203:0x0508, B:205:0x0574, B:21:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0578: PHI (r1v45 int) = (r1v41 int), (r1v41 int), (r1v41 int), (r1v47 int) binds: [B:202:0x0506, B:203:0x0508, B:205:0x0574, B:21:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0578: PHI (r2v62 df.u3) = (r2v58 df.u3), (r2v58 df.u3), (r2v58 df.u3), (r2v72 df.u3) binds: [B:202:0x0506, B:203:0x0508, B:205:0x0574, B:21:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0578: PHI (r3v47 df.l4) = (r3v41 df.l4), (r3v41 df.l4), (r3v41 df.l4), (r3v51 df.l4) binds: [B:202:0x0506, B:203:0x0508, B:205:0x0574, B:21:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0578: PHI (r6v47 ??) = (r6v42 ??), (r6v42 ??), (r6v42 ??), (r6v49 ??) binds: [B:202:0x0506, B:203:0x0508, B:205:0x0574, B:21:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0578: PHI (r21v15 boolean) = (r21v12 boolean), (r21v12 boolean), (r21v12 boolean), (r21v16 boolean) binds: [B:202:0x0506, B:203:0x0508, B:205:0x0574, B:21:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:226:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:252:0x0346 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0498 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x04cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0244  */
    /* JADX WARN: Code duplicated, block: B:86:0x024b A[PHI: r2 r5 r17
      0x024b: PHI (r2v17 kotlin.jvm.internal.c0) = (r2v15 kotlin.jvm.internal.c0), (r2v19 kotlin.jvm.internal.c0) binds: [B:77:0x022b, B:82:0x0242] A[DONT_GENERATE, DONT_INLINE]
      0x024b: PHI (r5v10 df.z0) = (r5v8 df.z0), (r5v12 df.z0) binds: [B:77:0x022b, B:82:0x0242] A[DONT_GENERATE, DONT_INLINE]
      0x024b: PHI (r17v5 boolean) = (r17v3 boolean), (r17v7 boolean) binds: [B:77:0x022b, B:82:0x0242] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x024f A[Catch: all -> 0x00a6, Exception -> 0x0246, TryCatch #4 {all -> 0x00a6, blocks: (B:25:0x0095, B:32:0x00d6, B:35:0x011e, B:38:0x0144, B:41:0x0159, B:46:0x016d, B:96:0x0279, B:102:0x0289, B:106:0x02a4, B:49:0x0181, B:91:0x0260, B:93:0x0268, B:52:0x0193, B:81:0x023c, B:88:0x024f, B:78:0x022d), top: B:241:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x025e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0260 A[Catch: all -> 0x00a6, Exception -> 0x0246, PHI: r2 r5 r6 r12 r17
      0x0260: PHI (r2v23 kotlin.jvm.internal.c0) = (r2v18 kotlin.jvm.internal.c0), (r2v25 kotlin.jvm.internal.c0) binds: [B:89:0x025c, B:50:0x0184] A[DONT_GENERATE, DONT_INLINE]
      0x0260: PHI (r5v15 df.z0) = (r5v11 df.z0), (r5v17 df.z0) binds: [B:89:0x025c, B:50:0x0184] A[DONT_GENERATE, DONT_INLINE]
      0x0260: PHI (r6v16 ??) = (r6v60 ??), (r6v18 ??) binds: [B:89:0x025c, B:50:0x0184] A[DONT_GENERATE, DONT_INLINE]
      0x0260: PHI (r12v4 java.lang.Object) = (r12v3 java.lang.Object), (r12v10 java.lang.Object) binds: [B:89:0x025c, B:50:0x0184] A[DONT_GENERATE, DONT_INLINE]
      0x0260: PHI (r17v9 boolean) = (r17v6 boolean), (r17v10 boolean) binds: [B:89:0x025c, B:50:0x0184] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x00a6, blocks: (B:25:0x0095, B:32:0x00d6, B:35:0x011e, B:38:0x0144, B:41:0x0159, B:46:0x016d, B:96:0x0279, B:102:0x0289, B:106:0x02a4, B:49:0x0181, B:91:0x0260, B:93:0x0268, B:52:0x0193, B:81:0x023c, B:88:0x024f, B:78:0x022d), top: B:241:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0268 A[Catch: all -> 0x00a6, Exception -> 0x0246, TryCatch #4 {all -> 0x00a6, blocks: (B:25:0x0095, B:32:0x00d6, B:35:0x011e, B:38:0x0144, B:41:0x0159, B:46:0x016d, B:96:0x0279, B:102:0x0289, B:106:0x02a4, B:49:0x0181, B:91:0x0260, B:93:0x0268, B:52:0x0193, B:81:0x023c, B:88:0x024f, B:78:0x022d), top: B:241:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0277  */
    /* JADX WARN: Code duplicated, block: B:96:0x0279 A[Catch: all -> 0x00a6, Exception -> 0x0246, PHI: r2 r5 r6 r12 r17
      0x0279: PHI (r2v31 kotlin.jvm.internal.c0) = (r2v23 kotlin.jvm.internal.c0), (r2v33 kotlin.jvm.internal.c0) binds: [B:94:0x0275, B:47:0x0170] A[DONT_GENERATE, DONT_INLINE]
      0x0279: PHI (r5v21 df.z0) = (r5v15 df.z0), (r5v23 df.z0) binds: [B:94:0x0275, B:47:0x0170] A[DONT_GENERATE, DONT_INLINE]
      0x0279: PHI (r6v21 ??) = (r6v57 ??), (r6v23 ??) binds: [B:94:0x0275, B:47:0x0170] A[DONT_GENERATE, DONT_INLINE]
      0x0279: PHI (r12v13 java.lang.Object) = (r12v8 java.lang.Object), (r12v18 java.lang.Object) binds: [B:94:0x0275, B:47:0x0170] A[DONT_GENERATE, DONT_INLINE]
      0x0279: PHI (r17v13 boolean) = (r17v9 boolean), (r17v14 boolean) binds: [B:94:0x0275, B:47:0x0170] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x00a6, blocks: (B:25:0x0095, B:32:0x00d6, B:35:0x011e, B:38:0x0144, B:41:0x0159, B:46:0x016d, B:96:0x0279, B:102:0x0289, B:106:0x02a4, B:49:0x0181, B:91:0x0260, B:93:0x0268, B:52:0x0193, B:81:0x023c, B:88:0x024f, B:78:0x022d), top: B:241:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0281  */
    /* JADX WARN: Code duplicated, block: B:99:0x0283 A[PHI: r2 r5 r6 r17
      0x0283: PHI (r2v26 kotlin.jvm.internal.c0) = (r2v18 kotlin.jvm.internal.c0), (r2v23 kotlin.jvm.internal.c0), (r2v31 kotlin.jvm.internal.c0) binds: [B:87:0x024d, B:92:0x0266, B:97:0x027f] A[DONT_GENERATE, DONT_INLINE]
      0x0283: PHI (r5v18 df.z0) = (r5v11 df.z0), (r5v15 df.z0), (r5v21 df.z0) binds: [B:87:0x024d, B:92:0x0266, B:97:0x027f] A[DONT_GENERATE, DONT_INLINE]
      0x0283: PHI (r6v19 ??) = (r6v9 ??), (r6v16 ??), (r6v21 ??) binds: [B:87:0x024d, B:92:0x0266, B:97:0x027f] A[DONT_GENERATE, DONT_INLINE]
      0x0283: PHI (r17v11 boolean) = (r17v6 boolean), (r17v9 boolean), (r17v13 boolean) binds: [B:87:0x024d, B:92:0x0266, B:97:0x027f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x05a5, code lost:
    
        if (r4.emit("[Plugin network] Relay prepared before server startup.", r27) == r11) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0607, code lost:
    
        if (ug.e0.P(r1, r12, r27) == r11) goto L233;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x00a8: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:169), block:B:28:0x00a7 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x007a: MOVE (r16 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:123), block:B:23:0x007a */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x015f: MOVE (r16 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:352), block:B:44:0x015f */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00ad: MOVE (r16 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:174), block:B:30:0x00ad */
    /* JADX WARN: Type inference failed for: r0v67, types: [int] */
    /* JADX WARN: Type inference failed for: r0v76, types: [int] */
    /* JADX WARN: Type inference failed for: r0v79, types: [int] */
    /* JADX WARN: Type inference failed for: r12v19, types: [int] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v18, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v46, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24, types: [int] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v42, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.h4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
