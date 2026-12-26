package gf;

import android.content.Context;
import android.content.SharedPreferences;
import cf.dc;
import cf.h7;
import cf.h9;
import cf.kj;
import cf.lf;
import cf.n5;
import cf.p4;
import cf.qj;
import cf.s8;
import cf.t8;
import cf.u8;
import cf.v8;
import com.fatfrog.mchost.R;
import com.unity3d.ads.BuildConfig;
import dagger.hilt.android.EntryPointAccessors;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 extends cg.i implements kg.e {
    public int C;
    public final /* synthetic */ z D;
    public final /* synthetic */ s8 E;
    public final /* synthetic */ xe.g F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f22758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ue.f f22759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f22760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f22761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e0 f22762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22763f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(z zVar, s8 s8Var, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.D = zVar;
        this.E = s8Var;
        this.F = gVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new t0(this.D, this.E, this.F, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0266 A[Catch: all -> 0x0030, Exception -> 0x0034, CancellationException -> 0x0038, TryCatch #15 {CancellationException -> 0x0038, Exception -> 0x0034, all -> 0x0030, blocks: (B:10:0x002b, B:105:0x0281, B:107:0x02a4, B:110:0x02b3, B:21:0x0048, B:82:0x01b7, B:90:0x01e1, B:99:0x024c, B:101:0x0266, B:140:0x030d, B:147:0x0320, B:150:0x0325, B:153:0x032a, B:154:0x0331, B:146:0x031c), top: B:205:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0280  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a4 A[Catch: all -> 0x0030, Exception -> 0x0034, CancellationException -> 0x0038, TryCatch #15 {CancellationException -> 0x0038, Exception -> 0x0034, all -> 0x0030, blocks: (B:10:0x002b, B:105:0x0281, B:107:0x02a4, B:110:0x02b3, B:21:0x0048, B:82:0x01b7, B:90:0x01e1, B:99:0x024c, B:101:0x0266, B:140:0x030d, B:147:0x0320, B:150:0x0325, B:153:0x032a, B:154:0x0331, B:146:0x031c), top: B:205:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:113:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:131:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:140:0x030d A[Catch: all -> 0x0030, Exception -> 0x0034, CancellationException -> 0x0038, TRY_ENTER, TRY_LEAVE, TryCatch #15 {CancellationException -> 0x0038, Exception -> 0x0034, all -> 0x0030, blocks: (B:10:0x002b, B:105:0x0281, B:107:0x02a4, B:110:0x02b3, B:21:0x0048, B:82:0x01b7, B:90:0x01e1, B:99:0x024c, B:101:0x0266, B:140:0x030d, B:147:0x0320, B:150:0x0325, B:153:0x032a, B:154:0x0331, B:146:0x031c), top: B:205:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0313  */
    /* JADX WARN: Code duplicated, block: B:149:0x0324  */
    /* JADX WARN: Code duplicated, block: B:152:0x0329  */
    /* JADX WARN: Code duplicated, block: B:155:0x0332 A[Catch: all -> 0x0081, Exception -> 0x0086, CancellationException -> 0x008b, TRY_ENTER, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x008b, Exception -> 0x0086, all -> 0x0081, blocks: (B:77:0x0192, B:78:0x0196, B:33:0x007a, B:63:0x0147, B:64:0x014f, B:66:0x0155, B:71:0x016d, B:73:0x0173, B:155:0x0332, B:162:0x0347, B:165:0x034c, B:161:0x0343, B:169:0x0352, B:170:0x0359), top: B:214:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:157:0x033a  */
    /* JADX WARN: Code duplicated, block: B:164:0x034b  */
    /* JADX WARN: Code duplicated, block: B:167:0x0350  */
    /* JADX WARN: Code duplicated, block: B:168:0x0351  */
    /* JADX WARN: Code duplicated, block: B:212:0x02dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0155 A[Catch: all -> 0x0081, Exception -> 0x0086, CancellationException -> 0x008b, TryCatch #12 {CancellationException -> 0x008b, Exception -> 0x0086, all -> 0x0081, blocks: (B:77:0x0192, B:78:0x0196, B:33:0x007a, B:63:0x0147, B:64:0x014f, B:66:0x0155, B:71:0x016d, B:73:0x0173, B:155:0x0332, B:162:0x0347, B:165:0x034c, B:161:0x0343, B:169:0x0352, B:170:0x0359), top: B:214:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0168 A[LOOP:0: B:64:0x014f->B:69:0x0168, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0173 A[Catch: all -> 0x0081, Exception -> 0x0086, CancellationException -> 0x008b, TryCatch #12 {CancellationException -> 0x008b, Exception -> 0x0086, all -> 0x0081, blocks: (B:77:0x0192, B:78:0x0196, B:33:0x007a, B:63:0x0147, B:64:0x014f, B:66:0x0155, B:71:0x016d, B:73:0x0173, B:155:0x0332, B:162:0x0347, B:165:0x034c, B:161:0x0343, B:169:0x0352, B:170:0x0359), top: B:214:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:75:0x018f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e1 A[Catch: all -> 0x0030, Exception -> 0x0034, CancellationException -> 0x0038, TRY_ENTER, TRY_LEAVE, TryCatch #15 {CancellationException -> 0x0038, Exception -> 0x0034, all -> 0x0030, blocks: (B:10:0x002b, B:105:0x0281, B:107:0x02a4, B:110:0x02b3, B:21:0x0048, B:82:0x01b7, B:90:0x01e1, B:99:0x024c, B:101:0x0266, B:140:0x030d, B:147:0x0320, B:150:0x0325, B:153:0x032a, B:154:0x0331, B:146:0x031c), top: B:205:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:98:0x020b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r14v8, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r7v14, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r7v6, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        v8 v8Var;
        v8 v8Var2;
        Object objI;
        ?? c0Var;
        ue.f fVar;
        Object objC;
        ?? r14;
        int i4;
        Object objI2;
        ?? r10;
        int i10;
        ?? r11;
        v8 v8Var3;
        ?? r15;
        ?? r12;
        s8 s8Var;
        Iterator it;
        Object next;
        String str;
        dc dcVar;
        String str2;
        Context context;
        Object objI3;
        boolean z2;
        Object obj2;
        String str3;
        Object objI4;
        ?? r13;
        String str4;
        ?? r16;
        int i11;
        Object objM;
        ?? r7;
        ?? r17;
        int i12;
        int i13;
        xe.g gVar;
        xe.g gVarA;
        e0 e0Var;
        Context context2;
        Context context3;
        String str5;
        Object objI5;
        boolean z8;
        Object obj3;
        kj kjVar;
        e0 e0Var2;
        v8 v8Var4;
        v8 v8Var5;
        boolean z10;
        SharedPreferences sharedPreferences;
        String str6;
        Context context4;
        Object objI6;
        boolean z11;
        Object obj4;
        String str7;
        v8 v8Var6;
        vf.r rVar = vf.r.f34459a;
        bg.a aVar = bg.a.f2840a;
        int i14 = this.C;
        String str8 = "Cannot start installation.";
        ?? r18 = 4;
        r18 = 4;
        r18 = 4;
        ?? C = 0;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        C = 0;
        C = 0;
        C = 0;
        C = 0;
        Object obj5 = null;
        try {
            try {
                try {
                    if (i14 == 0) {
                        n5.y(obj);
                        c0Var = new kotlin.jvm.internal.c0();
                        try {
                            z.a aVar2 = (z.a) EntryPointAccessors.fromApplication(this.D.f22874k, z.a.class);
                            s8 s8Var2 = this.E;
                            u8 u8Var = s8Var2.f4827a;
                            String str12 = s8Var2.f4828b;
                            qj qjVar = new qj(u8Var, str12, str12);
                            if (r0.f22731a[this.E.f4827a.ordinal()] == 1) {
                                cf.v2 v2Var = (cf.v2) ((ue.f) aVar2).f33452h.get();
                                String str13 = this.E.f4829c;
                                wf.t tVar = wf.t.f35060a;
                                dc dcVar2 = new dc(qjVar, str13, "", "", tVar, tVar, BuildConfig.BUILD_TYPE, "", "server", new cf.z(0L, "", "", ""), (String) null, 3072);
                                this.f22758a = c0Var;
                                this.f22759b = null;
                                this.f22760c = c0Var;
                                this.f22763f = 0;
                                this.C = 1;
                                objI2 = v2Var.i(dcVar2, null, this);
                                c0Var = c0Var;
                                if (objI2 != aVar) {
                                    ?? r19 = c0Var;
                                    r10 = r19;
                                    i10 = 0;
                                    r11 = r19;
                                    v8Var3 = ((lf) objI2).f4263b;
                                    r15 = r10;
                                    i11 = i10;
                                    r16 = r11;
                                    r16.f26126a = v8Var3;
                                    kj kjVar2 = this.D.f22865a;
                                    String str14 = this.F.f35954a;
                                    this.f22758a = r15;
                                    this.f22759b = null;
                                    this.f22760c = null;
                                    this.f22761d = null;
                                    this.f22763f = i11;
                                    this.C = 4;
                                    objM = kjVar2.f4173a.m(str14, this);
                                    c0Var = i11;
                                    C = str11;
                                    if (objM != aVar) {
                                        r7 = r15;
                                        i13 = i11;
                                        gVar = (xe.g) objM;
                                        if (gVar == null) {
                                            if (i13 == 0) {
                                                v8Var5.close();
                                            }
                                            xg.h1 h1Var = this.D.I;
                                            LinkedHashSet linkedHashSetF = wf.d0.F((Set) h1Var.getValue(), this.F.f35954a);
                                            h1Var.getClass();
                                            h1Var.k(null, linkedHashSetF);
                                            return rVar;
                                        }
                                        if (t8.a(gVar) == null) {
                                            if (i13 == 0) {
                                                v8Var4.close();
                                            }
                                            xg.h1 h1Var2 = this.D.I;
                                            LinkedHashSet linkedHashSetF2 = wf.d0.F((Set) h1Var2.getValue(), this.F.f35954a);
                                            h1Var2.getClass();
                                            h1Var2.k(null, linkedHashSetF2);
                                            return rVar;
                                        }
                                        gVarA = xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 2146959359, 56);
                                        e0Var = new e0((kotlin.jvm.internal.c0) r7, gVarA);
                                        z zVar = this.D;
                                        p4 p4Var = zVar.f22866b;
                                        context2 = zVar.f22874k;
                                        p4Var.getClass();
                                        if (!p4.p(context2, gVar)) {
                                            context3 = qf.c.f30553c;
                                            if (context3 != null) {
                                                objI5 = context3.getString(R.string.t_0528a9d10c);
                                                z8 = objI5 instanceof vf.h;
                                                obj3 = objI5;
                                                if (z8) {
                                                    obj3 = null;
                                                }
                                                str5 = (String) obj3;
                                                if (str5 == null) {
                                                    str5 = "Cannot start installation.";
                                                }
                                            } else {
                                                str5 = "Cannot start installation.";
                                            }
                                            throw new IllegalStateException(str5.toString());
                                        }
                                        kjVar = this.D.f22865a;
                                        this.f22758a = r7;
                                        this.f22759b = null;
                                        this.f22760c = null;
                                        this.f22761d = gVarA;
                                        this.f22762e = e0Var;
                                        this.f22763f = i13;
                                        C = 5;
                                        this.C = 5;
                                        c0Var = i13;
                                        if (kjVar.a(gVar, this) != aVar) {
                                            e0Var2 = e0Var;
                                            r18 = r7;
                                            z zVar2 = this.D;
                                            h7 h7Var = zVar2.f22872h;
                                            Context ctx = zVar2.f22874k;
                                            kotlin.jvm.internal.m.f(ctx, "ctx");
                                            z10 = false;
                                            sharedPreferences = ctx.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                                            kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                                            if (sharedPreferences.getBoolean("accepted", false)) {
                                                z10 = true;
                                            }
                                            C = h7Var.c(gVarA, e0Var2, z10);
                                            if (C != 0) {
                                                if (C == 0) {
                                                    v8Var6.close();
                                                }
                                                xg.h1 h1Var3 = this.D.I;
                                                LinkedHashSet linkedHashSetF3 = wf.d0.F((Set) h1Var3.getValue(), this.F.f35954a);
                                                h1Var3.getClass();
                                                h1Var3.k(null, linkedHashSetF3);
                                                return rVar;
                                            }
                                            str6 = "Installation is already active.";
                                            context4 = qf.c.f30553c;
                                            if (context4 != null) {
                                                objI6 = context4.getString(R.string.t_5707ba8fac);
                                                z11 = objI6 instanceof vf.h;
                                                obj4 = objI6;
                                                if (z11) {
                                                    obj4 = null;
                                                }
                                                str7 = (String) obj4;
                                                if (str7 != null) {
                                                    str6 = str7;
                                                }
                                            }
                                            throw new IllegalStateException(str6.toString());
                                        }
                                    }
                                }
                            } else {
                                fVar = (ue.f) aVar2;
                                h9 h9Var = (h9) fVar.f33453i.get();
                                this.f22758a = c0Var;
                                this.f22759b = fVar;
                                this.f22760c = c0Var;
                                this.f22763f = 0;
                                this.C = 2;
                                objC = h9Var.c(qjVar, this);
                                c0Var = c0Var;
                                if (objC != aVar) {
                                    ?? r20 = c0Var;
                                    r14 = r20;
                                    i4 = 0;
                                    r12 = r20;
                                    s8Var = this.E;
                                    it = ((Iterable) objC).iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = null;
                                            str = str10;
                                            break;
                                        }
                                        next = it.next();
                                        str4 = ((dc) next).f3521b;
                                        if (kotlin.jvm.internal.m.a(str4, s8Var.f4829c)) {
                                            str = str4;
                                            break;
                                        }
                                        str10 = null;
                                    }
                                    dcVar = (dc) next;
                                    if (dcVar != null) {
                                        str2 = "Cannot load releases.";
                                        context = qf.c.f30553c;
                                        if (context != null) {
                                            objI3 = context.getString(R.string.t_0c96a8920a);
                                            z2 = objI3 instanceof vf.h;
                                            obj2 = objI3;
                                            if (z2) {
                                                obj2 = null;
                                            }
                                            str3 = (String) obj2;
                                            if (str3 == null) {
                                                str2 = str3;
                                            }
                                        }
                                        throw new IllegalStateException(str2.toString());
                                    }
                                    h9 h9Var2 = (h9) fVar.f33453i.get();
                                    this.f22758a = r14;
                                    this.f22759b = null;
                                    this.f22760c = null;
                                    this.f22761d = r12;
                                    this.f22763f = i4;
                                    this.C = 3;
                                    objI4 = h9Var2.i(dcVar, true, "configscreens-modmenu", this);
                                    if (objI4 == aVar) {
                                        c0Var = i4;
                                        C = str;
                                    } else {
                                        r13 = r12;
                                        i12 = i4;
                                        str9 = str;
                                        r17 = r14;
                                        v8Var3 = ((lf) objI4).f4263b;
                                        i11 = i12;
                                        r16 = r13;
                                        str11 = str9;
                                        r15 = r17;
                                        r16.f26126a = v8Var3;
                                        kj kjVar3 = this.D.f22865a;
                                        String str15 = this.F.f35954a;
                                        this.f22758a = r15;
                                        this.f22759b = null;
                                        this.f22760c = null;
                                        this.f22761d = null;
                                        this.f22763f = i11;
                                        this.C = 4;
                                        objM = kjVar3.f4173a.m(str15, this);
                                        c0Var = i11;
                                        C = str11;
                                        if (objM != aVar) {
                                            r7 = r15;
                                            i13 = i11;
                                            gVar = (xe.g) objM;
                                            if (gVar == null) {
                                                if (i13 == 0) {
                                                    v8Var5.close();
                                                }
                                                xg.h1 h1Var4 = this.D.I;
                                                LinkedHashSet linkedHashSetF4 = wf.d0.F((Set) h1Var4.getValue(), this.F.f35954a);
                                                h1Var4.getClass();
                                                h1Var4.k(null, linkedHashSetF4);
                                                return rVar;
                                            }
                                            if (t8.a(gVar) == null) {
                                                if (i13 == 0) {
                                                    v8Var4.close();
                                                }
                                                xg.h1 h1Var5 = this.D.I;
                                                LinkedHashSet linkedHashSetF5 = wf.d0.F((Set) h1Var5.getValue(), this.F.f35954a);
                                                h1Var5.getClass();
                                                h1Var5.k(null, linkedHashSetF5);
                                                return rVar;
                                            }
                                            gVarA = xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 2146959359, 56);
                                            e0Var = new e0((kotlin.jvm.internal.c0) r7, gVarA);
                                            z zVar3 = this.D;
                                            p4 p4Var2 = zVar3.f22866b;
                                            context2 = zVar3.f22874k;
                                            p4Var2.getClass();
                                            if (!p4.p(context2, gVar)) {
                                                context3 = qf.c.f30553c;
                                                if (context3 != null) {
                                                    objI5 = context3.getString(R.string.t_0528a9d10c);
                                                    z8 = objI5 instanceof vf.h;
                                                    obj3 = objI5;
                                                    if (z8) {
                                                        obj3 = null;
                                                    }
                                                    str5 = (String) obj3;
                                                    if (str5 == null) {
                                                        str5 = "Cannot start installation.";
                                                    }
                                                } else {
                                                    str5 = "Cannot start installation.";
                                                }
                                                throw new IllegalStateException(str5.toString());
                                            }
                                            kjVar = this.D.f22865a;
                                            this.f22758a = r7;
                                            this.f22759b = null;
                                            this.f22760c = null;
                                            this.f22761d = gVarA;
                                            this.f22762e = e0Var;
                                            this.f22763f = i13;
                                            C = 5;
                                            this.C = 5;
                                            c0Var = i13;
                                            if (kjVar.a(gVar, this) != aVar) {
                                                e0Var2 = e0Var;
                                                r18 = r7;
                                                z zVar4 = this.D;
                                                h7 h7Var2 = zVar4.f22872h;
                                                Context ctx2 = zVar4.f22874k;
                                                kotlin.jvm.internal.m.f(ctx2, "ctx");
                                                z10 = false;
                                                sharedPreferences = ctx2.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                                                kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                                                if (sharedPreferences.getBoolean("accepted", false)) {
                                                    z10 = true;
                                                }
                                                C = h7Var2.c(gVarA, e0Var2, z10);
                                                if (C != 0) {
                                                    if (C == 0) {
                                                        v8Var6.close();
                                                    }
                                                    xg.h1 h1Var6 = this.D.I;
                                                    LinkedHashSet linkedHashSetF6 = wf.d0.F((Set) h1Var6.getValue(), this.F.f35954a);
                                                    h1Var6.getClass();
                                                    h1Var6.k(null, linkedHashSetF6);
                                                    return rVar;
                                                }
                                                str6 = "Installation is already active.";
                                                context4 = qf.c.f30553c;
                                                if (context4 != null) {
                                                    objI6 = context4.getString(R.string.t_5707ba8fac);
                                                    z11 = objI6 instanceof vf.h;
                                                    obj4 = objI6;
                                                    if (z11) {
                                                        obj4 = null;
                                                    }
                                                    str7 = (String) obj4;
                                                    if (str7 != null) {
                                                        str6 = str7;
                                                    }
                                                }
                                                throw new IllegalStateException(str6.toString());
                                            }
                                        }
                                    }
                                }
                            }
                            return aVar;
                        } catch (CancellationException e10) {
                            throw e10;
                        } catch (Exception e11) {
                            e = e11;
                            r18 = c0Var;
                        } catch (Throwable th2) {
                            th = th2;
                            r18 = c0Var;
                            if (C == 0) {
                                v8Var.close();
                            }
                            xg.h1 h1Var7 = this.D.I;
                            h1Var7.j(wf.d0.F((Set) h1Var7.getValue(), this.F.c()));
                            throw th;
                        }
                    } else {
                        if (i14 == 1) {
                            int i15 = this.f22763f;
                            kotlin.jvm.internal.c0 c0Var2 = this.f22760c;
                            kotlin.jvm.internal.c0 c0Var3 = this.f22758a;
                            n5.y(obj);
                            objI2 = obj;
                            i10 = i15;
                            r11 = c0Var2;
                            r10 = c0Var3;
                            v8Var3 = ((lf) objI2).f4263b;
                            r15 = r10;
                            i11 = i10;
                            r16 = r11;
                            r16.f26126a = v8Var3;
                            kj kjVar4 = this.D.f22865a;
                            String str16 = this.F.f35954a;
                            this.f22758a = r15;
                            this.f22759b = null;
                            this.f22760c = null;
                            this.f22761d = null;
                            this.f22763f = i11;
                            this.C = 4;
                            objM = kjVar4.f4173a.m(str16, this);
                            c0Var = i11;
                            C = str11;
                            if (objM != aVar) {
                                r7 = r15;
                                i13 = i11;
                                gVar = (xe.g) objM;
                                if (gVar == null) {
                                    if (i13 == 0) {
                                        v8Var5.close();
                                    }
                                    xg.h1 h1Var8 = this.D.I;
                                    LinkedHashSet linkedHashSetF7 = wf.d0.F((Set) h1Var8.getValue(), this.F.f35954a);
                                    h1Var8.getClass();
                                    h1Var8.k(null, linkedHashSetF7);
                                    return rVar;
                                }
                                if (t8.a(gVar) == null) {
                                    if (i13 == 0) {
                                        v8Var4.close();
                                    }
                                    xg.h1 h1Var9 = this.D.I;
                                    LinkedHashSet linkedHashSetF8 = wf.d0.F((Set) h1Var9.getValue(), this.F.f35954a);
                                    h1Var9.getClass();
                                    h1Var9.k(null, linkedHashSetF8);
                                    return rVar;
                                }
                                gVarA = xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 2146959359, 56);
                                e0Var = new e0((kotlin.jvm.internal.c0) r7, gVarA);
                                z zVar5 = this.D;
                                p4 p4Var3 = zVar5.f22866b;
                                context2 = zVar5.f22874k;
                                p4Var3.getClass();
                                if (!p4.p(context2, gVar)) {
                                    context3 = qf.c.f30553c;
                                    if (context3 != null) {
                                        objI5 = context3.getString(R.string.t_0528a9d10c);
                                        z8 = objI5 instanceof vf.h;
                                        obj3 = objI5;
                                        if (z8) {
                                            obj3 = null;
                                        }
                                        str5 = (String) obj3;
                                        if (str5 == null) {
                                            str5 = "Cannot start installation.";
                                        }
                                    } else {
                                        str5 = "Cannot start installation.";
                                    }
                                    throw new IllegalStateException(str5.toString());
                                }
                                kjVar = this.D.f22865a;
                                this.f22758a = r7;
                                this.f22759b = null;
                                this.f22760c = null;
                                this.f22761d = gVarA;
                                this.f22762e = e0Var;
                                this.f22763f = i13;
                                C = 5;
                                this.C = 5;
                                c0Var = i13;
                                if (kjVar.a(gVar, this) != aVar) {
                                    e0Var2 = e0Var;
                                    r18 = r7;
                                    z zVar6 = this.D;
                                    h7 h7Var3 = zVar6.f22872h;
                                    Context ctx3 = zVar6.f22874k;
                                    kotlin.jvm.internal.m.f(ctx3, "ctx");
                                    z10 = false;
                                    sharedPreferences = ctx3.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                                    kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                                    if (sharedPreferences.getBoolean("accepted", false)) {
                                        z10 = true;
                                    }
                                    C = h7Var3.c(gVarA, e0Var2, z10);
                                    if (C != 0) {
                                        if (C == 0) {
                                            v8Var6.close();
                                        }
                                        xg.h1 h1Var10 = this.D.I;
                                        LinkedHashSet linkedHashSetF9 = wf.d0.F((Set) h1Var10.getValue(), this.F.f35954a);
                                        h1Var10.getClass();
                                        h1Var10.k(null, linkedHashSetF9);
                                        return rVar;
                                    }
                                    str6 = "Installation is already active.";
                                    context4 = qf.c.f30553c;
                                    if (context4 != null) {
                                        objI6 = context4.getString(R.string.t_5707ba8fac);
                                        z11 = objI6 instanceof vf.h;
                                        obj4 = objI6;
                                        if (z11) {
                                            obj4 = null;
                                        }
                                        str7 = (String) obj4;
                                        if (str7 != null) {
                                            str6 = str7;
                                        }
                                    }
                                    throw new IllegalStateException(str6.toString());
                                }
                            }
                            return aVar;
                        }
                        if (i14 != 2) {
                            if (i14 == 3) {
                                int i16 = this.f22763f;
                                kotlin.jvm.internal.c0 c0Var4 = (kotlin.jvm.internal.c0) this.f22761d;
                                kotlin.jvm.internal.c0 c0Var5 = this.f22758a;
                                n5.y(obj);
                                objI4 = obj;
                                r17 = c0Var5;
                                i12 = i16;
                                r13 = c0Var4;
                                v8Var3 = ((lf) objI4).f4263b;
                                i11 = i12;
                                r16 = r13;
                                str11 = str9;
                                r15 = r17;
                                r16.f26126a = v8Var3;
                                kj kjVar5 = this.D.f22865a;
                                String str17 = this.F.f35954a;
                                this.f22758a = r15;
                                this.f22759b = null;
                                this.f22760c = null;
                                this.f22761d = null;
                                this.f22763f = i11;
                                this.C = 4;
                                objM = kjVar5.f4173a.m(str17, this);
                                c0Var = i11;
                                C = str11;
                                if (objM != aVar) {
                                    r7 = r15;
                                    i13 = i11;
                                    gVar = (xe.g) objM;
                                    if (gVar == null) {
                                        if (i13 == 0) {
                                            v8Var5.close();
                                        }
                                        xg.h1 h1Var11 = this.D.I;
                                        LinkedHashSet linkedHashSetF10 = wf.d0.F((Set) h1Var11.getValue(), this.F.f35954a);
                                        h1Var11.getClass();
                                        h1Var11.k(null, linkedHashSetF10);
                                        return rVar;
                                    }
                                    if (t8.a(gVar) == null) {
                                        if (i13 == 0) {
                                            v8Var4.close();
                                        }
                                        xg.h1 h1Var12 = this.D.I;
                                        LinkedHashSet linkedHashSetF11 = wf.d0.F((Set) h1Var12.getValue(), this.F.f35954a);
                                        h1Var12.getClass();
                                        h1Var12.k(null, linkedHashSetF11);
                                        return rVar;
                                    }
                                    gVarA = xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 2146959359, 56);
                                    e0Var = new e0((kotlin.jvm.internal.c0) r7, gVarA);
                                    z zVar7 = this.D;
                                    p4 p4Var4 = zVar7.f22866b;
                                    context2 = zVar7.f22874k;
                                    p4Var4.getClass();
                                    if (!p4.p(context2, gVar)) {
                                        context3 = qf.c.f30553c;
                                        if (context3 != null) {
                                            objI5 = context3.getString(R.string.t_0528a9d10c);
                                            z8 = objI5 instanceof vf.h;
                                            obj3 = objI5;
                                            if (z8) {
                                                obj3 = null;
                                            }
                                            str5 = (String) obj3;
                                            if (str5 == null) {
                                                str5 = "Cannot start installation.";
                                            }
                                        } else {
                                            str5 = "Cannot start installation.";
                                        }
                                        throw new IllegalStateException(str5.toString());
                                    }
                                    kjVar = this.D.f22865a;
                                    this.f22758a = r7;
                                    this.f22759b = null;
                                    this.f22760c = null;
                                    this.f22761d = gVarA;
                                    this.f22762e = e0Var;
                                    this.f22763f = i13;
                                    C = 5;
                                    this.C = 5;
                                    c0Var = i13;
                                    if (kjVar.a(gVar, this) != aVar) {
                                        e0Var2 = e0Var;
                                        r18 = r7;
                                    }
                                }
                                return aVar;
                            }
                            if (i14 == 4) {
                                int i17 = this.f22763f;
                                kotlin.jvm.internal.c0 c0Var6 = this.f22758a;
                                n5.y(obj);
                                objM = obj;
                                i13 = i17;
                                r7 = c0Var6;
                                gVar = (xe.g) objM;
                                if (gVar == null) {
                                    if (i13 == 0 && (v8Var5 = (v8) r7.f26126a) != null) {
                                        v8Var5.close();
                                    }
                                    xg.h1 h1Var13 = this.D.I;
                                    LinkedHashSet linkedHashSetF12 = wf.d0.F((Set) h1Var13.getValue(), this.F.f35954a);
                                    h1Var13.getClass();
                                    h1Var13.k(null, linkedHashSetF12);
                                    return rVar;
                                }
                                if (t8.a(gVar) == null) {
                                    if (i13 == 0 && (v8Var4 = (v8) r7.f26126a) != null) {
                                        v8Var4.close();
                                    }
                                    xg.h1 h1Var14 = this.D.I;
                                    LinkedHashSet linkedHashSetF13 = wf.d0.F((Set) h1Var14.getValue(), this.F.f35954a);
                                    h1Var14.getClass();
                                    h1Var14.k(null, linkedHashSetF13);
                                    return rVar;
                                }
                                gVarA = xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 2146959359, 56);
                                e0Var = new e0((kotlin.jvm.internal.c0) r7, gVarA);
                                z zVar8 = this.D;
                                p4 p4Var5 = zVar8.f22866b;
                                context2 = zVar8.f22874k;
                                p4Var5.getClass();
                                if (!p4.p(context2, gVar)) {
                                    kjVar = this.D.f22865a;
                                    this.f22758a = r7;
                                    this.f22759b = null;
                                    this.f22760c = null;
                                    this.f22761d = gVarA;
                                    this.f22762e = e0Var;
                                    this.f22763f = i13;
                                    C = 5;
                                    this.C = 5;
                                    c0Var = i13;
                                    if (kjVar.a(gVar, this) != aVar) {
                                        e0Var2 = e0Var;
                                        r18 = r7;
                                    }
                                    return aVar;
                                }
                                context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    try {
                                        objI5 = context3.getString(R.string.t_0528a9d10c);
                                    } catch (Throwable th3) {
                                        objI5 = n5.i(th3);
                                    }
                                    z8 = objI5 instanceof vf.h;
                                    obj3 = objI5;
                                    if (z8) {
                                        obj3 = null;
                                    }
                                    str5 = (String) obj3;
                                    if (str5 == null) {
                                        str5 = "Cannot start installation.";
                                    }
                                } else {
                                    str5 = "Cannot start installation.";
                                }
                                throw new IllegalStateException(str5.toString());
                            }
                            if (i14 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i18 = this.f22763f;
                            e0Var2 = this.f22762e;
                            gVarA = (xe.g) this.f22761d;
                            kotlin.jvm.internal.c0 c0Var7 = this.f22758a;
                            n5.y(obj);
                            r18 = c0Var7;
                            z zVar9 = this.D;
                            h7 h7Var4 = zVar9.f22872h;
                            Context ctx4 = zVar9.f22874k;
                            kotlin.jvm.internal.m.f(ctx4, "ctx");
                            z10 = false;
                            sharedPreferences = ctx4.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                            kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                            if (sharedPreferences.getBoolean("accepted", false) && kotlin.jvm.internal.m.a(sharedPreferences.getString("version", null), "2026-10")) {
                                z10 = true;
                            }
                            C = h7Var4.c(gVarA, e0Var2, z10);
                            if (C != 0) {
                                if (C == 0 && (v8Var6 = (v8) r18.f26126a) != null) {
                                    v8Var6.close();
                                }
                                xg.h1 h1Var15 = this.D.I;
                                LinkedHashSet linkedHashSetF14 = wf.d0.F((Set) h1Var15.getValue(), this.F.f35954a);
                                h1Var15.getClass();
                                h1Var15.k(null, linkedHashSetF14);
                                return rVar;
                            }
                            try {
                                str6 = "Installation is already active.";
                                context4 = qf.c.f30553c;
                                if (context4 != null) {
                                    try {
                                        objI6 = context4.getString(R.string.t_5707ba8fac);
                                    } catch (Throwable th4) {
                                        objI6 = n5.i(th4);
                                    }
                                    z11 = objI6 instanceof vf.h;
                                    obj4 = objI6;
                                    if (z11) {
                                        obj4 = null;
                                    }
                                    str7 = (String) obj4;
                                    if (str7 != null) {
                                        str6 = str7;
                                    }
                                }
                                throw new IllegalStateException(str6.toString());
                            } catch (CancellationException e12) {
                                throw e12;
                            } catch (Exception e13) {
                                e = e13;
                            }
                        } else {
                            int i19 = this.f22763f;
                            kotlin.jvm.internal.c0 c0Var8 = this.f22760c;
                            fVar = this.f22759b;
                            kotlin.jvm.internal.c0 c0Var9 = this.f22758a;
                            try {
                                n5.y(obj);
                                objC = obj;
                                i4 = i19;
                                r12 = c0Var8;
                                r14 = c0Var9;
                                s8Var = this.E;
                                it = ((Iterable) objC).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = null;
                                        str = str10;
                                        break;
                                    }
                                    next = it.next();
                                    str4 = ((dc) next).f3521b;
                                    if (kotlin.jvm.internal.m.a(str4, s8Var.f4829c)) {
                                        str = str4;
                                        break;
                                    }
                                    str10 = null;
                                }
                                dcVar = (dc) next;
                                if (dcVar != null) {
                                    str2 = "Cannot load releases.";
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        try {
                                            objI3 = context.getString(R.string.t_0c96a8920a);
                                        } catch (Throwable th5) {
                                            objI3 = n5.i(th5);
                                        }
                                        z2 = objI3 instanceof vf.h;
                                        obj2 = objI3;
                                        if (z2) {
                                            obj2 = null;
                                        }
                                        str3 = (String) obj2;
                                        if (str3 == null) {
                                            str2 = str3;
                                        }
                                    }
                                    throw new IllegalStateException(str2.toString());
                                }
                                h9 h9Var3 = (h9) fVar.f33453i.get();
                                this.f22758a = r14;
                                this.f22759b = null;
                                this.f22760c = null;
                                this.f22761d = r12;
                                this.f22763f = i4;
                                this.C = 3;
                                objI4 = h9Var3.i(dcVar, true, "configscreens-modmenu", this);
                                if (objI4 == aVar) {
                                    c0Var = i4;
                                    C = str;
                                } else {
                                    r13 = r12;
                                    i12 = i4;
                                    str9 = str;
                                    r17 = r14;
                                    v8Var3 = ((lf) objI4).f4263b;
                                    i11 = i12;
                                    r16 = r13;
                                    str11 = str9;
                                    r15 = r17;
                                    r16.f26126a = v8Var3;
                                    kj kjVar6 = this.D.f22865a;
                                    String str18 = this.F.f35954a;
                                    this.f22758a = r15;
                                    this.f22759b = null;
                                    this.f22760c = null;
                                    this.f22761d = null;
                                    this.f22763f = i11;
                                    this.C = 4;
                                    objM = kjVar6.f4173a.m(str18, this);
                                    c0Var = i11;
                                    C = str11;
                                    if (objM != aVar) {
                                        r7 = r15;
                                        i13 = i11;
                                        gVar = (xe.g) objM;
                                        if (gVar == null) {
                                            if (i13 == 0) {
                                                v8Var5.close();
                                            }
                                            xg.h1 h1Var16 = this.D.I;
                                            LinkedHashSet linkedHashSetF15 = wf.d0.F((Set) h1Var16.getValue(), this.F.f35954a);
                                            h1Var16.getClass();
                                            h1Var16.k(null, linkedHashSetF15);
                                            return rVar;
                                        }
                                        if (t8.a(gVar) == null) {
                                            if (i13 == 0) {
                                                v8Var4.close();
                                            }
                                            xg.h1 h1Var17 = this.D.I;
                                            LinkedHashSet linkedHashSetF16 = wf.d0.F((Set) h1Var17.getValue(), this.F.f35954a);
                                            h1Var17.getClass();
                                            h1Var17.k(null, linkedHashSetF16);
                                            return rVar;
                                        }
                                        gVarA = xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 2146959359, 56);
                                        e0Var = new e0((kotlin.jvm.internal.c0) r7, gVarA);
                                        z zVar10 = this.D;
                                        p4 p4Var6 = zVar10.f22866b;
                                        context2 = zVar10.f22874k;
                                        p4Var6.getClass();
                                        if (!p4.p(context2, gVar)) {
                                            context3 = qf.c.f30553c;
                                            if (context3 != null) {
                                                objI5 = context3.getString(R.string.t_0528a9d10c);
                                                z8 = objI5 instanceof vf.h;
                                                obj3 = objI5;
                                                if (z8) {
                                                    obj3 = null;
                                                }
                                                str5 = (String) obj3;
                                                if (str5 == null) {
                                                    str5 = "Cannot start installation.";
                                                }
                                            } else {
                                                str5 = "Cannot start installation.";
                                            }
                                            throw new IllegalStateException(str5.toString());
                                        }
                                        kjVar = this.D.f22865a;
                                        this.f22758a = r7;
                                        this.f22759b = null;
                                        this.f22760c = null;
                                        this.f22761d = gVarA;
                                        this.f22762e = e0Var;
                                        this.f22763f = i13;
                                        C = 5;
                                        this.C = 5;
                                        c0Var = i13;
                                        if (kjVar.a(gVar, this) != aVar) {
                                            e0Var2 = e0Var;
                                            r18 = r7;
                                            z zVar11 = this.D;
                                            h7 h7Var5 = zVar11.f22872h;
                                            Context ctx5 = zVar11.f22874k;
                                            kotlin.jvm.internal.m.f(ctx5, "ctx");
                                            z10 = false;
                                            sharedPreferences = ctx5.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                                            kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                                            if (sharedPreferences.getBoolean("accepted", false)) {
                                                z10 = true;
                                            }
                                            C = h7Var5.c(gVarA, e0Var2, z10);
                                            if (C != 0) {
                                                if (C == 0) {
                                                    v8Var6.close();
                                                }
                                                xg.h1 h1Var18 = this.D.I;
                                                LinkedHashSet linkedHashSetF17 = wf.d0.F((Set) h1Var18.getValue(), this.F.f35954a);
                                                h1Var18.getClass();
                                                h1Var18.k(null, linkedHashSetF17);
                                                return rVar;
                                            }
                                            str6 = "Installation is already active.";
                                            context4 = qf.c.f30553c;
                                            if (context4 != null) {
                                                objI6 = context4.getString(R.string.t_5707ba8fac);
                                                z11 = objI6 instanceof vf.h;
                                                obj4 = objI6;
                                                if (z11) {
                                                    obj4 = null;
                                                }
                                                str7 = (String) obj4;
                                                if (str7 != null) {
                                                    str6 = str7;
                                                }
                                            }
                                            throw new IllegalStateException(str6.toString());
                                        }
                                    }
                                }
                                return aVar;
                            } catch (CancellationException e14) {
                                throw e14;
                            } catch (Exception e15) {
                                e = e15;
                                C = i19;
                                r18 = c0Var9;
                            } catch (Throwable th6) {
                                th = th6;
                                C = i19;
                                r18 = c0Var9;
                                if (C == 0 && (v8Var = (v8) r18.f26126a) != null) {
                                    v8Var.close();
                                }
                                xg.h1 h1Var19 = this.D.I;
                                h1Var19.j(wf.d0.F((Set) h1Var19.getValue(), this.F.c()));
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (CancellationException e16) {
                throw e16;
            } catch (Exception e17) {
                e = e17;
                C = i14;
            } catch (Throwable th8) {
                th = th8;
                C = i14;
            }
        } catch (CancellationException e18) {
            throw e18;
        } catch (Exception e19) {
            e = e19;
            C = i14;
            r18 = 2;
        } catch (Throwable th9) {
            th = th9;
            C = i14;
            r18 = 2;
        }
        xg.h1 h1Var20 = this.D.G;
        String message = e.getMessage();
        if (message == null) {
            Context context5 = qf.c.f30553c;
            if (context5 != null) {
                try {
                    objI = context5.getString(R.string.t_0528a9d10c);
                } catch (Throwable th10) {
                    objI = n5.i(th10);
                }
                if (!(objI instanceof vf.h)) {
                    obj5 = objI;
                }
                String str19 = (String) obj5;
                if (str19 != null) {
                    str8 = str19;
                }
            }
            message = str8;
        }
        h1Var20.j(message);
        if (C == 0 && (v8Var2 = (v8) r18.f26126a) != null) {
            v8Var2.close();
        }
        xg.h1 h1Var21 = this.D.I;
        h1Var21.j(wf.d0.F((Set) h1Var21.getValue(), this.F.c()));
        return rVar;
    }
}
