package af;

import af.a1;
import af.x0;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.c1;
import androidx.lifecycle.h1;
import androidx.lifecycle.z0;
import cf.a5;
import cf.ae;
import cf.e1;
import cf.g1;
import cf.ge;
import cf.he;
import cf.n5;
import cf.ne;
import cf.pc;
import cf.sc;
import cf.th;
import cf.vj;
import cf.xb;
import cf.yb;
import cf.zh;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import gf.l2;
import gf.v2;
import gf.y0;
import j0.a7;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import l0.r1;
import l0.t0;
import lf.e4;
import lf.u2;
import q1.v0;
import x.d1;
import x.i1;
import x.l1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f586d;

    public /* synthetic */ h0(int i4, Object obj, Object obj2, Object obj3) {
        this.f583a = i4;
        this.f584b = obj;
        this.f585c = obj2;
        this.f586d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0265  */
    /* JADX WARN: Code duplicated, block: B:175:0x059a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0246  */
    @Override // kg.c
    public final Object invoke(Object obj) throws IOException {
        String str;
        Object objI;
        String str2;
        Object objI2;
        String str3;
        Object objI3;
        Object objI4;
        ag.c cVar;
        long j;
        final int i4 = 2;
        int i10 = 13;
        int i11 = 12;
        final int i12 = 5;
        final int i13 = 4;
        final int i14 = 6;
        final int i15 = 3;
        boolean z2 = false;
        z2 = false;
        ag.c cVar2 = null;
        final int i16 = 1;
        switch (this.f583a) {
            case 0:
                p3 p3Var = (p3) this.f584b;
                n2 n2Var = (n2) this.f585c;
                l0.t0 t0Var = (l0.t0) this.f586d;
                l0.d0 DisposableEffect = (l0.d0) obj;
                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                return new w1(false ? 1 : 0, p3Var, n2Var, t0Var);
            case 1:
                kotlin.jvm.internal.a0 a0Var = (kotlin.jvm.internal.a0) this.f584b;
                ArrayList arrayList = (ArrayList) this.f585c;
                String str4 = (String) this.f586d;
                String name = (String) obj;
                kotlin.jvm.internal.m.f(name, "name");
                int i17 = a0Var.f26120a + 1;
                a0Var.f26120a = i17;
                if (i17 > 1000000) {
                    throw new sc("ARCHIVE_LIMIT", "Too many JAR entries for compatibility inspection.", wf.u.f35061a);
                }
                yb ybVarQ = pc.q(name);
                if (ybVarQ != null && arrayList.size() < 4096) {
                    arrayList.add(new xb(l.c.i(str4, "!/", name), ybVarQ));
                }
                return vf.r.f34459a;
            case 2:
                File file = (File) this.f584b;
                kotlin.jvm.internal.b0 b0Var = (kotlin.jvm.internal.b0) this.f585c;
                zh zhVar = (zh) this.f586d;
                InputStream input = (InputStream) obj;
                kotlin.jvm.internal.m.f(input, "input");
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i18 = input.read(bArr);
                        if (i18 < 0) {
                            fileOutputStream.close();
                        } else {
                            long j10 = b0Var.f26124a + ((long) i18);
                            b0Var.f26124a = j10;
                            if (j10 > zhVar.f5450b) {
                                throw new IllegalStateException("Check failed.");
                            }
                            fileOutputStream.write(bArr, 0, i18);
                        }
                        break;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(fileOutputStream, th2);
                        throw th3;
                    }
                }
                break;
            case 3:
                Set set = (Set) this.f584b;
                vf.g gVar = (vf.g) this.f585c;
                String str5 = (String) this.f586d;
                kotlin.jvm.internal.m.c(set);
                set.remove(gVar);
                if (set.isEmpty()) {
                    vj.f5122c.remove(str5, set);
                }
                return vf.r.f34459a;
            case 4:
                gf.l2 l2Var = (gf.l2) this.f584b;
                kg.c cVar3 = (kg.c) this.f585c;
                xe.g gVar2 = (xe.g) this.f586d;
                String str6 = (String) obj;
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_c6c60b8620);
                    } catch (Throwable th4) {
                        objI = n5.i(th4);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Ad completed. Verifying your reward.";
                    }
                } else {
                    str = "Ad completed. Verifying your reward.";
                }
                Set set2 = gf.l2.Q1;
                l2Var.h0(str);
                l2Var.f22565d.a(str6, new t2(i10, l2Var, cVar3), new r0(i11, l2Var, gVar2, cVar3));
                break;
            case 5:
                final r4.a0 a0Var2 = (r4.a0) this.f584b;
                final gf.l2 l2Var2 = (gf.l2) this.f585c;
                final l0.t0 t0Var2 = (l0.t0) this.f586d;
                r4.y NavHost = (r4.y) obj;
                kotlin.jvm.internal.m.f(NavHost, "$this$NavHost");
                a.a.c(NavHost, kf.q0.f26040d.f26048a, null, new t0.a(-1098051620, new kg.g() { // from class: kf.b
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        String string;
                        switch (i13) {
                            case 0:
                                final r4.a0 a0Var3 = (r4.a0) a0Var2;
                                l2 l2Var3 = (l2) l2Var2;
                                t0 t0Var3 = (t0) t0Var2;
                                s.i composable = (s.i) obj2;
                                r4.k it = (r4.k) obj3;
                                l0.o oVar = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable, "$this$composable");
                                kotlin.jvm.internal.m.f(it, "it");
                                final int i19 = 0;
                                h0.c(a0Var3, l2Var3, o0.f26026d, null, (String) t0Var3.getValue(), t0.f.b(oVar, 1050146989, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i20 = i19;
                                        l0.o oVar2 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i20) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar2.E()) {
                                                    oVar2.Q();
                                                } else {
                                                    oVar2.W(5004770);
                                                    r4.a0 a0Var4 = a0Var3;
                                                    boolean zI = oVar2.i(a0Var4);
                                                    Object objM = oVar2.M();
                                                    if (zI || objM == l0.k.f26310a) {
                                                        objM = new a(a0Var4, 4);
                                                        oVar2.i0(objM);
                                                    }
                                                    oVar2.s(false);
                                                    bf.a.i((kg.a) objM, null, oVar2, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar2.E()) {
                                                    oVar2.Q();
                                                } else {
                                                    oVar2.W(5004770);
                                                    r4.a0 a0Var5 = a0Var3;
                                                    boolean zI2 = oVar2.i(a0Var5);
                                                    Object objM2 = oVar2.M();
                                                    if (zI2 || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var5, 3);
                                                        oVar2.i0(objM2);
                                                    }
                                                    oVar2.s(false);
                                                    lf.x.w((kg.a) objM2, null, oVar2, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar, 196992, 8);
                                break;
                            case 1:
                                r4.a0 a0Var4 = (r4.a0) a0Var2;
                                l2 l2Var4 = (l2) l2Var2;
                                t0 t0Var4 = (t0) t0Var2;
                                s.i composable2 = (s.i) obj2;
                                r4.k it2 = (r4.k) obj3;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable2, "$this$composable");
                                kotlin.jvm.internal.m.f(it2, "it");
                                h0.c(a0Var4, l2Var4, m0.f26017d, null, (String) t0Var4.getValue(), i0.f25972a, (l0.o) obj4, 196992, 8);
                                break;
                            case 2:
                                r4.a0 a0Var5 = (r4.a0) a0Var2;
                                l2 l2Var5 = (l2) l2Var2;
                                t0 t0Var5 = (t0) t0Var2;
                                s.i composable3 = (s.i) obj2;
                                r4.k it3 = (r4.k) obj3;
                                l0.o oVar2 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable3, "$this$composable");
                                kotlin.jvm.internal.m.f(it3, "it");
                                h0.c(a0Var5, l2Var5, r0.f26043d, null, (String) t0Var5.getValue(), t0.f.b(oVar2, 329227567, new y0(l2Var5, 3)), oVar2, 196992, 8);
                                break;
                            case 3:
                                r4.a0 a0Var6 = (r4.a0) a0Var2;
                                l2 l2Var6 = (l2) l2Var2;
                                t0 t0Var6 = (t0) t0Var2;
                                s.i composable4 = (s.i) obj2;
                                r4.k it4 = (r4.k) obj3;
                                l0.o oVar3 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable4, "$this$composable");
                                kotlin.jvm.internal.m.f(it4, "it");
                                h0.c(a0Var6, l2Var6, n0.f26023d, null, (String) t0Var6.getValue(), t0.f.b(oVar3, -31232144, new a1(14, l2Var6, a0Var6)), oVar3, 196992, 8);
                                break;
                            case 4:
                                r4.a0 a0Var7 = (r4.a0) a0Var2;
                                l2 l2Var7 = (l2) l2Var2;
                                t0 t0Var7 = (t0) t0Var2;
                                s.i composable5 = (s.i) obj2;
                                r4.k it5 = (r4.k) obj3;
                                l0.o oVar4 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable5, "$this$composable");
                                kotlin.jvm.internal.m.f(it5, "it");
                                h0.c(a0Var7, l2Var7, q0.f26040d, null, (String) t0Var7.getValue(), t0.f.b(oVar4, -402743116, new x0(10, a0Var7, l2Var7, t0Var7)), oVar4, 196992, 8);
                                break;
                            case 5:
                                r4.a0 a0Var8 = (r4.a0) a0Var2;
                                l2 l2Var8 = (l2) l2Var2;
                                t0 t0Var8 = (t0) t0Var2;
                                s.i composable6 = (s.i) obj2;
                                r4.k it6 = (r4.k) obj3;
                                l0.o oVar5 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable6, "$this$composable");
                                kotlin.jvm.internal.m.f(it6, "it");
                                h0.c(a0Var8, l2Var8, p0.f26033d, null, (String) t0Var8.getValue(), t0.f.b(oVar5, 1771066411, new y0(l2Var8, 9)), oVar5, 196992, 8);
                                break;
                            case 6:
                                final r4.a0 a0Var9 = (r4.a0) a0Var2;
                                l2 l2Var9 = (l2) l2Var2;
                                t0 t0Var9 = (t0) t0Var2;
                                s.i composable7 = (s.i) obj2;
                                r4.k it7 = (r4.k) obj3;
                                l0.o oVar6 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable7, "$this$composable");
                                kotlin.jvm.internal.m.f(it7, "it");
                                Bundle bundleA = it7.a();
                                if (bundleA == null || (string = bundleA.getString("serverId")) == null) {
                                    string = "";
                                }
                                String str7 = string;
                                oVar6.W(-1633490746);
                                boolean zG = oVar6.g(str7);
                                Object objM = oVar6.M();
                                if (zG || objM == l0.k.f26310a) {
                                    objM = new af.w(17, (ag.c) null, t0Var9, str7);
                                    oVar6.i0(objM);
                                }
                                oVar6.s(false);
                                l0.p.h(str7, (kg.e) objM, oVar6);
                                final int i20 = 1;
                                h0.c(a0Var9, l2Var9, l0.f26010d, str7, (String) t0Var9.getValue(), t0.f.b(oVar6, 1410606700, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i20;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var9;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var9;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar6, 196992, 0);
                                break;
                            default:
                                List list = (List) a0Var2;
                                String name2 = (String) l2Var2;
                                kg.c cVar4 = (kg.c) t0Var2;
                                y.c items = (y.c) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                l0.o oVar7 = (l0.o) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                kotlin.jvm.internal.m.f(items, "$this$items");
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= oVar7.e(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 145) == 144 && oVar7.E()) {
                                    oVar7.Q();
                                } else {
                                    File file2 = (File) list.get(iIntValue);
                                    if (iIntValue != 0) {
                                        name2 = file2.getName();
                                    }
                                    String str8 = name2;
                                    kotlin.jvm.internal.m.c(str8);
                                    long j11 = iIntValue == list.size() + (-1) ? d1.u.f19345c : of.k.f28729f;
                                    long j12 = g1.j(13);
                                    f2.s sVar = iIntValue == list.size() + (-1) ? f2.s.D : f2.s.f21565f;
                                    oVar7.W(-1633490746);
                                    boolean zG2 = oVar7.g(cVar4) | oVar7.i(file2);
                                    Object objM2 = oVar7.M();
                                    if (zG2 || objM2 == l0.k.f26310a) {
                                        objM2 = new af.c0(15, cVar4, file2);
                                        oVar7.i0(objM2);
                                    }
                                    oVar7.s(false);
                                    x0.l lVar = x0.l.f35300a;
                                    a7.b(str8, androidx.compose.foundation.a.f(lVar, false, null, null, (kg.a) objM2, 7), j11, j12, sVar, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 3072, 0, 131024);
                                    if (iIntValue < list.size() - 1) {
                                        oVar7.W(-994005474);
                                        of.f0.g(n5.l(), null, androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.l(lVar, 16), 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), of.k.f28743u, oVar7, 3504, 0);
                                        oVar7.s(false);
                                    } else {
                                        oVar7.W(-993766712);
                                        oVar7.s(false);
                                    }
                                }
                                return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                }, true), 126);
                a.a.c(NavHost, kf.p0.f26033d.f26048a, null, new t0.a(-700475053, new kg.g() { // from class: kf.b
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        String string;
                        switch (i12) {
                            case 0:
                                final r4.a0 a0Var3 = (r4.a0) a0Var2;
                                l2 l2Var3 = (l2) l2Var2;
                                t0 t0Var3 = (t0) t0Var2;
                                s.i composable = (s.i) obj2;
                                r4.k it = (r4.k) obj3;
                                l0.o oVar = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable, "$this$composable");
                                kotlin.jvm.internal.m.f(it, "it");
                                final int i19 = 0;
                                h0.c(a0Var3, l2Var3, o0.f26026d, null, (String) t0Var3.getValue(), t0.f.b(oVar, 1050146989, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i19;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var3;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var3;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar, 196992, 8);
                                break;
                            case 1:
                                r4.a0 a0Var4 = (r4.a0) a0Var2;
                                l2 l2Var4 = (l2) l2Var2;
                                t0 t0Var4 = (t0) t0Var2;
                                s.i composable2 = (s.i) obj2;
                                r4.k it2 = (r4.k) obj3;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable2, "$this$composable");
                                kotlin.jvm.internal.m.f(it2, "it");
                                h0.c(a0Var4, l2Var4, m0.f26017d, null, (String) t0Var4.getValue(), i0.f25972a, (l0.o) obj4, 196992, 8);
                                break;
                            case 2:
                                r4.a0 a0Var5 = (r4.a0) a0Var2;
                                l2 l2Var5 = (l2) l2Var2;
                                t0 t0Var5 = (t0) t0Var2;
                                s.i composable3 = (s.i) obj2;
                                r4.k it3 = (r4.k) obj3;
                                l0.o oVar2 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable3, "$this$composable");
                                kotlin.jvm.internal.m.f(it3, "it");
                                h0.c(a0Var5, l2Var5, r0.f26043d, null, (String) t0Var5.getValue(), t0.f.b(oVar2, 329227567, new y0(l2Var5, 3)), oVar2, 196992, 8);
                                break;
                            case 3:
                                r4.a0 a0Var6 = (r4.a0) a0Var2;
                                l2 l2Var6 = (l2) l2Var2;
                                t0 t0Var6 = (t0) t0Var2;
                                s.i composable4 = (s.i) obj2;
                                r4.k it4 = (r4.k) obj3;
                                l0.o oVar3 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable4, "$this$composable");
                                kotlin.jvm.internal.m.f(it4, "it");
                                h0.c(a0Var6, l2Var6, n0.f26023d, null, (String) t0Var6.getValue(), t0.f.b(oVar3, -31232144, new a1(14, l2Var6, a0Var6)), oVar3, 196992, 8);
                                break;
                            case 4:
                                r4.a0 a0Var7 = (r4.a0) a0Var2;
                                l2 l2Var7 = (l2) l2Var2;
                                t0 t0Var7 = (t0) t0Var2;
                                s.i composable5 = (s.i) obj2;
                                r4.k it5 = (r4.k) obj3;
                                l0.o oVar4 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable5, "$this$composable");
                                kotlin.jvm.internal.m.f(it5, "it");
                                h0.c(a0Var7, l2Var7, q0.f26040d, null, (String) t0Var7.getValue(), t0.f.b(oVar4, -402743116, new x0(10, a0Var7, l2Var7, t0Var7)), oVar4, 196992, 8);
                                break;
                            case 5:
                                r4.a0 a0Var8 = (r4.a0) a0Var2;
                                l2 l2Var8 = (l2) l2Var2;
                                t0 t0Var8 = (t0) t0Var2;
                                s.i composable6 = (s.i) obj2;
                                r4.k it6 = (r4.k) obj3;
                                l0.o oVar5 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable6, "$this$composable");
                                kotlin.jvm.internal.m.f(it6, "it");
                                h0.c(a0Var8, l2Var8, p0.f26033d, null, (String) t0Var8.getValue(), t0.f.b(oVar5, 1771066411, new y0(l2Var8, 9)), oVar5, 196992, 8);
                                break;
                            case 6:
                                final r4.a0 a0Var9 = (r4.a0) a0Var2;
                                l2 l2Var9 = (l2) l2Var2;
                                t0 t0Var9 = (t0) t0Var2;
                                s.i composable7 = (s.i) obj2;
                                r4.k it7 = (r4.k) obj3;
                                l0.o oVar6 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable7, "$this$composable");
                                kotlin.jvm.internal.m.f(it7, "it");
                                Bundle bundleA = it7.a();
                                if (bundleA == null || (string = bundleA.getString("serverId")) == null) {
                                    string = "";
                                }
                                String str7 = string;
                                oVar6.W(-1633490746);
                                boolean zG = oVar6.g(str7);
                                Object objM = oVar6.M();
                                if (zG || objM == l0.k.f26310a) {
                                    objM = new af.w(17, (ag.c) null, t0Var9, str7);
                                    oVar6.i0(objM);
                                }
                                oVar6.s(false);
                                l0.p.h(str7, (kg.e) objM, oVar6);
                                final int i20 = 1;
                                h0.c(a0Var9, l2Var9, l0.f26010d, str7, (String) t0Var9.getValue(), t0.f.b(oVar6, 1410606700, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i20;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var9;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var9;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar6, 196992, 0);
                                break;
                            default:
                                List list = (List) a0Var2;
                                String name2 = (String) l2Var2;
                                kg.c cVar4 = (kg.c) t0Var2;
                                y.c items = (y.c) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                l0.o oVar7 = (l0.o) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                kotlin.jvm.internal.m.f(items, "$this$items");
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= oVar7.e(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 145) == 144 && oVar7.E()) {
                                    oVar7.Q();
                                } else {
                                    File file2 = (File) list.get(iIntValue);
                                    if (iIntValue != 0) {
                                        name2 = file2.getName();
                                    }
                                    String str8 = name2;
                                    kotlin.jvm.internal.m.c(str8);
                                    long j11 = iIntValue == list.size() + (-1) ? d1.u.f19345c : of.k.f28729f;
                                    long j12 = g1.j(13);
                                    f2.s sVar = iIntValue == list.size() + (-1) ? f2.s.D : f2.s.f21565f;
                                    oVar7.W(-1633490746);
                                    boolean zG2 = oVar7.g(cVar4) | oVar7.i(file2);
                                    Object objM2 = oVar7.M();
                                    if (zG2 || objM2 == l0.k.f26310a) {
                                        objM2 = new af.c0(15, cVar4, file2);
                                        oVar7.i0(objM2);
                                    }
                                    oVar7.s(false);
                                    x0.l lVar = x0.l.f35300a;
                                    a7.b(str8, androidx.compose.foundation.a.f(lVar, false, null, null, (kg.a) objM2, 7), j11, j12, sVar, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 3072, 0, 131024);
                                    if (iIntValue < list.size() - 1) {
                                        oVar7.W(-994005474);
                                        of.f0.g(n5.l(), null, androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.l(lVar, 16), 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), of.k.f28743u, oVar7, 3504, 0);
                                        oVar7.s(false);
                                    } else {
                                        oVar7.W(-993766712);
                                        oVar7.s(false);
                                    }
                                }
                                return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                }, true), 126);
                String str7 = kf.l0.f26010d.f26048a;
                n6.a aVar = new n6.a(6);
                r4.g0 g0Var = r4.h0.f31332d;
                oj.a aVar2 = (oj.a) aVar.f28395b;
                aVar2.f28842b = g0Var;
                r4.g0 g0Var2 = (r4.g0) aVar2.f28842b;
                if (g0Var2 == null) {
                    g0Var2 = g0Var;
                }
                a.a.c(NavHost, str7, th.E(new r4.e(new r4.f(g0Var2))), new t0.a(-1060934764, new kg.g() { // from class: kf.b
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        String string;
                        switch (i14) {
                            case 0:
                                final r4.a0 a0Var3 = (r4.a0) a0Var2;
                                l2 l2Var3 = (l2) l2Var2;
                                t0 t0Var3 = (t0) t0Var2;
                                s.i composable = (s.i) obj2;
                                r4.k it = (r4.k) obj3;
                                l0.o oVar = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable, "$this$composable");
                                kotlin.jvm.internal.m.f(it, "it");
                                final int i19 = 0;
                                h0.c(a0Var3, l2Var3, o0.f26026d, null, (String) t0Var3.getValue(), t0.f.b(oVar, 1050146989, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i19;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var3;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var3;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar, 196992, 8);
                                break;
                            case 1:
                                r4.a0 a0Var4 = (r4.a0) a0Var2;
                                l2 l2Var4 = (l2) l2Var2;
                                t0 t0Var4 = (t0) t0Var2;
                                s.i composable2 = (s.i) obj2;
                                r4.k it2 = (r4.k) obj3;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable2, "$this$composable");
                                kotlin.jvm.internal.m.f(it2, "it");
                                h0.c(a0Var4, l2Var4, m0.f26017d, null, (String) t0Var4.getValue(), i0.f25972a, (l0.o) obj4, 196992, 8);
                                break;
                            case 2:
                                r4.a0 a0Var5 = (r4.a0) a0Var2;
                                l2 l2Var5 = (l2) l2Var2;
                                t0 t0Var5 = (t0) t0Var2;
                                s.i composable3 = (s.i) obj2;
                                r4.k it3 = (r4.k) obj3;
                                l0.o oVar2 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable3, "$this$composable");
                                kotlin.jvm.internal.m.f(it3, "it");
                                h0.c(a0Var5, l2Var5, r0.f26043d, null, (String) t0Var5.getValue(), t0.f.b(oVar2, 329227567, new y0(l2Var5, 3)), oVar2, 196992, 8);
                                break;
                            case 3:
                                r4.a0 a0Var6 = (r4.a0) a0Var2;
                                l2 l2Var6 = (l2) l2Var2;
                                t0 t0Var6 = (t0) t0Var2;
                                s.i composable4 = (s.i) obj2;
                                r4.k it4 = (r4.k) obj3;
                                l0.o oVar3 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable4, "$this$composable");
                                kotlin.jvm.internal.m.f(it4, "it");
                                h0.c(a0Var6, l2Var6, n0.f26023d, null, (String) t0Var6.getValue(), t0.f.b(oVar3, -31232144, new a1(14, l2Var6, a0Var6)), oVar3, 196992, 8);
                                break;
                            case 4:
                                r4.a0 a0Var7 = (r4.a0) a0Var2;
                                l2 l2Var7 = (l2) l2Var2;
                                t0 t0Var7 = (t0) t0Var2;
                                s.i composable5 = (s.i) obj2;
                                r4.k it5 = (r4.k) obj3;
                                l0.o oVar4 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable5, "$this$composable");
                                kotlin.jvm.internal.m.f(it5, "it");
                                h0.c(a0Var7, l2Var7, q0.f26040d, null, (String) t0Var7.getValue(), t0.f.b(oVar4, -402743116, new x0(10, a0Var7, l2Var7, t0Var7)), oVar4, 196992, 8);
                                break;
                            case 5:
                                r4.a0 a0Var8 = (r4.a0) a0Var2;
                                l2 l2Var8 = (l2) l2Var2;
                                t0 t0Var8 = (t0) t0Var2;
                                s.i composable6 = (s.i) obj2;
                                r4.k it6 = (r4.k) obj3;
                                l0.o oVar5 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable6, "$this$composable");
                                kotlin.jvm.internal.m.f(it6, "it");
                                h0.c(a0Var8, l2Var8, p0.f26033d, null, (String) t0Var8.getValue(), t0.f.b(oVar5, 1771066411, new y0(l2Var8, 9)), oVar5, 196992, 8);
                                break;
                            case 6:
                                final r4.a0 a0Var9 = (r4.a0) a0Var2;
                                l2 l2Var9 = (l2) l2Var2;
                                t0 t0Var9 = (t0) t0Var2;
                                s.i composable7 = (s.i) obj2;
                                r4.k it7 = (r4.k) obj3;
                                l0.o oVar6 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable7, "$this$composable");
                                kotlin.jvm.internal.m.f(it7, "it");
                                Bundle bundleA = it7.a();
                                if (bundleA == null || (string = bundleA.getString("serverId")) == null) {
                                    string = "";
                                }
                                String str8 = string;
                                oVar6.W(-1633490746);
                                boolean zG = oVar6.g(str8);
                                Object objM = oVar6.M();
                                if (zG || objM == l0.k.f26310a) {
                                    objM = new af.w(17, (ag.c) null, t0Var9, str8);
                                    oVar6.i0(objM);
                                }
                                oVar6.s(false);
                                l0.p.h(str8, (kg.e) objM, oVar6);
                                final int i20 = 1;
                                h0.c(a0Var9, l2Var9, l0.f26010d, str8, (String) t0Var9.getValue(), t0.f.b(oVar6, 1410606700, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i20;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var9;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var9;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar6, 196992, 0);
                                break;
                            default:
                                List list = (List) a0Var2;
                                String name2 = (String) l2Var2;
                                kg.c cVar4 = (kg.c) t0Var2;
                                y.c items = (y.c) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                l0.o oVar7 = (l0.o) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                kotlin.jvm.internal.m.f(items, "$this$items");
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= oVar7.e(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 145) == 144 && oVar7.E()) {
                                    oVar7.Q();
                                } else {
                                    File file2 = (File) list.get(iIntValue);
                                    if (iIntValue != 0) {
                                        name2 = file2.getName();
                                    }
                                    String str9 = name2;
                                    kotlin.jvm.internal.m.c(str9);
                                    long j11 = iIntValue == list.size() + (-1) ? d1.u.f19345c : of.k.f28729f;
                                    long j12 = g1.j(13);
                                    f2.s sVar = iIntValue == list.size() + (-1) ? f2.s.D : f2.s.f21565f;
                                    oVar7.W(-1633490746);
                                    boolean zG2 = oVar7.g(cVar4) | oVar7.i(file2);
                                    Object objM2 = oVar7.M();
                                    if (zG2 || objM2 == l0.k.f26310a) {
                                        objM2 = new af.c0(15, cVar4, file2);
                                        oVar7.i0(objM2);
                                    }
                                    oVar7.s(false);
                                    x0.l lVar = x0.l.f35300a;
                                    a7.b(str9, androidx.compose.foundation.a.f(lVar, false, null, null, (kg.a) objM2, 7), j11, j12, sVar, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 3072, 0, 131024);
                                    if (iIntValue < list.size() - 1) {
                                        oVar7.W(-994005474);
                                        of.f0.g(n5.l(), null, androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.l(lVar, 16), 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), of.k.f28743u, oVar7, 3504, 0);
                                        oVar7.s(false);
                                    } else {
                                        oVar7.W(-993766712);
                                        oVar7.s(false);
                                    }
                                }
                                return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                }, true), 124);
                final int i19 = false ? 1 : 0;
                a.a.c(NavHost, "remote_control", null, new t0.a(-1421394475, new kg.g() { // from class: kf.b
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        String string;
                        switch (i19) {
                            case 0:
                                final r4.a0 a0Var3 = (r4.a0) a0Var2;
                                l2 l2Var3 = (l2) l2Var2;
                                t0 t0Var3 = (t0) t0Var2;
                                s.i composable = (s.i) obj2;
                                r4.k it = (r4.k) obj3;
                                l0.o oVar = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable, "$this$composable");
                                kotlin.jvm.internal.m.f(it, "it");
                                final int i110 = 0;
                                h0.c(a0Var3, l2Var3, o0.f26026d, null, (String) t0Var3.getValue(), t0.f.b(oVar, 1050146989, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i110;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var3;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var3;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar, 196992, 8);
                                break;
                            case 1:
                                r4.a0 a0Var4 = (r4.a0) a0Var2;
                                l2 l2Var4 = (l2) l2Var2;
                                t0 t0Var4 = (t0) t0Var2;
                                s.i composable2 = (s.i) obj2;
                                r4.k it2 = (r4.k) obj3;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable2, "$this$composable");
                                kotlin.jvm.internal.m.f(it2, "it");
                                h0.c(a0Var4, l2Var4, m0.f26017d, null, (String) t0Var4.getValue(), i0.f25972a, (l0.o) obj4, 196992, 8);
                                break;
                            case 2:
                                r4.a0 a0Var5 = (r4.a0) a0Var2;
                                l2 l2Var5 = (l2) l2Var2;
                                t0 t0Var5 = (t0) t0Var2;
                                s.i composable3 = (s.i) obj2;
                                r4.k it3 = (r4.k) obj3;
                                l0.o oVar2 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable3, "$this$composable");
                                kotlin.jvm.internal.m.f(it3, "it");
                                h0.c(a0Var5, l2Var5, r0.f26043d, null, (String) t0Var5.getValue(), t0.f.b(oVar2, 329227567, new y0(l2Var5, 3)), oVar2, 196992, 8);
                                break;
                            case 3:
                                r4.a0 a0Var6 = (r4.a0) a0Var2;
                                l2 l2Var6 = (l2) l2Var2;
                                t0 t0Var6 = (t0) t0Var2;
                                s.i composable4 = (s.i) obj2;
                                r4.k it4 = (r4.k) obj3;
                                l0.o oVar3 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable4, "$this$composable");
                                kotlin.jvm.internal.m.f(it4, "it");
                                h0.c(a0Var6, l2Var6, n0.f26023d, null, (String) t0Var6.getValue(), t0.f.b(oVar3, -31232144, new a1(14, l2Var6, a0Var6)), oVar3, 196992, 8);
                                break;
                            case 4:
                                r4.a0 a0Var7 = (r4.a0) a0Var2;
                                l2 l2Var7 = (l2) l2Var2;
                                t0 t0Var7 = (t0) t0Var2;
                                s.i composable5 = (s.i) obj2;
                                r4.k it5 = (r4.k) obj3;
                                l0.o oVar4 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable5, "$this$composable");
                                kotlin.jvm.internal.m.f(it5, "it");
                                h0.c(a0Var7, l2Var7, q0.f26040d, null, (String) t0Var7.getValue(), t0.f.b(oVar4, -402743116, new x0(10, a0Var7, l2Var7, t0Var7)), oVar4, 196992, 8);
                                break;
                            case 5:
                                r4.a0 a0Var8 = (r4.a0) a0Var2;
                                l2 l2Var8 = (l2) l2Var2;
                                t0 t0Var8 = (t0) t0Var2;
                                s.i composable6 = (s.i) obj2;
                                r4.k it6 = (r4.k) obj3;
                                l0.o oVar5 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable6, "$this$composable");
                                kotlin.jvm.internal.m.f(it6, "it");
                                h0.c(a0Var8, l2Var8, p0.f26033d, null, (String) t0Var8.getValue(), t0.f.b(oVar5, 1771066411, new y0(l2Var8, 9)), oVar5, 196992, 8);
                                break;
                            case 6:
                                final r4.a0 a0Var9 = (r4.a0) a0Var2;
                                l2 l2Var9 = (l2) l2Var2;
                                t0 t0Var9 = (t0) t0Var2;
                                s.i composable7 = (s.i) obj2;
                                r4.k it7 = (r4.k) obj3;
                                l0.o oVar6 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable7, "$this$composable");
                                kotlin.jvm.internal.m.f(it7, "it");
                                Bundle bundleA = it7.a();
                                if (bundleA == null || (string = bundleA.getString("serverId")) == null) {
                                    string = "";
                                }
                                String str8 = string;
                                oVar6.W(-1633490746);
                                boolean zG = oVar6.g(str8);
                                Object objM = oVar6.M();
                                if (zG || objM == l0.k.f26310a) {
                                    objM = new af.w(17, (ag.c) null, t0Var9, str8);
                                    oVar6.i0(objM);
                                }
                                oVar6.s(false);
                                l0.p.h(str8, (kg.e) objM, oVar6);
                                final int i20 = 1;
                                h0.c(a0Var9, l2Var9, l0.f26010d, str8, (String) t0Var9.getValue(), t0.f.b(oVar6, 1410606700, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i20;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var9;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var9;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar6, 196992, 0);
                                break;
                            default:
                                List list = (List) a0Var2;
                                String name2 = (String) l2Var2;
                                kg.c cVar4 = (kg.c) t0Var2;
                                y.c items = (y.c) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                l0.o oVar7 = (l0.o) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                kotlin.jvm.internal.m.f(items, "$this$items");
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= oVar7.e(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 145) == 144 && oVar7.E()) {
                                    oVar7.Q();
                                } else {
                                    File file2 = (File) list.get(iIntValue);
                                    if (iIntValue != 0) {
                                        name2 = file2.getName();
                                    }
                                    String str9 = name2;
                                    kotlin.jvm.internal.m.c(str9);
                                    long j11 = iIntValue == list.size() + (-1) ? d1.u.f19345c : of.k.f28729f;
                                    long j12 = g1.j(13);
                                    f2.s sVar = iIntValue == list.size() + (-1) ? f2.s.D : f2.s.f21565f;
                                    oVar7.W(-1633490746);
                                    boolean zG2 = oVar7.g(cVar4) | oVar7.i(file2);
                                    Object objM2 = oVar7.M();
                                    if (zG2 || objM2 == l0.k.f26310a) {
                                        objM2 = new af.c0(15, cVar4, file2);
                                        oVar7.i0(objM2);
                                    }
                                    oVar7.s(false);
                                    x0.l lVar = x0.l.f35300a;
                                    a7.b(str9, androidx.compose.foundation.a.f(lVar, false, null, null, (kg.a) objM2, 7), j11, j12, sVar, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 3072, 0, 131024);
                                    if (iIntValue < list.size() - 1) {
                                        oVar7.W(-994005474);
                                        of.f0.g(n5.l(), null, androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.l(lVar, 16), 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), of.k.f28743u, oVar7, 3504, 0);
                                        oVar7.s(false);
                                    } else {
                                        oVar7.W(-993766712);
                                        oVar7.s(false);
                                    }
                                }
                                return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                }, true), 126);
                a.a.c(NavHost, kf.m0.f26017d.f26048a, null, new t0.a(-1781854186, new kg.g() { // from class: kf.b
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        String string;
                        switch (i16) {
                            case 0:
                                final r4.a0 a0Var3 = (r4.a0) a0Var2;
                                l2 l2Var3 = (l2) l2Var2;
                                t0 t0Var3 = (t0) t0Var2;
                                s.i composable = (s.i) obj2;
                                r4.k it = (r4.k) obj3;
                                l0.o oVar = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable, "$this$composable");
                                kotlin.jvm.internal.m.f(it, "it");
                                final int i110 = 0;
                                h0.c(a0Var3, l2Var3, o0.f26026d, null, (String) t0Var3.getValue(), t0.f.b(oVar, 1050146989, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i110;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var3;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var3;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar, 196992, 8);
                                break;
                            case 1:
                                r4.a0 a0Var4 = (r4.a0) a0Var2;
                                l2 l2Var4 = (l2) l2Var2;
                                t0 t0Var4 = (t0) t0Var2;
                                s.i composable2 = (s.i) obj2;
                                r4.k it2 = (r4.k) obj3;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable2, "$this$composable");
                                kotlin.jvm.internal.m.f(it2, "it");
                                h0.c(a0Var4, l2Var4, m0.f26017d, null, (String) t0Var4.getValue(), i0.f25972a, (l0.o) obj4, 196992, 8);
                                break;
                            case 2:
                                r4.a0 a0Var5 = (r4.a0) a0Var2;
                                l2 l2Var5 = (l2) l2Var2;
                                t0 t0Var5 = (t0) t0Var2;
                                s.i composable3 = (s.i) obj2;
                                r4.k it3 = (r4.k) obj3;
                                l0.o oVar2 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable3, "$this$composable");
                                kotlin.jvm.internal.m.f(it3, "it");
                                h0.c(a0Var5, l2Var5, r0.f26043d, null, (String) t0Var5.getValue(), t0.f.b(oVar2, 329227567, new y0(l2Var5, 3)), oVar2, 196992, 8);
                                break;
                            case 3:
                                r4.a0 a0Var6 = (r4.a0) a0Var2;
                                l2 l2Var6 = (l2) l2Var2;
                                t0 t0Var6 = (t0) t0Var2;
                                s.i composable4 = (s.i) obj2;
                                r4.k it4 = (r4.k) obj3;
                                l0.o oVar3 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable4, "$this$composable");
                                kotlin.jvm.internal.m.f(it4, "it");
                                h0.c(a0Var6, l2Var6, n0.f26023d, null, (String) t0Var6.getValue(), t0.f.b(oVar3, -31232144, new a1(14, l2Var6, a0Var6)), oVar3, 196992, 8);
                                break;
                            case 4:
                                r4.a0 a0Var7 = (r4.a0) a0Var2;
                                l2 l2Var7 = (l2) l2Var2;
                                t0 t0Var7 = (t0) t0Var2;
                                s.i composable5 = (s.i) obj2;
                                r4.k it5 = (r4.k) obj3;
                                l0.o oVar4 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable5, "$this$composable");
                                kotlin.jvm.internal.m.f(it5, "it");
                                h0.c(a0Var7, l2Var7, q0.f26040d, null, (String) t0Var7.getValue(), t0.f.b(oVar4, -402743116, new x0(10, a0Var7, l2Var7, t0Var7)), oVar4, 196992, 8);
                                break;
                            case 5:
                                r4.a0 a0Var8 = (r4.a0) a0Var2;
                                l2 l2Var8 = (l2) l2Var2;
                                t0 t0Var8 = (t0) t0Var2;
                                s.i composable6 = (s.i) obj2;
                                r4.k it6 = (r4.k) obj3;
                                l0.o oVar5 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable6, "$this$composable");
                                kotlin.jvm.internal.m.f(it6, "it");
                                h0.c(a0Var8, l2Var8, p0.f26033d, null, (String) t0Var8.getValue(), t0.f.b(oVar5, 1771066411, new y0(l2Var8, 9)), oVar5, 196992, 8);
                                break;
                            case 6:
                                final r4.a0 a0Var9 = (r4.a0) a0Var2;
                                l2 l2Var9 = (l2) l2Var2;
                                t0 t0Var9 = (t0) t0Var2;
                                s.i composable7 = (s.i) obj2;
                                r4.k it7 = (r4.k) obj3;
                                l0.o oVar6 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable7, "$this$composable");
                                kotlin.jvm.internal.m.f(it7, "it");
                                Bundle bundleA = it7.a();
                                if (bundleA == null || (string = bundleA.getString("serverId")) == null) {
                                    string = "";
                                }
                                String str8 = string;
                                oVar6.W(-1633490746);
                                boolean zG = oVar6.g(str8);
                                Object objM = oVar6.M();
                                if (zG || objM == l0.k.f26310a) {
                                    objM = new af.w(17, (ag.c) null, t0Var9, str8);
                                    oVar6.i0(objM);
                                }
                                oVar6.s(false);
                                l0.p.h(str8, (kg.e) objM, oVar6);
                                final int i20 = 1;
                                h0.c(a0Var9, l2Var9, l0.f26010d, str8, (String) t0Var9.getValue(), t0.f.b(oVar6, 1410606700, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i20;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var9;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var9;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar6, 196992, 0);
                                break;
                            default:
                                List list = (List) a0Var2;
                                String name2 = (String) l2Var2;
                                kg.c cVar4 = (kg.c) t0Var2;
                                y.c items = (y.c) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                l0.o oVar7 = (l0.o) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                kotlin.jvm.internal.m.f(items, "$this$items");
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= oVar7.e(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 145) == 144 && oVar7.E()) {
                                    oVar7.Q();
                                } else {
                                    File file2 = (File) list.get(iIntValue);
                                    if (iIntValue != 0) {
                                        name2 = file2.getName();
                                    }
                                    String str9 = name2;
                                    kotlin.jvm.internal.m.c(str9);
                                    long j11 = iIntValue == list.size() + (-1) ? d1.u.f19345c : of.k.f28729f;
                                    long j12 = g1.j(13);
                                    f2.s sVar = iIntValue == list.size() + (-1) ? f2.s.D : f2.s.f21565f;
                                    oVar7.W(-1633490746);
                                    boolean zG2 = oVar7.g(cVar4) | oVar7.i(file2);
                                    Object objM2 = oVar7.M();
                                    if (zG2 || objM2 == l0.k.f26310a) {
                                        objM2 = new af.c0(15, cVar4, file2);
                                        oVar7.i0(objM2);
                                    }
                                    oVar7.s(false);
                                    x0.l lVar = x0.l.f35300a;
                                    a7.b(str9, androidx.compose.foundation.a.f(lVar, false, null, null, (kg.a) objM2, 7), j11, j12, sVar, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 3072, 0, 131024);
                                    if (iIntValue < list.size() - 1) {
                                        oVar7.W(-994005474);
                                        of.f0.g(n5.l(), null, androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.l(lVar, 16), 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), of.k.f28743u, oVar7, 3504, 0);
                                        oVar7.s(false);
                                    } else {
                                        oVar7.W(-993766712);
                                        oVar7.s(false);
                                    }
                                }
                                return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                }, true), 126);
                a.a.c(NavHost, kf.r0.f26043d.f26048a, null, new t0.a(-2142313897, new kg.g() { // from class: kf.b
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        String string;
                        switch (i4) {
                            case 0:
                                final r4.a0 a0Var3 = (r4.a0) a0Var2;
                                l2 l2Var3 = (l2) l2Var2;
                                t0 t0Var3 = (t0) t0Var2;
                                s.i composable = (s.i) obj2;
                                r4.k it = (r4.k) obj3;
                                l0.o oVar = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable, "$this$composable");
                                kotlin.jvm.internal.m.f(it, "it");
                                final int i110 = 0;
                                h0.c(a0Var3, l2Var3, o0.f26026d, null, (String) t0Var3.getValue(), t0.f.b(oVar, 1050146989, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i110;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var3;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var3;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar, 196992, 8);
                                break;
                            case 1:
                                r4.a0 a0Var4 = (r4.a0) a0Var2;
                                l2 l2Var4 = (l2) l2Var2;
                                t0 t0Var4 = (t0) t0Var2;
                                s.i composable2 = (s.i) obj2;
                                r4.k it2 = (r4.k) obj3;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable2, "$this$composable");
                                kotlin.jvm.internal.m.f(it2, "it");
                                h0.c(a0Var4, l2Var4, m0.f26017d, null, (String) t0Var4.getValue(), i0.f25972a, (l0.o) obj4, 196992, 8);
                                break;
                            case 2:
                                r4.a0 a0Var5 = (r4.a0) a0Var2;
                                l2 l2Var5 = (l2) l2Var2;
                                t0 t0Var5 = (t0) t0Var2;
                                s.i composable3 = (s.i) obj2;
                                r4.k it3 = (r4.k) obj3;
                                l0.o oVar2 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable3, "$this$composable");
                                kotlin.jvm.internal.m.f(it3, "it");
                                h0.c(a0Var5, l2Var5, r0.f26043d, null, (String) t0Var5.getValue(), t0.f.b(oVar2, 329227567, new y0(l2Var5, 3)), oVar2, 196992, 8);
                                break;
                            case 3:
                                r4.a0 a0Var6 = (r4.a0) a0Var2;
                                l2 l2Var6 = (l2) l2Var2;
                                t0 t0Var6 = (t0) t0Var2;
                                s.i composable4 = (s.i) obj2;
                                r4.k it4 = (r4.k) obj3;
                                l0.o oVar3 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable4, "$this$composable");
                                kotlin.jvm.internal.m.f(it4, "it");
                                h0.c(a0Var6, l2Var6, n0.f26023d, null, (String) t0Var6.getValue(), t0.f.b(oVar3, -31232144, new a1(14, l2Var6, a0Var6)), oVar3, 196992, 8);
                                break;
                            case 4:
                                r4.a0 a0Var7 = (r4.a0) a0Var2;
                                l2 l2Var7 = (l2) l2Var2;
                                t0 t0Var7 = (t0) t0Var2;
                                s.i composable5 = (s.i) obj2;
                                r4.k it5 = (r4.k) obj3;
                                l0.o oVar4 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable5, "$this$composable");
                                kotlin.jvm.internal.m.f(it5, "it");
                                h0.c(a0Var7, l2Var7, q0.f26040d, null, (String) t0Var7.getValue(), t0.f.b(oVar4, -402743116, new x0(10, a0Var7, l2Var7, t0Var7)), oVar4, 196992, 8);
                                break;
                            case 5:
                                r4.a0 a0Var8 = (r4.a0) a0Var2;
                                l2 l2Var8 = (l2) l2Var2;
                                t0 t0Var8 = (t0) t0Var2;
                                s.i composable6 = (s.i) obj2;
                                r4.k it6 = (r4.k) obj3;
                                l0.o oVar5 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable6, "$this$composable");
                                kotlin.jvm.internal.m.f(it6, "it");
                                h0.c(a0Var8, l2Var8, p0.f26033d, null, (String) t0Var8.getValue(), t0.f.b(oVar5, 1771066411, new y0(l2Var8, 9)), oVar5, 196992, 8);
                                break;
                            case 6:
                                final r4.a0 a0Var9 = (r4.a0) a0Var2;
                                l2 l2Var9 = (l2) l2Var2;
                                t0 t0Var9 = (t0) t0Var2;
                                s.i composable7 = (s.i) obj2;
                                r4.k it7 = (r4.k) obj3;
                                l0.o oVar6 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable7, "$this$composable");
                                kotlin.jvm.internal.m.f(it7, "it");
                                Bundle bundleA = it7.a();
                                if (bundleA == null || (string = bundleA.getString("serverId")) == null) {
                                    string = "";
                                }
                                String str8 = string;
                                oVar6.W(-1633490746);
                                boolean zG = oVar6.g(str8);
                                Object objM = oVar6.M();
                                if (zG || objM == l0.k.f26310a) {
                                    objM = new af.w(17, (ag.c) null, t0Var9, str8);
                                    oVar6.i0(objM);
                                }
                                oVar6.s(false);
                                l0.p.h(str8, (kg.e) objM, oVar6);
                                final int i20 = 1;
                                h0.c(a0Var9, l2Var9, l0.f26010d, str8, (String) t0Var9.getValue(), t0.f.b(oVar6, 1410606700, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i20;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var9;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var9;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar6, 196992, 0);
                                break;
                            default:
                                List list = (List) a0Var2;
                                String name2 = (String) l2Var2;
                                kg.c cVar4 = (kg.c) t0Var2;
                                y.c items = (y.c) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                l0.o oVar7 = (l0.o) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                kotlin.jvm.internal.m.f(items, "$this$items");
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= oVar7.e(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 145) == 144 && oVar7.E()) {
                                    oVar7.Q();
                                } else {
                                    File file2 = (File) list.get(iIntValue);
                                    if (iIntValue != 0) {
                                        name2 = file2.getName();
                                    }
                                    String str9 = name2;
                                    kotlin.jvm.internal.m.c(str9);
                                    long j11 = iIntValue == list.size() + (-1) ? d1.u.f19345c : of.k.f28729f;
                                    long j12 = g1.j(13);
                                    f2.s sVar = iIntValue == list.size() + (-1) ? f2.s.D : f2.s.f21565f;
                                    oVar7.W(-1633490746);
                                    boolean zG2 = oVar7.g(cVar4) | oVar7.i(file2);
                                    Object objM2 = oVar7.M();
                                    if (zG2 || objM2 == l0.k.f26310a) {
                                        objM2 = new af.c0(15, cVar4, file2);
                                        oVar7.i0(objM2);
                                    }
                                    oVar7.s(false);
                                    x0.l lVar = x0.l.f35300a;
                                    a7.b(str9, androidx.compose.foundation.a.f(lVar, false, null, null, (kg.a) objM2, 7), j11, j12, sVar, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 3072, 0, 131024);
                                    if (iIntValue < list.size() - 1) {
                                        oVar7.W(-994005474);
                                        of.f0.g(n5.l(), null, androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.l(lVar, 16), 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), of.k.f28743u, oVar7, 3504, 0);
                                        oVar7.s(false);
                                    } else {
                                        oVar7.W(-993766712);
                                        oVar7.s(false);
                                    }
                                }
                                return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                }, true), 126);
                a.a.c(NavHost, kf.n0.f26023d.f26048a, null, new t0.a(1792193688, new kg.g() { // from class: kf.b
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        String string;
                        switch (i15) {
                            case 0:
                                final r4.a0 a0Var3 = (r4.a0) a0Var2;
                                l2 l2Var3 = (l2) l2Var2;
                                t0 t0Var3 = (t0) t0Var2;
                                s.i composable = (s.i) obj2;
                                r4.k it = (r4.k) obj3;
                                l0.o oVar = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable, "$this$composable");
                                kotlin.jvm.internal.m.f(it, "it");
                                final int i110 = 0;
                                h0.c(a0Var3, l2Var3, o0.f26026d, null, (String) t0Var3.getValue(), t0.f.b(oVar, 1050146989, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i110;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var3;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var3;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar, 196992, 8);
                                break;
                            case 1:
                                r4.a0 a0Var4 = (r4.a0) a0Var2;
                                l2 l2Var4 = (l2) l2Var2;
                                t0 t0Var4 = (t0) t0Var2;
                                s.i composable2 = (s.i) obj2;
                                r4.k it2 = (r4.k) obj3;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable2, "$this$composable");
                                kotlin.jvm.internal.m.f(it2, "it");
                                h0.c(a0Var4, l2Var4, m0.f26017d, null, (String) t0Var4.getValue(), i0.f25972a, (l0.o) obj4, 196992, 8);
                                break;
                            case 2:
                                r4.a0 a0Var5 = (r4.a0) a0Var2;
                                l2 l2Var5 = (l2) l2Var2;
                                t0 t0Var5 = (t0) t0Var2;
                                s.i composable3 = (s.i) obj2;
                                r4.k it3 = (r4.k) obj3;
                                l0.o oVar2 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable3, "$this$composable");
                                kotlin.jvm.internal.m.f(it3, "it");
                                h0.c(a0Var5, l2Var5, r0.f26043d, null, (String) t0Var5.getValue(), t0.f.b(oVar2, 329227567, new y0(l2Var5, 3)), oVar2, 196992, 8);
                                break;
                            case 3:
                                r4.a0 a0Var6 = (r4.a0) a0Var2;
                                l2 l2Var6 = (l2) l2Var2;
                                t0 t0Var6 = (t0) t0Var2;
                                s.i composable4 = (s.i) obj2;
                                r4.k it4 = (r4.k) obj3;
                                l0.o oVar3 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable4, "$this$composable");
                                kotlin.jvm.internal.m.f(it4, "it");
                                h0.c(a0Var6, l2Var6, n0.f26023d, null, (String) t0Var6.getValue(), t0.f.b(oVar3, -31232144, new a1(14, l2Var6, a0Var6)), oVar3, 196992, 8);
                                break;
                            case 4:
                                r4.a0 a0Var7 = (r4.a0) a0Var2;
                                l2 l2Var7 = (l2) l2Var2;
                                t0 t0Var7 = (t0) t0Var2;
                                s.i composable5 = (s.i) obj2;
                                r4.k it5 = (r4.k) obj3;
                                l0.o oVar4 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable5, "$this$composable");
                                kotlin.jvm.internal.m.f(it5, "it");
                                h0.c(a0Var7, l2Var7, q0.f26040d, null, (String) t0Var7.getValue(), t0.f.b(oVar4, -402743116, new x0(10, a0Var7, l2Var7, t0Var7)), oVar4, 196992, 8);
                                break;
                            case 5:
                                r4.a0 a0Var8 = (r4.a0) a0Var2;
                                l2 l2Var8 = (l2) l2Var2;
                                t0 t0Var8 = (t0) t0Var2;
                                s.i composable6 = (s.i) obj2;
                                r4.k it6 = (r4.k) obj3;
                                l0.o oVar5 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable6, "$this$composable");
                                kotlin.jvm.internal.m.f(it6, "it");
                                h0.c(a0Var8, l2Var8, p0.f26033d, null, (String) t0Var8.getValue(), t0.f.b(oVar5, 1771066411, new y0(l2Var8, 9)), oVar5, 196992, 8);
                                break;
                            case 6:
                                final r4.a0 a0Var9 = (r4.a0) a0Var2;
                                l2 l2Var9 = (l2) l2Var2;
                                t0 t0Var9 = (t0) t0Var2;
                                s.i composable7 = (s.i) obj2;
                                r4.k it7 = (r4.k) obj3;
                                l0.o oVar6 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable7, "$this$composable");
                                kotlin.jvm.internal.m.f(it7, "it");
                                Bundle bundleA = it7.a();
                                if (bundleA == null || (string = bundleA.getString("serverId")) == null) {
                                    string = "";
                                }
                                String str8 = string;
                                oVar6.W(-1633490746);
                                boolean zG = oVar6.g(str8);
                                Object objM = oVar6.M();
                                if (zG || objM == l0.k.f26310a) {
                                    objM = new af.w(17, (ag.c) null, t0Var9, str8);
                                    oVar6.i0(objM);
                                }
                                oVar6.s(false);
                                l0.p.h(str8, (kg.e) objM, oVar6);
                                final int i20 = 1;
                                h0.c(a0Var9, l2Var9, l0.f26010d, str8, (String) t0Var9.getValue(), t0.f.b(oVar6, 1410606700, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i21 = i20;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i21) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var9;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var9;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar6, 196992, 0);
                                break;
                            default:
                                List list = (List) a0Var2;
                                String name2 = (String) l2Var2;
                                kg.c cVar4 = (kg.c) t0Var2;
                                y.c items = (y.c) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                l0.o oVar7 = (l0.o) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                kotlin.jvm.internal.m.f(items, "$this$items");
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= oVar7.e(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 145) == 144 && oVar7.E()) {
                                    oVar7.Q();
                                } else {
                                    File file2 = (File) list.get(iIntValue);
                                    if (iIntValue != 0) {
                                        name2 = file2.getName();
                                    }
                                    String str9 = name2;
                                    kotlin.jvm.internal.m.c(str9);
                                    long j11 = iIntValue == list.size() + (-1) ? d1.u.f19345c : of.k.f28729f;
                                    long j12 = g1.j(13);
                                    f2.s sVar = iIntValue == list.size() + (-1) ? f2.s.D : f2.s.f21565f;
                                    oVar7.W(-1633490746);
                                    boolean zG2 = oVar7.g(cVar4) | oVar7.i(file2);
                                    Object objM2 = oVar7.M();
                                    if (zG2 || objM2 == l0.k.f26310a) {
                                        objM2 = new af.c0(15, cVar4, file2);
                                        oVar7.i0(objM2);
                                    }
                                    oVar7.s(false);
                                    x0.l lVar = x0.l.f35300a;
                                    a7.b(str9, androidx.compose.foundation.a.f(lVar, false, null, null, (kg.a) objM2, 7), j11, j12, sVar, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 3072, 0, 131024);
                                    if (iIntValue < list.size() - 1) {
                                        oVar7.W(-994005474);
                                        of.f0.g(n5.l(), null, androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.l(lVar, 16), 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), of.k.f28743u, oVar7, 3504, 0);
                                        oVar7.s(false);
                                    } else {
                                        oVar7.W(-993766712);
                                        oVar7.s(false);
                                    }
                                }
                                return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                }, true), 126);
                oj.a aVar3 = (oj.a) new n6.a(6).f28395b;
                aVar3.f28842b = g0Var;
                r4.g0 g0Var3 = (r4.g0) aVar3.f28842b;
                if (g0Var3 != null) {
                    g0Var = g0Var3;
                }
                List listE = th.E(new r4.e(new r4.f(g0Var)));
                final int i20 = false ? 1 : 0;
                a.a.c(NavHost, "plugins/{serverId}", listE, new t0.a(1431733977, new kg.g() { // from class: kf.c
                    /* JADX WARN: Code duplicated, block: B:129:0x035f  */
                    /* JADX WARN: Code duplicated, block: B:39:0x00fb  */
                    /* JADX WARN: Code duplicated, block: B:83:0x026d  */
                    /* JADX WARN: Code duplicated, block: B:85:0x0275  */
                    /* JADX WARN: Code duplicated, block: B:86:0x0278  */
                    /* JADX WARN: Code duplicated, block: B:89:0x027c  */
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        xe.g gVar3;
                        String str8;
                        String strB;
                        vf.r rVar;
                        String str9;
                        Object objI5;
                        String str10;
                        Object objI6;
                        switch (i20) {
                            case 0:
                                l2 l2Var3 = l2Var2;
                                r4.a0 a0Var3 = a0Var2;
                                s.i composable = (s.i) obj2;
                                r4.k it = (r4.k) obj3;
                                l0.o oVar = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                vf.r rVar2 = vf.r.f34459a;
                                l0.o0 o0Var = l0.k.f26310a;
                                kotlin.jvm.internal.m.f(composable, "$this$composable");
                                kotlin.jvm.internal.m.f(it, "it");
                                oVar.W(1890788296);
                                h1 h1VarA = m4.b.a(oVar);
                                if (h1VarA == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                }
                                c1 c1VarH = e1.h(h1VarA, oVar);
                                oVar.W(1729797275);
                                z0 z0VarA = a5.A(gf.v.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar);
                                oVar.s(false);
                                oVar.s(false);
                                t0 t0VarY = l0.p.y(((gf.v) z0VarA).f22802f, oVar);
                                t0 t0VarY2 = l0.p.y(l2Var3.O, oVar);
                                t0 t0VarY3 = l0.p.y(l2Var3.D, oVar);
                                x0.o oVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.d(1.0f), of.k.f28724a, d1.h0.f19312a);
                                oVar.W(-49441252);
                                WeakHashMap weakHashMap = i1.f35183v;
                                d1 d1Var = x.b.e(oVar).f35193k;
                                oVar.s(false);
                                x0.o oVarB2 = x0.a.b(l1.a(oVarB, new x.p0(d1Var, 16)), new x.d0(3, 12));
                                oVar.W(-483455358);
                                q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
                                oVar.W(-1323940314);
                                int i21 = oVar.P;
                                l0.e1 e1VarO = oVar.o();
                                s1.k.f31854y.getClass();
                                s1.i iVar = s1.j.f31843b;
                                t0.a aVarH = v0.h(oVarB2);
                                oVar.Z();
                                if (oVar.O) {
                                    oVar.n(iVar);
                                } else {
                                    oVar.l0();
                                }
                                l0.p.V(h0VarA, s1.j.f31847f, oVar);
                                l0.p.V(e1VarO, s1.j.f31846e, oVar);
                                s1.h hVar = s1.j.f31848g;
                                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i21))) {
                                    l.c.r(i21, oVar, i21, hVar);
                                }
                                l.c.s(0, aVarH, new r1(oVar), oVar, 2058660585);
                                xe.g gVar4 = (xe.g) t0VarY.getValue();
                                if (gVar4 != null && gVar4.f35958e == xe.k.f35995a && gVar4.E == null) {
                                    String str11 = gVar4.L;
                                    if (str11 == null || !str11.equals("purpur")) {
                                        str11 = null;
                                    }
                                    if (kotlin.jvm.internal.m.a(str11, "purpur")) {
                                        xe.g gVar5 = (xe.g) t0VarY.getValue();
                                        String str12 = gVar5 != null ? gVar5.f35973u : null;
                                        strB = qf.c.b(new Object[]{str12 != null ? str12 : ""}, R.string.pur_plugins_header, "Plugins · Purpur %1$s");
                                    } else {
                                        gVar3 = (xe.g) t0VarY.getValue();
                                        if (gVar3 != null) {
                                            str8 = gVar3.f35973u;
                                        } else {
                                            str8 = null;
                                        }
                                        strB = qf.c.b(new Object[]{str8 != null ? str8 : ""}, R.string.t_976b1522d1, "Plugins · Paper %1$s");
                                    }
                                } else {
                                    gVar3 = (xe.g) t0VarY.getValue();
                                    if (gVar3 != null) {
                                        str8 = gVar3.f35973u;
                                    } else {
                                        str8 = null;
                                    }
                                    strB = qf.c.b(new Object[]{str8 != null ? str8 : ""}, R.string.t_976b1522d1, "Plugins · Paper %1$s");
                                }
                                String str13 = strB;
                                oVar.W(5004770);
                                boolean zI = oVar.i(a0Var3);
                                Object objM = oVar.M();
                                if (zI || objM == o0Var) {
                                    objM = new a(a0Var3, 2);
                                    oVar.i0(objM);
                                }
                                kg.a aVar4 = (kg.a) objM;
                                oVar.s(false);
                                xe.g gVar6 = (xe.g) t0VarY.getValue();
                                lf.x.R(str13, aVar4, null, gVar6 != null ? gVar6.f35955b : null, false, 0L, null, oVar, 0, 116);
                                xe.g gVar7 = (xe.g) t0VarY.getValue();
                                if (gVar7 == null) {
                                    oVar.W(298931114);
                                    oVar.s(false);
                                    rVar = null;
                                } else {
                                    oVar.W(298931115);
                                    boolean z8 = kotlin.jvm.internal.m.a((String) t0VarY2.getValue(), gVar7.f35954a) && th.F(xe.i.f35982c, xe.i.f35981b).contains((xe.i) t0VarY3.getValue());
                                    oVar.W(-1633490746);
                                    boolean zI2 = oVar.i(l2Var3) | oVar.g(gVar7);
                                    Object objM2 = oVar.M();
                                    if (zI2 || objM2 == o0Var) {
                                        objM2 = new f(l2Var3, gVar7, 0);
                                        oVar.i0(objM2);
                                    }
                                    oVar.s(false);
                                    lf.x.f0(gVar7, z8, (kg.a) objM2, null, oVar, 0);
                                    oVar.s(false);
                                    rVar = rVar2;
                                }
                                if (rVar == null) {
                                    oVar.W(-128896974);
                                    Context context2 = qf.c.f30553c;
                                    if (context2 != null) {
                                        try {
                                            objI5 = context2.getString(R.string.t_76eba3ab15);
                                        } catch (Throwable th5) {
                                            objI5 = n5.i(th5);
                                        }
                                        str9 = (String) (objI5 instanceof vf.h ? null : objI5);
                                        if (str9 == null) {
                                            str9 = "Loading server…";
                                        }
                                    } else {
                                        str9 = "Loading server…";
                                    }
                                    a7.b(str9, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                                    break;
                                } else {
                                    oVar.W(-128904538);
                                }
                                oVar.s(false);
                                l.c.w(oVar, false, true, false, false);
                                return rVar2;
                            default:
                                l2 l2Var4 = l2Var2;
                                r4.a0 a0Var4 = a0Var2;
                                s.i composable2 = (s.i) obj2;
                                r4.k it2 = (r4.k) obj3;
                                l0.o oVar2 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable2, "$this$composable");
                                kotlin.jvm.internal.m.f(it2, "it");
                                oVar2.W(1849434622);
                                Object objM3 = oVar2.M();
                                l0.o0 o0Var2 = l0.k.f26310a;
                                if (objM3 == o0Var2) {
                                    objM3 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                                    oVar2.i0(objM3);
                                }
                                t0 t0Var3 = (t0) objM3;
                                oVar2.s(false);
                                t0 t0VarY4 = l0.p.y(l2Var4.f22569e0, oVar2);
                                Boolean bool = (Boolean) t0VarY4.getValue();
                                bool.booleanValue();
                                oVar2.W(-1633490746);
                                boolean zG = oVar2.g(t0VarY4);
                                Object objM4 = oVar2.M();
                                if (zG || objM4 == o0Var2) {
                                    objM4 = new g0(t0VarY4, t0Var3, null, 0);
                                    oVar2.i0(objM4);
                                }
                                oVar2.s(false);
                                l0.p.h(bool, (kg.e) objM4, oVar2);
                                oVar2.W(5004770);
                                boolean zI3 = oVar2.i(a0Var4);
                                Object objM5 = oVar2.M();
                                if (zI3 || objM5 == o0Var2) {
                                    objM5 = new a(a0Var4, 1);
                                    oVar2.i0(objM5);
                                }
                                kg.a aVar5 = (kg.a) objM5;
                                oVar2.s(false);
                                oVar2.W(-1633490746);
                                boolean zI4 = oVar2.i(l2Var4);
                                Object objM6 = oVar2.M();
                                if (zI4 || objM6 == o0Var2) {
                                    objM6 = new d(l2Var4, t0Var3, 0);
                                    oVar2.i0(objM6);
                                }
                                oVar2.s(false);
                                u2.c(aVar5, null, (kg.a) objM6, oVar2, 0);
                                if (((Boolean) t0Var3.getValue()).booleanValue()) {
                                    Object objC = t.f.c(-1297557962, 5004770, oVar2);
                                    if (objC == o0Var2) {
                                        objC = new v2(t0Var3, 9);
                                        oVar2.i0(objC);
                                    }
                                    kg.a aVar6 = (kg.a) objC;
                                    oVar2.s(false);
                                    Context context3 = qf.c.f30553c;
                                    if (context3 != null) {
                                        try {
                                            objI6 = context3.getString(R.string.c109p_offer_title);
                                        } catch (Throwable th6) {
                                            objI6 = n5.i(th6);
                                        }
                                        str10 = (String) (objI6 instanceof vf.h ? null : objI6);
                                        if (str10 == null) {
                                            str10 = "Unlock with Premium";
                                        }
                                    } else {
                                        str10 = "Unlock with Premium";
                                    }
                                    ef.h0.c(l2Var4, false, aVar6, null, str10, true, false, null, oVar2, 197040, 200);
                                    oVar2.s(false);
                                    break;
                                } else {
                                    oVar2.W(-1569379736);
                                    oVar2.s(false);
                                }
                                return vf.r.f34459a;
                        }
                    }
                }, true), 124);
                a.a.c(NavHost, "new_server", null, new t0.a(1071274266, new kg.g() { // from class: kf.c
                    /* JADX WARN: Code duplicated, block: B:129:0x035f  */
                    /* JADX WARN: Code duplicated, block: B:39:0x00fb  */
                    /* JADX WARN: Code duplicated, block: B:83:0x026d  */
                    /* JADX WARN: Code duplicated, block: B:85:0x0275  */
                    /* JADX WARN: Code duplicated, block: B:86:0x0278  */
                    /* JADX WARN: Code duplicated, block: B:89:0x027c  */
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        xe.g gVar3;
                        String str8;
                        String strB;
                        vf.r rVar;
                        String str9;
                        Object objI5;
                        String str10;
                        Object objI6;
                        switch (i16) {
                            case 0:
                                l2 l2Var3 = l2Var2;
                                r4.a0 a0Var3 = a0Var2;
                                s.i composable = (s.i) obj2;
                                r4.k it = (r4.k) obj3;
                                l0.o oVar = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                vf.r rVar2 = vf.r.f34459a;
                                l0.o0 o0Var = l0.k.f26310a;
                                kotlin.jvm.internal.m.f(composable, "$this$composable");
                                kotlin.jvm.internal.m.f(it, "it");
                                oVar.W(1890788296);
                                h1 h1VarA = m4.b.a(oVar);
                                if (h1VarA == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                }
                                c1 c1VarH = e1.h(h1VarA, oVar);
                                oVar.W(1729797275);
                                z0 z0VarA = a5.A(gf.v.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar);
                                oVar.s(false);
                                oVar.s(false);
                                t0 t0VarY = l0.p.y(((gf.v) z0VarA).f22802f, oVar);
                                t0 t0VarY2 = l0.p.y(l2Var3.O, oVar);
                                t0 t0VarY3 = l0.p.y(l2Var3.D, oVar);
                                x0.o oVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.d(1.0f), of.k.f28724a, d1.h0.f19312a);
                                oVar.W(-49441252);
                                WeakHashMap weakHashMap = i1.f35183v;
                                d1 d1Var = x.b.e(oVar).f35193k;
                                oVar.s(false);
                                x0.o oVarB2 = x0.a.b(l1.a(oVarB, new x.p0(d1Var, 16)), new x.d0(3, 12));
                                oVar.W(-483455358);
                                q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
                                oVar.W(-1323940314);
                                int i21 = oVar.P;
                                l0.e1 e1VarO = oVar.o();
                                s1.k.f31854y.getClass();
                                s1.i iVar = s1.j.f31843b;
                                t0.a aVarH = v0.h(oVarB2);
                                oVar.Z();
                                if (oVar.O) {
                                    oVar.n(iVar);
                                } else {
                                    oVar.l0();
                                }
                                l0.p.V(h0VarA, s1.j.f31847f, oVar);
                                l0.p.V(e1VarO, s1.j.f31846e, oVar);
                                s1.h hVar = s1.j.f31848g;
                                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i21))) {
                                    l.c.r(i21, oVar, i21, hVar);
                                }
                                l.c.s(0, aVarH, new r1(oVar), oVar, 2058660585);
                                xe.g gVar4 = (xe.g) t0VarY.getValue();
                                if (gVar4 != null && gVar4.f35958e == xe.k.f35995a && gVar4.E == null) {
                                    String str11 = gVar4.L;
                                    if (str11 == null || !str11.equals("purpur")) {
                                        str11 = null;
                                    }
                                    if (kotlin.jvm.internal.m.a(str11, "purpur")) {
                                        xe.g gVar5 = (xe.g) t0VarY.getValue();
                                        String str12 = gVar5 != null ? gVar5.f35973u : null;
                                        strB = qf.c.b(new Object[]{str12 != null ? str12 : ""}, R.string.pur_plugins_header, "Plugins · Purpur %1$s");
                                    } else {
                                        gVar3 = (xe.g) t0VarY.getValue();
                                        if (gVar3 != null) {
                                            str8 = gVar3.f35973u;
                                        } else {
                                            str8 = null;
                                        }
                                        strB = qf.c.b(new Object[]{str8 != null ? str8 : ""}, R.string.t_976b1522d1, "Plugins · Paper %1$s");
                                    }
                                } else {
                                    gVar3 = (xe.g) t0VarY.getValue();
                                    if (gVar3 != null) {
                                        str8 = gVar3.f35973u;
                                    } else {
                                        str8 = null;
                                    }
                                    strB = qf.c.b(new Object[]{str8 != null ? str8 : ""}, R.string.t_976b1522d1, "Plugins · Paper %1$s");
                                }
                                String str13 = strB;
                                oVar.W(5004770);
                                boolean zI = oVar.i(a0Var3);
                                Object objM = oVar.M();
                                if (zI || objM == o0Var) {
                                    objM = new a(a0Var3, 2);
                                    oVar.i0(objM);
                                }
                                kg.a aVar4 = (kg.a) objM;
                                oVar.s(false);
                                xe.g gVar6 = (xe.g) t0VarY.getValue();
                                lf.x.R(str13, aVar4, null, gVar6 != null ? gVar6.f35955b : null, false, 0L, null, oVar, 0, 116);
                                xe.g gVar7 = (xe.g) t0VarY.getValue();
                                if (gVar7 == null) {
                                    oVar.W(298931114);
                                    oVar.s(false);
                                    rVar = null;
                                } else {
                                    oVar.W(298931115);
                                    boolean z8 = kotlin.jvm.internal.m.a((String) t0VarY2.getValue(), gVar7.f35954a) && th.F(xe.i.f35982c, xe.i.f35981b).contains((xe.i) t0VarY3.getValue());
                                    oVar.W(-1633490746);
                                    boolean zI2 = oVar.i(l2Var3) | oVar.g(gVar7);
                                    Object objM2 = oVar.M();
                                    if (zI2 || objM2 == o0Var) {
                                        objM2 = new f(l2Var3, gVar7, 0);
                                        oVar.i0(objM2);
                                    }
                                    oVar.s(false);
                                    lf.x.f0(gVar7, z8, (kg.a) objM2, null, oVar, 0);
                                    oVar.s(false);
                                    rVar = rVar2;
                                }
                                if (rVar == null) {
                                    oVar.W(-128896974);
                                    Context context2 = qf.c.f30553c;
                                    if (context2 != null) {
                                        try {
                                            objI5 = context2.getString(R.string.t_76eba3ab15);
                                        } catch (Throwable th5) {
                                            objI5 = n5.i(th5);
                                        }
                                        str9 = (String) (objI5 instanceof vf.h ? null : objI5);
                                        if (str9 == null) {
                                            str9 = "Loading server…";
                                        }
                                    } else {
                                        str9 = "Loading server…";
                                    }
                                    a7.b(str9, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                                    break;
                                } else {
                                    oVar.W(-128904538);
                                }
                                oVar.s(false);
                                l.c.w(oVar, false, true, false, false);
                                return rVar2;
                            default:
                                l2 l2Var4 = l2Var2;
                                r4.a0 a0Var4 = a0Var2;
                                s.i composable2 = (s.i) obj2;
                                r4.k it2 = (r4.k) obj3;
                                l0.o oVar2 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable2, "$this$composable");
                                kotlin.jvm.internal.m.f(it2, "it");
                                oVar2.W(1849434622);
                                Object objM3 = oVar2.M();
                                l0.o0 o0Var2 = l0.k.f26310a;
                                if (objM3 == o0Var2) {
                                    objM3 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                                    oVar2.i0(objM3);
                                }
                                t0 t0Var3 = (t0) objM3;
                                oVar2.s(false);
                                t0 t0VarY4 = l0.p.y(l2Var4.f22569e0, oVar2);
                                Boolean bool = (Boolean) t0VarY4.getValue();
                                bool.booleanValue();
                                oVar2.W(-1633490746);
                                boolean zG = oVar2.g(t0VarY4);
                                Object objM4 = oVar2.M();
                                if (zG || objM4 == o0Var2) {
                                    objM4 = new g0(t0VarY4, t0Var3, null, 0);
                                    oVar2.i0(objM4);
                                }
                                oVar2.s(false);
                                l0.p.h(bool, (kg.e) objM4, oVar2);
                                oVar2.W(5004770);
                                boolean zI3 = oVar2.i(a0Var4);
                                Object objM5 = oVar2.M();
                                if (zI3 || objM5 == o0Var2) {
                                    objM5 = new a(a0Var4, 1);
                                    oVar2.i0(objM5);
                                }
                                kg.a aVar5 = (kg.a) objM5;
                                oVar2.s(false);
                                oVar2.W(-1633490746);
                                boolean zI4 = oVar2.i(l2Var4);
                                Object objM6 = oVar2.M();
                                if (zI4 || objM6 == o0Var2) {
                                    objM6 = new d(l2Var4, t0Var3, 0);
                                    oVar2.i0(objM6);
                                }
                                oVar2.s(false);
                                u2.c(aVar5, null, (kg.a) objM6, oVar2, 0);
                                if (((Boolean) t0Var3.getValue()).booleanValue()) {
                                    Object objC = t.f.c(-1297557962, 5004770, oVar2);
                                    if (objC == o0Var2) {
                                        objC = new v2(t0Var3, 9);
                                        oVar2.i0(objC);
                                    }
                                    kg.a aVar6 = (kg.a) objC;
                                    oVar2.s(false);
                                    Context context3 = qf.c.f30553c;
                                    if (context3 != null) {
                                        try {
                                            objI6 = context3.getString(R.string.c109p_offer_title);
                                        } catch (Throwable th6) {
                                            objI6 = n5.i(th6);
                                        }
                                        str10 = (String) (objI6 instanceof vf.h ? null : objI6);
                                        if (str10 == null) {
                                            str10 = "Unlock with Premium";
                                        }
                                    } else {
                                        str10 = "Unlock with Premium";
                                    }
                                    ef.h0.c(l2Var4, false, aVar6, null, str10, true, false, null, oVar2, 197040, 200);
                                    oVar2.s(false);
                                    break;
                                } else {
                                    oVar2.W(-1569379736);
                                    oVar2.s(false);
                                }
                                return vf.r.f34459a;
                        }
                    }
                }, true), 126);
                break;
            case 6:
                final List list = (List) this.f584b;
                final String str8 = (String) this.f585c;
                final kg.c cVar4 = (kg.c) this.f586d;
                y.f LazyRow = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyRow, "$this$LazyRow");
                final int i21 = 7;
                LazyRow.b(list.size(), null, y.p.f36313c, new t0.a(1578483514, new kg.g() { // from class: kf.b
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        String string;
                        switch (i21) {
                            case 0:
                                final r4.a0 a0Var3 = (r4.a0) list;
                                l2 l2Var3 = (l2) str8;
                                t0 t0Var3 = (t0) cVar4;
                                s.i composable = (s.i) obj2;
                                r4.k it = (r4.k) obj3;
                                l0.o oVar = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable, "$this$composable");
                                kotlin.jvm.internal.m.f(it, "it");
                                final int i110 = 0;
                                h0.c(a0Var3, l2Var3, o0.f26026d, null, (String) t0Var3.getValue(), t0.f.b(oVar, 1050146989, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i22 = i110;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i22) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var3;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var3;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar, 196992, 8);
                                break;
                            case 1:
                                r4.a0 a0Var4 = (r4.a0) list;
                                l2 l2Var4 = (l2) str8;
                                t0 t0Var4 = (t0) cVar4;
                                s.i composable2 = (s.i) obj2;
                                r4.k it2 = (r4.k) obj3;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable2, "$this$composable");
                                kotlin.jvm.internal.m.f(it2, "it");
                                h0.c(a0Var4, l2Var4, m0.f26017d, null, (String) t0Var4.getValue(), i0.f25972a, (l0.o) obj4, 196992, 8);
                                break;
                            case 2:
                                r4.a0 a0Var5 = (r4.a0) list;
                                l2 l2Var5 = (l2) str8;
                                t0 t0Var5 = (t0) cVar4;
                                s.i composable3 = (s.i) obj2;
                                r4.k it3 = (r4.k) obj3;
                                l0.o oVar2 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable3, "$this$composable");
                                kotlin.jvm.internal.m.f(it3, "it");
                                h0.c(a0Var5, l2Var5, r0.f26043d, null, (String) t0Var5.getValue(), t0.f.b(oVar2, 329227567, new y0(l2Var5, 3)), oVar2, 196992, 8);
                                break;
                            case 3:
                                r4.a0 a0Var6 = (r4.a0) list;
                                l2 l2Var6 = (l2) str8;
                                t0 t0Var6 = (t0) cVar4;
                                s.i composable4 = (s.i) obj2;
                                r4.k it4 = (r4.k) obj3;
                                l0.o oVar3 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable4, "$this$composable");
                                kotlin.jvm.internal.m.f(it4, "it");
                                h0.c(a0Var6, l2Var6, n0.f26023d, null, (String) t0Var6.getValue(), t0.f.b(oVar3, -31232144, new a1(14, l2Var6, a0Var6)), oVar3, 196992, 8);
                                break;
                            case 4:
                                r4.a0 a0Var7 = (r4.a0) list;
                                l2 l2Var7 = (l2) str8;
                                t0 t0Var7 = (t0) cVar4;
                                s.i composable5 = (s.i) obj2;
                                r4.k it5 = (r4.k) obj3;
                                l0.o oVar4 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable5, "$this$composable");
                                kotlin.jvm.internal.m.f(it5, "it");
                                h0.c(a0Var7, l2Var7, q0.f26040d, null, (String) t0Var7.getValue(), t0.f.b(oVar4, -402743116, new x0(10, a0Var7, l2Var7, t0Var7)), oVar4, 196992, 8);
                                break;
                            case 5:
                                r4.a0 a0Var8 = (r4.a0) list;
                                l2 l2Var8 = (l2) str8;
                                t0 t0Var8 = (t0) cVar4;
                                s.i composable6 = (s.i) obj2;
                                r4.k it6 = (r4.k) obj3;
                                l0.o oVar5 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable6, "$this$composable");
                                kotlin.jvm.internal.m.f(it6, "it");
                                h0.c(a0Var8, l2Var8, p0.f26033d, null, (String) t0Var8.getValue(), t0.f.b(oVar5, 1771066411, new y0(l2Var8, 9)), oVar5, 196992, 8);
                                break;
                            case 6:
                                final r4.a0 a0Var9 = (r4.a0) list;
                                l2 l2Var9 = (l2) str8;
                                t0 t0Var9 = (t0) cVar4;
                                s.i composable7 = (s.i) obj2;
                                r4.k it7 = (r4.k) obj3;
                                l0.o oVar6 = (l0.o) obj4;
                                ((Integer) obj5).getClass();
                                kotlin.jvm.internal.m.f(composable7, "$this$composable");
                                kotlin.jvm.internal.m.f(it7, "it");
                                Bundle bundleA = it7.a();
                                if (bundleA == null || (string = bundleA.getString("serverId")) == null) {
                                    string = "";
                                }
                                String str9 = string;
                                oVar6.W(-1633490746);
                                boolean zG = oVar6.g(str9);
                                Object objM = oVar6.M();
                                if (zG || objM == l0.k.f26310a) {
                                    objM = new af.w(17, (ag.c) null, t0Var9, str9);
                                    oVar6.i0(objM);
                                }
                                oVar6.s(false);
                                l0.p.h(str9, (kg.e) objM, oVar6);
                                final int i22 = 1;
                                h0.c(a0Var9, l2Var9, l0.f26010d, str9, (String) t0Var9.getValue(), t0.f.b(oVar6, 1410606700, new kg.e() { // from class: kf.g
                                    @Override // kg.e
                                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                                        int i23 = i22;
                                        l0.o oVar7 = (l0.o) obj6;
                                        int iIntValue = ((Integer) obj7).intValue();
                                        switch (i23) {
                                            case 0:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var10 = a0Var9;
                                                    boolean zI = oVar7.i(a0Var10);
                                                    Object objM2 = oVar7.M();
                                                    if (zI || objM2 == l0.k.f26310a) {
                                                        objM2 = new a(a0Var10, 4);
                                                        oVar7.i0(objM2);
                                                    }
                                                    oVar7.s(false);
                                                    bf.a.i((kg.a) objM2, null, oVar7, 0);
                                                }
                                                break;
                                            default:
                                                if ((iIntValue & 3) == 2 && oVar7.E()) {
                                                    oVar7.Q();
                                                } else {
                                                    oVar7.W(5004770);
                                                    r4.a0 a0Var11 = a0Var9;
                                                    boolean zI2 = oVar7.i(a0Var11);
                                                    Object objM3 = oVar7.M();
                                                    if (zI2 || objM3 == l0.k.f26310a) {
                                                        objM3 = new a(a0Var11, 3);
                                                        oVar7.i0(objM3);
                                                    }
                                                    oVar7.s(false);
                                                    lf.x.w((kg.a) objM3, null, oVar7, 0);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar6, 196992, 0);
                                break;
                            default:
                                List list2 = (List) list;
                                String name2 = (String) str8;
                                kg.c cVar5 = (kg.c) cVar4;
                                y.c items = (y.c) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                l0.o oVar7 = (l0.o) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                kotlin.jvm.internal.m.f(items, "$this$items");
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= oVar7.e(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 145) == 144 && oVar7.E()) {
                                    oVar7.Q();
                                } else {
                                    File file2 = (File) list2.get(iIntValue);
                                    if (iIntValue != 0) {
                                        name2 = file2.getName();
                                    }
                                    String str10 = name2;
                                    kotlin.jvm.internal.m.c(str10);
                                    long j11 = iIntValue == list2.size() + (-1) ? d1.u.f19345c : of.k.f28729f;
                                    long j12 = g1.j(13);
                                    f2.s sVar = iIntValue == list2.size() + (-1) ? f2.s.D : f2.s.f21565f;
                                    oVar7.W(-1633490746);
                                    boolean zG2 = oVar7.g(cVar5) | oVar7.i(file2);
                                    Object objM2 = oVar7.M();
                                    if (zG2 || objM2 == l0.k.f26310a) {
                                        objM2 = new af.c0(15, cVar5, file2);
                                        oVar7.i0(objM2);
                                    }
                                    oVar7.s(false);
                                    x0.l lVar = x0.l.f35300a;
                                    a7.b(str10, androidx.compose.foundation.a.f(lVar, false, null, null, (kg.a) objM2, 7), j11, j12, sVar, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 3072, 0, 131024);
                                    if (iIntValue < list2.size() - 1) {
                                        oVar7.W(-994005474);
                                        of.f0.g(n5.l(), null, androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.l(lVar, 16), 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), of.k.f28743u, oVar7, 3504, 0);
                                        oVar7.s(false);
                                    } else {
                                        oVar7.W(-993766712);
                                        oVar7.s(false);
                                    }
                                }
                                return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                }, true));
                break;
            case 7:
                l0.w0 w0Var = (l0.w0) this.f584b;
                l0.t0 t0Var3 = (l0.t0) this.f586d;
                l0.w0 w0Var2 = (l0.w0) this.f585c;
                float fFloatValue = ((Float) obj).floatValue();
                float fH = w0Var.h();
                if (fFloatValue > fH) {
                    fFloatValue = fH;
                }
                if (!((Boolean) t0Var3.getValue()).booleanValue() && fFloatValue > 4.0f) {
                    fFloatValue = 4.0f;
                }
                w0Var2.i(fFloatValue);
                break;
            case 8:
                l0.t0 t0Var4 = (l0.t0) this.f586d;
                l0.t0 t0Var5 = (l0.t0) this.f584b;
                l0.w0 w0Var3 = (l0.w0) this.f585c;
                float fFloatValue2 = ((Float) obj).floatValue();
                t0Var4.setValue(Boolean.TRUE);
                if (!((Boolean) t0Var5.getValue()).booleanValue() && fFloatValue2 > 10.0f) {
                    fFloatValue2 = 10.0f;
                }
                w0Var3.i(fFloatValue2);
                break;
            case 9:
                final ae aeVar = (ae) this.f584b;
                xe.g gVar3 = (xe.g) this.f585c;
                l0.t0 t0Var6 = (l0.t0) this.f586d;
                y.f LazyColumn = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                final int i22 = false ? 1 : 0;
                String str9 = null;
                y.f.a(LazyColumn, null, new t0.a(1435065396, new kg.f() { // from class: lf.g3
                    @Override // kg.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                        ge geVar;
                        String str10;
                        boolean z8;
                        switch (i22) {
                            case 0:
                                l0.o oVar = (l0.o) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                kotlin.jvm.internal.m.f((y.c) obj2, "$this$item");
                                if ((iIntValue & 17) == 16 && oVar.E()) {
                                    oVar.Q();
                                } else {
                                    ae aeVar2 = aeVar;
                                    ge geVar2 = aeVar2.f3231a;
                                    String str11 = geVar2.f3802d;
                                    String str12 = aeVar2.f3232b;
                                    String str13 = geVar2.f3803e;
                                    if (sg.k.s0(str11)) {
                                        geVar = geVar2;
                                        str10 = str13;
                                        z8 = false;
                                        oVar.W(-71161874);
                                    } else {
                                        oVar.W(413345584);
                                        str10 = str13;
                                        geVar = geVar2;
                                        z8 = false;
                                        j0.a7.b(str11, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                                        oVar = oVar;
                                    }
                                    oVar.s(z8);
                                    if (sg.k.s0(str10)) {
                                        oVar.W(-70973394);
                                    } else {
                                        oVar.W(413348409);
                                        l0.o oVar2 = oVar;
                                        j0.a7.b(qf.c.b(new Object[]{str10, Long.valueOf(geVar.f3805g)}, R.string.t_d58e0a7036, "By %1$s · %2$s downloads"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                                        oVar = oVar2;
                                    }
                                    oVar.s(z8);
                                    if (sg.k.s0(str12)) {
                                        oVar.W(-70824594);
                                    } else {
                                        oVar.W(413354356);
                                        l0.o oVar3 = oVar;
                                        j0.a7.b(qf.c.b(new Object[]{str12}, R.string.t_1ba7bb990d, "License: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                                        oVar = oVar3;
                                    }
                                    oVar.s(z8);
                                }
                                break;
                            default:
                                y.c item = (y.c) obj2;
                                l0.o oVar4 = (l0.o) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                kotlin.jvm.internal.m.f(item, "$this$item");
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= oVar4.g(item) ? 4 : 2;
                                }
                                if ((iIntValue2 & 19) == 18 && oVar4.E()) {
                                    oVar4.Q();
                                } else {
                                    t1.r0 r0Var = (t1.r0) oVar4.l(t1.c1.f32543o);
                                    oVar4.W(-1746271574);
                                    boolean zI = ((iIntValue2 & 14) == 4) | oVar4.i(r0Var);
                                    ae aeVar3 = aeVar;
                                    boolean zI2 = zI | oVar4.i(aeVar3);
                                    Object objM = oVar4.M();
                                    if (zI2 || objM == l0.k.f26310a) {
                                        objM = new af.c0(item, r0Var, aeVar3);
                                        oVar4.i0(objM);
                                    }
                                    oVar4.s(false);
                                    of.f0.o((kg.a) objM, null, false, null, null, null, null, q.S0, oVar4, 805306368, 510);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }, true), 3);
                y.f.a(LazyColumn, null, new t0.a(-750377123, new t0(8, gVar3, aeVar), true), 3);
                ne neVar = aeVar.f3235e;
                int i23 = 9;
                if (neVar != null) {
                    y.f.a(LazyColumn, null, new t0.a(-1141212684, new bf.r2(i23, (Object) neVar, (Object) aeVar, t0Var6), true), 3);
                    ArrayList arrayList2 = neVar.j;
                    LazyColumn.b(arrayList2.size(), null, new y1(4, arrayList2), new t0.a(-632812321, new bf.e3(arrayList2, i15), true));
                    y.f.a(LazyColumn, null, lf.q.Q0, 3);
                }
                String str10 = aeVar.j;
                if (str10 != null) {
                    y.f.a(LazyColumn, null, new t0.a(1958176893, new ef.k0(str10, i11), true), 3);
                }
                String str11 = aeVar.f3241l;
                if (str11 != null) {
                    y.f.a(LazyColumn, null, new t0.a(-1330109156, new ef.k0(str11, i10), true), 3);
                }
                final he heVar = aeVar.f3238h;
                if (heVar != null) {
                    y.f.a(LazyColumn, null, lf.q.R0, 3);
                    Integer num = heVar.f3903f;
                    if (num != null) {
                        y.f.a(LazyColumn, null, new t0.a(319942031, new kf.e(num.intValue(), i4), true), 3);
                    }
                    if (heVar.f3899b.isEmpty()) {
                        str2 = null;
                    } else {
                        final int i24 = false ? 1 : 0;
                        str2 = null;
                        y.f.a(LazyColumn, null, new t0.a(949037088, new kg.f() { // from class: lf.h3
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                switch (i24) {
                                    case 0:
                                        y.c item = (y.c) obj2;
                                        l0.o oVar = (l0.o) obj3;
                                        int iIntValue = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(item, "$this$item");
                                        if ((iIntValue & 17) == 16 && oVar.E()) {
                                            oVar.Q();
                                        } else {
                                            j0.a7.b(qf.c.b(new Object[]{wf.m.s0(heVar.f3899b, null, null, null, null, 63)}, R.string.t_b2817fc657, "Requires: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24017l, oVar, 0, 0, 65534);
                                        }
                                        break;
                                    default:
                                        y.c item2 = (y.c) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue2 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(item2, "$this$item");
                                        if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            j0.a7.b(qf.c.b(new Object[]{Integer.valueOf(heVar.f3905h.size())}, R.string.t_0f1ed3d75a, "Additional libraries: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar2, 0, 0, 65534);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }, true), 3);
                    }
                    if (!heVar.f3905h.isEmpty()) {
                        y.f.a(LazyColumn, str2, new t0.a(1276817239, new kg.f() { // from class: lf.h3
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                switch (i16) {
                                    case 0:
                                        y.c item = (y.c) obj2;
                                        l0.o oVar = (l0.o) obj3;
                                        int iIntValue = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(item, "$this$item");
                                        if ((iIntValue & 17) == 16 && oVar.E()) {
                                            oVar.Q();
                                        } else {
                                            j0.a7.b(qf.c.b(new Object[]{wf.m.s0(heVar.f3899b, null, null, null, null, 63)}, R.string.t_b2817fc657, "Requires: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24017l, oVar, 0, 0, 65534);
                                        }
                                        break;
                                    default:
                                        y.c item2 = (y.c) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue2 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(item2, "$this$item");
                                        if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            j0.a7.b(qf.c.b(new Object[]{Integer.valueOf(heVar.f3905h.size())}, R.string.t_0f1ed3d75a, "Additional libraries: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar2, 0, 0, 65534);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }, true), 3);
                    }
                    List list2 = heVar.f3906i;
                    str9 = null;
                    LazyColumn.b(list2.size(), null, new a2(19, list2), new t0.a(-632812321, new bf.b3(i13, list2), true));
                }
                String str12 = aeVar.f3239i;
                if (str12 != null) {
                    y.f.a(LazyColumn, str9, new t0.a(683253338, new ef.k0(str12, 14), true), 3);
                }
                String str13 = aeVar.f3237g;
                if (str13 != null) {
                    y.f.a(LazyColumn, str9, new t0.a(1689934585, new t0(9, aeVar, str13), true), 3);
                }
                String str14 = aeVar.f3236f;
                if (str14 != null) {
                    y.f.a(LazyColumn, str9, new t0.a(-1598351464, new ef.k0(str14, 11), true), 3);
                }
                y.f.a(LazyColumn, str9, new t0.a(256304124, new kg.f() { // from class: lf.g3
                    @Override // kg.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                        ge geVar;
                        String str15;
                        boolean z8;
                        switch (i16) {
                            case 0:
                                l0.o oVar = (l0.o) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                kotlin.jvm.internal.m.f((y.c) obj2, "$this$item");
                                if ((iIntValue & 17) == 16 && oVar.E()) {
                                    oVar.Q();
                                } else {
                                    ae aeVar2 = aeVar;
                                    ge geVar2 = aeVar2.f3231a;
                                    String str16 = geVar2.f3802d;
                                    String str17 = aeVar2.f3232b;
                                    String str18 = geVar2.f3803e;
                                    if (sg.k.s0(str16)) {
                                        geVar = geVar2;
                                        str15 = str18;
                                        z8 = false;
                                        oVar.W(-71161874);
                                    } else {
                                        oVar.W(413345584);
                                        str15 = str18;
                                        geVar = geVar2;
                                        z8 = false;
                                        j0.a7.b(str16, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                                        oVar = oVar;
                                    }
                                    oVar.s(z8);
                                    if (sg.k.s0(str15)) {
                                        oVar.W(-70973394);
                                    } else {
                                        oVar.W(413348409);
                                        l0.o oVar2 = oVar;
                                        j0.a7.b(qf.c.b(new Object[]{str15, Long.valueOf(geVar.f3805g)}, R.string.t_d58e0a7036, "By %1$s · %2$s downloads"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                                        oVar = oVar2;
                                    }
                                    oVar.s(z8);
                                    if (sg.k.s0(str17)) {
                                        oVar.W(-70824594);
                                    } else {
                                        oVar.W(413354356);
                                        l0.o oVar3 = oVar;
                                        j0.a7.b(qf.c.b(new Object[]{str17}, R.string.t_1ba7bb990d, "License: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                                        oVar = oVar3;
                                    }
                                    oVar.s(z8);
                                }
                                break;
                            default:
                                y.c item = (y.c) obj2;
                                l0.o oVar4 = (l0.o) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                kotlin.jvm.internal.m.f(item, "$this$item");
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= oVar4.g(item) ? 4 : 2;
                                }
                                if ((iIntValue2 & 19) == 18 && oVar4.E()) {
                                    oVar4.Q();
                                } else {
                                    t1.r0 r0Var = (t1.r0) oVar4.l(t1.c1.f32543o);
                                    oVar4.W(-1746271574);
                                    boolean zI = ((iIntValue2 & 14) == 4) | oVar4.i(r0Var);
                                    ae aeVar3 = aeVar;
                                    boolean zI2 = zI | oVar4.i(aeVar3);
                                    Object objM = oVar4.M();
                                    if (zI2 || objM == l0.k.f26310a) {
                                        objM = new af.c0(item, r0Var, aeVar3);
                                        oVar4.i0(objM);
                                    }
                                    oVar4.s(false);
                                    of.f0.o((kg.a) objM, null, false, null, null, null, null, q.S0, oVar4, 805306368, 510);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }, true), 3);
                break;
            case 10:
                Context context2 = (Context) this.f584b;
                l0.t0 t0Var7 = (l0.t0) this.f586d;
                l0.t0 t0Var8 = (l0.t0) this.f585c;
                g.a result = (g.a) obj;
                kotlin.jvm.internal.m.f(result, "result");
                if (result.f21787a == -1) {
                    try {
                        objI2 = Boolean.valueOf(s5.r.j(context2).e(result.f21788b).f29775b != null);
                    } catch (Throwable th5) {
                        objI2 = n5.i(th5);
                    }
                    Boolean bool = Boolean.FALSE;
                    boolean z8 = objI2 instanceof vf.h;
                    Object obj2 = objI2;
                    if (z8) {
                        obj2 = bool;
                    }
                    if (((Boolean) obj2).booleanValue()) {
                        z2 = true;
                    }
                }
                cf.t3 t3Var = cf.t3.f4887a;
                cf.t3.h(context2, z2);
                t0Var7.setValue(Boolean.valueOf(z2));
                if (z2) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI4 = context3.getString(R.string.pst_drive_on);
                        } catch (Throwable th6) {
                            objI4 = n5.i(th6);
                        }
                        str3 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str3 == null) {
                            str3 = "Backups will also be saved to your Google Drive (on Wi‑Fi).";
                        }
                    } else {
                        str3 = "Backups will also be saved to your Google Drive (on Wi‑Fi).";
                    }
                } else {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI3 = context4.getString(R.string.pst_drive_failed);
                        } catch (Throwable th7) {
                            objI3 = n5.i(th7);
                        }
                        str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 == null) {
                            str3 = "Google Drive access was not allowed.";
                        }
                    } else {
                        str3 = "Google Drive access was not allowed.";
                    }
                }
                t0Var8.setValue(str3);
                break;
            case 11:
                List list3 = (List) this.f584b;
                l0.t0 t0Var9 = (l0.t0) this.f586d;
                l0.t0 t0Var10 = (l0.t0) this.f585c;
                y.f LazyColumn2 = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn2, "$this$LazyColumn");
                Map map = (Map) t0Var9.getValue();
                if (map == null) {
                    y.f.a(LazyColumn2, null, lf.x.M, 3);
                } else if (map.isEmpty()) {
                    y.f.a(LazyColumn2, null, lf.x.N, 3);
                } else {
                    y.f.a(LazyColumn2, null, lf.x.O, 3);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : list3) {
                        if (map.containsKey(((xe.g) obj3).f35954a)) {
                            arrayList3.add(obj3);
                        }
                    }
                    LazyColumn2.b(arrayList3.size(), new lf.p3(i14, new e4(10), arrayList3), new y1(5, arrayList3), new t0.a(-632812321, new bf.f3((List) arrayList3, t0Var10, (Object) map, i15), true));
                }
                return vf.r.f34459a;
            case 12:
                String str15 = (String) this.f584b;
                String str16 = (String) this.f585c;
                a4.f fVar = (a4.f) this.f586d;
                a4.c cVar5 = (a4.c) obj;
                a4.f fVar2 = zb.h.f37148c;
                a4.f fVar3 = zb.h.f37149d;
                String str17 = "";
                if (((String) ea.z.i(cVar5, fVar3, "")).equals(str15)) {
                    a4.f fVarC = zb.h.c(cVar5, str15);
                    if (fVarC != null && !fVarC.f176a.equals(str16)) {
                        zb.h.d(cVar5, str15);
                        HashSet hashSet = new HashSet((Collection) ea.z.i(cVar5, fVar, new HashSet()));
                        hashSet.add(str15);
                        cVar5.f(fVar, hashSet);
                    }
                    return null;
                }
                long jLongValue = ((Long) ea.z.i(cVar5, fVar2, 0L)).longValue();
                long j11 = 1;
                if (jLongValue + 1 == 30) {
                    long jLongValue2 = ((Long) ea.z.i(cVar5, fVar2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str18 = null;
                    for (Map.Entry entry : cVar5.a().entrySet()) {
                        long j12 = j11;
                        if (entry.getValue() instanceof Set) {
                            Set<String> set3 = (Set) entry.getValue();
                            for (String str19 : set3) {
                                ag.c cVar6 = cVar2;
                                if (str18 == null || str18.compareTo(str19) > 0) {
                                    str17 = ((a4.f) entry.getKey()).f176a;
                                    str18 = str19;
                                    hashSet2 = set3;
                                }
                                cVar2 = cVar6;
                            }
                        }
                        j11 = j12;
                        cVar2 = cVar2;
                    }
                    cVar = cVar2;
                    j = j11;
                    HashSet hashSet3 = new HashSet(hashSet2);
                    hashSet3.remove(str18);
                    cVar5.f(n5.x(str17), hashSet3);
                    jLongValue = jLongValue2 - j;
                    cVar5.f(fVar2, Long.valueOf(jLongValue));
                } else {
                    cVar = null;
                    j = 1;
                }
                HashSet hashSet4 = new HashSet((Collection) ea.z.i(cVar5, fVar, new HashSet()));
                hashSet4.add(str15);
                cVar5.f(fVar, hashSet4);
                cVar5.f(fVar2, Long.valueOf(jLongValue + j));
                cVar5.f(fVar3, str15);
                return cVar;
            default:
                zg.d dVar = (zg.d) this.f584b;
                l0.t0 t0Var11 = (l0.t0) this.f586d;
                ze.u uVar = (ze.u) this.f585c;
                if (((Boolean) obj).booleanValue()) {
                    t0Var11.setValue(Boolean.TRUE);
                } else {
                    ug.e0.D(dVar, null, null, new ze.g0(uVar, cVar2, i16), 3);
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ h0(int i4, Object obj, Object obj2, l0.t0 t0Var) {
        this.f583a = i4;
        this.f584b = obj;
        this.f586d = t0Var;
        this.f585c = obj2;
    }

    public /* synthetic */ h0(l0.t0 t0Var, l0.t0 t0Var2, l0.w0 w0Var) {
        this.f583a = 8;
        this.f586d = t0Var;
        this.f584b = t0Var2;
        this.f585c = w0Var;
    }

    public /* synthetic */ h0(zb.h hVar, String str, String str2, a4.f fVar) {
        this.f583a = 12;
        this.f584b = str;
        this.f585c = str2;
        this.f586d = fVar;
    }
}
