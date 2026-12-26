package af;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.text.format.DateFormat;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.a5;
import cf.hj;
import cf.i4;
import cf.ii;
import cf.m7;
import cf.n5;
import cf.pd;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.l6;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import lf.q6;
import lf.x3;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f412c;

    public /* synthetic */ a1(int i4, Object obj, Object obj2) {
        this.f410a = i4;
        this.f411b = obj;
        this.f412c = obj2;
    }

    private final Object b(Object obj, Object obj2) throws Throwable {
        x0.f fVar;
        vf.g gVar;
        String str;
        i4 i4Var = (i4) this.f412c;
        kg.a aVar = (kg.a) this.f411b;
        l0.o oVar = (l0.o) obj;
        Integer num = 0;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.c.f1153a, 12);
            x0.f fVar2 = x0.b.F;
            oVar.W(693286680);
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.a1.a(dVar, fVar2, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarJ);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar3);
            }
            l.c.v(oVar, aVarH, oVar, num, 2058660585);
            boolean z2 = i4Var.f3964b;
            File file = i4Var.f3963a;
            if (z2) {
                fVar = fVar2;
                gVar = new vf.g(cf.g1.h(), new d1.u(of.k.f28729f));
                i4Var = i4Var;
                aVar = aVar;
                num = num;
            } else {
                fVar = fVar2;
                if (a4.a.z(file, "getName(...)", ".jar", false)) {
                    h1.f fVarB = z7.e0.f36993a;
                    if (fVarB == null) {
                        h1.e eVar = new h1.e("Filled.Architecture", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i10 = h1.i0.f23008a;
                        long j = d1.u.f19344b;
                        d1.o0 o0Var = new d1.o0(j);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new h1.o(6.36f, 18.78f));
                        arrayList.add(new h1.n(6.61f, 21.0f));
                        arrayList.add(new h1.v(1.62f, -1.54f));
                        arrayList.add(new h1.v(2.77f, -7.6f));
                        arrayList.add(new h1.t(-0.68f, -0.17f, -1.28f, -0.51f, -1.77f, -0.98f));
                        arrayList.add(new h1.n(6.36f, 18.78f));
                        h1.k kVar = h1.k.f23016c;
                        arrayList.add(kVar);
                        h1.e.a(eVar, arrayList, o0Var);
                        d1.o0 o0Var2 = new d1.o0(j);
                        ArrayList arrayList2 = new ArrayList(32);
                        arrayList2.add(new h1.o(14.77f, 10.88f));
                        arrayList2.add(new h1.t(-0.49f, 0.47f, -1.1f, 0.81f, -1.77f, 0.98f));
                        arrayList2.add(new h1.v(2.77f, 7.6f));
                        arrayList2.add(new h1.n(17.39f, 21.0f));
                        arrayList2.add(new h1.v(0.26f, -2.22f));
                        arrayList2.add(new h1.n(14.77f, 10.88f));
                        arrayList2.add(kVar);
                        h1.e.a(eVar, arrayList2, o0Var2);
                        d1.o0 o0Var3 = new d1.o0(j);
                        h1.g gVarG = com.google.android.recaptcha.internal.a.g(15.0f, 8.0f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.3f, -0.84f, -2.4f, -2.0f, -2.82f);
                        gVarG.n(3.0f);
                        gVarG.g(-2.0f);
                        gVarG.o(2.18f);
                        gVarG.d(9.84f, 5.6f, 9.0f, 6.7f, 9.0f, 8.0f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
                        gVarG.k(15.0f, 9.66f, 15.0f, 8.0f);
                        gVarG.c();
                        gVarG.j(12.0f, 9.0f);
                        gVarG.e(-0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, -0.45f, -1.0f, -1.0f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        gVarG.l(1.0f, 0.45f, 1.0f, 1.0f);
                        gVarG.d(13.0f, 8.55f, 12.55f, 9.0f, 12.0f, 9.0f);
                        gVarG.c();
                        h1.e.a(eVar, gVarG.f22978a, o0Var3);
                        fVarB = eVar.b();
                        z7.e0.f36993a = fVarB;
                    }
                    gVar = new vf.g(fVarB, new d1.u(d1.h0.d(4284790262L)));
                } else {
                    i4Var = i4Var;
                    aVar = aVar;
                    num = num;
                    if (a4.a.z(file, "getName(...)", ".yml", false) || a4.a.z(file, "getName(...)", ".yaml", false)) {
                        h1.f fVarB2 = cf.f0.f3647e;
                        if (fVarB2 == null) {
                            h1.e eVar2 = new h1.e("Filled.Settings", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i11 = h1.i0.f23008a;
                            d1.o0 o0Var4 = new d1.o0(d1.u.f19344b);
                            h1.g gVarG2 = com.google.android.recaptcha.internal.a.g(19.14f, 12.94f);
                            gVarG2.e(0.04f, -0.3f, 0.06f, -0.61f, 0.06f, -0.94f);
                            gVarG2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.32f, -0.02f, -0.64f, -0.07f, -0.94f);
                            gVarG2.i(2.03f, -1.58f);
                            gVarG2.e(0.18f, -0.14f, 0.23f, -0.41f, 0.12f, -0.61f);
                            gVarG2.i(-1.92f, -3.32f);
                            gVarG2.e(-0.12f, -0.22f, -0.37f, -0.29f, -0.59f, -0.22f);
                            gVarG2.i(-2.39f, 0.96f);
                            gVarG2.e(-0.5f, -0.38f, -1.03f, -0.7f, -1.62f, -0.94f);
                            gVarG2.h(14.4f, 2.81f);
                            gVarG2.e(-0.04f, -0.24f, -0.24f, -0.41f, -0.48f, -0.41f);
                            gVarG2.g(-3.84f);
                            gVarG2.e(-0.24f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.43f, 0.17f, -0.47f, 0.41f);
                            gVarG2.h(9.25f, 5.35f);
                            gVarG2.d(8.66f, 5.59f, 8.12f, 5.92f, 7.63f, 6.29f);
                            gVarG2.h(5.24f, 5.33f);
                            gVarG2.e(-0.22f, -0.08f, -0.47f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.59f, 0.22f);
                            gVarG2.h(2.74f, 8.87f);
                            gVarG2.d(2.62f, 9.08f, 2.66f, 9.34f, 2.86f, 9.48f);
                            gVarG2.i(2.03f, 1.58f);
                            gVarG2.d(4.84f, 11.36f, 4.8f, 11.69f, 4.8f, 12.0f);
                            gVarG2.l(0.02f, 0.64f, 0.07f, 0.94f);
                            gVarG2.i(-2.03f, 1.58f);
                            gVarG2.e(-0.18f, 0.14f, -0.23f, 0.41f, -0.12f, 0.61f);
                            gVarG2.i(1.92f, 3.32f);
                            gVarG2.e(0.12f, 0.22f, 0.37f, 0.29f, 0.59f, 0.22f);
                            gVarG2.i(2.39f, -0.96f);
                            gVarG2.e(0.5f, 0.38f, 1.03f, 0.7f, 1.62f, 0.94f);
                            gVarG2.i(0.36f, 2.54f);
                            gVarG2.e(0.05f, 0.24f, 0.24f, 0.41f, 0.48f, 0.41f);
                            gVarG2.g(3.84f);
                            gVarG2.e(0.24f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.44f, -0.17f, 0.47f, -0.41f);
                            gVarG2.i(0.36f, -2.54f);
                            gVarG2.e(0.59f, -0.24f, 1.13f, -0.56f, 1.62f, -0.94f);
                            gVarG2.i(2.39f, 0.96f);
                            gVarG2.e(0.22f, 0.08f, 0.47f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.59f, -0.22f);
                            gVarG2.i(1.92f, -3.32f);
                            gVarG2.e(0.12f, -0.22f, 0.07f, -0.47f, -0.12f, -0.61f);
                            gVarG2.h(19.14f, 12.94f);
                            gVarG2.c();
                            gVarG2.j(12.0f, 15.6f);
                            gVarG2.e(-1.98f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.6f, -1.62f, -3.6f, -3.6f);
                            gVarG2.l(1.62f, -3.6f, 3.6f, -3.6f);
                            gVarG2.l(3.6f, 1.62f, 3.6f, 3.6f);
                            gVarG2.k(13.98f, 15.6f, 12.0f, 15.6f);
                            gVarG2.c();
                            h1.e.a(eVar2, gVarG2.f22978a, o0Var4);
                            fVarB2 = eVar2.b();
                            cf.f0.f3647e = fVarB2;
                        }
                        gVar = new vf.g(fVarB2, new d1.u(d1.h0.d(4294948685L)));
                    } else if (a4.a.z(file, "getName(...)", ".properties", false)) {
                        gVar = new vf.g(ii.q(), new d1.u(d1.h0.d(4286695300L)));
                    } else if (a4.a.z(file, "getName(...)", ".log", false) || a4.a.z(file, "getName(...)", ".txt", false)) {
                        gVar = new vf.g(ea.z.f(), new d1.u(of.k.f28743u));
                    } else {
                        h1.f fVarB3 = hj.f3914b;
                        if (fVarB3 == null) {
                            h1.e eVar3 = new h1.e("Filled.InsertDriveFile", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i12 = h1.i0.f23008a;
                            d1.o0 o0Var5 = new d1.o0(d1.u.f19344b);
                            h1.g gVarG3 = com.google.android.recaptcha.internal.a.g(6.0f, 2.0f);
                            gVarG3.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
                            gVarG3.h(4.0f, 20.0f);
                            gVarG3.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
                            gVarG3.h(18.0f, 22.0f);
                            gVarG3.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                            gVarG3.h(20.0f, 8.0f);
                            gVarG3.i(-6.0f, -6.0f);
                            gVarG3.h(6.0f, 2.0f);
                            gVarG3.c();
                            gVarG3.j(13.0f, 9.0f);
                            gVarG3.h(13.0f, 3.5f);
                            gVarG3.h(18.5f, 9.0f);
                            gVarG3.h(13.0f, 9.0f);
                            gVarG3.c();
                            h1.e.a(eVar3, gVarG3.f22978a, o0Var5);
                            fVarB3 = eVar3.b();
                            hj.f3914b = fVarB3;
                        }
                        gVar = new vf.g(fVarB3, new d1.u(of.k.f28743u));
                    }
                }
            }
            h1.f fVar3 = (h1.f) gVar.f34445a;
            long j10 = ((d1.u) gVar.f34446b).f19351a;
            x0.l lVar = x0.l.f35300a;
            x0.o oVarB = androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.l(lVar, 40), of.h0.a(8)), of.k.f28724a, d1.h0.f19312a);
            x0.g gVar2 = x0.b.f35287d;
            oVar.W(733328855);
            q1.h0 h0VarC = x.n.c(gVar2, false, oVar);
            oVar.W(-1323940314);
            int i13 = oVar.P;
            l0.e1 e1VarO2 = oVar.o();
            t0.a aVarH2 = q1.v0.h(oVarB);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC, hVar, oVar);
            l0.p.V(e1VarO2, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar, i13, hVar3);
            }
            Integer num2 = num;
            l.c.v(oVar, aVarH2, oVar, num2, 2058660585);
            of.f0.g(fVar3, null, androidx.compose.foundation.layout.c.l(lVar, 22), j10, oVar, 432, 0);
            l.c.w(oVar, false, true, false, false);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 16));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            oVar.W(-483455358);
            q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i14 = oVar.P;
            l0.e1 e1VarO3 = oVar.o();
            t0.a aVarH3 = q1.v0.h(layoutWeightElement);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar);
            l0.p.V(e1VarO3, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i14))) {
                l.c.r(i14, oVar, i14, hVar3);
            }
            l.c.v(oVar, aVarH3, oVar, num2, 2058660585);
            String name = file.getName();
            kotlin.jvm.internal.m.e(name, "getName(...)");
            l0.i2 i2Var = d7.f24060a;
            a7.b(name, null, d1.u.f19345c, 0L, f2.s.C, null, 0L, null, 0L, 2, false, 1, 0, ((c7) oVar.l(i2Var)).f24016k, oVar, 196992, 3120, 55258);
            oVar.W(693286680);
            q1.h0 h0VarA3 = x.a1.a(dVar, fVar, oVar);
            oVar.W(-1323940314);
            int i15 = oVar.P;
            l0.e1 e1VarO4 = oVar.o();
            t0.a aVarH4 = q1.v0.h(lVar);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA3, hVar, oVar);
            l0.p.V(e1VarO4, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i15))) {
                l.c.r(i15, oVar, i15, hVar3);
            }
            l.c.v(oVar, aVarH4, oVar, num2, 2058660585);
            Locale locale = ((Configuration) oVar.l(t1.n0.f32616a)).getLocales().get(0);
            i4 i4Var2 = i4Var;
            String str2 = new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, "MMMdHHmm"), locale).format(new Date(i4Var2.f3966d));
            kotlin.jvm.internal.m.c(str2);
            a2.b0 b0Var = ((c7) oVar.l(i2Var)).f24020o;
            long j11 = of.k.f28743u;
            a7.b(str2, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 384, 0, 65530);
            l0.o oVar2 = oVar;
            if (i4Var2.f3964b) {
                oVar2.W(765222367);
                oVar2.s(false);
            } else {
                oVar2.W(764993649);
                a7.b(" • ", null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24020o, oVar2, 390, 0, 65530);
                long j12 = i4Var2.f3965c;
                if (j12 <= 0) {
                    str = "0 B";
                } else {
                    double d10 = j12;
                    int iLog10 = (int) (Math.log10(d10) / Math.log10(1024.0d));
                    str = String.format(Locale.getDefault(), "%.1f %s", Arrays.copyOf(new Object[]{Double.valueOf(d10 / Math.pow(1024.0d, iLog10)), new String[]{"B", "KB", "MB", "GB", "TB"}[iLog10]}, 2));
                }
                a7.b(str, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24020o, oVar2, 384, 0, 65530);
                oVar2 = oVar2;
                oVar2.s(false);
            }
            l.c.w(oVar2, false, true, false, false);
            l.c.w(oVar2, false, true, false, false);
            j0.t1.i(aVar, null, false, null, null, lf.q.f27428z, oVar2, 196608, 30);
            l.c.w(oVar2, false, true, false, false);
        }
        return vf.r.f34459a;
    }

    private final Object c(Object obj, Object obj2) {
        String str = (String) this.f411b;
        l0.t0 t0Var = (l0.t0) this.f412c;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            a7.b(str, androidx.compose.foundation.layout.a.k(x0.l.f35300a, 10, 7), kotlin.jvm.internal.m.a((String) t0Var.getValue(), str) ? q6.f27456a : of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24018m, oVar, 48, 0, 65528);
        }
        return vf.r.f34459a;
    }

    private final Object d(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        lf.u2.R((Uri) this.f412c, (kg.a) this.f411b, (l0.o) obj, l0.p.X(1));
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    private final Object e(Object obj, Object obj2) {
        String str;
        Object objI;
        Object objI2;
        String str2 = (String) this.f411b;
        pd pdVar = (pd) this.f412c;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            String str3 = "";
            if (pdVar.f4604d.contains(str2)) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI2 = context.getString(R.string.t_bd71334666);
                    } catch (Throwable th2) {
                        objI2 = n5.i(th2);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    str = (String) objI2;
                    if (str == null) {
                        str = " · Not Stable";
                    }
                } else {
                    str = " · Not Stable";
                }
            } else {
                str = "";
            }
            sb2.append(str);
            if (pdVar.f4606f.contains(str2)) {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.t_f2ec024b01);
                    } catch (Throwable th3) {
                        objI = n5.i(th3);
                    }
                    String str4 = (String) (objI instanceof vf.h ? null : objI);
                    if (str4 == null) {
                        str3 = " · McHost tested plugins";
                    } else {
                        str3 = str4;
                    }
                } else {
                    str3 = " · McHost tested plugins";
                }
            }
            sb2.append(str3);
            a7.b(sb2.toString(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    private final Object h(Object obj, Object obj2) throws Throwable {
        gf.z zVar = (gf.z) this.f411b;
        l0.t0 t0Var = (l0.t0) this.f412c;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            lf.x.H(zVar, (String) t0Var.getValue(), oVar, 0);
        }
        return vf.r.f34459a;
    }

    private final Object i(Object obj, Object obj2) throws Throwable {
        String str = (String) this.f411b;
        Integer num = (Integer) this.f412c;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x0.o oVarJ = androidx.compose.foundation.layout.a.j(x0.l.f35300a, 12);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarJ);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            long j = of.k.f28729f;
            l0.i2 i2Var = d7.f24060a;
            a7.b(str, null, j, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24014h, oVar, 196992, 0, 65498);
            if (num == null) {
                oVar.W(1338618607);
            } else {
                oVar.W(1338618608);
                a7.b(qf.c.b(new Object[]{Integer.valueOf(num.intValue())}, R.string.card_port_value, "Port: %1$d"), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, 384, 0, 65530);
            }
            oVar.s(false);
            l.c.w(oVar, false, true, false, false);
        }
        return vf.r.f34459a;
    }

    private final Object j(Object obj, Object obj2) throws Throwable {
        ((Integer) obj2).getClass();
        lf.x.j((kg.a) this.f411b, (x0.o) this.f412c, (l0.o) obj, l0.p.X(1));
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:219:0x07ce  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        boolean z2;
        boolean z8;
        boolean z10;
        String str;
        boolean z11;
        Object objI;
        boolean z12;
        l0.o oVar;
        boolean z13;
        boolean z14;
        int i4 = 6;
        switch (this.f410a) {
            case 0:
                ((Integer) obj2).getClass();
                c.u((kg.a) this.f411b, (kg.e) this.f412c, (l0.o) obj, l0.p.X(1));
                break;
            case 1:
                bf.h2 h2Var = (bf.h2) this.f411b;
                l0.t0 t0Var = (l0.t0) this.f412c;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(8);
                    oVar2.W(-483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                    String strF = qf.c.f(R.string.hr_join_sees, "You will see whether the server is running, its address and who is playing, and get a notice when it is switched on.");
                    long j = of.k.f28743u;
                    a7.b(strF, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                    Set set = h2Var.f2475c;
                    if (set.isEmpty()) {
                        z2 = false;
                        oVar2.W(1433753568);
                    } else {
                        oVar2.W(-1062133068);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(qf.c.f(R.string.hr_join_rights, "The owner also lets you:"));
                        sb2.append(' ');
                        Set set2 = set;
                        oVar2.W(1849434622);
                        Object objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = new l(14);
                            oVar2.i0(objM);
                        }
                        oVar2.s(false);
                        sb2.append(wf.m.s0(set2, ", ", null, null, (kg.c) objM, 30));
                        a7.b(sb2.toString(), null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                        z2 = false;
                    }
                    oVar2.s(z2);
                    String strF2 = qf.c.f(R.string.si_owner_sees, "The owner will see the name of your McHost account.");
                    l0.i2 i2Var = d7.f24060a;
                    a7.b(strF2, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                    if (set.contains(bf.g2.f2453e)) {
                        oVar2.W(-1062120503);
                        a7.b(qf.c.f(R.string.t_82877f27b3, "Console commands have administrator-level power inside Minecraft."), null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                        z8 = false;
                    } else {
                        z8 = false;
                        oVar2.W(1434163264);
                    }
                    oVar2.s(z8);
                    String str2 = (String) t0Var.getValue();
                    if (str2 == null) {
                        oVar2.W(1434193426);
                    } else {
                        oVar2.W(1434193427);
                        a7.b(str2, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                        z8 = false;
                    }
                    oVar2.s(z8);
                    l.c.w(oVar2, z8, true, z8, z8);
                }
                return vf.r.f34459a;
            case 2:
                Context context = (Context) this.f412c;
                kg.a aVar = (kg.a) this.f411b;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    oVar3.W(-1633490746);
                    boolean zI = oVar3.i(context) | oVar3.g(aVar);
                    Object objM2 = oVar3.M();
                    if (zI || objM2 == l0.k.f26310a) {
                        objM2 = new bf.s(context, aVar, 1);
                        oVar3.i0(objM2);
                    }
                    oVar3.s(false);
                    of.f0.o((kg.a) objM2, null, false, null, null, null, null, bf.a.f2312m, oVar3, 805306368, 510);
                }
                return vf.r.f34459a;
            case 3:
                ((Integer) obj2).getClass();
                bf.a.i((kg.a) this.f411b, (bf.p3) this.f412c, (l0.o) obj, l0.p.X(1));
                break;
            case 4:
                bf.g2 g2Var = (bf.g2) this.f411b;
                l0.t0 t0Var2 = (l0.t0) this.f412c;
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(x0.l.f35300a, 10, 4);
                    x0.f fVar2 = x0.b.F;
                    oVar4.W(693286680);
                    q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar2, oVar4);
                    oVar4.W(-1323940314);
                    int i11 = oVar4.P;
                    l0.e1 e1VarO2 = oVar4.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarK);
                    oVar4.Z();
                    if (oVar4.O) {
                        oVar4.n(iVar2);
                    } else {
                        oVar4.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar4);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar4);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar4, i11, hVar2);
                    }
                    l.c.s(0, aVarH2, new l0.r1(oVar4), oVar4, 2058660585);
                    String strO = bf.a.o(g2Var);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    a7.b(strO, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24016k, oVar4, 0, 0, 65532);
                    l6 l6VarW = j0.t1.w(of.k.f28724a, of.k.f28729f, 0L, 0L, 0L, 0L, oVar4, 65532);
                    boolean zContains = ((Set) t0Var2.getValue()).contains(g2Var);
                    oVar4.W(-1633490746);
                    boolean zE = oVar4.e(g2Var.ordinal());
                    Object objM3 = oVar4.M();
                    if (zE || objM3 == l0.k.f26310a) {
                        objM3 = new t2(i4, g2Var, t0Var2);
                        oVar4.i0(objM3);
                    }
                    oVar4.s(false);
                    of.f0.n(zContains, (kg.c) objM3, null, false, l6VarW, null, oVar4, 0, 92);
                    l.c.w(oVar4, false, true, false, false);
                }
                return vf.r.f34459a;
            case 5:
                bf.p3 p3Var = (bf.p3) this.f411b;
                l0.t0 t0Var3 = (l0.t0) this.f412c;
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    oVar5.W(5004770);
                    boolean zI2 = oVar5.i(p3Var);
                    Object objM4 = oVar5.M();
                    if (zI2 || objM4 == l0.k.f26310a) {
                        objM4 = new bf.k2(p3Var, 1);
                        oVar5.i0(objM4);
                    }
                    oVar5.s(false);
                    of.f0.o((kg.a) objM4, null, !((Boolean) t0Var3.getValue()).booleanValue(), null, null, null, null, bf.a.K, oVar5, 805306368, 506);
                }
                return vf.r.f34459a;
            case 6:
                Context context2 = (Context) this.f411b;
                ef.h hVar3 = (ef.h) this.f412c;
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    oVar6.W(-1633490746);
                    boolean zI3 = oVar6.i(context2) | oVar6.g(hVar3);
                    Object objM5 = oVar6.M();
                    if (zI3 || objM5 == l0.k.f26310a) {
                        z10 = false;
                        objM5 = new ef.f(context2, hVar3, 0);
                        oVar6.i0(objM5);
                    } else {
                        z10 = false;
                    }
                    oVar6.s(z10);
                    x.u0 u0Var = j0.n0.f24398a;
                    of.f0.a((kg.a) objM5, null, false, null, j0.n0.a(of.k.f28729f, of.k.f28724a, 0L, 0L, oVar6, 12), null, null, ef.a.f20882c, oVar6, 805306368, 494);
                }
                return vf.r.f34459a;
            case 7:
                ef.h hVar4 = (ef.h) this.f411b;
                t1.y0 y0Var = (t1.y0) this.f412c;
                l0.o oVar7 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar7.E()) {
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar3 = new x.f(10);
                    oVar7.W(-483455358);
                    x0.l lVar2 = x0.l.f35300a;
                    q1.h0 h0VarA3 = x.s.a(fVar3, x0.b.H, oVar7);
                    oVar7.W(-1323940314);
                    int i12 = oVar7.P;
                    l0.e1 e1VarO3 = oVar7.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(lVar2);
                    oVar7.Z();
                    if (oVar7.O) {
                        oVar7.n(iVar3);
                    } else {
                        oVar7.l0();
                    }
                    l0.p.V(h0VarA3, s1.j.f31847f, oVar7);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar7);
                    s1.h hVar5 = s1.j.f31848g;
                    if (oVar7.O || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar7, i12, hVar5);
                    }
                    l.c.s(0, aVarH3, new l0.r1(oVar7), oVar7, 2058660585);
                    String strE = ef.a.e(hVar4.f20972b);
                    long j10 = of.k.f28729f;
                    f2.s sVar = f2.s.D;
                    a7.b(strE, null, j10, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 196992, 0, 131034);
                    a7.b(hVar4.f20971a, t1.f0.A(lVar2, "gift_code"), d1.u.f19345c, 0L, sVar, f2.i.f21543c, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar7.l(d7.f24060a)).f24012f, oVar7, 197040, 0, 65432);
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI = context3.getString(R.string.gift_ready_text);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "Send this code to your friend. They enter it in McHost › Profile › Redeem code. It works once, for 12 months.";
                        }
                    } else {
                        str = "Send this code to your friend. They enter it in McHost › Profile › Redeem code. It works once, for 12 months.";
                    }
                    a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 384, 0, 131066);
                    oVar7.W(-1633490746);
                    boolean zI4 = oVar7.i(y0Var) | oVar7.g(hVar4);
                    Object objM6 = oVar7.M();
                    if (zI4 || objM6 == l0.k.f26310a) {
                        z11 = false;
                        objM6 = new ef.e(y0Var, hVar4, 0);
                        oVar7.i0(objM6);
                    } else {
                        z11 = false;
                    }
                    oVar7.s(z11);
                    of.f0.j((kg.a) objM6, androidx.compose.foundation.layout.c.f1153a, false, null, null, null, null, null, ef.a.f20886g, oVar7, 805306416, 508);
                    l.c.w(oVar7, false, true, false, false);
                    break;
                } else {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 8:
                ((Integer) obj2).getClass();
                ef.a.c((ef.h) this.f412c, (kg.a) this.f411b, (l0.o) obj, l0.p.X(1));
                break;
            case 9:
                u.n1 n1Var = (u.n1) this.f411b;
                t0.a aVar2 = (t0.a) this.f412c;
                l0.o oVar8 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar8.E()) {
                    oVar8.Q();
                } else {
                    oVar8.W(5004770);
                    boolean zG = oVar8.g(n1Var);
                    Object objM7 = oVar8.M();
                    if (zG || objM7 == l0.k.f26310a) {
                        objM7 = l0.p.D(new y(n1Var, 23));
                        oVar8.i0(objM7);
                    }
                    l0.h2 h2Var2 = (l0.h2) objM7;
                    oVar8.s(false);
                    oVar8.W(-483455358);
                    x0.l lVar3 = x0.l.f35300a;
                    x.b bVar = x.i.f35176c;
                    x0.e eVar = x0.b.H;
                    q1.h0 h0VarA4 = x.s.a(bVar, eVar, oVar8);
                    oVar8.W(-1323940314);
                    int i13 = oVar8.P;
                    l0.e1 e1VarO4 = oVar8.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar4 = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(lVar3);
                    oVar8.Z();
                    if (oVar8.O) {
                        oVar8.n(iVar4);
                    } else {
                        oVar8.l0();
                    }
                    s1.h hVar6 = s1.j.f31847f;
                    l0.p.V(h0VarA4, hVar6, oVar8);
                    s1.h hVar7 = s1.j.f31846e;
                    l0.p.V(e1VarO4, hVar7, oVar8);
                    s1.h hVar8 = s1.j.f31848g;
                    if (oVar8.O || !kotlin.jvm.internal.m.a(oVar8.M(), Integer.valueOf(i13))) {
                        l.c.r(i13, oVar8, i13, hVar8);
                    }
                    l.c.v(oVar8, aVarH4, oVar8, 0, 2058660585);
                    x.t tVar = x.t.f35249a;
                    tVar.getClass();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false);
                    lVar3.j(layoutWeightElement);
                    oVar8.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar8);
                    oVar8.W(-1323940314);
                    int i14 = oVar8.P;
                    l0.e1 e1VarO5 = oVar8.o();
                    t0.a aVarH5 = q1.v0.h(layoutWeightElement);
                    oVar8.Z();
                    if (oVar8.O) {
                        oVar8.n(iVar4);
                    } else {
                        oVar8.l0();
                    }
                    l0.p.V(h0VarC, hVar6, oVar8);
                    l0.p.V(e1VarO5, hVar7, oVar8);
                    if (oVar8.O || !kotlin.jvm.internal.m.a(oVar8.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar8, i14, hVar8);
                    }
                    l.c.v(oVar8, aVarH5, oVar8, 0, 2058660585);
                    androidx.compose.foundation.layout.b bVar2 = androidx.compose.foundation.layout.b.f1152a;
                    x0.o oVarO = kb.a2.o(lVar3, n1Var);
                    x.f fVar4 = new x.f(16);
                    oVar8.W(-483455358);
                    q1.h0 h0VarA5 = x.s.a(fVar4, eVar, oVar8);
                    oVar8.W(-1323940314);
                    int i15 = oVar8.P;
                    l0.e1 e1VarO6 = oVar8.o();
                    t0.a aVarH6 = q1.v0.h(oVarO);
                    oVar8.Z();
                    if (oVar8.O) {
                        oVar8.n(iVar4);
                    } else {
                        oVar8.l0();
                    }
                    l0.p.V(h0VarA5, hVar6, oVar8);
                    l0.p.V(e1VarO6, hVar7, oVar8);
                    if (oVar8.O || !kotlin.jvm.internal.m.a(oVar8.M(), Integer.valueOf(i15))) {
                        l.c.r(i15, oVar8, i15, hVar8);
                    }
                    l.c.v(oVar8, aVarH6, oVar8, 0, 2058660585);
                    aVar2.invoke(tVar, oVar8, 6);
                    oVar8.s(false);
                    oVar8.s(true);
                    oVar8.s(false);
                    oVar8.s(false);
                    if (((Boolean) h2Var2.getValue()).booleanValue()) {
                        oVar8.W(1864462432);
                        z12 = false;
                        x.n.a(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.c.g(bVar2.a(lVar3, x0.b.C).j(androidx.compose.foundation.layout.c.f1153a), 20), new d1.b0(th.F(new d1.u(d1.u.f19348f), new d1.u(of.k.f28724a)), d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.POSITIVE_INFINITY))), oVar8, 0);
                        oVar8.s(false);
                    } else {
                        z12 = false;
                        oVar8.W(1963928721);
                        oVar8.s(false);
                    }
                    l.c.w(oVar8, z12, true, z12, z12);
                    if (((Boolean) h2Var2.getValue()).booleanValue()) {
                        oVar8.W(-48903502);
                        x0.o oVarA = t1.f0.A(androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, ef.h0.f20976a), "offer_more_below");
                        x0.g gVar = x0.b.f35287d;
                        oVar8.W(733328855);
                        q1.h0 h0VarC2 = x.n.c(gVar, false, oVar8);
                        oVar8.W(-1323940314);
                        int i16 = oVar8.P;
                        l0.e1 e1VarO7 = oVar8.o();
                        t0.a aVarH7 = q1.v0.h(oVarA);
                        oVar8.Z();
                        if (oVar8.O) {
                            oVar8.n(iVar4);
                        } else {
                            oVar8.l0();
                        }
                        l0.p.V(h0VarC2, hVar6, oVar8);
                        l0.p.V(e1VarO7, hVar7, oVar8);
                        if (oVar8.O || !kotlin.jvm.internal.m.a(oVar8.M(), Integer.valueOf(i16))) {
                            l.c.r(i16, oVar8, i16, hVar8);
                        }
                        aVarH7.invoke(new l0.r1(oVar8), oVar8, 0);
                        oVar8.W(2058660585);
                        of.f0.g(v6.a.h(), null, androidx.compose.foundation.layout.c.l(lVar3, 18), of.k.f28743u, oVar8, 3504, 0);
                        oVar = oVar8;
                        z13 = true;
                        z14 = false;
                        l.c.w(oVar, false, true, false, false);
                        oVar.s(false);
                    } else {
                        oVar = oVar8;
                        z13 = true;
                        z14 = false;
                        oVar.W(-1515767349);
                        oVar.s(false);
                    }
                    l.c.w(oVar, z14, z13, z14, z14);
                }
                return vf.r.f34459a;
            case 10:
                ((Integer) obj2).getClass();
                ef.p1.A((gf.l2) this.f411b, (ef.z1) this.f412c, (l0.o) obj, l0.p.X(1));
                break;
            case 11:
                h1.f fVar5 = (h1.f) this.f411b;
                String str3 = (String) this.f412c;
                l0.o oVar9 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    x0.l lVar4 = x0.l.f35300a;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar4, 10);
                    x0.f fVar6 = x0.b.F;
                    x.d dVar3 = x.i.f35174a;
                    x.f fVar7 = new x.f(8);
                    oVar9.W(693286680);
                    q1.h0 h0VarA6 = x.a1.a(fVar7, fVar6, oVar9);
                    oVar9.W(-1323940314);
                    int i17 = oVar9.P;
                    l0.e1 e1VarO8 = oVar9.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar5 = s1.j.f31843b;
                    t0.a aVarH8 = q1.v0.h(oVarJ);
                    oVar9.Z();
                    if (oVar9.O) {
                        oVar9.n(iVar5);
                    } else {
                        oVar9.l0();
                    }
                    l0.p.V(h0VarA6, s1.j.f31847f, oVar9);
                    l0.p.V(e1VarO8, s1.j.f31846e, oVar9);
                    s1.h hVar9 = s1.j.f31848g;
                    if (oVar9.O || !kotlin.jvm.internal.m.a(oVar9.M(), Integer.valueOf(i17))) {
                        l.c.r(i17, oVar9, i17, hVar9);
                    }
                    l.c.s(0, aVarH8, new l0.r1(oVar9), oVar9, 2058660585);
                    of.f0.g(fVar5, null, androidx.compose.foundation.layout.c.l(lVar4, 24), of.k.A, oVar9, 3504, 0);
                    a7.b(str3, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar9.l(d7.f24060a)).f24018m, oVar9, 384, 0, 65530);
                    l.c.w(oVar9, false, true, false, false);
                }
                return vf.r.f34459a;
            case 12:
                ((Integer) obj2).getClass();
                gf.c3.k((x0.o) this.f411b, (kg.c) this.f412c, (l0.o) obj, l0.p.X(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                jf.a.a(this.f411b, (x0.o) this.f412c, (l0.o) obj, l0.p.X(49));
                break;
            case 14:
                gf.l2 l2Var = (gf.l2) this.f411b;
                r4.a0 a0Var = (r4.a0) this.f412c;
                l0.o oVar10 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    oVar10.W(5004770);
                    boolean zI5 = oVar10.i(a0Var);
                    Object objM8 = oVar10.M();
                    if (zI5 || objM8 == l0.k.f26310a) {
                        objM8 = new kf.a(a0Var, 0);
                        oVar10.i0(objM8);
                    }
                    oVar10.s(false);
                    kf.h0.t(l2Var, (kg.a) objM8, oVar10, 0);
                }
                return vf.r.f34459a;
            case 15:
                xe.l lVar5 = (xe.l) this.f411b;
                xe.l lVar6 = (xe.l) this.f412c;
                l0.o oVar11 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar11.E()) {
                    oVar11.Q();
                } else if (kotlin.jvm.internal.m.a(lVar5, lVar6)) {
                    oVar11.W(1421924581);
                    of.f0.g(a5.m(), null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 18), of.k.f28729f, oVar11, 3504, 0);
                    oVar11.s(false);
                } else {
                    oVar11.W(1422050317);
                    oVar11.s(false);
                }
                return vf.r.f34459a;
            case 16:
                kg.c cVar = (kg.c) this.f411b;
                Object obj3 = this.f412c;
                l0.o oVar12 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar12.E()) {
                    oVar12.Q();
                } else {
                    a7.b((String) cVar.invoke(obj3), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, oVar12, 0, 3456, 118782);
                }
                return vf.r.f34459a;
            case 17:
                return b(obj, obj2);
            case 18:
                ((Integer) obj2).getClass();
                lf.x.w((kg.a) this.f411b, (gf.i) this.f412c, (l0.o) obj, l0.p.X(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                lf.x.H((gf.z) this.f411b, (String) this.f412c, (l0.o) obj, l0.p.X(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                lf.x.J((File) this.f412c, (kg.a) this.f411b, (l0.o) obj, l0.p.X(49));
                break;
            case 21:
                String str4 = (String) this.f411b;
                t1.r0 r0Var = (t1.r0) this.f412c;
                l0.o oVar13 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar13.E()) {
                    oVar13.Q();
                } else {
                    x.d dVar4 = x.i.f35174a;
                    x.f fVar8 = new x.f(10);
                    oVar13.W(-483455358);
                    x0.l lVar7 = x0.l.f35300a;
                    q1.h0 h0VarA7 = x.s.a(fVar8, x0.b.H, oVar13);
                    oVar13.W(-1323940314);
                    int i18 = oVar13.P;
                    l0.e1 e1VarO9 = oVar13.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar6 = s1.j.f31843b;
                    t0.a aVarH9 = q1.v0.h(lVar7);
                    oVar13.Z();
                    if (oVar13.O) {
                        oVar13.n(iVar6);
                    } else {
                        oVar13.l0();
                    }
                    l0.p.V(h0VarA7, s1.j.f31847f, oVar13);
                    l0.p.V(e1VarO9, s1.j.f31846e, oVar13);
                    s1.h hVar10 = s1.j.f31848g;
                    if (oVar13.O || !kotlin.jvm.internal.m.a(oVar13.M(), Integer.valueOf(i18))) {
                        l.c.r(i18, oVar13, i18, hVar10);
                    }
                    l.c.s(0, aVarH9, new l0.r1(oVar13), oVar13, 2058660585);
                    a7.b(qf.c.b(new Object[]{str4}, R.string.eula_start_body, "Before starting “%1$s”, confirm that you accept the Minecraft End User License Agreement (EULA)."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar13.l(d7.f24060a)).f24016k, oVar13, 384, 0, 65530);
                    oVar13.W(-1633490746);
                    boolean zI6 = oVar13.i(r0Var);
                    Object objM9 = oVar13.M();
                    if (zI6 || objM9 == l0.k.f26310a) {
                        objM9 = new kf.j0(r0Var, 1);
                        oVar13.i0(objM9);
                    }
                    oVar13.s(false);
                    x6.g((kg.a) objM9, oVar13, 0);
                    oVar13.s(false);
                    oVar13.s(true);
                    oVar13.s(false);
                    oVar13.s(false);
                }
                return vf.r.f34459a;
            case 22:
                ((Integer) obj2).getClass();
                lf.x.Z((m7) this.f411b, (x0.o) this.f412c, (l0.o) obj, l0.p.X(1));
                break;
            case 23:
                return c(obj, obj2);
            case 24:
                return d(obj, obj2);
            case 25:
                return e(obj, obj2);
            case 26:
                return h(obj, obj2);
            case 27:
                return i(obj, obj2);
            case 28:
                return j(obj, obj2);
            default:
                kg.c cVar2 = (kg.c) this.f411b;
                l0.t0 t0Var4 = (l0.t0) this.f412c;
                l0.o oVar14 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar14.E()) {
                    oVar14.Q();
                } else {
                    oVar14.W(5004770);
                    Object objM10 = oVar14.M();
                    if (objM10 == l0.k.f26310a) {
                        objM10 = new x3(t0Var4, 19);
                        oVar14.i0(objM10);
                    }
                    oVar14.s(false);
                    lf.x.E(6, (kg.a) objM10, cVar2, oVar14);
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ a1(Object obj, int i4, int i10, Object obj2) {
        this.f410a = i10;
        this.f411b = obj;
        this.f412c = obj2;
    }

    public /* synthetic */ a1(Object obj, kg.a aVar, int i4) {
        this.f410a = i4;
        this.f412c = obj;
        this.f411b = aVar;
    }

    public /* synthetic */ a1(Object obj, kg.a aVar, int i4, int i10) {
        this.f410a = i10;
        this.f412c = obj;
        this.f411b = aVar;
    }
}
