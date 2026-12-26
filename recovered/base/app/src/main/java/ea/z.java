package ea;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.EdgeEffect;
import cf.hj;
import cf.pj;
import cf.sj;
import cf.t5;
import cf.v5;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import d1.o0;
import f0.a0;
import h1.g0;
import h1.i0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import kotlin.jvm.internal.b0;
import l0.i1;
import org.json.JSONArray;
import org.json.JSONObject;
import q1.h0;
import q1.v0;
import u.j0;
import ug.e0;
import ug.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static f f20832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f20833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f20834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f20835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f20836e;

    public static final void a(x0.o oVar, x0.g gVar, t0.a aVar, l0.o oVar2, int i4, int i10) throws Throwable {
        int i11;
        x0.g gVar2;
        oVar2.X(1781813501);
        if ((i4 & 14) == 0) {
            i11 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        int i12 = i10 & 2;
        if (i12 != 0) {
            i11 |= 48;
        } else if ((i4 & 112) == 0) {
            i11 |= oVar2.g(gVar) ? 32 : 16;
        }
        int i13 = i11 | 384;
        if ((i4 & 7168) == 0) {
            i13 |= oVar2.i(aVar) ? 2048 : 1024;
        }
        if ((i13 & 5851) == 1170 && oVar2.E()) {
            oVar2.Q();
            gVar2 = gVar;
        } else {
            x0.g gVar3 = i12 != 0 ? x0.b.f35284a : gVar;
            h0 h0VarC = x.n.c(gVar3, false, oVar2);
            oVar2.W(1021372304);
            boolean zI = oVar2.i(aVar) | oVar2.g(h0VarC);
            Object objM = oVar2.M();
            if (zI || objM == l0.k.f26310a) {
                objM = new a0(h0VarC, aVar, 18);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            v0.c(oVar, (kg.e) objM, oVar2, i13 & 14, 0);
            gVar2 = gVar3;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x.q(oVar, gVar2, aVar, i4, i10);
        }
    }

    public static final c1.d b(long j, long j10) {
        return new c1.d(c1.c.d(j), c1.c.e(j), c1.f.d(j10) + c1.c.d(j), c1.f.b(j10) + c1.c.e(j));
    }

    public static void c(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            }
            String strValueOf = String.valueOf(obj);
            throw new NullPointerException(a4.a.h("null value in entry: ", strValueOf, strValueOf.length() + 26, "=null"));
        }
        String strValueOf2 = String.valueOf(obj2);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
        sb2.append("null key in entry: null=");
        sb2.append(strValueOf2);
        throw new NullPointerException(sb2.toString());
    }

    public static void d(int i4, String str) {
        if (i4 >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 40);
        sb2.append(str);
        sb2.append(" cannot be negative but was: ");
        sb2.append(i4);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static EdgeEffect e(Context context) {
        return Build.VERSION.SDK_INT >= 31 ? u.h.f33088a.a(context, null) : new j0(context);
    }

    public static final h1.f f() {
        h1.f fVar = f20833b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Description", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        o0 o0Var = new o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(14.0f, 2.0f);
        gVar.h(6.0f, 2.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
        gVar.h(4.0f, 20.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        gVar.h(18.0f, 22.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.h(20.0f, 8.0f);
        gVar.i(-6.0f, -6.0f);
        gVar.c();
        gVar.j(16.0f, 18.0f);
        gVar.h(8.0f, 18.0f);
        gVar.o(-2.0f);
        gVar.g(8.0f);
        gVar.o(2.0f);
        gVar.c();
        gVar.j(16.0f, 14.0f);
        gVar.h(8.0f, 14.0f);
        gVar.o(-2.0f);
        gVar.g(8.0f);
        gVar.o(2.0f);
        gVar.c();
        gVar.j(13.0f, 9.0f);
        gVar.h(13.0f, 3.5f);
        gVar.h(18.5f, 9.0f);
        gVar.h(13.0f, 9.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f20833b = fVarB;
        return fVarB;
    }

    public static float g(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? u.h.f33088a.b(edgeEffect) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public static final h1.f h() {
        h1.f fVar = f20834c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Language", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        o0 o0Var = new o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(11.99f, 2.0f);
        gVarG.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        gVarG.l(4.47f, 10.0f, 9.99f, 10.0f);
        gVarG.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        gVarG.k(17.52f, 2.0f, 11.99f, 2.0f);
        gVarG.c();
        gVarG.j(18.92f, 8.0f);
        gVarG.g(-2.95f);
        gVarG.e(-0.32f, -1.25f, -0.78f, -2.45f, -1.38f, -3.56f);
        gVarG.e(1.84f, 0.63f, 3.37f, 1.91f, 4.33f, 3.56f);
        gVarG.c();
        gVarG.j(12.0f, 4.04f);
        gVarG.e(0.83f, 1.2f, 1.48f, 2.53f, 1.91f, 3.96f);
        gVarG.g(-3.82f);
        gVarG.e(0.43f, -1.43f, 1.08f, -2.76f, 1.91f, -3.96f);
        gVarG.c();
        gVarG.j(4.26f, 14.0f);
        gVarG.d(4.1f, 13.36f, 4.0f, 12.69f, 4.0f, 12.0f);
        gVarG.l(0.1f, -1.36f, 0.26f, -2.0f);
        gVarG.g(3.38f);
        gVarG.e(-0.08f, 0.66f, -0.14f, 1.32f, -0.14f, 2.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.68f, 0.06f, 1.34f, 0.14f, 2.0f);
        gVarG.h(4.26f, 14.0f);
        gVarG.c();
        gVarG.j(5.08f, 16.0f);
        gVarG.g(2.95f);
        gVarG.e(0.32f, 1.25f, 0.78f, 2.45f, 1.38f, 3.56f);
        gVarG.e(-1.84f, -0.63f, -3.37f, -1.9f, -4.33f, -3.56f);
        gVarG.c();
        gVarG.j(8.03f, 8.0f);
        gVarG.h(5.08f, 8.0f);
        gVarG.e(0.96f, -1.66f, 2.49f, -2.93f, 4.33f, -3.56f);
        gVarG.d(8.81f, 5.55f, 8.35f, 6.75f, 8.03f, 8.0f);
        gVarG.c();
        gVarG.j(12.0f, 19.96f);
        gVarG.e(-0.83f, -1.2f, -1.48f, -2.53f, -1.91f, -3.96f);
        gVarG.g(3.82f);
        gVarG.e(-0.43f, 1.43f, -1.08f, 2.76f, -1.91f, 3.96f);
        gVarG.c();
        gVarG.j(14.34f, 14.0f);
        gVarG.h(9.66f, 14.0f);
        gVarG.e(-0.09f, -0.66f, -0.16f, -1.32f, -0.16f, -2.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.68f, 0.07f, -1.35f, 0.16f, -2.0f);
        gVarG.g(4.68f);
        gVarG.e(0.09f, 0.65f, 0.16f, 1.32f, 0.16f, 2.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.68f, -0.07f, 1.34f, -0.16f, 2.0f);
        gVarG.c();
        gVarG.j(14.59f, 19.56f);
        gVarG.e(0.6f, -1.11f, 1.06f, -2.31f, 1.38f, -3.56f);
        gVarG.g(2.95f);
        gVarG.e(-0.96f, 1.65f, -2.49f, 2.93f, -4.33f, 3.56f);
        gVarG.c();
        gVarG.j(16.36f, 14.0f);
        gVarG.e(0.08f, -0.66f, 0.14f, -1.32f, 0.14f, -2.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.68f, -0.06f, -1.34f, -0.14f, -2.0f);
        gVarG.g(3.38f);
        gVarG.e(0.16f, 0.64f, 0.26f, 1.31f, 0.26f, 2.0f);
        gVarG.l(-0.1f, 1.36f, -0.26f, 2.0f);
        gVarG.g(-3.38f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f20834c = fVarB;
        return fVarB;
    }

    public static final Object i(a4.c cVar, a4.f key, Serializable serializable) {
        kotlin.jvm.internal.m.f(cVar, "<this>");
        kotlin.jvm.internal.m.f(key, "key");
        Object objC = cVar.c(key);
        return objC == null ? serializable : objC;
    }

    public static final h1.f j() {
        h1.f fVar = f20836e;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Wifi", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        o0 o0Var = new o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(1.0f, 9.0f);
        gVar.i(2.0f, 2.0f);
        gVar.e(4.97f, -4.97f, 13.03f, -4.97f, 18.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVar.i(2.0f, -2.0f);
        gVar.d(16.93f, 2.93f, 7.08f, 2.93f, 1.0f, 9.0f);
        gVar.c();
        gVar.j(9.0f, 17.0f);
        gVar.i(3.0f, 3.0f);
        gVar.i(3.0f, -3.0f);
        gVar.e(-1.65f, -1.66f, -4.34f, -1.66f, -6.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVar.c();
        gVar.j(5.0f, 13.0f);
        gVar.i(2.0f, 2.0f);
        gVar.e(2.76f, -2.76f, 7.24f, -2.76f, 10.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVar.i(2.0f, -2.0f);
        gVar.d(15.14f, 9.14f, 8.87f, 9.14f, 5.0f, 13.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f20836e = fVarB;
        return fVarB;
    }

    public static final void k(kotlin.jvm.internal.a0 a0Var, b0 b0Var, File file, File file2, int i4) {
        int i10;
        int i11 = a0Var.f26120a + 1;
        a0Var.f26120a = i11;
        if (i11 > 128 || i4 > 8) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        v5 v5VarP = t5.p(file2);
        try {
            if (v5VarP.X() > 65536) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            List listK = rg.l.K(rg.l.B(new g0(v5VarP.k())));
            ArrayList arrayList = new ArrayList(wf.n.T(listK, 10));
            Iterator it = listK.iterator();
            while (it.hasNext()) {
                arrayList.add(((ZipEntry) it.next()).getName());
            }
            if (wf.m.f0(arrayList).size() != listK.size()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Iterator it2 = listK.iterator();
            while (true) {
                i10 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                String name = ((ZipEntry) it2.next()).getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                sj.p(sg.k.Y0(name, '/'));
            }
            if (v5VarP.I("META-INF/jarjar/metadata.json") != null) {
                JSONArray jSONArray = new JSONObject(new String(l(v5VarP, "META-INF/jarjar/metadata.json", 65536), sg.a.f32172a)).getJSONArray("jars");
                if (jSONArray.length() > 128) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int length = jSONArray.length();
                for (int i12 = 0; i12 < length; i12++) {
                    String string = jSONArray.getJSONObject(i12).getString("path");
                    kotlin.jvm.internal.m.e(string, "getString(...)");
                    sj.p(string);
                    if (!sg.r.Y(string, "META-INF/", false) || !sg.r.P(string, ".jar", true) || !linkedHashSet.add(string)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    ZipEntry zipEntryI = v5VarP.I(string);
                    if (zipEntryI == null || zipEntryI.isDirectory()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listK) {
                ZipEntry zipEntry = (ZipEntry) obj;
                if (!zipEntry.isDirectory()) {
                    String name2 = zipEntry.getName();
                    kotlin.jvm.internal.m.e(name2, "getName(...)");
                    if (sg.r.P(name2, ".jar", true)) {
                        arrayList2.add(obj);
                    }
                }
            }
            int size = arrayList2.size();
            while (i10 < size) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                ZipEntry zipEntry2 = (ZipEntry) obj2;
                long size2 = zipEntry2.getSize();
                if (1 > size2 || size2 >= 33554433) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                long size3 = b0Var.f26124a + zipEntry2.getSize();
                b0Var.f26124a = size3;
                if (size3 > 33554432) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                File fileCreateTempFile = File.createTempFile("neo-safe-nested-", ".jar", file.getParentFile());
                try {
                    kotlin.jvm.internal.m.c(fileCreateTempFile);
                    String name3 = zipEntry2.getName();
                    kotlin.jvm.internal.m.e(name3, "getName(...)");
                    hg.l.G(fileCreateTempFile, l(v5VarP, name3, 33554432));
                    k(a0Var, b0Var, file, fileCreateTempFile, i4 + 1);
                    fileCreateTempFile.delete();
                } catch (Throwable th2) {
                    fileCreateTempFile.delete();
                    throw th2;
                }
            }
            v5VarP.close();
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                v6.a.e(v5VarP, th3);
                throw th4;
            }
        }
    }

    public static final byte[] l(v5 v5Var, String str, int i4) throws IOException {
        ZipEntry zipEntryI = v5Var.I(str);
        if (zipEntryI == null) {
            throw new IllegalStateException("Missing archive entry");
        }
        if (!zipEntryI.isDirectory()) {
            long j = i4;
            long size = zipEntryI.getSize();
            if (1 <= size && size <= j) {
                InputStream inputStreamQ = v5Var.Q(zipEntryI);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i10 = inputStreamQ.read(bArr);
                        if (i10 < 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            inputStreamQ.close();
                            if (byteArray.length == zipEntryI.getSize()) {
                                CRC32 crc32 = new CRC32();
                                crc32.update(byteArray);
                                if (crc32.getValue() == zipEntryI.getCrc()) {
                                    return byteArray;
                                }
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (byteArrayOutputStream.size() + i10 > i4) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        byteArrayOutputStream.write(bArr, 0, i10);
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(inputStreamQ, th2);
                        throw th3;
                    }
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static void m(EdgeEffect edgeEffect, float f10) {
        if (Build.VERSION.SDK_INT >= 31) {
            u.h.f33088a.c(edgeEffect, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            edgeEffect.onPull(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }

    public static rf.d n(String name, n6.d dVar, rb.a aVar, int i4) {
        if ((i4 & 2) != 0) {
            dVar = null;
        }
        kg.c cVar = aVar;
        if ((i4 & 4) != 0) {
            cVar = z3.a.f36892a;
        }
        bh.e eVar = p0.f33590a;
        zg.d dVarB = e0.b(bh.d.f2868b.plus(e0.e()));
        kotlin.jvm.internal.m.f(name, "name");
        return new rf.d(name, dVar, cVar, dVarB);
    }

    public static e5.l o(g5.a connection, String str) {
        long j;
        Map mapC;
        xf.g gVar;
        kotlin.jvm.internal.m.f(connection, "connection");
        g5.c cVarJ0 = connection.j0("PRAGMA table_info(`" + str + "`)");
        try {
            long j10 = 0;
            if (cVarJ0.c0()) {
                int iJ = pj.j(cVarJ0, MediationMetaData.KEY_NAME);
                int iJ2 = pj.j(cVarJ0, HandleInvocationsFromAdViewer.KEY_AD_TYPE);
                int iJ3 = pj.j(cVarJ0, "notnull");
                int iJ4 = pj.j(cVarJ0, "pk");
                int iJ5 = pj.j(cVarJ0, "dflt_value");
                xf.e eVar = new xf.e();
                while (true) {
                    String strS = cVarJ0.S(iJ);
                    j = j10;
                    eVar.put(strS, new e5.i((int) cVarJ0.getLong(iJ4), 2, strS, cVarJ0.S(iJ2), cVarJ0.isNull(iJ5) ? null : cVarJ0.S(iJ5), cVarJ0.getLong(iJ3) != j10));
                    if (!cVarJ0.c0()) {
                        break;
                    }
                    j10 = j;
                }
                mapC = eVar.c();
                t5.e(cVarJ0, null);
            } else {
                mapC = wf.u.f35061a;
                t5.e(cVarJ0, null);
                j = 0;
            }
            g5.c cVarJ1 = connection.j0("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int iJ6 = pj.j(cVarJ1, "id");
                int iJ7 = pj.j(cVarJ1, "seq");
                int iJ8 = pj.j(cVarJ1, "table");
                int iJ9 = pj.j(cVarJ1, "on_delete");
                int iJ10 = pj.j(cVarJ1, "on_update");
                List listR = sj.r(cVarJ1);
                cVarJ1.reset();
                xf.g gVar2 = new xf.g();
                while (cVarJ1.c0()) {
                    if (cVarJ1.getLong(iJ7) == j) {
                        int i4 = (int) cVarJ1.getLong(iJ6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i10 = iJ6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listR) {
                            int i11 = iJ7;
                            List list = listR;
                            if (((e5.h) obj).f20696a == i4) {
                                arrayList3.add(obj);
                            }
                            iJ7 = i11;
                            listR = list;
                        }
                        int i12 = iJ7;
                        List list2 = listR;
                        int size = arrayList3.size();
                        int i13 = 0;
                        while (i13 < size) {
                            Object obj2 = arrayList3.get(i13);
                            i13++;
                            e5.h hVar = (e5.h) obj2;
                            arrayList.add(hVar.f20698c);
                            arrayList2.add(hVar.f20699d);
                            arrayList3 = arrayList3;
                        }
                        gVar2.add(new e5.j(cVarJ1.S(iJ8), cVarJ1.S(iJ9), cVarJ1.S(iJ10), arrayList, arrayList2));
                        iJ6 = i10;
                        iJ7 = i12;
                        listR = list2;
                    }
                }
                xf.g gVarC = hj.c(gVar2);
                t5.e(cVarJ1, null);
                g5.c cVarJ2 = connection.j0("PRAGMA index_list(`" + str + "`)");
                try {
                    int iJ11 = pj.j(cVarJ2, MediationMetaData.KEY_NAME);
                    int iJ12 = pj.j(cVarJ2, "origin");
                    int iJ13 = pj.j(cVarJ2, "unique");
                    if (iJ11 == -1 || iJ12 == -1 || iJ13 == -1) {
                        t5.e(cVarJ2, null);
                        gVar = null;
                    } else {
                        xf.g gVar3 = new xf.g();
                        while (cVarJ2.c0()) {
                            if ("c".equals(cVarJ2.S(iJ12))) {
                                e5.k kVarS = sj.s(connection, cVarJ2.S(iJ11), cVarJ2.getLong(iJ13) == 1);
                                if (kVarS == null) {
                                    t5.e(cVarJ2, null);
                                    gVar = null;
                                } else {
                                    gVar3.add(kVarS);
                                }
                            }
                        }
                        xf.g gVarC2 = hj.c(gVar3);
                        t5.e(cVarJ2, null);
                        gVar = gVarC2;
                    }
                    return new e5.l(str, mapC, gVarC, gVar);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        t5.e(cVarJ2, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    t5.e(cVarJ1, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                t5.e(cVarJ0, th6);
                throw th7;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:86:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00e0 A[SYNTHETIC] */
    public static od.b p(od.b bVar, int i4, int i10, od.f fVar) throws id.i {
        int i11 = i10;
        if (i4 <= 0 || i11 <= 0) {
            throw id.i.f23856c;
        }
        od.b bVar2 = new od.b(i4, i11);
        int i12 = i4 * 2;
        float[] fArr = new float[i12];
        int i13 = 0;
        while (i13 < i11) {
            float f10 = i13 + 0.5f;
            for (int i14 = 0; i14 < i12; i14 += 2) {
                fArr[i14] = (i14 / 2) + 0.5f;
                fArr[i14 + 1] = f10;
            }
            float f11 = fVar.f28623a;
            float f12 = fVar.f28624b;
            float f13 = fVar.f28625c;
            float f14 = fVar.f28626d;
            float f15 = fVar.f28627e;
            float f16 = fVar.f28628f;
            float f17 = fVar.f28629g;
            float f18 = fVar.f28630h;
            float f19 = fVar.f28631i;
            int i15 = i12 - 1;
            for (int i16 = 0; i16 < i15; i16 += 2) {
                float f20 = fArr[i16];
                int i17 = i16 + 1;
                float f21 = fArr[i17];
                float f22 = (f16 * f21) + (f13 * f20) + f19;
                fArr[i16] = (((f14 * f21) + (f11 * f20)) + f17) / f22;
                fArr[i17] = (((f21 * f15) + (f20 * f12)) + f18) / f22;
            }
            int i18 = bVar.f28606a;
            int i19 = bVar.f28607b;
            boolean z2 = true;
            for (int i20 = 0; i20 < i15 && z2; i20 += 2) {
                int i21 = (int) fArr[i20];
                int i22 = i20 + 1;
                int i23 = (int) fArr[i22];
                if (i21 < -1 || i21 > i18 || i23 < -1 || i23 > i19) {
                    throw id.i.f23856c;
                }
                if (i21 == -1) {
                    fArr[i20] = 0.0f;
                } else {
                    if (i21 == i18) {
                        fArr[i20] = i18 - 1;
                    } else {
                        z2 = false;
                    }
                    if (i23 == -1) {
                        fArr[i22] = 0.0f;
                    } else {
                        if (i23 == i19) {
                            fArr[i22] = i19 - 1;
                        }
                    }
                    z2 = true;
                }
                z2 = true;
                if (i23 == -1) {
                    fArr[i22] = 0.0f;
                } else {
                    if (i23 == i19) {
                        fArr[i22] = i19 - 1;
                    }
                }
                z2 = true;
            }
            boolean z8 = true;
            for (int i24 = i12 - 2; i24 >= 0 && z8; i24 -= 2) {
                int i25 = (int) fArr[i24];
                int i26 = i24 + 1;
                int i27 = (int) fArr[i26];
                if (i25 < -1 || i25 > i18 || i27 < -1 || i27 > i19) {
                    throw id.i.f23856c;
                }
                if (i25 == -1) {
                    fArr[i24] = 0.0f;
                } else {
                    if (i25 == i18) {
                        fArr[i24] = i18 - 1;
                    } else {
                        z8 = false;
                    }
                    if (i27 == -1) {
                        fArr[i26] = 0.0f;
                    } else {
                        if (i27 == i19) {
                            fArr[i26] = i19 - 1;
                        }
                    }
                    z8 = true;
                }
                z8 = true;
                if (i27 == -1) {
                    fArr[i26] = 0.0f;
                } else {
                    if (i27 == i19) {
                        fArr[i26] = i19 - 1;
                    }
                }
                z8 = true;
            }
            for (int i28 = 0; i28 < i12; i28 += 2) {
                try {
                    if (bVar.c((int) fArr[i28], (int) fArr[i28 + 1])) {
                        bVar2.g(i28 / 2, i13);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw id.i.f23856c;
                }
            }
            i13++;
            i11 = i10;
        }
        return bVar2;
    }

    public static synchronized y r(Context context, Intent intent) {
        try {
            if (f20832a == null) {
                f fVar = new f(context.getApplicationContext(), intent);
                fVar.f20775d = new e(fVar);
                fVar.f20773b.f20815e.add(fVar);
                f20832a = fVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f20832a;
    }

    public static int s(int i4) {
        return (i4 >>> 1) ^ (-(i4 & 1));
    }

    public abstract void q(byte[] bArr, int i4, int i10);
}
