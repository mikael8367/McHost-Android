package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k61 f11804k = new k61();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dv1 f11805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a0 f11806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f11807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f11808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f11809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Thread f11810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.gms.common.api.internal.z f11811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a60 f11812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f11813i;
    public final vf j;

    public q(Context context) {
        vf vfVar = new vf(1);
        vfVar.f13881b = d.f7062b;
        k kVar = k.F;
        this.f11807c = context != null ? context.getApplicationContext() : null;
        this.j = vfVar;
        if (kVar == null) {
            j jVar = new j(kVar);
            jVar.a(kVar);
            kVar = new k(jVar);
        }
        this.f11808d = kVar;
        this.f11809e = kVar;
        this.f11812h = a60.f6143b;
        if (kVar.A && context == null) {
            yv0.A("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(t tVar, k kVar, r[] rVarArr) {
        for (int i4 = 0; i4 < 2; i4++) {
            int i10 = tVar.f13008a[i4];
            if (kVar.E.get(i4) || kVar.f11702v.contains(Integer.valueOf(i10))) {
                rVarArr[i4] = null;
            }
        }
    }

    public static Pair b(r[] rVarArr, int i4) {
        for (int i10 = 0; i10 < 2; i10++) {
            r rVar = rVarArr[i10];
            if (rVar != null && rVar.f12200a.f9063c == i4) {
                return Pair.create(rVar, Integer.valueOf(i10));
            }
        }
        return null;
    }

    public static final Pair c(int i4, t tVar, int[][][] iArr, m mVar, Comparator comparator) {
        RandomAccess randomAccessJ;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 2; i10++) {
            if (i4 == tVar.f13008a[i10]) {
                z02 z02Var = tVar.f13009b[i10];
                for (int i11 = 0; i11 < z02Var.f15508a; i11++) {
                    ii iiVarA = z02Var.a(i11);
                    r71 r71VarC = mVar.c(i10, iiVarA, iArr[i10][i11]);
                    int i12 = iiVarA.f9061a;
                    boolean[] zArr = new boolean[i12];
                    int i13 = 0;
                    while (i13 < i12) {
                        int i14 = i13 + 1;
                        o oVar = (o) r71VarC.get(i13);
                        int iZza = oVar.zza();
                        if (!zArr[i13] && iZza != 0) {
                            if (iZza == 1) {
                                randomAccessJ = v61.j(oVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(oVar);
                                for (int i15 = i14; i15 < i12; i15++) {
                                    o oVar2 = (o) r71VarC.get(i15);
                                    if (oVar2.zza() == 2 && oVar.a(oVar2)) {
                                        arrayList2.add(oVar2);
                                        zArr[i15] = true;
                                    }
                                }
                                randomAccessJ = arrayList2;
                            }
                            arrayList.add(randomAccessJ);
                        }
                        i13 = i14;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i16 = 0; i16 < list.size(); i16++) {
            iArr2[i16] = ((o) list.get(i16)).f11068c;
        }
        o oVar3 = (o) list.get(0);
        return Pair.create(new r(oVar3.f11067b, iArr2), Integer.valueOf(oVar3.f11066a));
    }

    public static String g(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static int h(jy1 jy1Var, String str, boolean z2) {
        if (!TextUtils.isEmpty(str) && str.equals(jy1Var.f9550d)) {
            return 4;
        }
        String strG = g(str);
        String strG2 = g(jy1Var.f9550d);
        if (strG2 == null || strG == null) {
            return (z2 && strG2 == null) ? 1 : 0;
        }
        if (strG2.startsWith(strG) || strG.startsWith(strG2)) {
            return 3;
        }
        String str2 = zr0.f15760a;
        return strG2.split("-", 2)[0].equals(strG.split("-", 2)[0]) ? 2 : 0;
    }

    public static /* synthetic */ int i(jy1 jy1Var, v61 v61Var) {
        for (int i4 = 0; i4 < v61Var.size(); i4++) {
            int i10 = 0;
            while (true) {
                v61 v61Var2 = jy1Var.f9549c;
                if (i10 < v61Var2.size()) {
                    if (((iz1) v61Var2.get(i10)).f9226b.equals(v61Var.get(i4))) {
                        return i4;
                    }
                    i10++;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    public static final r j(z02 z02Var, int[][] iArr, k kVar) {
        kVar.f11697q.getClass();
        int i4 = 0;
        ii iiVar = null;
        i iVar = null;
        for (int i10 = 0; i10 < z02Var.f15508a; i10++) {
            ii iiVarA = z02Var.a(i10);
            int[] iArr2 = iArr[i10];
            for (int i11 = 0; i11 < iiVarA.f9061a; i11++) {
                if (yy1.H(iArr2[i11], kVar.B)) {
                    i iVar2 = new i(iiVarA.f9064d[i11], iArr2[i11]);
                    if (iVar != null) {
                        if (n61.f10794a.d(iVar2.f8850b, iVar.f8850b).d(iVar2.f8849a, iVar.f8849a).e() > 0) {
                            iiVar = iiVarA;
                            i4 = i11;
                            iVar = iVar2;
                        }
                    } else {
                        iiVar = iiVarA;
                        i4 = i11;
                        iVar = iVar2;
                    }
                }
            }
        }
        if (iiVar == null) {
            return null;
        }
        return new r(iiVar, new int[]{i4});
    }

    public static void k(t tVar, pm pmVar) {
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < 2; i4++) {
            z02 z02Var = tVar.f13009b[i4];
            for (int i10 = 0; i10 < z02Var.f15508a; i10++) {
                if (pmVar.f11701u.get(z02Var.a(i10)) != null) {
                    throw new ClassCastException();
                }
            }
        }
        z02 z02Var2 = tVar.f13011d;
        for (int i11 = 0; i11 < z02Var2.f15508a; i11++) {
            if (pmVar.f11701u.get(z02Var2.a(i11)) != null) {
                throw new ClassCastException();
            }
        }
        for (int i12 = 0; i12 < 2; i12++) {
            if (map.get(Integer.valueOf(tVar.f13008a[i12])) != null) {
                throw new ClassCastException();
            }
        }
    }

    public static void l(t tVar, k kVar, r[] rVarArr) {
        for (int i4 = 0; i4 < 2; i4++) {
            z02 z02Var = tVar.f13009b[i4];
            Map map = (Map) kVar.D.get(i4);
            if (map != null && map.containsKey(z02Var)) {
                Map map2 = (Map) kVar.D.get(i4);
                if (map2 != null && map2.get(z02Var) != null) {
                    throw new ClassCastException();
                }
                rVarArr[i4] = null;
            }
        }
    }

    public final void d(pm pmVar) {
        if (pmVar == null) {
            return;
        }
        if (pmVar instanceof k) {
            this.f11809e = (k) pmVar;
            return;
        }
        j jVar = new j(this.f11809e);
        jVar.a(pmVar);
        this.f11809e = new k(jVar);
    }

    public final void e() {
        com.google.android.gms.common.api.internal.z zVar;
        k0 k0Var;
        Handler handler;
        if (this.f11810f != null) {
            iz.P("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(this.f11810f));
        }
        if (Build.VERSION.SDK_INT >= 32 && (zVar = this.f11811g) != null) {
            Spatializer spatializer = (Spatializer) zVar.f6057b;
            if (spatializer != null && (k0Var = (k0) zVar.f6059d) != null && (handler = (Handler) zVar.f6058c) != null) {
                spatializer.removeOnSpatializerStateChangedListener(k0Var);
                handler.removeCallbacksAndMessages(null);
            }
            this.f11811g = null;
        }
        this.f11805a = null;
        this.f11806b = null;
    }

    public final void f(a60 a60Var) {
        com.google.android.gms.common.api.internal.z zVar;
        dv1 dv1Var;
        if (this.f11812h.equals(a60Var)) {
            return;
        }
        this.f11812h = a60Var;
        if (!this.f11809e.A || Build.VERSION.SDK_INT < 32 || (zVar = this.f11811g) == null || !zVar.f6056a || (dv1Var = this.f11805a) == null) {
            return;
        }
        dv1Var.C.c(10, null).a();
    }
}
