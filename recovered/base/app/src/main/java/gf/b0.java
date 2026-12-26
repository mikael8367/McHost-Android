package gf;

import android.content.Context;
import android.util.Log;
import cf.al;
import cf.bd;
import cf.cd;
import cf.kj;
import cf.l3;
import cf.mk;
import cf.n5;
import cf.ne;
import cf.p4;
import cf.qk;
import cf.th;
import cf.zk;
import com.fatfrog.mchost.R;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends cg.i implements kg.e {
    public kotlin.jvm.internal.c0 C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public int H;
    public /* synthetic */ Object I;
    public final /* synthetic */ xe.k J;
    public final /* synthetic */ af.e1 K;
    public final /* synthetic */ z L;
    public final /* synthetic */ zk M;
    public final /* synthetic */ int N;
    public final /* synthetic */ String O;
    public final /* synthetic */ al P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f22303a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ String f22304a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f22305b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ String f22306b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f22307c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ List f22308c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f22309d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ String f22310d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public af.e0 f22311e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ boolean f22312e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public xe.g f22313f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ List f22314f0;
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ Boolean h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final /* synthetic */ af.e0 f22315i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final /* synthetic */ String f22316j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final /* synthetic */ String f22317k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final /* synthetic */ String f22318l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final /* synthetic */ boolean f22319m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(xe.k kVar, af.e1 e1Var, z zVar, zk zkVar, int i4, String str, al alVar, boolean z2, int i10, int i11, String str2, String str3, String str4, boolean z8, boolean z10, String str5, String str6, String str7, String str8, List list, String str9, boolean z11, List list2, boolean z12, Boolean bool, af.e0 e0Var, String str10, String str11, String str12, boolean z13, ag.c cVar) {
        super(2, cVar);
        this.J = kVar;
        this.K = e1Var;
        this.L = zVar;
        this.M = zkVar;
        this.N = i4;
        this.O = str;
        this.P = alVar;
        this.Q = z2;
        this.R = i10;
        this.S = i11;
        this.T = str2;
        this.U = str3;
        this.V = str4;
        this.W = z8;
        this.X = z10;
        this.Y = str5;
        this.Z = str6;
        this.f22304a0 = str7;
        this.f22306b0 = str8;
        this.f22308c0 = list;
        this.f22310d0 = str9;
        this.f22312e0 = z11;
        this.f22314f0 = list2;
        this.g0 = z12;
        this.h0 = bool;
        this.f22315i0 = e0Var;
        this.f22316j0 = str10;
        this.f22317k0 = str11;
        this.f22318l0 = str12;
        this.f22319m0 = z13;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        b0 b0Var = new b0(this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f22304a0, this.f22306b0, this.f22308c0, this.f22310d0, this.f22312e0, this.f22314f0, this.g0, this.h0, this.f22315i0, this.f22316j0, this.f22317k0, this.f22318l0, this.f22319m0, cVar);
        b0Var.I = obj;
        return b0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x026a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0272  */
    /* JADX WARN: Code duplicated, block: B:107:0x027d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0288  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:136:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:139:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:142:0x0372  */
    /* JADX WARN: Code duplicated, block: B:154:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:160:0x0414  */
    /* JADX WARN: Code duplicated, block: B:161:0x0416  */
    /* JADX WARN: Code duplicated, block: B:168:0x048f  */
    /* JADX WARN: Code duplicated, block: B:175:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:198:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:200:0x0515  */
    /* JADX WARN: Code duplicated, block: B:202:0x0519  */
    /* JADX WARN: Code duplicated, block: B:210:0x052b  */
    /* JADX WARN: Code duplicated, block: B:214:0x0531  */
    /* JADX WARN: Code duplicated, block: B:215:0x0533  */
    /* JADX WARN: Code duplicated, block: B:217:0x0538 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:245:0x0299 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0282 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ad A[PHI: r0 r1 r2 r4 r6
      0x00ad: PHI (r0v87 java.lang.Object) = (r0v84 java.lang.Object), (r0v104 java.lang.Object) binds: [B:118:0x02b9, B:26:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00ad: PHI (r1v18 int) = (r1v15 int), (r1v22 int) binds: [B:118:0x02b9, B:26:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00ad: PHI (r2v10 boolean) = (r2v8 boolean), (r2v16 boolean) binds: [B:118:0x02b9, B:26:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00ad: PHI (r4v23 xe.g) = (r4v21 xe.g), (r4v25 xe.g) binds: [B:118:0x02b9, B:26:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00ad: PHI (r6v17 int) = (r6v15 int), (r6v20 int) binds: [B:118:0x02b9, B:26:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x0119  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:63:0x0147  */
    /* JADX WARN: Code duplicated, block: B:65:0x014b  */
    /* JADX WARN: Code duplicated, block: B:72:0x015c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0161  */
    /* JADX WARN: Code duplicated, block: B:77:0x0166  */
    /* JADX WARN: Code duplicated, block: B:80:0x0172  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01df  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:98:0x024e  */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0074: MOVE (r4 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:117), block:B:20:0x0074 */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws JSONException, NoSuchAlgorithmException, IOException {
        xe.g gVar;
        xe.g gVar2;
        Object objI;
        z zVar;
        af.e1 e1Var;
        Throwable thB;
        String message;
        Context context;
        Object objI2;
        String str;
        Object objK;
        boolean zBooleanValue;
        int i4;
        int iN;
        int i10;
        String string;
        String str2;
        al alVar;
        String str3;
        boolean z2;
        int i11;
        int i12;
        int iN2;
        xe.g gVar3;
        kotlin.jvm.internal.c0 c0Var;
        z zVar2;
        List list;
        boolean z8;
        af.e0 e0Var;
        xe.g gVar4;
        bh.d dVar;
        a0 a0Var;
        Object obj2;
        int i13;
        boolean z10;
        z zVar3;
        List list2;
        boolean z11;
        kotlin.jvm.internal.c0 c0Var2;
        kg.a aVar;
        Object objO;
        boolean z12;
        xe.g gVar5;
        Context context2;
        String str4;
        Object objI3;
        String str5;
        Object objI4;
        Iterable<xe.g> iterable;
        int i14;
        Object objH;
        xe.g gVar6;
        boolean z13;
        z zVar4;
        xe.g gVarA;
        List list3;
        String str6;
        boolean z14;
        List list4;
        boolean z15;
        al alVar2;
        Boolean bool;
        Context context3;
        String str7;
        Object objI5;
        xe.g gVar7;
        Object objP;
        xe.g gVar8;
        kotlin.jvm.internal.c0 c0Var3;
        int i15;
        bh.d dVar2;
        af.w wVar;
        int i16;
        z zVar5;
        int i17;
        xe.g gVar9;
        kg.a aVar2;
        boolean z16;
        kotlin.jvm.internal.c0 c0Var4;
        kj kjVar;
        xe.g gVar10;
        z zVar6;
        vf.r rVar = vf.r.f34459a;
        ug.c0 c0Var5 = (ug.c0) this.I;
        bg.a aVar3 = bg.a.f2840a;
        Object obj3 = null;
        try {
            try {
                switch (this.H) {
                    case 0:
                        n5.y(obj);
                        if (this.J == xe.k.f35999e) {
                            af.e1 e1Var2 = this.K;
                            Set set = cf.t.f4874a;
                            e1Var2.invoke(cf.t.b(cf.g.UNKNOWN));
                            return rVar;
                        }
                        ve.d0 d0Var = this.L.f22873i;
                        this.I = c0Var5;
                        this.H = 1;
                        objK = d0Var.k();
                        if (objK != aVar3) {
                            zBooleanValue = ((Boolean) objK).booleanValue();
                            if (!this.M.f5466e && !zBooleanValue) {
                                af.e1 e1Var3 = this.K;
                                Context context4 = qf.c.f30553c;
                                if (context4 != null) {
                                    try {
                                        objI4 = context4.getString(R.string.pst_modes_need);
                                    } catch (Throwable th2) {
                                        objI4 = n5.i(th2);
                                    }
                                    str5 = (String) (objI4 instanceof vf.h ? null : objI4);
                                    if (str5 == null) {
                                        str5 = "This game mode needs Premium.";
                                    }
                                    break;
                                } else {
                                    str5 = "This game mode needs Premium.";
                                }
                                e1Var3.invoke(str5);
                                return rVar;
                            }
                            z zVar7 = this.L;
                            i4 = this.N;
                            zVar7.getClass();
                            if (zBooleanValue) {
                                iN = l3.n(i4, 2, 10);
                            } else {
                                iN = l3.n(i4, 2, 5);
                            }
                            i10 = iN;
                            string = sg.k.V0(this.O).toString();
                            if (sg.k.s0(string)) {
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    try {
                                        objI3 = context2.getString(R.string.t_2b643f8656);
                                    } catch (Throwable th3) {
                                        objI3 = n5.i(th3);
                                    }
                                    if (objI3 instanceof vf.h) {
                                        objI3 = null;
                                    }
                                    str4 = (String) objI3;
                                    if (str4 == null) {
                                        str4 = "Pending Server";
                                    }
                                } else {
                                    str4 = "Pending Server";
                                }
                                str2 = str4;
                            } else {
                                str2 = string;
                            }
                            String strName = this.M.name();
                            alVar = this.P;
                            if (alVar != null) {
                                JSONObject jSONObjectPut = new JSONObject().put("schema", 1).put("preset", alVar.f3261a.name()).put("minecraft", alVar.f3262b);
                                ne neVar = alVar.f3263c;
                                JSONObject jSONObjectPut2 = jSONObjectPut.put("coreVersion", neVar.f4435b).put("coreRelease", neVar.f4436c);
                                ne neVar2 = alVar.f3264d;
                                String string2 = jSONObjectPut2.put("addonVersion", neVar2.f4435b).put("addonRelease", neVar2.f4436c).put("sha512", neVar2.f4442i).toString();
                                kotlin.jvm.internal.m.e(string2, "toString(...)");
                                str3 = string2;
                            } else {
                                str3 = null;
                            }
                            if (zBooleanValue || !this.Q) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            z zVar8 = this.L;
                            int i18 = this.R;
                            zVar8.getClass();
                            if (zBooleanValue) {
                                i11 = 8;
                            } else {
                                i11 = 4;
                            }
                            int iN3 = l3.n(i18, 2, Math.min(i11, i10));
                            z zVar9 = this.L;
                            i12 = this.S;
                            zVar9.getClass();
                            if (zBooleanValue) {
                                iN2 = l3.n(i12, 1, 20);
                            } else {
                                iN2 = l3.n(i12, 1, 10);
                            }
                            int i19 = iN2;
                            z zVar10 = this.L;
                            String str8 = this.T;
                            zVar10.getClass();
                            gVar3 = new xe.g(null, str2, this.J, 0, i10, iN3, i19, this.U, this.V, z.u(str8), this.W, this.X, z2, this.Y, this.Z, null, null, null, strName, str3, this.f22304a0, -1671155, 7);
                            c0Var = new kotlin.jvm.internal.c0();
                            c0Var.f26126a = gVar3;
                            if (this.f22306b0 != null) {
                                b5.l lVarB = this.L.f22865a.b();
                                this.I = null;
                                this.f22303a = gVar3;
                                this.f22305b = null;
                                this.D = zBooleanValue;
                                this.F = i10;
                                this.H = 2;
                                objO = xg.k.o(lVarB, this);
                                if (objO != aVar3) {
                                    z12 = zBooleanValue;
                                    gVar5 = gVar3;
                                    iterable = (Iterable) objO;
                                    if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                        i14 = 0;
                                        for (xe.g config : iterable) {
                                            kotlin.jvm.internal.m.f(config, "config");
                                            if (!xe.h.a(config) && (i14 = i14 + 1) < 0) {
                                                th.M();
                                                throw null;
                                            }
                                        }
                                    } else {
                                        i14 = 0;
                                    }
                                    ve.d0 d0Var2 = this.L.f22873i;
                                    this.I = null;
                                    this.f22303a = gVar5;
                                    this.f22305b = null;
                                    this.D = z12;
                                    this.F = i10;
                                    this.G = i14;
                                    this.H = 3;
                                    objH = d0Var2.h(this);
                                    if (objH != aVar3) {
                                        gVar6 = gVar5;
                                        z13 = z12;
                                        if (i14 >= ((Number) objH).intValue()) {
                                            xg.h1 h1Var = this.L.D;
                                            bd bdVar = bd.f3310f;
                                            context3 = qf.c.f30553c;
                                            if (context3 != null) {
                                                try {
                                                    objI5 = context3.getString(R.string.t_b9f59727c7);
                                                } catch (Throwable th4) {
                                                    objI5 = n5.i(th4);
                                                }
                                                if (objI5 instanceof vf.h) {
                                                    objI5 = null;
                                                }
                                                str7 = (String) objI5;
                                                if (str7 == null) {
                                                    str7 = "No server slot available.";
                                                }
                                                break;
                                            } else {
                                                str7 = "No server slot available.";
                                            }
                                            cd cdVar = new cd(bdVar, 0L, null, str7, 6);
                                            h1Var.getClass();
                                            h1Var.k(null, cdVar);
                                            return rVar;
                                        }
                                        zVar4 = this.L;
                                        gVarA = xe.g.a(gVar6, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, this.f22306b0, false, null, null, null, null, null, null, null, null, null, null, null, -1048577, 63);
                                        list3 = this.f22308c0;
                                        str6 = this.f22310d0;
                                        z14 = this.f22312e0;
                                        list4 = this.f22314f0;
                                        z15 = this.g0;
                                        alVar2 = this.P;
                                        bool = this.h0;
                                        this.I = null;
                                        this.f22303a = null;
                                        this.f22305b = null;
                                        this.D = z13;
                                        this.F = i10;
                                        this.H = 4;
                                        if (z.c(zVar4, gVarA, list3, str6, z13, z14, list4, z15, alVar2, bool, this) != aVar3) {
                                            return rVar;
                                        }
                                    }
                                }
                            } else {
                                zVar2 = this.L;
                                list = this.f22308c0;
                                z8 = this.W;
                                e0Var = this.f22315i0;
                                String str9 = this.f22310d0;
                                String str10 = this.Y;
                                boolean z17 = this.f22312e0;
                                String str11 = this.f22316j0;
                                String str12 = this.f22317k0;
                                String str13 = this.f22318l0;
                                boolean z18 = this.f22319m0;
                                try {
                                    bh.e eVar = ug.p0.f33590a;
                                    dVar = bh.d.f2868b;
                                    try {
                                        a0Var = new a0(zBooleanValue, str9, zVar2, gVar3, str10, z17, str11, str12, str13, z18, string, c0Var, null);
                                        gVar4 = gVar3;
                                        obj2 = null;
                                        try {
                                            this.I = null;
                                            try {
                                                this.f22303a = gVar4;
                                                this.f22305b = c0Var;
                                                this.f22307c = zVar2;
                                                this.f22309d = list;
                                                this.f22311e = e0Var;
                                                obj2 = null;
                                                this.f22313f = null;
                                                this.D = zBooleanValue;
                                                this.F = i10;
                                                this.E = z8;
                                                i13 = 0;
                                                this.G = 0;
                                                this.H = 5;
                                                if (ug.e0.P(dVar, a0Var, this) != aVar3) {
                                                    z10 = z8;
                                                    zVar3 = zVar2;
                                                    list2 = list;
                                                    z11 = zBooleanValue;
                                                    c0Var2 = c0Var;
                                                    aVar = e0Var;
                                                    gVar2 = gVar4;
                                                    try {
                                                        gVar7 = (xe.g) c0Var2.f26126a;
                                                        qk qkVar = zVar3.f22867c;
                                                        this.I = null;
                                                        this.f22303a = gVar2;
                                                        this.f22305b = c0Var2;
                                                        this.f22307c = zVar3;
                                                        this.f22309d = aVar;
                                                        this.f22311e = null;
                                                        this.f22313f = gVar7;
                                                        this.C = c0Var2;
                                                        this.D = z11;
                                                        this.F = i10;
                                                        this.G = i13;
                                                        this.H = 6;
                                                        qkVar.getClass();
                                                        bh.e eVar2 = ug.p0.f33590a;
                                                        objP = ug.e0.P(bh.d.f2868b, new mk(list2, null, z10, qkVar, null), this);
                                                        if (objP != aVar3) {
                                                            gVar8 = gVar7;
                                                            c0Var3 = c0Var2;
                                                            i15 = i13;
                                                            c0Var2.f26126a = xe.g.a(gVar8, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, (String) objP, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -32769, 63);
                                                            bh.e eVar3 = ug.p0.f33590a;
                                                            dVar2 = bh.d.f2868b;
                                                            wVar = new af.w(zVar3, c0Var3, (ag.c) null, 13);
                                                            this.I = null;
                                                            this.f22303a = gVar2;
                                                            this.f22305b = c0Var3;
                                                            this.f22307c = zVar3;
                                                            this.f22309d = aVar;
                                                            this.f22311e = null;
                                                            this.f22313f = null;
                                                            this.C = null;
                                                            this.D = z11;
                                                            this.F = i10;
                                                            this.G = i15;
                                                            this.H = 7;
                                                            if (ug.e0.P(dVar2, wVar, this) != aVar3) {
                                                                i16 = i10;
                                                                zVar5 = zVar3;
                                                                i17 = i15;
                                                                gVar9 = gVar2;
                                                                aVar2 = aVar;
                                                                z16 = z11;
                                                                c0Var4 = c0Var3;
                                                                try {
                                                                    kjVar = zVar5.f22865a;
                                                                    gVar10 = (xe.g) c0Var4.f26126a;
                                                                    try {
                                                                        this.I = null;
                                                                        this.f22303a = gVar9;
                                                                        this.f22305b = c0Var4;
                                                                        this.f22307c = zVar5;
                                                                        this.f22309d = aVar2;
                                                                        this.f22311e = null;
                                                                        this.D = z16;
                                                                        this.F = i16;
                                                                        this.G = i17;
                                                                        this.H = 8;
                                                                        if (kjVar.c(gVar10, this) != aVar3) {
                                                                            zVar6 = zVar5;
                                                                            gVar2 = gVar9;
                                                                            zVar6.r();
                                                                            obj3 = null;
                                                                            ug.e0.D(zVar6.f22888y, null, null, new a0.j(zVar6, (xe.g) c0Var4.f26126a, (ag.c) null, 29), 3);
                                                                            aVar2.invoke();
                                                                            objI = rVar;
                                                                            zVar = this.L;
                                                                            e1Var = this.K;
                                                                            thB = vf.i.b(objI);
                                                                            if (thB != null) {
                                                                                p4 p4Var = zVar.f22866b;
                                                                                Context context5 = zVar.f22874k;
                                                                                p4Var.getClass();
                                                                                p4.p(context5, gVar2);
                                                                                Log.w("MCDroidServers", "Failed to create server", thB);
                                                                                message = thB.getMessage();
                                                                                if (message == null) {
                                                                                    context = qf.c.f30553c;
                                                                                    if (context != null) {
                                                                                        try {
                                                                                            objI2 = context.getString(R.string.t_a42aa43c2d);
                                                                                        } catch (Throwable th5) {
                                                                                            objI2 = n5.i(th5);
                                                                                        }
                                                                                        if (!(objI2 instanceof vf.h)) {
                                                                                            obj3 = objI2;
                                                                                        }
                                                                                        str = (String) obj3;
                                                                                        if (str == null) {
                                                                                            message = "Server could not be created.";
                                                                                        } else {
                                                                                            message = str;
                                                                                        }
                                                                                    } else {
                                                                                        message = "Server could not be created.";
                                                                                    }
                                                                                }
                                                                                e1Var.invoke(message);
                                                                                break;
                                                                            }
                                                                            return rVar;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        obj3 = null;
                                                                        gVar2 = gVar9;
                                                                        objI = n5.i(th);
                                                                    }
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    obj3 = null;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        obj3 = null;
                                                        objI = n5.i(th);
                                                    }
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                obj3 = null;
                                                gVar2 = gVar4;
                                                objI = n5.i(th);
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            obj3 = obj2;
                                            gVar2 = gVar4;
                                            objI = n5.i(th);
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        gVar4 = gVar3;
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    gVar4 = gVar3;
                                }
                            }
                            break;
                        }
                        return aVar3;
                    case 1:
                        n5.y(obj);
                        objK = obj;
                        zBooleanValue = ((Boolean) objK).booleanValue();
                        if (!this.M.f5466e) {
                        }
                        z zVar11 = this.L;
                        i4 = this.N;
                        zVar11.getClass();
                        if (zBooleanValue) {
                            iN = l3.n(i4, 2, 10);
                        } else {
                            iN = l3.n(i4, 2, 5);
                        }
                        i10 = iN;
                        string = sg.k.V0(this.O).toString();
                        if (sg.k.s0(string)) {
                            context2 = qf.c.f30553c;
                            if (context2 != null) {
                                objI3 = context2.getString(R.string.t_2b643f8656);
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                str4 = (String) objI3;
                                if (str4 == null) {
                                    str4 = "Pending Server";
                                }
                            } else {
                                str4 = "Pending Server";
                            }
                            str2 = str4;
                        } else {
                            str2 = string;
                        }
                        String strName2 = this.M.name();
                        alVar = this.P;
                        if (alVar != null) {
                            JSONObject jSONObjectPut3 = new JSONObject().put("schema", 1).put("preset", alVar.f3261a.name()).put("minecraft", alVar.f3262b);
                            ne neVar3 = alVar.f3263c;
                            JSONObject jSONObjectPut4 = jSONObjectPut3.put("coreVersion", neVar3.f4435b).put("coreRelease", neVar3.f4436c);
                            ne neVar4 = alVar.f3264d;
                            String string3 = jSONObjectPut4.put("addonVersion", neVar4.f4435b).put("addonRelease", neVar4.f4436c).put("sha512", neVar4.f4442i).toString();
                            kotlin.jvm.internal.m.e(string3, "toString(...)");
                            str3 = string3;
                        } else {
                            str3 = null;
                        }
                        if (zBooleanValue) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        z zVar12 = this.L;
                        int i110 = this.R;
                        zVar12.getClass();
                        if (zBooleanValue) {
                            i11 = 8;
                        } else {
                            i11 = 4;
                        }
                        int iN4 = l3.n(i110, 2, Math.min(i11, i10));
                        z zVar13 = this.L;
                        i12 = this.S;
                        zVar13.getClass();
                        if (zBooleanValue) {
                            iN2 = l3.n(i12, 1, 20);
                        } else {
                            iN2 = l3.n(i12, 1, 10);
                        }
                        int i111 = iN2;
                        z zVar14 = this.L;
                        String str14 = this.T;
                        zVar14.getClass();
                        gVar3 = new xe.g(null, str2, this.J, 0, i10, iN4, i111, this.U, this.V, z.u(str14), this.W, this.X, z2, this.Y, this.Z, null, null, null, strName2, str3, this.f22304a0, -1671155, 7);
                        c0Var = new kotlin.jvm.internal.c0();
                        c0Var.f26126a = gVar3;
                        if (this.f22306b0 != null) {
                            b5.l lVarB2 = this.L.f22865a.b();
                            this.I = null;
                            this.f22303a = gVar3;
                            this.f22305b = null;
                            this.D = zBooleanValue;
                            this.F = i10;
                            this.H = 2;
                            objO = xg.k.o(lVarB2, this);
                            if (objO != aVar3) {
                                z12 = zBooleanValue;
                                gVar5 = gVar3;
                                iterable = (Iterable) objO;
                                if (iterable instanceof Collection) {
                                    i14 = 0;
                                    while (r0.hasNext()) {
                                        kotlin.jvm.internal.m.f(config, "config");
                                        if (!xe.h.a(config)) {
                                        }
                                    }
                                } else {
                                    i14 = 0;
                                    while (r0.hasNext()) {
                                        kotlin.jvm.internal.m.f(config, "config");
                                        if (!xe.h.a(config)) {
                                        }
                                    }
                                }
                                ve.d0 d0Var3 = this.L.f22873i;
                                this.I = null;
                                this.f22303a = gVar5;
                                this.f22305b = null;
                                this.D = z12;
                                this.F = i10;
                                this.G = i14;
                                this.H = 3;
                                objH = d0Var3.h(this);
                                if (objH != aVar3) {
                                    gVar6 = gVar5;
                                    z13 = z12;
                                    if (i14 >= ((Number) objH).intValue()) {
                                        xg.h1 h1Var2 = this.L.D;
                                        bd bdVar2 = bd.f3310f;
                                        context3 = qf.c.f30553c;
                                        if (context3 != null) {
                                            objI5 = context3.getString(R.string.t_b9f59727c7);
                                            if (objI5 instanceof vf.h) {
                                                objI5 = null;
                                            }
                                            str7 = (String) objI5;
                                            if (str7 == null) {
                                                str7 = "No server slot available.";
                                            }
                                        } else {
                                            str7 = "No server slot available.";
                                        }
                                        cd cdVar2 = new cd(bdVar2, 0L, null, str7, 6);
                                        h1Var2.getClass();
                                        h1Var2.k(null, cdVar2);
                                        return rVar;
                                    }
                                    zVar4 = this.L;
                                    gVarA = xe.g.a(gVar6, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, this.f22306b0, false, null, null, null, null, null, null, null, null, null, null, null, -1048577, 63);
                                    list3 = this.f22308c0;
                                    str6 = this.f22310d0;
                                    z14 = this.f22312e0;
                                    list4 = this.f22314f0;
                                    z15 = this.g0;
                                    alVar2 = this.P;
                                    bool = this.h0;
                                    this.I = null;
                                    this.f22303a = null;
                                    this.f22305b = null;
                                    this.D = z13;
                                    this.F = i10;
                                    this.H = 4;
                                    if (z.c(zVar4, gVarA, list3, str6, z13, z14, list4, z15, alVar2, bool, this) != aVar3) {
                                        return rVar;
                                    }
                                }
                            }
                        } else {
                            zVar2 = this.L;
                            list = this.f22308c0;
                            z8 = this.W;
                            e0Var = this.f22315i0;
                            String str15 = this.f22310d0;
                            String str16 = this.Y;
                            boolean z19 = this.f22312e0;
                            String str17 = this.f22316j0;
                            String str18 = this.f22317k0;
                            String str19 = this.f22318l0;
                            boolean z110 = this.f22319m0;
                            bh.e eVar4 = ug.p0.f33590a;
                            dVar = bh.d.f2868b;
                            a0Var = new a0(zBooleanValue, str15, zVar2, gVar3, str16, z19, str17, str18, str19, z110, string, c0Var, null);
                            gVar4 = gVar3;
                            obj2 = null;
                            this.I = null;
                            this.f22303a = gVar4;
                            this.f22305b = c0Var;
                            this.f22307c = zVar2;
                            this.f22309d = list;
                            this.f22311e = e0Var;
                            obj2 = null;
                            this.f22313f = null;
                            this.D = zBooleanValue;
                            this.F = i10;
                            this.E = z8;
                            i13 = 0;
                            this.G = 0;
                            this.H = 5;
                            if (ug.e0.P(dVar, a0Var, this) != aVar3) {
                                z10 = z8;
                                zVar3 = zVar2;
                                list2 = list;
                                z11 = zBooleanValue;
                                c0Var2 = c0Var;
                                aVar = e0Var;
                                gVar2 = gVar4;
                                gVar7 = (xe.g) c0Var2.f26126a;
                                qk qkVar2 = zVar3.f22867c;
                                this.I = null;
                                this.f22303a = gVar2;
                                this.f22305b = c0Var2;
                                this.f22307c = zVar3;
                                this.f22309d = aVar;
                                this.f22311e = null;
                                this.f22313f = gVar7;
                                this.C = c0Var2;
                                this.D = z11;
                                this.F = i10;
                                this.G = i13;
                                this.H = 6;
                                qkVar2.getClass();
                                bh.e eVar5 = ug.p0.f33590a;
                                objP = ug.e0.P(bh.d.f2868b, new mk(list2, null, z10, qkVar2, null), this);
                                if (objP != aVar3) {
                                    gVar8 = gVar7;
                                    c0Var3 = c0Var2;
                                    i15 = i13;
                                    c0Var2.f26126a = xe.g.a(gVar8, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, (String) objP, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -32769, 63);
                                    bh.e eVar6 = ug.p0.f33590a;
                                    dVar2 = bh.d.f2868b;
                                    wVar = new af.w(zVar3, c0Var3, (ag.c) null, 13);
                                    this.I = null;
                                    this.f22303a = gVar2;
                                    this.f22305b = c0Var3;
                                    this.f22307c = zVar3;
                                    this.f22309d = aVar;
                                    this.f22311e = null;
                                    this.f22313f = null;
                                    this.C = null;
                                    this.D = z11;
                                    this.F = i10;
                                    this.G = i15;
                                    this.H = 7;
                                    if (ug.e0.P(dVar2, wVar, this) != aVar3) {
                                        i16 = i10;
                                        zVar5 = zVar3;
                                        i17 = i15;
                                        gVar9 = gVar2;
                                        aVar2 = aVar;
                                        z16 = z11;
                                        c0Var4 = c0Var3;
                                        kjVar = zVar5.f22865a;
                                        gVar10 = (xe.g) c0Var4.f26126a;
                                        this.I = null;
                                        this.f22303a = gVar9;
                                        this.f22305b = c0Var4;
                                        this.f22307c = zVar5;
                                        this.f22309d = aVar2;
                                        this.f22311e = null;
                                        this.D = z16;
                                        this.F = i16;
                                        this.G = i17;
                                        this.H = 8;
                                        if (kjVar.c(gVar10, this) != aVar3) {
                                            zVar6 = zVar5;
                                            gVar2 = gVar9;
                                            zVar6.r();
                                            obj3 = null;
                                            ug.e0.D(zVar6.f22888y, null, null, new a0.j(zVar6, (xe.g) c0Var4.f26126a, (ag.c) null, 29), 3);
                                            aVar2.invoke();
                                            objI = rVar;
                                            zVar = this.L;
                                            e1Var = this.K;
                                            thB = vf.i.b(objI);
                                            if (thB != null) {
                                                p4 p4Var2 = zVar.f22866b;
                                                Context context6 = zVar.f22874k;
                                                p4Var2.getClass();
                                                p4.p(context6, gVar2);
                                                Log.w("MCDroidServers", "Failed to create server", thB);
                                                message = thB.getMessage();
                                                if (message == null) {
                                                    context = qf.c.f30553c;
                                                    if (context != null) {
                                                        objI2 = context.getString(R.string.t_a42aa43c2d);
                                                        if (!(objI2 instanceof vf.h)) {
                                                            obj3 = objI2;
                                                        }
                                                        str = (String) obj3;
                                                        if (str == null) {
                                                            message = "Server could not be created.";
                                                        } else {
                                                            message = str;
                                                        }
                                                    } else {
                                                        message = "Server could not be created.";
                                                    }
                                                }
                                                e1Var.invoke(message);
                                            }
                                            return rVar;
                                        }
                                    }
                                }
                            }
                        }
                        return aVar3;
                    case 2:
                        int i20 = this.F;
                        boolean z20 = this.D;
                        gVar5 = this.f22303a;
                        n5.y(obj);
                        z12 = z20;
                        i10 = i20;
                        objO = obj;
                        iterable = (Iterable) objO;
                        if (iterable instanceof Collection) {
                            i14 = 0;
                            while (r0.hasNext()) {
                                kotlin.jvm.internal.m.f(config, "config");
                                if (!xe.h.a(config)) {
                                }
                            }
                        } else {
                            i14 = 0;
                            while (r0.hasNext()) {
                                kotlin.jvm.internal.m.f(config, "config");
                                if (!xe.h.a(config)) {
                                }
                            }
                        }
                        ve.d0 d0Var4 = this.L.f22873i;
                        this.I = null;
                        this.f22303a = gVar5;
                        this.f22305b = null;
                        this.D = z12;
                        this.F = i10;
                        this.G = i14;
                        this.H = 3;
                        objH = d0Var4.h(this);
                        if (objH != aVar3) {
                            gVar6 = gVar5;
                            z13 = z12;
                            if (i14 >= ((Number) objH).intValue()) {
                                xg.h1 h1Var3 = this.L.D;
                                bd bdVar3 = bd.f3310f;
                                context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    objI5 = context3.getString(R.string.t_b9f59727c7);
                                    if (objI5 instanceof vf.h) {
                                        objI5 = null;
                                    }
                                    str7 = (String) objI5;
                                    if (str7 == null) {
                                        str7 = "No server slot available.";
                                    }
                                } else {
                                    str7 = "No server slot available.";
                                }
                                cd cdVar3 = new cd(bdVar3, 0L, null, str7, 6);
                                h1Var3.getClass();
                                h1Var3.k(null, cdVar3);
                                return rVar;
                            }
                            zVar4 = this.L;
                            gVarA = xe.g.a(gVar6, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, this.f22306b0, false, null, null, null, null, null, null, null, null, null, null, null, -1048577, 63);
                            list3 = this.f22308c0;
                            str6 = this.f22310d0;
                            z14 = this.f22312e0;
                            list4 = this.f22314f0;
                            z15 = this.g0;
                            alVar2 = this.P;
                            bool = this.h0;
                            this.I = null;
                            this.f22303a = null;
                            this.f22305b = null;
                            this.D = z13;
                            this.F = i10;
                            this.H = 4;
                            if (z.c(zVar4, gVarA, list3, str6, z13, z14, list4, z15, alVar2, bool, this) != aVar3) {
                                return rVar;
                            }
                        }
                        return aVar3;
                    case 3:
                        int i21 = this.G;
                        i10 = this.F;
                        z12 = this.D;
                        gVar5 = this.f22303a;
                        n5.y(obj);
                        i14 = i21;
                        objH = obj;
                        gVar6 = gVar5;
                        z13 = z12;
                        if (i14 >= ((Number) objH).intValue()) {
                            xg.h1 h1Var4 = this.L.D;
                            bd bdVar4 = bd.f3310f;
                            context3 = qf.c.f30553c;
                            if (context3 != null) {
                                objI5 = context3.getString(R.string.t_b9f59727c7);
                                if (objI5 instanceof vf.h) {
                                    objI5 = null;
                                }
                                str7 = (String) objI5;
                                if (str7 == null) {
                                    str7 = "No server slot available.";
                                }
                            } else {
                                str7 = "No server slot available.";
                            }
                            cd cdVar4 = new cd(bdVar4, 0L, null, str7, 6);
                            h1Var4.getClass();
                            h1Var4.k(null, cdVar4);
                            return rVar;
                        }
                        zVar4 = this.L;
                        gVarA = xe.g.a(gVar6, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, this.f22306b0, false, null, null, null, null, null, null, null, null, null, null, null, -1048577, 63);
                        list3 = this.f22308c0;
                        str6 = this.f22310d0;
                        z14 = this.f22312e0;
                        list4 = this.f22314f0;
                        z15 = this.g0;
                        alVar2 = this.P;
                        bool = this.h0;
                        this.I = null;
                        this.f22303a = null;
                        this.f22305b = null;
                        this.D = z13;
                        this.F = i10;
                        this.H = 4;
                        if (z.c(zVar4, gVarA, list3, str6, z13, z14, list4, z15, alVar2, bool, this) != aVar3) {
                            return aVar3;
                        }
                        return rVar;
                    case 4:
                        n5.y(obj);
                        return rVar;
                    case 5:
                        i13 = this.G;
                        boolean z21 = this.E;
                        i10 = this.F;
                        z11 = this.D;
                        af.e0 e0Var2 = this.f22311e;
                        List list5 = (List) this.f22309d;
                        zVar3 = this.f22307c;
                        kotlin.jvm.internal.c0 c0Var6 = this.f22305b;
                        xe.g gVar11 = this.f22303a;
                        n5.y(obj);
                        z10 = z21;
                        list2 = list5;
                        gVar2 = gVar11;
                        aVar = e0Var2;
                        c0Var2 = c0Var6;
                        gVar7 = (xe.g) c0Var2.f26126a;
                        qk qkVar3 = zVar3.f22867c;
                        this.I = null;
                        this.f22303a = gVar2;
                        this.f22305b = c0Var2;
                        this.f22307c = zVar3;
                        this.f22309d = aVar;
                        this.f22311e = null;
                        this.f22313f = gVar7;
                        this.C = c0Var2;
                        this.D = z11;
                        this.F = i10;
                        this.G = i13;
                        this.H = 6;
                        qkVar3.getClass();
                        bh.e eVar7 = ug.p0.f33590a;
                        objP = ug.e0.P(bh.d.f2868b, new mk(list2, null, z10, qkVar3, null), this);
                        if (objP != aVar3) {
                            gVar8 = gVar7;
                            c0Var3 = c0Var2;
                            i15 = i13;
                            c0Var2.f26126a = xe.g.a(gVar8, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, (String) objP, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -32769, 63);
                            bh.e eVar8 = ug.p0.f33590a;
                            dVar2 = bh.d.f2868b;
                            wVar = new af.w(zVar3, c0Var3, (ag.c) null, 13);
                            this.I = null;
                            this.f22303a = gVar2;
                            this.f22305b = c0Var3;
                            this.f22307c = zVar3;
                            this.f22309d = aVar;
                            this.f22311e = null;
                            this.f22313f = null;
                            this.C = null;
                            this.D = z11;
                            this.F = i10;
                            this.G = i15;
                            this.H = 7;
                            if (ug.e0.P(dVar2, wVar, this) != aVar3) {
                                i16 = i10;
                                zVar5 = zVar3;
                                i17 = i15;
                                gVar9 = gVar2;
                                aVar2 = aVar;
                                z16 = z11;
                                c0Var4 = c0Var3;
                                kjVar = zVar5.f22865a;
                                gVar10 = (xe.g) c0Var4.f26126a;
                                this.I = null;
                                this.f22303a = gVar9;
                                this.f22305b = c0Var4;
                                this.f22307c = zVar5;
                                this.f22309d = aVar2;
                                this.f22311e = null;
                                this.D = z16;
                                this.F = i16;
                                this.G = i17;
                                this.H = 8;
                                if (kjVar.c(gVar10, this) != aVar3) {
                                    zVar6 = zVar5;
                                    gVar2 = gVar9;
                                    zVar6.r();
                                    obj3 = null;
                                    ug.e0.D(zVar6.f22888y, null, null, new a0.j(zVar6, (xe.g) c0Var4.f26126a, (ag.c) null, 29), 3);
                                    aVar2.invoke();
                                    objI = rVar;
                                    zVar = this.L;
                                    e1Var = this.K;
                                    thB = vf.i.b(objI);
                                    if (thB != null) {
                                        p4 p4Var3 = zVar.f22866b;
                                        Context context7 = zVar.f22874k;
                                        p4Var3.getClass();
                                        p4.p(context7, gVar2);
                                        Log.w("MCDroidServers", "Failed to create server", thB);
                                        message = thB.getMessage();
                                        if (message == null) {
                                            context = qf.c.f30553c;
                                            if (context != null) {
                                                objI2 = context.getString(R.string.t_a42aa43c2d);
                                                if (!(objI2 instanceof vf.h)) {
                                                    obj3 = objI2;
                                                }
                                                str = (String) obj3;
                                                if (str == null) {
                                                    message = "Server could not be created.";
                                                } else {
                                                    message = str;
                                                }
                                            } else {
                                                message = "Server could not be created.";
                                            }
                                        }
                                        e1Var.invoke(message);
                                    }
                                    return rVar;
                                }
                            }
                        }
                        return aVar3;
                    case 6:
                        i15 = this.G;
                        i10 = this.F;
                        z11 = this.D;
                        c0Var2 = this.C;
                        xe.g gVar12 = this.f22313f;
                        aVar = (kg.a) this.f22309d;
                        zVar3 = this.f22307c;
                        c0Var3 = this.f22305b;
                        xe.g gVar13 = this.f22303a;
                        n5.y(obj);
                        objP = obj;
                        gVar8 = gVar12;
                        gVar2 = gVar13;
                        c0Var2.f26126a = xe.g.a(gVar8, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, (String) objP, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -32769, 63);
                        bh.e eVar9 = ug.p0.f33590a;
                        dVar2 = bh.d.f2868b;
                        wVar = new af.w(zVar3, c0Var3, (ag.c) null, 13);
                        this.I = null;
                        this.f22303a = gVar2;
                        this.f22305b = c0Var3;
                        this.f22307c = zVar3;
                        this.f22309d = aVar;
                        this.f22311e = null;
                        this.f22313f = null;
                        this.C = null;
                        this.D = z11;
                        this.F = i10;
                        this.G = i15;
                        this.H = 7;
                        if (ug.e0.P(dVar2, wVar, this) != aVar3) {
                            i16 = i10;
                            zVar5 = zVar3;
                            i17 = i15;
                            gVar9 = gVar2;
                            aVar2 = aVar;
                            z16 = z11;
                            c0Var4 = c0Var3;
                            kjVar = zVar5.f22865a;
                            gVar10 = (xe.g) c0Var4.f26126a;
                            this.I = null;
                            this.f22303a = gVar9;
                            this.f22305b = c0Var4;
                            this.f22307c = zVar5;
                            this.f22309d = aVar2;
                            this.f22311e = null;
                            this.D = z16;
                            this.F = i16;
                            this.G = i17;
                            this.H = 8;
                            if (kjVar.c(gVar10, this) != aVar3) {
                                zVar6 = zVar5;
                                gVar2 = gVar9;
                                zVar6.r();
                                obj3 = null;
                                ug.e0.D(zVar6.f22888y, null, null, new a0.j(zVar6, (xe.g) c0Var4.f26126a, (ag.c) null, 29), 3);
                                aVar2.invoke();
                                objI = rVar;
                                zVar = this.L;
                                e1Var = this.K;
                                thB = vf.i.b(objI);
                                if (thB != null) {
                                    p4 p4Var4 = zVar.f22866b;
                                    Context context8 = zVar.f22874k;
                                    p4Var4.getClass();
                                    p4.p(context8, gVar2);
                                    Log.w("MCDroidServers", "Failed to create server", thB);
                                    message = thB.getMessage();
                                    if (message == null) {
                                        context = qf.c.f30553c;
                                        if (context != null) {
                                            objI2 = context.getString(R.string.t_a42aa43c2d);
                                            if (!(objI2 instanceof vf.h)) {
                                                obj3 = objI2;
                                            }
                                            str = (String) obj3;
                                            if (str == null) {
                                                message = "Server could not be created.";
                                            } else {
                                                message = str;
                                            }
                                        } else {
                                            message = "Server could not be created.";
                                        }
                                    }
                                    e1Var.invoke(message);
                                }
                                return rVar;
                            }
                        }
                        return aVar3;
                    case 7:
                        int i22 = this.G;
                        int i23 = this.F;
                        boolean z22 = this.D;
                        kg.a aVar4 = (kg.a) this.f22309d;
                        zVar5 = this.f22307c;
                        kotlin.jvm.internal.c0 c0Var7 = this.f22305b;
                        gVar9 = this.f22303a;
                        try {
                            n5.y(obj);
                            i16 = i23;
                            z16 = z22;
                            c0Var4 = c0Var7;
                            i17 = i22;
                            aVar2 = aVar4;
                            kjVar = zVar5.f22865a;
                            gVar10 = (xe.g) c0Var4.f26126a;
                            this.I = null;
                            this.f22303a = gVar9;
                            this.f22305b = c0Var4;
                            this.f22307c = zVar5;
                            this.f22309d = aVar2;
                            this.f22311e = null;
                            this.D = z16;
                            this.F = i16;
                            this.G = i17;
                            this.H = 8;
                            if (kjVar.c(gVar10, this) != aVar3) {
                                zVar6 = zVar5;
                                gVar2 = gVar9;
                                zVar6.r();
                                obj3 = null;
                                ug.e0.D(zVar6.f22888y, null, null, new a0.j(zVar6, (xe.g) c0Var4.f26126a, (ag.c) null, 29), 3);
                                aVar2.invoke();
                                objI = rVar;
                                zVar = this.L;
                                e1Var = this.K;
                                thB = vf.i.b(objI);
                                if (thB != null) {
                                    p4 p4Var5 = zVar.f22866b;
                                    Context context9 = zVar.f22874k;
                                    p4Var5.getClass();
                                    p4.p(context9, gVar2);
                                    Log.w("MCDroidServers", "Failed to create server", thB);
                                    message = thB.getMessage();
                                    if (message == null) {
                                        context = qf.c.f30553c;
                                        if (context != null) {
                                            objI2 = context.getString(R.string.t_a42aa43c2d);
                                            if (!(objI2 instanceof vf.h)) {
                                                obj3 = objI2;
                                            }
                                            str = (String) obj3;
                                            if (str == null) {
                                                message = "Server could not be created.";
                                            } else {
                                                message = str;
                                            }
                                        } else {
                                            message = "Server could not be created.";
                                        }
                                    }
                                    e1Var.invoke(message);
                                }
                                return rVar;
                            }
                            return aVar3;
                        } catch (Throwable th13) {
                            th = th13;
                            gVar2 = gVar9;
                            objI = n5.i(th);
                            zVar = this.L;
                            e1Var = this.K;
                            thB = vf.i.b(objI);
                            if (thB != null) {
                                p4 p4Var6 = zVar.f22866b;
                                Context context10 = zVar.f22874k;
                                p4Var6.getClass();
                                p4.p(context10, gVar2);
                                Log.w("MCDroidServers", "Failed to create server", thB);
                                message = thB.getMessage();
                                if (message == null) {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        objI2 = context.getString(R.string.t_a42aa43c2d);
                                        if (!(objI2 instanceof vf.h)) {
                                            obj3 = objI2;
                                        }
                                        str = (String) obj3;
                                        if (str == null) {
                                            message = "Server could not be created.";
                                        } else {
                                            message = str;
                                        }
                                    } else {
                                        message = "Server could not be created.";
                                    }
                                }
                                e1Var.invoke(message);
                            }
                            return rVar;
                        }
                    case 8:
                        aVar2 = (kg.a) this.f22309d;
                        zVar6 = this.f22307c;
                        c0Var4 = this.f22305b;
                        gVar2 = this.f22303a;
                        n5.y(obj);
                        zVar6.r();
                        obj3 = null;
                        ug.e0.D(zVar6.f22888y, null, null, new a0.j(zVar6, (xe.g) c0Var4.f26126a, (ag.c) null, 29), 3);
                        aVar2.invoke();
                        objI = rVar;
                        zVar = this.L;
                        e1Var = this.K;
                        thB = vf.i.b(objI);
                        if (thB != null) {
                            p4 p4Var7 = zVar.f22866b;
                            Context context11 = zVar.f22874k;
                            p4Var7.getClass();
                            p4.p(context11, gVar2);
                            Log.w("MCDroidServers", "Failed to create server", thB);
                            message = thB.getMessage();
                            if (message == null) {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI2 = context.getString(R.string.t_a42aa43c2d);
                                    if (!(objI2 instanceof vf.h)) {
                                        obj3 = objI2;
                                    }
                                    str = (String) obj3;
                                    if (str == null) {
                                        message = "Server could not be created.";
                                    } else {
                                        message = str;
                                    }
                                } else {
                                    message = "Server could not be created.";
                                }
                            }
                            e1Var.invoke(message);
                        }
                        return rVar;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th14) {
                th = th14;
            }
        } catch (Throwable th15) {
            th = th15;
            gVar2 = gVar;
        }
    }
}
