package gf;

import android.content.Context;
import android.util.Log;
import cf.be;
import cf.ge;
import cf.je;
import cf.ke;
import cf.le;
import cf.n5;
import cf.wa;
import cf.xd;
import com.fatfrog.mchost.R;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.json.JSONException;
import qf.w5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wa f22771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cf.g3 f22772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xg.h1 f22773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xg.s0 f22774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ug.b2 f22775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ug.b2 f22776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ug.b2 f22777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ug.b2 f22778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ug.b2 f22779i;

    public u(wa repository, cf.g3 curseForge) {
        kotlin.jvm.internal.m.f(repository, "repository");
        kotlin.jvm.internal.m.f(curseForge, "curseForge");
        this.f22771a = repository;
        this.f22772b = curseForge;
        xg.h1 h1VarC = xg.k.c(new m(null, 67108863));
        this.f22773c = h1VarC;
        this.f22774d = new xg.s0(h1VarC);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x018f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0191  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ae A[Catch: Exception -> 0x01e7, CancellationException -> 0x033d, TryCatch #4 {CancellationException -> 0x033d, blocks: (B:17:0x0050, B:93:0x0284, B:94:0x028f, B:96:0x029c, B:98:0x02a0, B:101:0x02a5, B:102:0x02d7, B:24:0x0077, B:87:0x0258, B:89:0x025e, B:30:0x0091, B:78:0x022d, B:33:0x00a6, B:54:0x0196, B:55:0x01a1, B:57:0x01ae, B:60:0x01b3, B:63:0x01ea, B:38:0x00c2, B:50:0x0167, B:45:0x0119, B:47:0x013d, B:68:0x01f5, B:73:0x020e, B:83:0x0234), top: B:126:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Code duplicated, block: B:92:0x027a  */
    /* JADX WARN: Code duplicated, block: B:96:0x029c A[Catch: Exception -> 0x0230, CancellationException -> 0x033d, TryCatch #0 {Exception -> 0x0230, blocks: (B:93:0x0284, B:94:0x028f, B:96:0x029c, B:98:0x02a0, B:101:0x02a5, B:102:0x02d7, B:89:0x025e, B:78:0x022d), top: B:120:0x022d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [cf.wa] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object a(u uVar, String str, String str2, int i4, cg.c cVar) throws Throwable {
        r rVar;
        ?? r7;
        ?? r10;
        ?? r11;
        Object value;
        m mVarA;
        boolean z2;
        ke keVar;
        String str3;
        int i10;
        xd xdVar;
        ke keVar2;
        boolean z8;
        String str4;
        xd xdVar2;
        ke keVar3;
        xd xdVar3;
        String str5;
        String str6;
        cf.i1 i1Var;
        Object objP;
        cf.i1 i1Var2;
        int i11;
        ke keVar4;
        String str7;
        String str8;
        List list;
        Object value2;
        m mVarA2;
        je jeVar;
        ?? r12;
        ?? r13;
        Object objV;
        boolean z10;
        je jeVar2;
        int i12;
        xd xdVar4;
        ke keVar5;
        List list2;
        Object value3;
        m mVarA3;
        String str9 = str;
        String str10 = str2;
        xg.h1 h1Var = uVar.f22773c;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i13 = rVar.G;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                rVar.G = i13 - Integer.MIN_VALUE;
            } else {
                rVar = new r(uVar, cVar);
            }
        } else {
            rVar = new r(uVar, cVar);
        }
        r rVar2 = rVar;
        Object objK = rVar2.E;
        bg.a aVar = bg.a.f2840a;
        int i14 = rVar2.G;
        ?? r14 = 3;
        ag.c cVar2 = null;
        try {
            try {
                try {
                    if (i14 == 0) {
                        n5.y(objK);
                        String str11 = str9;
                        String str12 = str10;
                        while (true) {
                            Object value4 = h1Var.getValue();
                            if (h1Var.i(value4, m.a((m) value4, null, null, 0, 0, 0, true, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108671))) {
                                try {
                                    break;
                                } catch (Exception e10) {
                                    e = e10;
                                    r11 = str;
                                    r10 = str2;
                                    ug.e0.o(rVar2.getContext());
                                    do {
                                        value = h1Var.getValue();
                                        mVarA = (m) value;
                                        if (kotlin.jvm.internal.m.a(mVarA.f22630a, r11)) {
                                            mVarA = m.a(mVarA, null, null, 0, 0, 0, false, f(e), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108671);
                                        }
                                    } while (!h1Var.i(value, mVarA));
                                }
                            } else {
                                str11 = str;
                                str12 = str2;
                            }
                        }
                        z2 = ((m) h1Var.getValue()).f22647s;
                        ke keVar6 = ((m) h1Var.getValue()).f22653y;
                        xd xdVar5 = ((m) h1Var.getValue()).f22654z;
                        if (((m) h1Var.getValue()).f22648t) {
                            cf.g3 g3Var = uVar.f22772b;
                            ke keVarC = ((m) h1Var.getValue()).c();
                            rVar2.f22725a = str11;
                            rVar2.f22726b = str12;
                            rVar2.f22727c = keVar6;
                            rVar2.f22728d = xdVar5;
                            rVar2.C = i4;
                            rVar2.D = z2;
                            rVar2.G = 1;
                            keVar3 = keVar6;
                            objK = g3Var.c(str11, str12, i4, keVarC, xdVar5, rVar2);
                            xdVar3 = xdVar5;
                            str6 = str11;
                            str5 = str12;
                            if (objK != aVar) {
                                i1Var = (cf.i1) objK;
                                cf.g3 g3Var2 = uVar.f22772b;
                                rVar2.f22725a = str6;
                                rVar2.f22726b = str5;
                                rVar2.f22727c = keVar3;
                                rVar2.f22728d = xdVar3;
                                rVar2.f22729e = i1Var;
                                rVar2.C = i4;
                                rVar2.D = z2;
                                rVar2.G = 2;
                                g3Var2.getClass();
                                bh.e eVar = ug.p0.f33590a;
                                objP = ug.e0.P(bh.d.f2868b, new af.k2(g3Var2, str6, cVar2, 12), rVar2);
                                if (objP != aVar) {
                                    objK = objP;
                                    i1Var2 = i1Var;
                                    i11 = i4;
                                    keVar4 = keVar3;
                                    str8 = str6;
                                    str7 = str5;
                                    list = (List) objK;
                                    ug.e0.o(rVar2.getContext());
                                    do {
                                        value2 = h1Var.getValue();
                                        mVarA2 = (m) value2;
                                        if (!e(str8, str7, keVar4, xdVar3, mVarA2)) {
                                            mVarA2 = m.a(mVarA2, null, wf.t.f35060a, i1Var2.f3955b, i11 + 20, i11, false, null, null, false, false, null, null, 0L, null, null, false, false, false, i1Var2.f3954a, null, list, null, null, null, 61865859);
                                        }
                                    } while (!h1Var.i(value2, mVarA2));
                                }
                            }
                        } else {
                            keVar = keVar6;
                            ke keVar7 = (keVar == null || !v6.a.r(((m) h1Var.getValue()).e(), str12).contains(keVar)) ? null : keVar;
                            if (z2) {
                                ke keVar8 = keVar7;
                                wa waVar = uVar.f22771a;
                                rVar2.f22725a = str11;
                                rVar2.f22726b = str12;
                                rVar2.f22727c = keVar;
                                rVar2.f22728d = xdVar5;
                                rVar2.f22729e = null;
                                rVar2.C = i4;
                                rVar2.D = z2;
                                rVar2.G = 3;
                                objK = waVar.L(str11, str12, i4, keVar8, xdVar5, rVar2);
                                xdVar2 = xdVar5;
                                if (objK != aVar) {
                                    r14 = str11;
                                    z8 = z2;
                                    r7 = str12;
                                    jeVar = (je) objK;
                                    r13 = r7;
                                    r12 = r14;
                                    ?? r15 = uVar.f22771a;
                                    rVar2.f22725a = r12;
                                    rVar2.f22726b = r13;
                                    rVar2.f22727c = keVar;
                                    rVar2.f22728d = xdVar2;
                                    rVar2.f22729e = null;
                                    rVar2.f22730f = jeVar;
                                    rVar2.C = i4;
                                    rVar2.D = z8;
                                    rVar2.G = 5;
                                    objV = r15.v(r12, rVar2);
                                    if (objV != aVar) {
                                        je jeVar3 = jeVar;
                                        objK = objV;
                                        z10 = z8;
                                        jeVar2 = jeVar3;
                                        i12 = i4;
                                        xdVar4 = xdVar2;
                                        keVar5 = keVar;
                                        r7 = r13;
                                        r14 = r12;
                                        list2 = (List) objK;
                                        ug.e0.o(rVar2.getContext());
                                        do {
                                            value3 = h1Var.getValue();
                                            mVarA3 = (m) value3;
                                            if (!e(r14, r7, keVar5, xdVar4, mVarA3)) {
                                                mVarA3 = m.a(mVarA3, null, jeVar2.f4065a, jeVar2.f4066b, i12 + 20, i12, false, null, null, false, false, null, list2, 0L, null, null, false, false, false, null, null, null, null, null, null, 67104643);
                                            }
                                        } while (!h1Var.i(value3, mVarA3));
                                    }
                                }
                            } else {
                                ke keVar9 = keVar7;
                                wa waVar2 = uVar.f22771a;
                                rVar2.f22725a = str11;
                                rVar2.f22726b = str12;
                                rVar2.f22727c = keVar;
                                rVar2.f22728d = xdVar5;
                                rVar2.f22729e = null;
                                rVar2.C = i4;
                                rVar2.D = z2;
                                rVar2.G = 4;
                                objK = waVar2.K(str11, str12, i4, keVar9, xdVar5, rVar2);
                                if (objK != aVar) {
                                    str3 = str;
                                    i10 = i4;
                                    xdVar = xdVar5;
                                    keVar2 = keVar;
                                    z8 = z2;
                                    str4 = str2;
                                    jeVar = (je) objK;
                                    keVar = keVar2;
                                    xdVar2 = xdVar;
                                    i4 = i10;
                                    r13 = str4;
                                    r12 = str3;
                                    ?? r16 = uVar.f22771a;
                                    rVar2.f22725a = r12;
                                    rVar2.f22726b = r13;
                                    rVar2.f22727c = keVar;
                                    rVar2.f22728d = xdVar2;
                                    rVar2.f22729e = null;
                                    rVar2.f22730f = jeVar;
                                    rVar2.C = i4;
                                    rVar2.D = z8;
                                    rVar2.G = 5;
                                    objV = r16.v(r12, rVar2);
                                    if (objV != aVar) {
                                        je jeVar4 = jeVar;
                                        objK = objV;
                                        z10 = z8;
                                        jeVar2 = jeVar4;
                                        i12 = i4;
                                        xdVar4 = xdVar2;
                                        keVar5 = keVar;
                                        r7 = r13;
                                        r14 = r12;
                                        list2 = (List) objK;
                                        ug.e0.o(rVar2.getContext());
                                        do {
                                            value3 = h1Var.getValue();
                                            mVarA3 = (m) value3;
                                            if (!e(r14, r7, keVar5, xdVar4, mVarA3)) {
                                                mVarA3 = m.a(mVarA3, null, jeVar2.f4065a, jeVar2.f4066b, i12 + 20, i12, false, null, null, false, false, null, list2, 0L, null, null, false, false, false, null, null, null, null, null, null, 67104643);
                                            }
                                        } while (!h1Var.i(value3, mVarA3));
                                    }
                                }
                            }
                        }
                        return aVar;
                    }
                    if (i14 == 1) {
                        boolean z11 = rVar2.D;
                        int i15 = rVar2.C;
                        xd xdVar6 = rVar2.f22728d;
                        ke keVar10 = rVar2.f22727c;
                        String str13 = rVar2.f22726b;
                        String str14 = rVar2.f22725a;
                        try {
                            n5.y(objK);
                            z2 = z11;
                            str6 = str14;
                            keVar3 = keVar10;
                            xdVar3 = xdVar6;
                            i4 = i15;
                            str5 = str13;
                            i1Var = (cf.i1) objK;
                            cf.g3 g3Var3 = uVar.f22772b;
                            rVar2.f22725a = str6;
                            rVar2.f22726b = str5;
                            rVar2.f22727c = keVar3;
                            rVar2.f22728d = xdVar3;
                            rVar2.f22729e = i1Var;
                            rVar2.C = i4;
                            rVar2.D = z2;
                            rVar2.G = 2;
                            g3Var3.getClass();
                            bh.e eVar2 = ug.p0.f33590a;
                            objP = ug.e0.P(bh.d.f2868b, new af.k2(g3Var3, str6, cVar2, 12), rVar2);
                            if (objP != aVar) {
                                return aVar;
                            }
                            objK = objP;
                            i1Var2 = i1Var;
                            i11 = i4;
                            keVar4 = keVar3;
                            str8 = str6;
                            str7 = str5;
                            list = (List) objK;
                            ug.e0.o(rVar2.getContext());
                            do {
                                value2 = h1Var.getValue();
                                mVarA2 = (m) value2;
                                if (!e(str8, str7, keVar4, xdVar3, mVarA2)) {
                                    mVarA2 = m.a(mVarA2, null, wf.t.f35060a, i1Var2.f3955b, i11 + 20, i11, false, null, null, false, false, null, null, 0L, null, null, false, false, false, i1Var2.f3954a, null, list, null, null, null, 61865859);
                                }
                            } while (!h1Var.i(value2, mVarA2));
                        } catch (Exception e11) {
                            e = e11;
                            r10 = str13;
                            r11 = str14;
                            ug.e0.o(rVar2.getContext());
                            do {
                                value = h1Var.getValue();
                                mVarA = (m) value;
                                if (kotlin.jvm.internal.m.a(mVarA.f22630a, r11)) {
                                    mVarA = m.a(mVarA, null, null, 0, 0, 0, false, f(e), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108671);
                                }
                            } while (!h1Var.i(value, mVarA));
                        }
                    } else if (i14 != 2) {
                        if (i14 == 3) {
                            z8 = rVar2.D;
                            int i16 = rVar2.C;
                            xd xdVar7 = rVar2.f22728d;
                            ke keVar11 = rVar2.f22727c;
                            String str15 = rVar2.f22726b;
                            String str16 = rVar2.f22725a;
                            n5.y(objK);
                            keVar = keVar11;
                            xdVar2 = xdVar7;
                            i4 = i16;
                            r7 = str15;
                            r14 = str16;
                            try {
                                jeVar = (je) objK;
                                r13 = r7;
                                r12 = r14;
                                ?? r17 = uVar.f22771a;
                                rVar2.f22725a = r12;
                                rVar2.f22726b = r13;
                                rVar2.f22727c = keVar;
                                rVar2.f22728d = xdVar2;
                                rVar2.f22729e = null;
                                rVar2.f22730f = jeVar;
                                rVar2.C = i4;
                                rVar2.D = z8;
                                rVar2.G = 5;
                                objV = r17.v(r12, rVar2);
                                if (objV != aVar) {
                                    je jeVar5 = jeVar;
                                    objK = objV;
                                    z10 = z8;
                                    jeVar2 = jeVar5;
                                    i12 = i4;
                                    xdVar4 = xdVar2;
                                    keVar5 = keVar;
                                    r7 = r13;
                                    r14 = r12;
                                }
                                return aVar;
                            } catch (Exception e12) {
                                e = e12;
                                r11 = r14;
                                r10 = r7;
                                ug.e0.o(rVar2.getContext());
                                do {
                                    value = h1Var.getValue();
                                    mVarA = (m) value;
                                    if (kotlin.jvm.internal.m.a(mVarA.f22630a, r11)) {
                                        mVarA = m.a(mVarA, null, null, 0, 0, 0, false, f(e), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108671);
                                    }
                                } while (!h1Var.i(value, mVarA));
                            }
                        } else {
                            if (i14 == 4) {
                                z8 = rVar2.D;
                                i10 = rVar2.C;
                                xdVar = rVar2.f22728d;
                                keVar2 = rVar2.f22727c;
                                str4 = rVar2.f22726b;
                                String str17 = rVar2.f22725a;
                                n5.y(objK);
                                str3 = str17;
                                jeVar = (je) objK;
                                keVar = keVar2;
                                xdVar2 = xdVar;
                                i4 = i10;
                                r13 = str4;
                                r12 = str3;
                                ?? r18 = uVar.f22771a;
                                rVar2.f22725a = r12;
                                rVar2.f22726b = r13;
                                rVar2.f22727c = keVar;
                                rVar2.f22728d = xdVar2;
                                rVar2.f22729e = null;
                                rVar2.f22730f = jeVar;
                                rVar2.C = i4;
                                rVar2.D = z8;
                                rVar2.G = 5;
                                objV = r18.v(r12, rVar2);
                                if (objV != aVar) {
                                    je jeVar6 = jeVar;
                                    objK = objV;
                                    z10 = z8;
                                    jeVar2 = jeVar6;
                                    i12 = i4;
                                    xdVar4 = xdVar2;
                                    keVar5 = keVar;
                                    r7 = r13;
                                    r14 = r12;
                                }
                                return aVar;
                            }
                            if (i14 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z10 = rVar2.D;
                            int i17 = rVar2.C;
                            je jeVar7 = rVar2.f22730f;
                            xdVar4 = rVar2.f22728d;
                            keVar5 = rVar2.f22727c;
                            String str18 = rVar2.f22726b;
                            String str19 = rVar2.f22725a;
                            try {
                                n5.y(objK);
                                i12 = i17;
                                jeVar2 = jeVar7;
                                r7 = str18;
                                r14 = str19;
                            } catch (Exception e13) {
                                e = e13;
                                r10 = str18;
                                r11 = str19;
                                ug.e0.o(rVar2.getContext());
                                do {
                                    value = h1Var.getValue();
                                    mVarA = (m) value;
                                    if (kotlin.jvm.internal.m.a(mVarA.f22630a, r11)) {
                                        mVarA = m.a(mVarA, null, null, 0, 0, 0, false, f(e), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108671);
                                    }
                                } while (!h1Var.i(value, mVarA));
                            }
                        }
                        list2 = (List) objK;
                        ug.e0.o(rVar2.getContext());
                        do {
                            value3 = h1Var.getValue();
                            mVarA3 = (m) value3;
                            if (!e(r14, r7, keVar5, xdVar4, mVarA3) && mVarA3.f22647s == z10 && !mVarA3.f22648t) {
                                mVarA3 = m.a(mVarA3, null, jeVar2.f4065a, jeVar2.f4066b, i12 + 20, i12, false, null, null, false, false, null, list2, 0L, null, null, false, false, false, null, null, null, null, null, null, 67104643);
                            }
                        } while (!h1Var.i(value3, mVarA3));
                    } else {
                        int i18 = rVar2.C;
                        cf.i1 i1Var3 = rVar2.f22729e;
                        xd xdVar8 = rVar2.f22728d;
                        keVar4 = rVar2.f22727c;
                        String str20 = rVar2.f22726b;
                        String str21 = rVar2.f22725a;
                        try {
                            n5.y(objK);
                            xdVar3 = xdVar8;
                            str7 = str20;
                            i11 = i18;
                            i1Var2 = i1Var3;
                            str8 = str21;
                            list = (List) objK;
                            ug.e0.o(rVar2.getContext());
                            do {
                                value2 = h1Var.getValue();
                                mVarA2 = (m) value2;
                                if (!e(str8, str7, keVar4, xdVar3, mVarA2) && mVarA2.f22648t) {
                                    mVarA2 = m.a(mVarA2, null, wf.t.f35060a, i1Var2.f3955b, i11 + 20, i11, false, null, null, false, false, null, null, 0L, null, null, false, false, false, i1Var2.f3954a, null, list, null, null, null, 61865859);
                                }
                            } while (!h1Var.i(value2, mVarA2));
                        } catch (Exception e14) {
                            e = e14;
                            r10 = str20;
                            r11 = str21;
                            ug.e0.o(rVar2.getContext());
                            do {
                                value = h1Var.getValue();
                                mVarA = (m) value;
                                if (kotlin.jvm.internal.m.a(mVarA.f22630a, r11)) {
                                    mVarA = m.a(mVarA, null, null, 0, 0, 0, false, f(e), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108671);
                                }
                            } while (!h1Var.i(value, mVarA));
                        }
                    }
                    ug.e0.o(rVar2.getContext());
                    do {
                        value = h1Var.getValue();
                        mVarA = (m) value;
                        if (kotlin.jvm.internal.m.a(mVarA.f22630a, r11) && kotlin.jvm.internal.m.a(mVarA.f22631b, r10)) {
                            mVarA = m.a(mVarA, null, null, 0, 0, 0, false, f(e), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108671);
                        }
                    } while (!h1Var.i(value, mVarA));
                } catch (Exception e15) {
                    e = e15;
                    r7 = 4;
                }
            } catch (CancellationException e16) {
                throw e16;
            }
        } catch (Exception e17) {
            e = e17;
            r11 = str9;
            r10 = str10;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object b(u uVar, String str, cg.c cVar) throws Throwable {
        t tVar;
        List list;
        String str2;
        List list2;
        String str3;
        List list3;
        List list4;
        Object objP;
        Object objI;
        List list5;
        String str4;
        List list6;
        List list7;
        xg.h1 h1Var;
        Object value;
        m mVarA;
        String str5 = str;
        wa waVar = uVar.f22771a;
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i4 = tVar.f22757f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                tVar.f22757f = i4 - Integer.MIN_VALUE;
            } else {
                tVar = new t(uVar, cVar);
            }
        } else {
            tVar = new t(uVar, cVar);
        }
        Object objV = tVar.f22755d;
        bg.a aVar = bg.a.f2840a;
        int i10 = tVar.f22757f;
        ag.c cVar2 = null;
        if (i10 == 0) {
            n5.y(objV);
            tVar.f22752a = str5;
            tVar.f22757f = 1;
            objV = waVar.v(str5, tVar);
            if (objV != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            str5 = tVar.f22752a;
            n5.y(objV);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list4 = tVar.f22754c;
                list3 = tVar.f22753b;
                str3 = tVar.f22752a;
                try {
                    n5.y(objV);
                    objI = (List) objV;
                } catch (Throwable th2) {
                    th = th2;
                    objI = n5.i(th);
                }
                list5 = list4;
                str4 = str3;
                list6 = list3;
                if (objI instanceof vf.h) {
                    objI = wf.t.f35060a;
                }
                list7 = (List) objI;
                h1Var = uVar.f22773c;
                do {
                    value = h1Var.getValue();
                    mVarA = (m) value;
                    if (kotlin.jvm.internal.m.a(mVarA.f22630a, str4)) {
                        mVarA = m.a(mVarA, null, null, 0, 0, 0, false, null, null, false, false, null, list6, 0L, list5, null, false, false, false, null, null, list7, null, null, null, 62877695);
                    }
                } while (!h1Var.i(value, mVarA));
                return vf.r.f34459a;
            }
            List list8 = tVar.f22753b;
            str2 = tVar.f22752a;
            n5.y(objV);
            list = list8;
            list2 = (List) objV;
            try {
                cf.g3 g3Var = uVar.f22772b;
                tVar.f22752a = str2;
                tVar.f22753b = list;
                tVar.f22754c = list2;
                tVar.f22757f = 3;
                g3Var.getClass();
                bh.e eVar = ug.p0.f33590a;
                objP = ug.e0.P(bh.d.f2868b, new af.k2(g3Var, str2, cVar2, 12), tVar);
                if (objP != aVar) {
                    str3 = str2;
                    list3 = list;
                    list4 = list2;
                    objV = objP;
                    objI = (List) objV;
                    list5 = list4;
                    str4 = str3;
                    list6 = list3;
                    if (objI instanceof vf.h) {
                        objI = wf.t.f35060a;
                    }
                    list7 = (List) objI;
                    h1Var = uVar.f22773c;
                    do {
                        value = h1Var.getValue();
                        mVarA = (m) value;
                        if (kotlin.jvm.internal.m.a(mVarA.f22630a, str4)) {
                            mVarA = m.a(mVarA, null, null, 0, 0, 0, false, null, null, false, false, null, list6, 0L, list5, null, false, false, false, null, null, list7, null, null, null, 62877695);
                        }
                    } while (!h1Var.i(value, mVarA));
                    return vf.r.f34459a;
                }
                return aVar;
            } catch (Throwable th3) {
                th = th3;
                str3 = str2;
                list3 = list;
                list4 = list2;
                objI = n5.i(th);
            }
        }
        List list9 = (List) objV;
        tVar.f22752a = str5;
        tVar.f22753b = list9;
        tVar.f22757f = 2;
        waVar.getClass();
        bh.e eVar2 = ug.p0.f33590a;
        Object objP2 = ug.e0.P(bh.d.f2868b, new af.k2(waVar, str5, cVar2, 16), tVar);
        if (objP2 != aVar) {
            list = list9;
            objV = objP2;
            str2 = str5;
            list2 = (List) objV;
            cf.g3 g3Var2 = uVar.f22772b;
            tVar.f22752a = str2;
            tVar.f22753b = list;
            tVar.f22754c = list2;
            tVar.f22757f = 3;
            g3Var2.getClass();
            bh.e eVar3 = ug.p0.f33590a;
            objP = ug.e0.P(bh.d.f2868b, new af.k2(g3Var2, str2, cVar2, 12), tVar);
            if (objP != aVar) {
                str3 = str2;
                list3 = list;
                list4 = list2;
                objV = objP;
                objI = (List) objV;
                list5 = list4;
                str4 = str3;
                list6 = list3;
                if (objI instanceof vf.h) {
                    objI = wf.t.f35060a;
                }
                list7 = (List) objI;
                h1Var = uVar.f22773c;
                do {
                    value = h1Var.getValue();
                    mVarA = (m) value;
                    if (kotlin.jvm.internal.m.a(mVarA.f22630a, str4)) {
                        mVarA = m.a(mVarA, null, null, 0, 0, 0, false, null, null, false, false, null, list6, 0L, list5, null, false, false, false, null, null, list7, null, null, null, 62877695);
                    }
                } while (!h1Var.i(value, mVarA));
                return vf.r.f34459a;
            }
        }
        return aVar;
    }

    public static final boolean e(String str, String str2, ke keVar, xd xdVar, m mVar) {
        return (kotlin.jvm.internal.m.a(mVar.f22630a, str) && kotlin.jvm.internal.m.a(mVar.f22631b, str2) && mVar.f22653y == keVar && mVar.f22654z == xdVar) ? false : true;
    }

    public static String f(Exception exc) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        Object objI7;
        Log.w("McHostPlugins", "Plugin operation failed", exc);
        if (exc instanceof cf.h3) {
            String message = exc.getMessage();
            if (message != null) {
                return message;
            }
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI7 = context.getString(R.string.cf_unavailable);
                } catch (Throwable th2) {
                    objI7 = n5.i(th2);
                }
                String str = (String) (objI7 instanceof vf.h ? null : objI7);
                if (str != null) {
                    return str;
                }
            }
            return "CurseForge is temporarily unavailable. Retry later.";
        }
        if (exc instanceof be) {
            String message2 = exc.getMessage();
            if (message2 != null) {
                return w5.a(message2);
            }
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI6 = context2.getString(R.string.t_5532b57872);
                } catch (Throwable th3) {
                    objI6 = n5.i(th3);
                }
                String str2 = (String) (objI6 instanceof vf.h ? null : objI6);
                if (str2 != null) {
                    return str2;
                }
            }
            return "Plugin installation failed.";
        }
        if (exc instanceof UnknownHostException) {
            Context context3 = qf.c.f30553c;
            if (context3 != null) {
                try {
                    objI5 = context3.getString(R.string.t_0714d3bff2);
                } catch (Throwable th4) {
                    objI5 = n5.i(th4);
                }
                String str3 = (String) (objI5 instanceof vf.h ? null : objI5);
                if (str3 != null) {
                    return str3;
                }
            }
            return "Cannot reach Modrinth. Check your connection.";
        }
        if (exc instanceof SocketTimeoutException) {
            Context context4 = qf.c.f30553c;
            if (context4 != null) {
                try {
                    objI4 = context4.getString(R.string.t_7335e7c6d5);
                } catch (Throwable th5) {
                    objI4 = n5.i(th5);
                }
                String str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                if (str4 != null) {
                    return str4;
                }
            }
            return "Connection timed out. Please retry.";
        }
        if (exc instanceof JSONException) {
            Context context5 = qf.c.f30553c;
            if (context5 != null) {
                try {
                    objI3 = context5.getString(R.string.t_fed02a8244);
                } catch (Throwable th6) {
                    objI3 = n5.i(th6);
                }
                String str5 = (String) (objI3 instanceof vf.h ? null : objI3);
                if (str5 != null) {
                    return str5;
                }
            }
            return "Modrinth returned invalid metadata. Please retry later.";
        }
        if (exc instanceof IOException) {
            Context context6 = qf.c.f30553c;
            if (context6 != null) {
                try {
                    objI2 = context6.getString(R.string.t_2e48c092a7);
                } catch (Throwable th7) {
                    objI2 = n5.i(th7);
                }
                String str6 = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str6 != null) {
                    return str6;
                }
            }
            return "Download or file operation failed. Check your connection and available storage.";
        }
        Context context7 = qf.c.f30553c;
        if (context7 != null) {
            try {
                objI = context7.getString(R.string.t_458afa975a);
            } catch (Throwable th8) {
                objI = n5.i(th8);
            }
            String str7 = (String) (objI instanceof vf.h ? null : objI);
            if (str7 != null) {
                return str7;
            }
        }
        return "Unable to complete this operation. Please retry.";
    }

    public final void c() {
        xg.h1 h1Var;
        Object value;
        ug.b2 b2Var = this.f22778h;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        do {
            h1Var = this.f22773c;
            value = h1Var.getValue();
        } while (!h1Var.i(value, m.a((m) value, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 65010943)));
    }

    public final void d(ge geVar) {
        ge hit = geVar;
        kotlin.jvm.internal.m.f(hit, "hit");
        ug.b2 b2Var = this.f22778h;
        ag.c cVar = null;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        while (true) {
            xg.h1 h1Var = this.f22773c;
            Object value = h1Var.getValue();
            if (h1Var.i(value, m.a((m) value, null, null, 0, 0, 0, false, null, null, true, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67107967))) {
                this.f22778h = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new af.u1(this, ((m) h1Var.getValue()).f22630a, hit, cVar, 11), 3);
                return;
            }
            hit = geVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    public final void g(String str, boolean z2) {
        Object value;
        m mVar;
        String str2;
        Object objI;
        Object objI2;
        ug.b2 b2Var = this.f22779i;
        if (b2Var == null || !b2Var.isActive()) {
            String str3 = ((m) this.f22773c.getValue()).f22630a;
            xg.h1 h1Var = this.f22773c;
            do {
                value = h1Var.getValue();
                mVar = (m) value;
                if (z2) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.t_6aac99a8fb);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str2 = (String) objI2;
                        if (str2 == null) {
                            str2 = "Removing plugin…";
                        }
                    } else {
                        str2 = "Removing plugin…";
                    }
                } else {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.t_bf4b87f576);
                        } catch (Throwable th3) {
                            objI = n5.i(th3);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str2 = (String) objI;
                        if (str2 == null) {
                            str2 = "Preparing update…";
                        }
                    } else {
                        str2 = "Preparing update…";
                    }
                }
            } while (!h1Var.i(value, m.a(mVar, null, null, 0, 0, 0, false, null, null, false, true, str2, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105663)));
            this.f22779i = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new androidx.room.k0(z2, this, str3, str, (ag.c) null), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v0, types: [ag.c, ag.h, ug.d0] */
    public final void h(String str) {
        u uVar = this;
        String value = str;
        kotlin.jvm.internal.m.f(value, "value");
        ug.b2 b2Var = uVar.f22777g;
        ?? r7 = 0;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        while (true) {
            xg.h1 h1Var = uVar.f22773c;
            Object value2 = h1Var.getValue();
            ?? r10 = r7;
            if (h1Var.i(value2, m.a((m) value2, value, null, 0, 0, 0, true, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108669))) {
                this.f22777g = ug.e0.D(androidx.lifecycle.t0.j(this), r10, r10, new q(this, ((m) h1Var.getValue()).f22630a, str, r10, 1), 3);
                return;
            } else {
                uVar = this;
                value = str;
                r7 = r10;
            }
        }
    }

    public final void i(kg.c cVar) {
        xg.h1 h1Var;
        Object value;
        m mVar;
        wf.t tVar;
        ug.b2 b2Var = this.f22777g;
        ag.c cVar2 = null;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        do {
            h1Var = this.f22773c;
            value = h1Var.getValue();
            mVar = (m) cVar.invoke((m) value);
            tVar = wf.t.f35060a;
        } while (!h1Var.i(value, m.a(mVar, null, tVar, 0, 0, 0, true, null, null, false, false, null, null, 0L, null, null, false, false, false, tVar, null, null, null, null, null, 66060035)));
        this.f22777g = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new p(this, (m) h1Var.getValue(), cVar2, 1), 3);
    }

    public final void j(boolean z2) {
        boolean z8 = z2;
        xg.h1 h1Var = this.f22773c;
        if (((m) h1Var.getValue()).f22647s == z8 && !((m) h1Var.getValue()).f22648t) {
            return;
        }
        ug.b2 b2Var = this.f22777g;
        Object obj = null;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        while (true) {
            Object value = h1Var.getValue();
            m mVarB = ((m) value).b(z8 ? le.f4258a : le.f4259b);
            xg.h1 h1Var2 = h1Var;
            wf.t tVar = wf.t.f35060a;
            if (h1Var2.i(value, m.a(mVarB, null, tVar, 0, 0, 0, true, null, null, false, false, null, null, 0L, null, null, false, z2, false, tVar, null, null, null, null, null, 65273603))) {
                this.f22777g = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new p(this, (m) h1Var2.getValue(), null, 3), 3);
                return;
            } else {
                obj = null;
                z8 = z2;
                h1Var = h1Var2;
            }
        }
    }
}
