package gf;

import android.content.Context;
import cf.kj;
import cf.kk;
import cf.n5;
import cf.qk;
import cf.rk;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerProcess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v0 extends cg.i implements kg.e {
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ z E;
    public final /* synthetic */ xe.g F;
    public final /* synthetic */ bf.t2 G;
    public final /* synthetic */ hf.d H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f22806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xe.g f22807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xe.g f22808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public xe.g f22809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22811f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(z zVar, xe.g gVar, bf.t2 t2Var, hf.d dVar, ag.c cVar) {
        super(2, cVar);
        this.E = zVar;
        this.F = gVar;
        this.G = t2Var;
        this.H = dVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        v0 v0Var = new v0(this.E, this.F, this.G, this.H, cVar);
        v0Var.D = obj;
        return v0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((v0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0247  */
    /* JADX WARN: Code duplicated, block: B:105:0x024f A[Catch: all -> 0x0252, TryCatch #3 {all -> 0x0252, blocks: (B:103:0x0249, B:105:0x024f, B:109:0x0256, B:112:0x0260, B:114:0x0264, B:116:0x0268, B:118:0x0270, B:120:0x027c, B:122:0x028f, B:124:0x0293, B:127:0x029d, B:129:0x02a1, B:131:0x02a5, B:133:0x02ad, B:135:0x02b9, B:93:0x021d, B:96:0x0238, B:141:0x02d7, B:148:0x02ef, B:151:0x02f4, B:147:0x02ea, B:155:0x02fa, B:156:0x0303, B:157:0x0304, B:164:0x031c, B:167:0x0321, B:163:0x0317, B:171:0x0327, B:172:0x0330, B:173:0x0331, B:180:0x0349, B:183:0x034e, B:179:0x0344, B:187:0x0354, B:188:0x035d, B:189:0x035e, B:196:0x0376, B:199:0x037b, B:195:0x0371, B:203:0x0381, B:204:0x038a, B:192:0x036a, B:176:0x033d, B:160:0x0310, B:144:0x02e3), top: B:235:0x0016, inners: #0, #4, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0255  */
    /* JADX WARN: Code duplicated, block: B:111:0x025e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0260 A[Catch: all -> 0x0252, TryCatch #3 {all -> 0x0252, blocks: (B:103:0x0249, B:105:0x024f, B:109:0x0256, B:112:0x0260, B:114:0x0264, B:116:0x0268, B:118:0x0270, B:120:0x027c, B:122:0x028f, B:124:0x0293, B:127:0x029d, B:129:0x02a1, B:131:0x02a5, B:133:0x02ad, B:135:0x02b9, B:93:0x021d, B:96:0x0238, B:141:0x02d7, B:148:0x02ef, B:151:0x02f4, B:147:0x02ea, B:155:0x02fa, B:156:0x0303, B:157:0x0304, B:164:0x031c, B:167:0x0321, B:163:0x0317, B:171:0x0327, B:172:0x0330, B:173:0x0331, B:180:0x0349, B:183:0x034e, B:179:0x0344, B:187:0x0354, B:188:0x035d, B:189:0x035e, B:196:0x0376, B:199:0x037b, B:195:0x0371, B:203:0x0381, B:204:0x038a, B:192:0x036a, B:176:0x033d, B:160:0x0310, B:144:0x02e3), top: B:235:0x0016, inners: #0, #4, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0267  */
    /* JADX WARN: Code duplicated, block: B:118:0x0270 A[Catch: all -> 0x0252, TryCatch #3 {all -> 0x0252, blocks: (B:103:0x0249, B:105:0x024f, B:109:0x0256, B:112:0x0260, B:114:0x0264, B:116:0x0268, B:118:0x0270, B:120:0x027c, B:122:0x028f, B:124:0x0293, B:127:0x029d, B:129:0x02a1, B:131:0x02a5, B:133:0x02ad, B:135:0x02b9, B:93:0x021d, B:96:0x0238, B:141:0x02d7, B:148:0x02ef, B:151:0x02f4, B:147:0x02ea, B:155:0x02fa, B:156:0x0303, B:157:0x0304, B:164:0x031c, B:167:0x0321, B:163:0x0317, B:171:0x0327, B:172:0x0330, B:173:0x0331, B:180:0x0349, B:183:0x034e, B:179:0x0344, B:187:0x0354, B:188:0x035d, B:189:0x035e, B:196:0x0376, B:199:0x037b, B:195:0x0371, B:203:0x0381, B:204:0x038a, B:192:0x036a, B:176:0x033d, B:160:0x0310, B:144:0x02e3), top: B:235:0x0016, inners: #0, #4, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x028f A[Catch: all -> 0x0252, TryCatch #3 {all -> 0x0252, blocks: (B:103:0x0249, B:105:0x024f, B:109:0x0256, B:112:0x0260, B:114:0x0264, B:116:0x0268, B:118:0x0270, B:120:0x027c, B:122:0x028f, B:124:0x0293, B:127:0x029d, B:129:0x02a1, B:131:0x02a5, B:133:0x02ad, B:135:0x02b9, B:93:0x021d, B:96:0x0238, B:141:0x02d7, B:148:0x02ef, B:151:0x02f4, B:147:0x02ea, B:155:0x02fa, B:156:0x0303, B:157:0x0304, B:164:0x031c, B:167:0x0321, B:163:0x0317, B:171:0x0327, B:172:0x0330, B:173:0x0331, B:180:0x0349, B:183:0x034e, B:179:0x0344, B:187:0x0354, B:188:0x035d, B:189:0x035e, B:196:0x0376, B:199:0x037b, B:195:0x0371, B:203:0x0381, B:204:0x038a, B:192:0x036a, B:176:0x033d, B:160:0x0310, B:144:0x02e3), top: B:235:0x0016, inners: #0, #4, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0292  */
    /* JADX WARN: Code duplicated, block: B:126:0x029b  */
    /* JADX WARN: Code duplicated, block: B:127:0x029d A[Catch: all -> 0x0252, TryCatch #3 {all -> 0x0252, blocks: (B:103:0x0249, B:105:0x024f, B:109:0x0256, B:112:0x0260, B:114:0x0264, B:116:0x0268, B:118:0x0270, B:120:0x027c, B:122:0x028f, B:124:0x0293, B:127:0x029d, B:129:0x02a1, B:131:0x02a5, B:133:0x02ad, B:135:0x02b9, B:93:0x021d, B:96:0x0238, B:141:0x02d7, B:148:0x02ef, B:151:0x02f4, B:147:0x02ea, B:155:0x02fa, B:156:0x0303, B:157:0x0304, B:164:0x031c, B:167:0x0321, B:163:0x0317, B:171:0x0327, B:172:0x0330, B:173:0x0331, B:180:0x0349, B:183:0x034e, B:179:0x0344, B:187:0x0354, B:188:0x035d, B:189:0x035e, B:196:0x0376, B:199:0x037b, B:195:0x0371, B:203:0x0381, B:204:0x038a, B:192:0x036a, B:176:0x033d, B:160:0x0310, B:144:0x02e3), top: B:235:0x0016, inners: #0, #4, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ad A[Catch: all -> 0x0252, TryCatch #3 {all -> 0x0252, blocks: (B:103:0x0249, B:105:0x024f, B:109:0x0256, B:112:0x0260, B:114:0x0264, B:116:0x0268, B:118:0x0270, B:120:0x027c, B:122:0x028f, B:124:0x0293, B:127:0x029d, B:129:0x02a1, B:131:0x02a5, B:133:0x02ad, B:135:0x02b9, B:93:0x021d, B:96:0x0238, B:141:0x02d7, B:148:0x02ef, B:151:0x02f4, B:147:0x02ea, B:155:0x02fa, B:156:0x0303, B:157:0x0304, B:164:0x031c, B:167:0x0321, B:163:0x0317, B:171:0x0327, B:172:0x0330, B:173:0x0331, B:180:0x0349, B:183:0x034e, B:179:0x0344, B:187:0x0354, B:188:0x035d, B:189:0x035e, B:196:0x0376, B:199:0x037b, B:195:0x0371, B:203:0x0381, B:204:0x038a, B:192:0x036a, B:176:0x033d, B:160:0x0310, B:144:0x02e3), top: B:235:0x0016, inners: #0, #4, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0395  */
    /* JADX WARN: Code duplicated, block: B:211:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:213:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:215:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:223:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:227:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:228:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x014a A[Catch: all -> 0x014d, TryCatch #9 {all -> 0x014d, blocks: (B:65:0x018f, B:47:0x0141, B:50:0x014a, B:55:0x0154, B:58:0x015e, B:60:0x0162, B:62:0x016a, B:30:0x00aa, B:32:0x00bc, B:34:0x00d4, B:38:0x00dc, B:40:0x0120, B:43:0x012d), top: B:246:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:57:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x015e A[Catch: all -> 0x014d, TryCatch #9 {all -> 0x014d, blocks: (B:65:0x018f, B:47:0x0141, B:50:0x014a, B:55:0x0154, B:58:0x015e, B:60:0x0162, B:62:0x016a, B:30:0x00aa, B:32:0x00bc, B:34:0x00d4, B:38:0x00dc, B:40:0x0120, B:43:0x012d), top: B:246:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0161  */
    /* JADX WARN: Code duplicated, block: B:62:0x016a A[Catch: all -> 0x014d, TryCatch #9 {all -> 0x014d, blocks: (B:65:0x018f, B:47:0x0141, B:50:0x014a, B:55:0x0154, B:58:0x015e, B:60:0x0162, B:62:0x016a, B:30:0x00aa, B:32:0x00bc, B:34:0x00d4, B:38:0x00dc, B:40:0x0120, B:43:0x012d), top: B:246:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:64:0x018d  */
    /* JADX WARN: Code duplicated, block: B:65:0x018f A[Catch: all -> 0x014d, PHI: r5 r7 r9 r12 r13
      0x018f: PHI (r5v7 boolean) = (r5v6 boolean), (r5v6 boolean), (r5v6 boolean), (r5v19 boolean) binds: [B:48:0x0146, B:63:0x018b, B:61:0x0168, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x018f: PHI (r7v11 int) = (r7v10 int), (r7v10 int), (r7v10 int), (r7v15 int) binds: [B:48:0x0146, B:63:0x018b, B:61:0x0168, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x018f: PHI (r9v4 xe.g) = (r9v3 xe.g), (r9v3 xe.g), (r9v3 xe.g), (r9v6 xe.g) binds: [B:48:0x0146, B:63:0x018b, B:61:0x0168, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x018f: PHI (r12v5 'edited' xe.g) = (r12v4 'edited' xe.g), (r12v4 'edited' xe.g), (r12v4 'edited' xe.g), (r12v18 'edited' xe.g) binds: [B:48:0x0146, B:63:0x018b, B:61:0x0168, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x018f: PHI (r13v5 gf.z) = (r13v4 gf.z), (r13v4 gf.z), (r13v4 gf.z), (r13v12 gf.z) binds: [B:48:0x0146, B:63:0x018b, B:61:0x0168, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #9 {all -> 0x014d, blocks: (B:65:0x018f, B:47:0x0141, B:50:0x014a, B:55:0x0154, B:58:0x015e, B:60:0x0162, B:62:0x016a, B:30:0x00aa, B:32:0x00bc, B:34:0x00d4, B:38:0x00dc, B:40:0x0120, B:43:0x012d), top: B:246:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:67:0x019c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x019e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0241  */
    /* JADX WARN: Code duplicated, block: B:99:0x0242  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        vf.r rVar;
        Object objI;
        bf.t2 t2Var;
        hf.d dVar;
        Throwable thB;
        String message;
        Context context;
        Object objI2;
        String str;
        Object objK;
        z zVar;
        xe.g gVar;
        int i4;
        boolean zBooleanValue;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        Object objM;
        int i10;
        xe.g edited;
        z zVar2;
        xe.g gVar2;
        String str2;
        bh.d dVar2;
        af.w wVar;
        String str3;
        xe.g gVar3;
        xe.g gVarA;
        Object objP;
        xe.g gVar4;
        xe.g gVar5;
        ServerProcess serverProcessB;
        Object obj2;
        Object obj3;
        Object obj4;
        xe.g gVar6;
        Object obj5;
        xe.g gVar7;
        vf.r rVar2 = vf.r.f34459a;
        bg.a aVar = bg.a.f2840a;
        int i11 = this.C;
        Object obj6 = null;
        try {
            try {
                try {
                    if (i11 == 0) {
                        n5.y(obj);
                        z zVar3 = this.E;
                        xe.g gVar8 = this.F;
                        ve.d0 d0Var = zVar3.f22873i;
                        this.D = null;
                        this.f22806a = zVar3;
                        this.f22807b = gVar8;
                        this.f22808c = null;
                        this.f22810e = 0;
                        this.C = 1;
                        objK = d0Var.k();
                        if (objK != aVar) {
                            zVar = zVar3;
                            gVar = gVar8;
                            i4 = 0;
                        }
                        return aVar;
                    }
                    if (i11 == 1) {
                        int i12 = this.f22810e;
                        xe.g gVar9 = this.f22807b;
                        z zVar4 = (z) this.f22806a;
                        n5.y(obj);
                        zVar = zVar4;
                        gVar = gVar9;
                        i4 = i12;
                        objK = obj;
                    } else {
                        if (i11 == 2) {
                            zBooleanValue = this.f22811f;
                            int i13 = this.f22810e;
                            edited = this.f22807b;
                            zVar2 = (z) this.f22806a;
                            n5.y(obj);
                            objM = obj;
                            i10 = i13;
                            gVar2 = (xe.g) objM;
                            if (edited.E == null) {
                                qk qkVar = zVar2.f22867c;
                                xe.f fVar = xe.f.f35949a;
                                kotlin.jvm.internal.m.f(edited, "edited");
                                int i14 = edited.f35962i;
                                if (zBooleanValue) {
                                    rVar = rVar2;
                                    gVar3 = edited;
                                    gVarA = gVar3;
                                    xe.g gVarG = z.g(zVar2, gVarA, true);
                                    this.D = null;
                                    this.f22806a = gVar3;
                                    this.f22807b = null;
                                    this.f22808c = gVar2;
                                    this.f22809d = null;
                                    this.f22810e = i10;
                                    this.f22811f = zBooleanValue;
                                    this.C = 4;
                                    qkVar.getClass();
                                    bh.e eVar = ug.p0.f33590a;
                                    obj6 = null;
                                    objP = ug.e0.P(bh.d.f2868b, new kk(qkVar, gVarG, null), this);
                                    if (objP != aVar) {
                                        objP = rVar;
                                    }
                                    if (objP != aVar) {
                                        gVar4 = gVar3;
                                        gVar5 = gVar2;
                                    }
                                } else {
                                    rVar = rVar2;
                                    gVar3 = edited;
                                    gVarA = gVar3;
                                    xe.g gVarG2 = z.g(zVar2, gVarA, true);
                                    this.D = null;
                                    this.f22806a = gVar3;
                                    this.f22807b = null;
                                    this.f22808c = gVar2;
                                    this.f22809d = null;
                                    this.f22810e = i10;
                                    this.f22811f = zBooleanValue;
                                    this.C = 4;
                                    qkVar.getClass();
                                    bh.e eVar2 = ug.p0.f33590a;
                                    obj6 = null;
                                    objP = ug.e0.P(bh.d.f2868b, new kk(qkVar, gVarG2, null), this);
                                    if (objP != aVar) {
                                        objP = rVar;
                                    }
                                    if (objP != aVar) {
                                        gVar4 = gVar3;
                                        gVar5 = gVar2;
                                    }
                                }
                                t2Var = this.G;
                                if (!(objI instanceof vf.h)) {
                                    t2Var.invoke();
                                }
                                dVar = this.H;
                                thB = vf.i.b(objI);
                                if (thB != null) {
                                    message = thB.getMessage();
                                    if (message == null) {
                                        context = qf.c.f30553c;
                                        if (context != null) {
                                            try {
                                                objI2 = context.getString(R.string.t_f832afe092);
                                            } catch (Throwable th2) {
                                                objI2 = n5.i(th2);
                                            }
                                            if (!(objI2 instanceof vf.h)) {
                                                obj6 = objI2;
                                            }
                                            str = (String) obj6;
                                            if (str == null) {
                                                message = "Settings could not be saved.";
                                            } else {
                                                message = str;
                                            }
                                        } else {
                                            message = "Settings could not be saved.";
                                        }
                                    }
                                    dVar.invoke(message);
                                }
                                return rVar;
                            }
                            if (gVar2 != null) {
                                str2 = gVar2.f35964l;
                            } else {
                                str2 = null;
                            }
                            if (kotlin.jvm.internal.m.a(str2, edited.f35964l)) {
                                if (gVar2 != null) {
                                    str3 = gVar2.f35963k;
                                } else {
                                    str3 = null;
                                }
                                if (!kotlin.jvm.internal.m.a(str3, edited.f35963k)) {
                                    qk qkVar2 = zVar2.f22867c;
                                    xe.f fVar2 = xe.f.f35949a;
                                    kotlin.jvm.internal.m.f(edited, "edited");
                                    int i15 = edited.f35962i;
                                    if (zBooleanValue) {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG3 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar2.getClass();
                                        bh.e eVar3 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar2, gVarG3, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                        }
                                    } else {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG4 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar2.getClass();
                                        bh.e eVar4 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar2, gVarG4, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                        }
                                    }
                                    t2Var = this.G;
                                    if (!(objI instanceof vf.h)) {
                                        t2Var.invoke();
                                    }
                                    dVar = this.H;
                                    thB = vf.i.b(objI);
                                    if (thB != null) {
                                        message = thB.getMessage();
                                        if (message == null) {
                                            context = qf.c.f30553c;
                                            if (context != null) {
                                                objI2 = context.getString(R.string.t_f832afe092);
                                                if (!(objI2 instanceof vf.h)) {
                                                    obj6 = objI2;
                                                }
                                                str = (String) obj6;
                                                if (str == null) {
                                                    message = "Settings could not be saved.";
                                                } else {
                                                    message = str;
                                                }
                                            } else {
                                                message = "Settings could not be saved.";
                                            }
                                        }
                                        dVar.invoke(message);
                                    }
                                    return rVar;
                                }
                                bh.e eVar5 = ug.p0.f33590a;
                                dVar2 = bh.d.f2868b;
                                wVar = new af.w(zVar2, edited, (ag.c) null, 14);
                                this.D = null;
                                this.f22806a = zVar2;
                                this.f22807b = edited;
                                this.f22808c = null;
                                this.f22809d = gVar2;
                                this.f22810e = i10;
                                this.f22811f = zBooleanValue;
                                this.C = 3;
                                if (ug.e0.P(dVar2, wVar, this) == aVar) {
                                    qk qkVar3 = zVar2.f22867c;
                                    xe.f fVar3 = xe.f.f35949a;
                                    kotlin.jvm.internal.m.f(edited, "edited");
                                    int i16 = edited.f35962i;
                                    if (zBooleanValue) {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG5 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar3.getClass();
                                        bh.e eVar6 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar3, gVarG5, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                        }
                                    } else {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG6 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar3.getClass();
                                        bh.e eVar7 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar3, gVarG6, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                        }
                                    }
                                    t2Var = this.G;
                                    if (!(objI instanceof vf.h)) {
                                        t2Var.invoke();
                                    }
                                    dVar = this.H;
                                    thB = vf.i.b(objI);
                                    if (thB != null) {
                                        message = thB.getMessage();
                                        if (message == null) {
                                            context = qf.c.f30553c;
                                            if (context != null) {
                                                objI2 = context.getString(R.string.t_f832afe092);
                                                if (!(objI2 instanceof vf.h)) {
                                                    obj6 = objI2;
                                                }
                                                str = (String) obj6;
                                                if (str == null) {
                                                    message = "Settings could not be saved.";
                                                } else {
                                                    message = str;
                                                }
                                            } else {
                                                message = "Settings could not be saved.";
                                            }
                                        }
                                        dVar.invoke(message);
                                    }
                                    return rVar;
                                }
                            } else {
                                bh.e eVar8 = ug.p0.f33590a;
                                dVar2 = bh.d.f2868b;
                                wVar = new af.w(zVar2, edited, (ag.c) null, 14);
                                this.D = null;
                                this.f22806a = zVar2;
                                this.f22807b = edited;
                                this.f22808c = null;
                                this.f22809d = gVar2;
                                this.f22810e = i10;
                                this.f22811f = zBooleanValue;
                                this.C = 3;
                                if (ug.e0.P(dVar2, wVar, this) == aVar) {
                                    qk qkVar4 = zVar2.f22867c;
                                    xe.f fVar4 = xe.f.f35949a;
                                    kotlin.jvm.internal.m.f(edited, "edited");
                                    int i17 = edited.f35962i;
                                    if (zBooleanValue) {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG7 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar4.getClass();
                                        bh.e eVar9 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar4, gVarG7, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                        }
                                    } else {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG8 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar4.getClass();
                                        bh.e eVar10 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar4, gVarG8, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                        }
                                    }
                                    t2Var = this.G;
                                    if (!(objI instanceof vf.h)) {
                                        t2Var.invoke();
                                    }
                                    dVar = this.H;
                                    thB = vf.i.b(objI);
                                    if (thB != null) {
                                        message = thB.getMessage();
                                        if (message == null) {
                                            context = qf.c.f30553c;
                                            if (context != null) {
                                                objI2 = context.getString(R.string.t_f832afe092);
                                                if (!(objI2 instanceof vf.h)) {
                                                    obj6 = objI2;
                                                }
                                                str = (String) obj6;
                                                if (str == null) {
                                                    message = "Settings could not be saved.";
                                                } else {
                                                    message = str;
                                                }
                                            } else {
                                                message = "Settings could not be saved.";
                                            }
                                        }
                                        dVar.invoke(message);
                                    }
                                    return rVar;
                                }
                            }
                            return aVar;
                        }
                        if (i11 == 3) {
                            zBooleanValue = this.f22811f;
                            i10 = this.f22810e;
                            gVar2 = this.f22809d;
                            edited = this.f22807b;
                            zVar2 = (z) this.f22806a;
                            n5.y(obj);
                            qk qkVar5 = zVar2.f22867c;
                            xe.f fVar5 = xe.f.f35949a;
                            kotlin.jvm.internal.m.f(edited, "edited");
                            int i18 = edited.f35962i;
                            if (zBooleanValue || gVar2 == null) {
                                rVar = rVar2;
                                gVar3 = edited;
                                gVarA = gVar3;
                            } else {
                                try {
                                    xe.g gVarC = fVar5.c(gVar2, false, true);
                                    int i19 = edited.f35961h;
                                    boolean z2 = i19 == gVarC.f35961h;
                                    int i20 = edited.j;
                                    rVar = rVar2;
                                    try {
                                        if (i20 == gVarC.j) {
                                            i20 = gVar2.j;
                                        }
                                        int i21 = i20;
                                        if (z2) {
                                            i19 = gVar2.f35961h;
                                        }
                                        int i22 = i19;
                                        if (z2 && i18 == gVarC.f35962i) {
                                            i18 = gVar2.f35962i;
                                        }
                                        xe.g gVar10 = edited;
                                        gVarA = xe.g.a(gVar10, null, 0L, 0L, null, 0, i22, i18, i21, null, null, null, false, false, null, gVar2.f35969q, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -66433, 63);
                                        gVar3 = gVar10;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj6 = null;
                                        objI = n5.i(th);
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    rVar = rVar2;
                                    obj6 = null;
                                    objI = n5.i(th);
                                }
                            }
                            xe.g gVarG9 = z.g(zVar2, gVarA, true);
                            this.D = null;
                            this.f22806a = gVar3;
                            this.f22807b = null;
                            this.f22808c = gVar2;
                            this.f22809d = null;
                            this.f22810e = i10;
                            this.f22811f = zBooleanValue;
                            this.C = 4;
                            qkVar5.getClass();
                            bh.e eVar11 = ug.p0.f33590a;
                            obj6 = null;
                            objP = ug.e0.P(bh.d.f2868b, new kk(qkVar5, gVarG9, null), this);
                            if (objP != aVar) {
                                objP = rVar;
                            }
                            if (objP != aVar) {
                                gVar4 = gVar3;
                                gVar5 = gVar2;
                            }
                            return aVar;
                        }
                        if (i11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        gVar5 = this.f22808c;
                        gVar4 = (xe.g) this.f22806a;
                        n5.y(obj);
                        rVar = rVar2;
                    }
                    serverProcessB = rk.b();
                    if (gVar5 != null) {
                        obj2 = gVar5.f35964l;
                    } else {
                        obj2 = obj6;
                    }
                    if (!kotlin.jvm.internal.m.a(obj2, gVar4.f35964l)) {
                        if (serverProcessB != null || (gVar7 = serverProcessB.f18728a) == null) {
                            obj5 = obj6;
                        } else {
                            obj5 = gVar7.f35954a;
                        }
                        if (kotlin.jvm.internal.m.a(obj5, gVar4.f35954a) && serverProcessB.W.f36175a.getValue() == xe.i.f35982c) {
                            serverProcessB.C0("difficulty " + gVar4.f35964l);
                        }
                    }
                    if (gVar5 != null) {
                        obj3 = gVar5.f35963k;
                    } else {
                        obj3 = obj6;
                    }
                    if (!kotlin.jvm.internal.m.a(obj3, gVar4.f35963k)) {
                        if (serverProcessB != null || (gVar6 = serverProcessB.f18728a) == null) {
                            obj4 = obj6;
                        } else {
                            obj4 = gVar6.f35954a;
                        }
                        if (kotlin.jvm.internal.m.a(obj4, gVar4.f35954a) && serverProcessB.W.f36175a.getValue() == xe.i.f35982c) {
                            serverProcessB.C0("defaultgamemode " + gVar4.f35963k);
                        }
                    }
                    objI = rVar;
                    t2Var = this.G;
                    if (!(objI instanceof vf.h)) {
                        t2Var.invoke();
                    }
                    dVar = this.H;
                    thB = vf.i.b(objI);
                    if (thB != null) {
                        message = thB.getMessage();
                        if (message == null) {
                            context = qf.c.f30553c;
                            if (context != null) {
                                objI2 = context.getString(R.string.t_f832afe092);
                                if (!(objI2 instanceof vf.h)) {
                                    obj6 = objI2;
                                }
                                str = (String) obj6;
                                if (str == null) {
                                    message = "Settings could not be saved.";
                                } else {
                                    message = str;
                                }
                            } else {
                                message = "Settings could not be saved.";
                            }
                        }
                        dVar.invoke(message);
                    }
                    return rVar;
                    if (!wf.l.W(new String[]{"peaceful", "easy", "normal", "hard"}).contains(gVar.f35964l)) {
                        rVar = rVar2;
                        obj6 = null;
                        String str4 = "Invalid difficulty.";
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI3 = context2.getString(R.string.t_381a623e68);
                            } catch (Throwable th5) {
                                objI3 = n5.i(th5);
                            }
                            Object obj7 = objI3;
                            if (obj7 instanceof vf.h) {
                                obj7 = null;
                            }
                            String str5 = (String) obj7;
                            if (str5 != null) {
                                str4 = str5;
                            }
                        }
                        throw new IllegalArgumentException(str4.toString());
                    }
                    if (!wf.l.W(new String[]{"survival", "creative", "adventure", "spectator"}).contains(gVar.f35963k)) {
                        rVar = rVar2;
                        obj6 = null;
                        String str6 = "Invalid gamemode.";
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI4 = context3.getString(R.string.t_1e05bfddc1);
                            } catch (Throwable th6) {
                                objI4 = n5.i(th6);
                            }
                            Object obj8 = objI4;
                            if (obj8 instanceof vf.h) {
                                obj8 = null;
                            }
                            String str7 = (String) obj8;
                            if (str7 != null) {
                                str6 = str7;
                            }
                        }
                        throw new IllegalArgumentException(str6.toString());
                    }
                    int i23 = gVar.f35959f;
                    if (1 > i23 || i23 >= 65536) {
                        rVar = rVar2;
                        obj6 = null;
                        String str8 = "Port must be between 1 and 65535.";
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI5 = context4.getString(R.string.t_4ad2883247);
                            } catch (Throwable th7) {
                                objI5 = n5.i(th7);
                            }
                            Object obj9 = objI5;
                            if (obj9 instanceof vf.h) {
                                obj9 = null;
                            }
                            String str9 = (String) obj9;
                            if (str9 != null) {
                                str8 = str9;
                            }
                        }
                        throw new IllegalArgumentException(str8.toString());
                    }
                    if (!wf.l.W(new Integer[]{new Integer(0), new Integer(1), new Integer(2), new Integer(6), new Integer(12), new Integer(24)}).contains(new Integer(gVar.f35970r))) {
                        rVar = rVar2;
                        obj6 = null;
                        String str10 = "Invalid backup interval.";
                        Context context5 = qf.c.f30553c;
                        if (context5 != null) {
                            try {
                                objI6 = context5.getString(R.string.t_51952d9477);
                            } catch (Throwable th8) {
                                objI6 = n5.i(th8);
                            }
                            Object obj10 = objI6;
                            if (obj10 instanceof vf.h) {
                                obj10 = null;
                            }
                            String str11 = (String) obj10;
                            if (str11 != null) {
                                str10 = str11;
                            }
                        }
                        throw new IllegalArgumentException(str10.toString());
                    }
                    kj kjVar = zVar.f22865a;
                    String str12 = gVar.f35954a;
                    try {
                        this.D = null;
                        this.f22806a = zVar;
                        this.f22807b = gVar;
                        this.f22808c = null;
                        this.f22810e = i4;
                        this.f22811f = zBooleanValue;
                        this.C = 2;
                        objM = kjVar.f4173a.m(str12, this);
                        if (objM != aVar) {
                            i10 = i4;
                            edited = gVar;
                            zVar2 = zVar;
                            gVar2 = (xe.g) objM;
                            if (edited.E == null) {
                                qk qkVar6 = zVar2.f22867c;
                                xe.f fVar6 = xe.f.f35949a;
                                kotlin.jvm.internal.m.f(edited, "edited");
                                int i110 = edited.f35962i;
                                if (zBooleanValue) {
                                    rVar = rVar2;
                                    gVar3 = edited;
                                    gVarA = gVar3;
                                    xe.g gVarG10 = z.g(zVar2, gVarA, true);
                                    this.D = null;
                                    this.f22806a = gVar3;
                                    this.f22807b = null;
                                    this.f22808c = gVar2;
                                    this.f22809d = null;
                                    this.f22810e = i10;
                                    this.f22811f = zBooleanValue;
                                    this.C = 4;
                                    qkVar6.getClass();
                                    bh.e eVar12 = ug.p0.f33590a;
                                    obj6 = null;
                                    objP = ug.e0.P(bh.d.f2868b, new kk(qkVar6, gVarG10, null), this);
                                    if (objP != aVar) {
                                        objP = rVar;
                                    }
                                    if (objP != aVar) {
                                        gVar4 = gVar3;
                                        gVar5 = gVar2;
                                        serverProcessB = rk.b();
                                        if (gVar5 != null) {
                                            obj2 = gVar5.f35964l;
                                        } else {
                                            obj2 = obj6;
                                        }
                                        if (!kotlin.jvm.internal.m.a(obj2, gVar4.f35964l)) {
                                            if (serverProcessB != null) {
                                                obj5 = obj6;
                                            } else {
                                                obj5 = obj6;
                                            }
                                            if (kotlin.jvm.internal.m.a(obj5, gVar4.f35954a)) {
                                                serverProcessB.C0("difficulty " + gVar4.f35964l);
                                            }
                                        }
                                        if (gVar5 != null) {
                                            obj3 = gVar5.f35963k;
                                        } else {
                                            obj3 = obj6;
                                        }
                                        if (!kotlin.jvm.internal.m.a(obj3, gVar4.f35963k)) {
                                            if (serverProcessB != null) {
                                                obj4 = obj6;
                                            } else {
                                                obj4 = obj6;
                                            }
                                            if (kotlin.jvm.internal.m.a(obj4, gVar4.f35954a)) {
                                                serverProcessB.C0("defaultgamemode " + gVar4.f35963k);
                                            }
                                        }
                                        objI = rVar;
                                    }
                                } else {
                                    rVar = rVar2;
                                    gVar3 = edited;
                                    gVarA = gVar3;
                                    xe.g gVarG11 = z.g(zVar2, gVarA, true);
                                    this.D = null;
                                    this.f22806a = gVar3;
                                    this.f22807b = null;
                                    this.f22808c = gVar2;
                                    this.f22809d = null;
                                    this.f22810e = i10;
                                    this.f22811f = zBooleanValue;
                                    this.C = 4;
                                    qkVar6.getClass();
                                    bh.e eVar13 = ug.p0.f33590a;
                                    obj6 = null;
                                    objP = ug.e0.P(bh.d.f2868b, new kk(qkVar6, gVarG11, null), this);
                                    if (objP != aVar) {
                                        objP = rVar;
                                    }
                                    if (objP != aVar) {
                                        gVar4 = gVar3;
                                        gVar5 = gVar2;
                                        serverProcessB = rk.b();
                                        if (gVar5 != null) {
                                            obj2 = gVar5.f35964l;
                                        } else {
                                            obj2 = obj6;
                                        }
                                        if (!kotlin.jvm.internal.m.a(obj2, gVar4.f35964l)) {
                                            if (serverProcessB != null) {
                                                obj5 = obj6;
                                            } else {
                                                obj5 = obj6;
                                            }
                                            if (kotlin.jvm.internal.m.a(obj5, gVar4.f35954a)) {
                                                serverProcessB.C0("difficulty " + gVar4.f35964l);
                                            }
                                        }
                                        if (gVar5 != null) {
                                            obj3 = gVar5.f35963k;
                                        } else {
                                            obj3 = obj6;
                                        }
                                        if (!kotlin.jvm.internal.m.a(obj3, gVar4.f35963k)) {
                                            if (serverProcessB != null) {
                                                obj4 = obj6;
                                            } else {
                                                obj4 = obj6;
                                            }
                                            if (kotlin.jvm.internal.m.a(obj4, gVar4.f35954a)) {
                                                serverProcessB.C0("defaultgamemode " + gVar4.f35963k);
                                            }
                                        }
                                        objI = rVar;
                                    }
                                }
                                t2Var = this.G;
                                if (!(objI instanceof vf.h)) {
                                    t2Var.invoke();
                                }
                                dVar = this.H;
                                thB = vf.i.b(objI);
                                if (thB != null) {
                                    message = thB.getMessage();
                                    if (message == null) {
                                        context = qf.c.f30553c;
                                        if (context != null) {
                                            objI2 = context.getString(R.string.t_f832afe092);
                                            if (!(objI2 instanceof vf.h)) {
                                                obj6 = objI2;
                                            }
                                            str = (String) obj6;
                                            if (str == null) {
                                                message = "Settings could not be saved.";
                                            } else {
                                                message = str;
                                            }
                                        } else {
                                            message = "Settings could not be saved.";
                                        }
                                    }
                                    dVar.invoke(message);
                                }
                                return rVar;
                            }
                            if (gVar2 != null) {
                                str2 = gVar2.f35964l;
                            } else {
                                str2 = null;
                            }
                            if (kotlin.jvm.internal.m.a(str2, edited.f35964l)) {
                                bh.e eVar14 = ug.p0.f33590a;
                                dVar2 = bh.d.f2868b;
                                wVar = new af.w(zVar2, edited, (ag.c) null, 14);
                                this.D = null;
                                this.f22806a = zVar2;
                                this.f22807b = edited;
                                this.f22808c = null;
                                this.f22809d = gVar2;
                                this.f22810e = i10;
                                this.f22811f = zBooleanValue;
                                this.C = 3;
                                if (ug.e0.P(dVar2, wVar, this) == aVar) {
                                    qk qkVar7 = zVar2.f22867c;
                                    xe.f fVar7 = xe.f.f35949a;
                                    kotlin.jvm.internal.m.f(edited, "edited");
                                    int i111 = edited.f35962i;
                                    if (zBooleanValue) {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG12 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar7.getClass();
                                        bh.e eVar15 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar7, gVarG12, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                            serverProcessB = rk.b();
                                            if (gVar5 != null) {
                                                obj2 = gVar5.f35964l;
                                            } else {
                                                obj2 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj2, gVar4.f35964l)) {
                                                if (serverProcessB != null) {
                                                    obj5 = obj6;
                                                } else {
                                                    obj5 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj5, gVar4.f35954a)) {
                                                    serverProcessB.C0("difficulty " + gVar4.f35964l);
                                                }
                                            }
                                            if (gVar5 != null) {
                                                obj3 = gVar5.f35963k;
                                            } else {
                                                obj3 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj3, gVar4.f35963k)) {
                                                if (serverProcessB != null) {
                                                    obj4 = obj6;
                                                } else {
                                                    obj4 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj4, gVar4.f35954a)) {
                                                    serverProcessB.C0("defaultgamemode " + gVar4.f35963k);
                                                }
                                            }
                                            objI = rVar;
                                        }
                                    } else {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG13 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar7.getClass();
                                        bh.e eVar16 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar7, gVarG13, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                            serverProcessB = rk.b();
                                            if (gVar5 != null) {
                                                obj2 = gVar5.f35964l;
                                            } else {
                                                obj2 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj2, gVar4.f35964l)) {
                                                if (serverProcessB != null) {
                                                    obj5 = obj6;
                                                } else {
                                                    obj5 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj5, gVar4.f35954a)) {
                                                    serverProcessB.C0("difficulty " + gVar4.f35964l);
                                                }
                                            }
                                            if (gVar5 != null) {
                                                obj3 = gVar5.f35963k;
                                            } else {
                                                obj3 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj3, gVar4.f35963k)) {
                                                if (serverProcessB != null) {
                                                    obj4 = obj6;
                                                } else {
                                                    obj4 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj4, gVar4.f35954a)) {
                                                    serverProcessB.C0("defaultgamemode " + gVar4.f35963k);
                                                }
                                            }
                                            objI = rVar;
                                        }
                                    }
                                    t2Var = this.G;
                                    if (!(objI instanceof vf.h)) {
                                        t2Var.invoke();
                                    }
                                    dVar = this.H;
                                    thB = vf.i.b(objI);
                                    if (thB != null) {
                                        message = thB.getMessage();
                                        if (message == null) {
                                            context = qf.c.f30553c;
                                            if (context != null) {
                                                objI2 = context.getString(R.string.t_f832afe092);
                                                if (!(objI2 instanceof vf.h)) {
                                                    obj6 = objI2;
                                                }
                                                str = (String) obj6;
                                                if (str == null) {
                                                    message = "Settings could not be saved.";
                                                } else {
                                                    message = str;
                                                }
                                            } else {
                                                message = "Settings could not be saved.";
                                            }
                                        }
                                        dVar.invoke(message);
                                    }
                                    return rVar;
                                }
                            } else {
                                if (gVar2 != null) {
                                    str3 = gVar2.f35963k;
                                } else {
                                    str3 = null;
                                }
                                if (!kotlin.jvm.internal.m.a(str3, edited.f35963k)) {
                                    qk qkVar8 = zVar2.f22867c;
                                    xe.f fVar8 = xe.f.f35949a;
                                    kotlin.jvm.internal.m.f(edited, "edited");
                                    int i112 = edited.f35962i;
                                    if (zBooleanValue) {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG14 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar8.getClass();
                                        bh.e eVar17 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar8, gVarG14, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                            serverProcessB = rk.b();
                                            if (gVar5 != null) {
                                                obj2 = gVar5.f35964l;
                                            } else {
                                                obj2 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj2, gVar4.f35964l)) {
                                                if (serverProcessB != null) {
                                                    obj5 = obj6;
                                                } else {
                                                    obj5 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj5, gVar4.f35954a)) {
                                                    serverProcessB.C0("difficulty " + gVar4.f35964l);
                                                }
                                            }
                                            if (gVar5 != null) {
                                                obj3 = gVar5.f35963k;
                                            } else {
                                                obj3 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj3, gVar4.f35963k)) {
                                                if (serverProcessB != null) {
                                                    obj4 = obj6;
                                                } else {
                                                    obj4 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj4, gVar4.f35954a)) {
                                                    serverProcessB.C0("defaultgamemode " + gVar4.f35963k);
                                                }
                                            }
                                            objI = rVar;
                                        }
                                    } else {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG15 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar8.getClass();
                                        bh.e eVar18 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar8, gVarG15, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                            serverProcessB = rk.b();
                                            if (gVar5 != null) {
                                                obj2 = gVar5.f35964l;
                                            } else {
                                                obj2 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj2, gVar4.f35964l)) {
                                                if (serverProcessB != null) {
                                                    obj5 = obj6;
                                                } else {
                                                    obj5 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj5, gVar4.f35954a)) {
                                                    serverProcessB.C0("difficulty " + gVar4.f35964l);
                                                }
                                            }
                                            if (gVar5 != null) {
                                                obj3 = gVar5.f35963k;
                                            } else {
                                                obj3 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj3, gVar4.f35963k)) {
                                                if (serverProcessB != null) {
                                                    obj4 = obj6;
                                                } else {
                                                    obj4 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj4, gVar4.f35954a)) {
                                                    serverProcessB.C0("defaultgamemode " + gVar4.f35963k);
                                                }
                                            }
                                            objI = rVar;
                                        }
                                    }
                                    t2Var = this.G;
                                    if (!(objI instanceof vf.h)) {
                                        t2Var.invoke();
                                    }
                                    dVar = this.H;
                                    thB = vf.i.b(objI);
                                    if (thB != null) {
                                        message = thB.getMessage();
                                        if (message == null) {
                                            context = qf.c.f30553c;
                                            if (context != null) {
                                                objI2 = context.getString(R.string.t_f832afe092);
                                                if (!(objI2 instanceof vf.h)) {
                                                    obj6 = objI2;
                                                }
                                                str = (String) obj6;
                                                if (str == null) {
                                                    message = "Settings could not be saved.";
                                                } else {
                                                    message = str;
                                                }
                                            } else {
                                                message = "Settings could not be saved.";
                                            }
                                        }
                                        dVar.invoke(message);
                                    }
                                    return rVar;
                                }
                                bh.e eVar19 = ug.p0.f33590a;
                                dVar2 = bh.d.f2868b;
                                wVar = new af.w(zVar2, edited, (ag.c) null, 14);
                                this.D = null;
                                this.f22806a = zVar2;
                                this.f22807b = edited;
                                this.f22808c = null;
                                this.f22809d = gVar2;
                                this.f22810e = i10;
                                this.f22811f = zBooleanValue;
                                this.C = 3;
                                if (ug.e0.P(dVar2, wVar, this) == aVar) {
                                    qk qkVar9 = zVar2.f22867c;
                                    xe.f fVar9 = xe.f.f35949a;
                                    kotlin.jvm.internal.m.f(edited, "edited");
                                    int i113 = edited.f35962i;
                                    if (zBooleanValue) {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG16 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar9.getClass();
                                        bh.e eVar110 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar9, gVarG16, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                            serverProcessB = rk.b();
                                            if (gVar5 != null) {
                                                obj2 = gVar5.f35964l;
                                            } else {
                                                obj2 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj2, gVar4.f35964l)) {
                                                if (serverProcessB != null) {
                                                    obj5 = obj6;
                                                } else {
                                                    obj5 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj5, gVar4.f35954a)) {
                                                    serverProcessB.C0("difficulty " + gVar4.f35964l);
                                                }
                                            }
                                            if (gVar5 != null) {
                                                obj3 = gVar5.f35963k;
                                            } else {
                                                obj3 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj3, gVar4.f35963k)) {
                                                if (serverProcessB != null) {
                                                    obj4 = obj6;
                                                } else {
                                                    obj4 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj4, gVar4.f35954a)) {
                                                    serverProcessB.C0("defaultgamemode " + gVar4.f35963k);
                                                }
                                            }
                                            objI = rVar;
                                        }
                                    } else {
                                        rVar = rVar2;
                                        gVar3 = edited;
                                        gVarA = gVar3;
                                        xe.g gVarG17 = z.g(zVar2, gVarA, true);
                                        this.D = null;
                                        this.f22806a = gVar3;
                                        this.f22807b = null;
                                        this.f22808c = gVar2;
                                        this.f22809d = null;
                                        this.f22810e = i10;
                                        this.f22811f = zBooleanValue;
                                        this.C = 4;
                                        qkVar9.getClass();
                                        bh.e eVar111 = ug.p0.f33590a;
                                        obj6 = null;
                                        objP = ug.e0.P(bh.d.f2868b, new kk(qkVar9, gVarG17, null), this);
                                        if (objP != aVar) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            gVar4 = gVar3;
                                            gVar5 = gVar2;
                                            serverProcessB = rk.b();
                                            if (gVar5 != null) {
                                                obj2 = gVar5.f35964l;
                                            } else {
                                                obj2 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj2, gVar4.f35964l)) {
                                                if (serverProcessB != null) {
                                                    obj5 = obj6;
                                                } else {
                                                    obj5 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj5, gVar4.f35954a)) {
                                                    serverProcessB.C0("difficulty " + gVar4.f35964l);
                                                }
                                            }
                                            if (gVar5 != null) {
                                                obj3 = gVar5.f35963k;
                                            } else {
                                                obj3 = obj6;
                                            }
                                            if (!kotlin.jvm.internal.m.a(obj3, gVar4.f35963k)) {
                                                if (serverProcessB != null) {
                                                    obj4 = obj6;
                                                } else {
                                                    obj4 = obj6;
                                                }
                                                if (kotlin.jvm.internal.m.a(obj4, gVar4.f35954a)) {
                                                    serverProcessB.C0("defaultgamemode " + gVar4.f35963k);
                                                }
                                            }
                                            objI = rVar;
                                        }
                                    }
                                    t2Var = this.G;
                                    if (!(objI instanceof vf.h)) {
                                        t2Var.invoke();
                                    }
                                    dVar = this.H;
                                    thB = vf.i.b(objI);
                                    if (thB != null) {
                                        message = thB.getMessage();
                                        if (message == null) {
                                            context = qf.c.f30553c;
                                            if (context != null) {
                                                objI2 = context.getString(R.string.t_f832afe092);
                                                if (!(objI2 instanceof vf.h)) {
                                                    obj6 = objI2;
                                                }
                                                str = (String) obj6;
                                                if (str == null) {
                                                    message = "Settings could not be saved.";
                                                } else {
                                                    message = str;
                                                }
                                            } else {
                                                message = "Settings could not be saved.";
                                            }
                                        }
                                        dVar.invoke(message);
                                    }
                                    return rVar;
                                }
                            }
                        }
                        return aVar;
                    } catch (Throwable th9) {
                        th = th9;
                        rVar = rVar2;
                        obj6 = null;
                        objI = n5.i(th);
                    }
                } catch (Throwable th10) {
                    th = th10;
                    rVar = rVar2;
                    obj6 = null;
                    objI = n5.i(th);
                    t2Var = this.G;
                    if (!(objI instanceof vf.h)) {
                        t2Var.invoke();
                    }
                    dVar = this.H;
                    thB = vf.i.b(objI);
                    if (thB != null) {
                        message = thB.getMessage();
                        if (message == null) {
                            context = qf.c.f30553c;
                            if (context != null) {
                                objI2 = context.getString(R.string.t_f832afe092);
                                if (!(objI2 instanceof vf.h)) {
                                    obj6 = objI2;
                                }
                                str = (String) obj6;
                                if (str == null) {
                                    message = "Settings could not be saved.";
                                } else {
                                    message = str;
                                }
                            } else {
                                message = "Settings could not be saved.";
                            }
                        }
                        dVar.invoke(message);
                    }
                    return rVar;
                }
                zBooleanValue = ((Boolean) objK).booleanValue();
            } catch (Throwable th11) {
                th = th11;
                rVar = rVar2;
            }
        } catch (Throwable th12) {
            th = th12;
        }
        th = th12;
        objI = n5.i(th);
        t2Var = this.G;
        if (!(objI instanceof vf.h)) {
            t2Var.invoke();
        }
        dVar = this.H;
        thB = vf.i.b(objI);
        if (thB != null) {
            message = thB.getMessage();
            if (message == null) {
                context = qf.c.f30553c;
                if (context != null) {
                    objI2 = context.getString(R.string.t_f832afe092);
                    if (!(objI2 instanceof vf.h)) {
                        obj6 = objI2;
                    }
                    str = (String) obj6;
                    if (str == null) {
                        message = "Settings could not be saved.";
                    } else {
                        message = str;
                    }
                } else {
                    message = "Settings could not be saved.";
                }
            }
            dVar.invoke(message);
        }
        return rVar;
    }
}
