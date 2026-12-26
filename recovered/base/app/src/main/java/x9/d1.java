package x9;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.internal.measurement.a8;
import com.google.android.gms.internal.measurement.b7;
import com.google.android.gms.internal.measurement.b8;
import com.google.android.gms.internal.measurement.c8;
import com.google.android.gms.internal.measurement.d8;
import com.google.android.gms.internal.measurement.e8;
import com.google.android.gms.internal.measurement.h8;
import com.google.android.gms.internal.measurement.ha;
import com.google.android.gms.internal.measurement.i8;
import com.google.android.gms.internal.measurement.ia;
import com.google.android.gms.internal.measurement.k8;
import com.google.android.gms.internal.measurement.m6;
import com.google.android.gms.internal.measurement.n6;
import com.google.android.gms.internal.measurement.n8;
import com.google.android.gms.internal.measurement.o8;
import com.google.android.gms.internal.measurement.p8;
import com.google.android.gms.internal.measurement.q8;
import com.google.android.gms.internal.measurement.r8;
import com.google.android.gms.internal.measurement.s8;
import com.google.android.gms.internal.measurement.w7;
import com.google.android.gms.internal.measurement.w8;
import com.google.android.gms.internal.measurement.z7;
import com.unity3d.services.UnityAdsConstants;
import io.github.ladysnake.pal.AbilitySource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d1 extends u3 implements f {
    public final q.e C;
    public final q.e D;
    public final q.e E;
    public final q.e F;
    public final b5.h G;
    public final n6.a H;
    public final q.e I;
    public final q.e J;
    public final q.e K;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q.e f35429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q.e f35430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q.e f35431f;

    public d1(z3 z3Var) {
        super(z3Var);
        this.f35429d = new q.e(0);
        this.f35430e = new q.e(0);
        this.f35431f = new q.e(0);
        this.C = new q.e(0);
        this.D = new q.e(0);
        this.E = new q.e(0);
        this.I = new q.e(0);
        this.J = new q.e(0);
        this.K = new q.e(0);
        this.F = new q.e(0);
        this.G = new b5.h(this);
        this.H = new n6.a(this, 17);
    }

    public static final q.e J(s8 s8Var) {
        q.e eVar = new q.e(0);
        for (w8 w8Var : s8Var.x()) {
            eVar.put(w8Var.t(), w8Var.u());
        }
        return eVar;
    }

    public static final u1 K(int i4) {
        int i10 = i4 - 1;
        if (i10 == 1) {
            return u1.AD_STORAGE;
        }
        if (i10 == 2) {
            return u1.ANALYTICS_STORAGE;
        }
        if (i10 == 3) {
            return u1.AD_USER_DATA;
        }
        if (i10 != 4) {
            return null;
        }
        return u1.AD_PERSONALIZATION;
    }

    public final s1 B(String str, u1 u1Var) {
        x();
        E(str);
        n8 n8VarV = V(str);
        if (n8VarV != null) {
            for (k8 k8Var : n8VarV.y()) {
                if (K(k8Var.t()) == u1Var) {
                    int iU = k8Var.u() - 1;
                    if (iU == 1) {
                        return s1.GRANTED;
                    }
                    if (iU != 2) {
                        break;
                    }
                    return s1.DENIED;
                }
            }
        }
        return s1.UNINITIALIZED;
    }

    public final boolean D(String str) {
        x();
        E(str);
        n8 n8VarV = V(str);
        if (n8VarV == null) {
            return false;
        }
        for (k8 k8Var : n8VarV.t()) {
            if (k8Var.t() == 3 && k8Var.v() == 3) {
                return true;
            }
        }
        return false;
    }

    public final void E(String str) {
        y();
        x();
        w8.z.e(str);
        q.e eVar = this.E;
        if (eVar.get(str) == null) {
            m mVar = this.f35702b.f35878c;
            z3.T(mVar);
            k9.e eVarH0 = mVar.H0(str);
            q.e eVar2 = this.K;
            q.e eVar3 = this.J;
            q.e eVar4 = this.I;
            q.e eVar5 = this.f35429d;
            if (eVarH0 != null) {
                r8 r8Var = (r8) H(str, (byte[]) eVarH0.f25506b).k();
                F(str, r8Var);
                eVar5.put(str, J((s8) r8Var.f()));
                eVar.put(str, (s8) r8Var.f());
                G(str, (s8) r8Var.f());
                eVar4.put(str, ((s8) r8Var.f17106b).E());
                eVar3.put(str, (String) eVarH0.f25507c);
                eVar2.put(str, (String) eVarH0.f25508d);
                return;
            }
            eVar5.put(str, null);
            this.f35431f.put(str, null);
            this.f35430e.put(str, null);
            this.C.put(str, null);
            this.D.put(str, null);
            eVar.put(str, null);
            eVar4.put(str, null);
            eVar3.put(str, null);
            eVar2.put(str, null);
            this.F.put(str, null);
        }
    }

    public final void F(String str, r8 r8Var) {
        ArrayList arrayList;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        q.e eVar = new q.e(0);
        q.e eVar2 = new q.e(0);
        q.e eVar3 = new q.e(0);
        Iterator it = Collections.unmodifiableList(((s8) r8Var.f17106b).D()).iterator();
        while (it.hasNext()) {
            hashSet.add(((o8) it.next()).t());
        }
        j1 j1Var = (j1) this.f20791a;
        g gVar = j1Var.f35597d;
        t0 t0Var = j1Var.f35599f;
        d0 d0Var = e0.V0;
        if (gVar.K(null, d0Var)) {
            arrayList2.addAll(Collections.unmodifiableList(((s8) r8Var.f17106b).J()));
        }
        while (i4 < ((s8) r8Var.f17106b).y()) {
            p8 p8Var = (p8) ((s8) r8Var.f17106b).z(i4).k();
            if (p8Var.i().isEmpty()) {
                j1.l(t0Var);
                t0Var.E.e("EventConfig contained null event name");
                arrayList = arrayList2;
            } else {
                String strI = p8Var.i();
                arrayList = arrayList2;
                String strG = w1.g(p8Var.i(), w1.f35790a, w1.f35795f);
                if (!TextUtils.isEmpty(strG)) {
                    p8Var.c();
                    ((q8) p8Var.f17106b).A(strG);
                    r8Var.c();
                    ((s8) r8Var.f17106b).M(i4, (q8) p8Var.f());
                }
                if (((q8) p8Var.f17106b).u() && ((q8) p8Var.f17106b).v()) {
                    eVar.put(strI, Boolean.TRUE);
                }
                if (((q8) p8Var.f17106b).w() && ((q8) p8Var.f17106b).x()) {
                    eVar2.put(p8Var.i(), Boolean.TRUE);
                }
                if (((q8) p8Var.f17106b).y()) {
                    if (((q8) p8Var.f17106b).z() < 2 || ((q8) p8Var.f17106b).z() > 65535) {
                        j1.l(t0Var);
                        t0Var.E.g("Invalid sampling rate. Event name, sample rate", p8Var.i(), Integer.valueOf(((q8) p8Var.f17106b).z()));
                    } else {
                        eVar3.put(p8Var.i(), Integer.valueOf(((q8) p8Var.f17106b).z()));
                    }
                }
            }
            i4++;
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = arrayList2;
        this.f35430e.put(str, hashSet);
        if (j1Var.f35597d.K(null, d0Var)) {
            this.D.put(str, arrayList3);
        }
        this.f35431f.put(str, eVar);
        this.C.put(str, eVar2);
        this.F.put(str, eVar3);
    }

    public final void G(String str, s8 s8Var) {
        j1 j1Var = (j1) this.f20791a;
        int iC = s8Var.C();
        b5.h hVar = this.G;
        if (iC == 0) {
            hVar.e(str);
            return;
        }
        t0 t0Var = j1Var.f35599f;
        j1.l(t0Var);
        t0Var.J.f(Integer.valueOf(s8Var.C()), "EES programs found");
        ia iaVar = (ia) s8Var.B().get(0);
        try {
            n6 n6Var = new n6();
            w7 w7Var = n6Var.f17478a;
            ((HashMap) ((m6) w7Var.f17754e).f17458b).put("internal.remoteConfig", new c1(this, str, 2));
            ((HashMap) ((m6) w7Var.f17754e).f17458b).put("internal.appMetadata", new c1(this, str, 0));
            ((HashMap) ((m6) w7Var.f17754e).f17458b).put("internal.logger", new h8.n(this, 2));
            n6Var.b(iaVar);
            hVar.d(str, n6Var);
            j1.l(t0Var);
            xs xsVar = t0Var.J;
            xsVar.g("EES program loaded for appId, activities", str, Integer.valueOf(iaVar.u().u()));
            for (ha haVar : iaVar.u().t()) {
                j1.l(t0Var);
                xsVar.f(haVar.t(), "EES program activity");
            }
        } catch (b7 unused) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.f35750f.f(str, "Failed to load EES program. appId");
        }
    }

    public final s8 H(String str, byte[] bArr) {
        j1 j1Var = (j1) this.f20791a;
        if (bArr == null) {
            return s8.L();
        }
        try {
            s8 s8Var = (s8) ((r8) b4.k0(s8.K(), bArr)).f();
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.J.g("Parsed config. version, gmp_app_id", s8Var.t() ? Long.valueOf(s8Var.u()) : null, s8Var.v() ? s8Var.w() : null);
            return s8Var;
        } catch (com.google.android.gms.internal.measurement.r1 e10) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.E.g("Unable to merge remote config. appId", t0.G(str), e10);
            return s8.L();
        } catch (RuntimeException e11) {
            t0 t0Var3 = j1Var.f35599f;
            j1.l(t0Var3);
            t0Var3.E.g("Unable to merge remote config. appId", t0.G(str), e11);
            return s8.L();
        }
    }

    @Override // x9.f
    public final String I(String str, String str2) {
        x();
        E(str);
        Map map = (Map) this.f35429d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    public final s8 L(String str) {
        y();
        x();
        w8.z.e(str);
        E(str);
        return (s8) this.E.get(str);
    }

    public final String M(String str) {
        x();
        E(str);
        return (String) this.I.get(str);
    }

    public final void N(String str, String str2, String str3, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        r8 r8Var;
        byte[] bArrA;
        int i4;
        int i10;
        boolean z2;
        y();
        x();
        w8.z.e(str);
        r8 r8Var2 = (r8) H(str, bArr).k();
        F(str, r8Var2);
        G(str, (s8) r8Var2.f());
        s8 s8Var = (s8) r8Var2.f();
        q.e eVar = this.E;
        eVar.put(str, s8Var);
        this.I.put(str, ((s8) r8Var2.f17106b).E());
        this.J.put(str, str2);
        this.K.put(str, str3);
        this.f35429d.put(str, J((s8) r8Var2.f()));
        z3 z3Var = this.f35702b;
        m mVar = z3Var.f35878c;
        z3.T(mVar);
        ArrayList arrayList = new ArrayList(Collections.unmodifiableList(((s8) r8Var2.f17106b).A()));
        j1 j1Var = (j1) mVar.f20791a;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            z7 z7Var = (z7) ((a8) arrayList.get(i11)).k();
            q.e eVar2 = eVar;
            if (((a8) z7Var.f17106b).z() != 0) {
                int i12 = 0;
                while (i12 < ((a8) z7Var.f17106b).z()) {
                    b8 b8Var = (b8) ((a8) z7Var.f17106b).A(i12).k();
                    b8 b8Var2 = (b8) b8Var.clone();
                    z3 z3Var2 = z3Var;
                    r8 r8Var3 = r8Var2;
                    String strG = w1.g(((c8) b8Var.f17106b).v(), w1.f35790a, w1.f35795f);
                    if (strG != null) {
                        b8Var2.c();
                        ((c8) b8Var2.f17106b).G(strG);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int i13 = 0;
                    while (i13 < ((c8) b8Var.f17106b).x()) {
                        e8 e8VarY = ((c8) b8Var.f17106b).y(i13);
                        boolean z8 = z2;
                        b8 b8Var3 = b8Var;
                        String strG2 = w1.g(e8VarY.A(), w1.f35797h, w1.f35798i);
                        if (strG2 != null) {
                            d8 d8Var = (d8) e8VarY.k();
                            d8Var.c();
                            ((e8) d8Var.f17106b).C(strG2);
                            e8 e8Var = (e8) d8Var.f();
                            b8Var2.c();
                            ((c8) b8Var2.f17106b).H(i13, e8Var);
                            z2 = true;
                        } else {
                            z2 = z8;
                        }
                        i13++;
                        b8Var = b8Var3;
                    }
                    if (z2) {
                        z7Var.c();
                        ((a8) z7Var.f17106b).C(i12, (c8) b8Var2.f());
                        arrayList.set(i11, (a8) z7Var.f());
                    }
                    i12++;
                    z3Var = z3Var2;
                    r8Var2 = r8Var3;
                }
            }
            r8 r8Var4 = r8Var2;
            z3 z3Var3 = z3Var;
            if (((a8) z7Var.f17106b).w() != 0) {
                for (int i14 = 0; i14 < ((a8) z7Var.f17106b).w(); i14++) {
                    i8 i8VarX = ((a8) z7Var.f17106b).x(i14);
                    String strG3 = w1.g(i8VarX.v(), w1.f35800l, w1.f35801m);
                    if (strG3 != null) {
                        h8 h8Var = (h8) i8VarX.k();
                        h8Var.c();
                        ((i8) h8Var.f17106b).C(strG3);
                        z7Var.c();
                        ((a8) z7Var.f17106b).B(i14, (i8) h8Var.f());
                        arrayList.set(i11, (a8) z7Var.f());
                    }
                }
            }
            i11++;
            eVar = eVar2;
            z3Var = z3Var3;
            r8Var2 = r8Var4;
        }
        r8 r8Var5 = r8Var2;
        q.e eVar3 = eVar;
        z3 z3Var4 = z3Var;
        mVar.y();
        mVar.x();
        w8.z.e(str);
        SQLiteDatabase sQLiteDatabaseQ0 = mVar.q0();
        sQLiteDatabaseQ0.beginTransaction();
        try {
            mVar.y();
            mVar.x();
            w8.z.e(str);
            SQLiteDatabase sQLiteDatabaseQ1 = mVar.q0();
            sQLiteDatabaseQ1.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseQ1.delete("event_filters", "app_id=?", new String[]{str});
            int size = arrayList.size();
            int i15 = 0;
            while (i15 < size) {
                try {
                    int i16 = i15 + 1;
                    a8 a8Var = (a8) arrayList.get(i15);
                    mVar.y();
                    mVar.x();
                    w8.z.e(str);
                    w8.z.h(a8Var);
                    if (a8Var.t()) {
                        int iU = a8Var.u();
                        Iterator it = a8Var.y().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                Iterator it2 = a8Var.v().iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        Iterator it3 = a8Var.y().iterator();
                                        while (true) {
                                            boolean zHasNext = it3.hasNext();
                                            Iterator it4 = it3;
                                            String str4 = "filter_id";
                                            sQLiteDatabase = sQLiteDatabaseQ0;
                                            i4 = size;
                                            String str5 = "app_id";
                                            if (!zHasNext) {
                                                i10 = i16;
                                                Iterator it5 = a8Var.v().iterator();
                                                while (it5.hasNext()) {
                                                    i8 i8Var = (i8) it5.next();
                                                    mVar.y();
                                                    mVar.x();
                                                    w8.z.e(str);
                                                    w8.z.h(i8Var);
                                                    if (i8Var.v().isEmpty()) {
                                                        t0 t0Var = j1Var.f35599f;
                                                        j1.l(t0Var);
                                                        t0Var.E.h("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", t0.G(str), Integer.valueOf(iU), String.valueOf(i8Var.t() ? Integer.valueOf(i8Var.u()) : null));
                                                    } else {
                                                        byte[] bArrA2 = i8Var.a();
                                                        Iterator it6 = it5;
                                                        ContentValues contentValues = new ContentValues();
                                                        contentValues.put(str5, str);
                                                        String str6 = str5;
                                                        contentValues.put("audience_id", Integer.valueOf(iU));
                                                        contentValues.put(str4, i8Var.t() ? Integer.valueOf(i8Var.u()) : null);
                                                        String str7 = str4;
                                                        contentValues.put("property_name", i8Var.v());
                                                        contentValues.put("session_scoped", i8Var.z() ? Boolean.valueOf(i8Var.A()) : null);
                                                        contentValues.put("data", bArrA2);
                                                        try {
                                                            if (mVar.q0().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                                t0 t0Var2 = j1Var.f35599f;
                                                                j1.l(t0Var2);
                                                                t0Var2.f35750f.f(t0.G(str), "Failed to insert property filter (got -1). appId");
                                                            } else {
                                                                it5 = it6;
                                                                str5 = str6;
                                                                str4 = str7;
                                                            }
                                                        } catch (SQLiteException e10) {
                                                            t0 t0Var3 = j1Var.f35599f;
                                                            j1.l(t0Var3);
                                                            t0Var3.f35750f.g("Error storing property filter. appId", t0.G(str), e10);
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                            try {
                                                c8 c8Var = (c8) it4.next();
                                                mVar.y();
                                                mVar.x();
                                                w8.z.e(str);
                                                w8.z.h(c8Var);
                                                if (c8Var.v().isEmpty()) {
                                                    t0 t0Var4 = j1Var.f35599f;
                                                    j1.l(t0Var4);
                                                    t0Var4.E.h("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", t0.G(str), Integer.valueOf(iU), String.valueOf(c8Var.t() ? Integer.valueOf(c8Var.u()) : null));
                                                    i10 = i16;
                                                } else {
                                                    a8 a8Var2 = a8Var;
                                                    byte[] bArrA3 = c8Var.a();
                                                    i10 = i16;
                                                    ContentValues contentValues2 = new ContentValues();
                                                    contentValues2.put("app_id", str);
                                                    contentValues2.put("audience_id", Integer.valueOf(iU));
                                                    contentValues2.put("filter_id", c8Var.t() ? Integer.valueOf(c8Var.u()) : null);
                                                    contentValues2.put("event_name", c8Var.v());
                                                    contentValues2.put("session_scoped", c8Var.D() ? Boolean.valueOf(c8Var.E()) : null);
                                                    contentValues2.put("data", bArrA3);
                                                    try {
                                                        if (mVar.q0().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                            t0 t0Var5 = j1Var.f35599f;
                                                            j1.l(t0Var5);
                                                            t0Var5.f35750f.f(t0.G(str), "Failed to insert event filter (got -1). appId");
                                                        }
                                                        it3 = it4;
                                                        sQLiteDatabaseQ0 = sQLiteDatabase;
                                                        size = i4;
                                                        a8Var = a8Var2;
                                                        i16 = i10;
                                                    } catch (SQLiteException e11) {
                                                        t0 t0Var6 = j1Var.f35599f;
                                                        j1.l(t0Var6);
                                                        t0Var6.f35750f.g("Error storing event filter. appId", t0.G(str), e11);
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                sQLiteDatabase.endTransaction();
                                                throw th;
                                            }
                                            mVar.y();
                                            mVar.x();
                                            w8.z.e(str);
                                            SQLiteDatabase sQLiteDatabaseQ2 = mVar.q0();
                                            sQLiteDatabaseQ2.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iU)});
                                            sQLiteDatabaseQ2.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iU)});
                                            break;
                                        }
                                        sQLiteDatabaseQ0 = sQLiteDatabase;
                                        size = i4;
                                        i15 = i10;
                                        break;
                                    }
                                    if (!((i8) it2.next()).t()) {
                                        t0 t0Var7 = j1Var.f35599f;
                                        j1.l(t0Var7);
                                        t0Var7.E.g("Property filter with no ID. Audience definition ignored. appId, audienceId", t0.G(str), Integer.valueOf(iU));
                                    }
                                }
                            } else if (!((c8) it.next()).t()) {
                                t0 t0Var8 = j1Var.f35599f;
                                j1.l(t0Var8);
                                t0Var8.E.g("Event filter with no ID. Audience definition ignored. appId, audienceId", t0.G(str), Integer.valueOf(iU));
                            }
                        }
                    } else {
                        t0 t0Var9 = j1Var.f35599f;
                        j1.l(t0Var9);
                        t0Var9.E.f(t0.G(str), "Audience with no ID. appId");
                    }
                    i15 = i16;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabase = sQLiteDatabaseQ0;
                    sQLiteDatabase.endTransaction();
                    throw th;
                }
            }
            sQLiteDatabase = sQLiteDatabaseQ0;
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i17 = 0;
            while (i17 < size2) {
                Object obj = arrayList.get(i17);
                i17++;
                a8 a8Var3 = (a8) obj;
                arrayList2.add(a8Var3.t() ? Integer.valueOf(a8Var3.u()) : null);
            }
            w8.z.e(str);
            mVar.y();
            mVar.x();
            SQLiteDatabase sQLiteDatabaseQ3 = mVar.q0();
            try {
                long jV = mVar.V("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(AbilitySource.FREE, j1Var.f35597d.H(str, e0.U)));
                if (jV > iMax) {
                    ArrayList arrayList3 = new ArrayList();
                    int i18 = 0;
                    while (true) {
                        if (i18 >= arrayList2.size()) {
                            String strJoin = TextUtils.join(",", arrayList3);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(strJoin).length() + 2);
                            sb2.append("(");
                            sb2.append(strJoin);
                            sb2.append(")");
                            String string = sb2.toString();
                            StringBuilder sb3 = new StringBuilder(string.length() + 140);
                            sb3.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb3.append(string);
                            sb3.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseQ3.delete("audience_filter_values", sb3.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList2.get(i18);
                        if (num == null) {
                            break;
                        }
                        arrayList3.add(Integer.toString(num.intValue()));
                        i18++;
                    }
                }
            } catch (SQLiteException e12) {
                t0 t0Var10 = j1Var.f35599f;
                j1.l(t0Var10);
                t0Var10.f35750f.g("Database error querying filters. appId", t0.G(str), e12);
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            try {
                r8Var5.c();
                r8Var = r8Var5;
                try {
                    ((s8) r8Var.f17106b).N();
                    bArrA = ((s8) r8Var.f()).a();
                } catch (RuntimeException e13) {
                    e = e13;
                    t0 t0Var11 = ((j1) this.f20791a).f35599f;
                    j1.l(t0Var11);
                    t0Var11.E.g("Unable to serialize reduced-size config. Storing full config instead. appId", t0.G(str), e);
                    bArrA = bArr;
                }
            } catch (RuntimeException e14) {
                e = e14;
                r8Var = r8Var5;
            }
            m mVar2 = z3Var4.f35878c;
            z3.T(mVar2);
            j1 j1Var2 = (j1) mVar2.f20791a;
            w8.z.e(str);
            mVar2.x();
            mVar2.y();
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("remote_config", bArrA);
            contentValues3.put("config_last_modified_time", str2);
            contentValues3.put("e_tag", str3);
            try {
                if (mVar2.q0().update("apps", contentValues3, "app_id = ?", new String[]{str}) == 0) {
                    t0 t0Var12 = j1Var2.f35599f;
                    j1.l(t0Var12);
                    t0Var12.f35750f.f(t0.G(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e15) {
                t0 t0Var13 = j1Var2.f35599f;
                j1.l(t0Var13);
                t0Var13.f35750f.g("Error storing remote config. appId", t0.G(str), e15);
            }
            r8Var.c();
            ((s8) r8Var.f17106b).O();
            eVar3.put(str, (s8) r8Var.f());
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabase = sQLiteDatabaseQ0;
        }
    }

    public final boolean O(String str, String str2) {
        Boolean bool;
        x();
        E(str);
        if (UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(I(str, "measurement.upload.blacklist_internal")) && e4.c0(str2)) {
            return true;
        }
        if (UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(I(str, "measurement.upload.blacklist_public")) && e4.y0(str2)) {
            return true;
        }
        Map map = (Map) this.f35431f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean P(String str, String str2) {
        Boolean bool;
        x();
        E(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.C.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final List Q(String str) {
        x();
        E(str);
        return (List) this.D.get(str);
    }

    public final int R(String str, String str2) {
        Integer num;
        x();
        E(str);
        Map map = (Map) this.F.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final boolean S(String str) {
        x();
        E(str);
        q.e eVar = this.f35430e;
        if (eVar.get(str) != null) {
            return ((Set) eVar.get(str)).contains("os_version") || ((Set) eVar.get(str)).contains("device_info");
        }
        return false;
    }

    public final boolean T(String str) {
        x();
        E(str);
        q.e eVar = this.f35430e;
        return eVar.get(str) != null && ((Set) eVar.get(str)).contains("app_instance_id");
    }

    public final boolean U(String str, u1 u1Var) {
        x();
        E(str);
        n8 n8VarV = V(str);
        if (n8VarV == null) {
            return false;
        }
        for (k8 k8Var : n8VarV.t()) {
            if (u1Var == K(k8Var.t())) {
                return k8Var.u() == 2;
            }
        }
        return false;
    }

    public final n8 V(String str) {
        x();
        E(str);
        s8 s8VarL = L(str);
        if (s8VarL == null || !s8VarL.F()) {
            return null;
        }
        return s8VarL.G();
    }

    @Override // x9.u3
    public final void A() {
    }
}
