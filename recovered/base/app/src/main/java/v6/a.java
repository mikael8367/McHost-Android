package v6;

import af.l;
import af.w0;
import android.content.Context;
import android.text.InputFilter;
import androidx.lifecycle.j;
import androidx.lifecycle.z0;
import androidx.room.x;
import cf.a5;
import cf.d;
import cf.ke;
import cf.le;
import cf.n5;
import cf.sc;
import cf.th;
import cf.w2;
import cf.xd;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.zzcy;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.f4;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import d0.i;
import d0.m0;
import d1.o0;
import f0.a0;
import h1.e;
import h1.f;
import h1.i0;
import h1.n;
import h1.v;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.m;
import l0.h1;
import l0.i1;
import l0.o;
import l0.p;
import m4.b;
import r4.k;
import s.f0;
import s5.r;
import t1.n0;
import u0.c;
import vf.g;
import vf.h;
import wf.t;
import wf.u;
import x.k0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static f f34015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static f f34016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f f34017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static f f34018d;

    public static final void a(k kVar, c cVar, t0.a aVar, o oVar, int i4) throws Throwable {
        oVar.X(-1579360880);
        p.c(new h1[]{b.f28130a.a(kVar), n0.f32619d.a(kVar), n0.f32620e.a(kVar)}, t0.f.b(oVar, -52928304, new a0(cVar, aVar, i4, 12)), oVar, 56);
        i1 i1VarW = oVar.w();
        if (i1VarW == null) {
            return;
        }
        i1VarW.f26296d = new m0(kVar, cVar, aVar, i4, 6);
    }

    public static final void b(c cVar, t0.a aVar, o oVar, int i4) throws Throwable {
        oVar.X(1211832233);
        oVar.W(1729797275);
        androidx.lifecycle.h1 h1VarA = b.a(oVar);
        if (h1VarA == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        z0 z0VarA = a5.A(s4.a.class, h1VarA, null, null, h1VarA instanceof j ? ((j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar);
        oVar.s(false);
        s4.a aVar2 = (s4.a) z0VarA;
        aVar2.f31938b = new WeakReference(cVar);
        cVar.e(aVar2.f31937a, aVar, oVar, (i4 & 112) | 520);
        i1 i1VarW = oVar.w();
        if (i1VarW == null) {
            return;
        }
        i1VarW.f26296d = new i(cVar, i4, 5, aVar);
    }

    public static ArrayList c(le leVar) {
        dg.b bVar = xd.f5287e;
        ArrayList arrayList = new ArrayList();
        bVar.getClass();
        kotlin.jvm.internal.b bVar2 = new kotlin.jvm.internal.b(bVar, 3);
        while (bVar2.hasNext()) {
            Object next = bVar2.next();
            if (((xd) next).a(leVar)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static g d(w2 file) throws sc {
        m.f(file, "file");
        Map map = file.f5148g;
        int i4 = map.containsKey(1) ? 1 : 2;
        String str = (String) map.get(Integer.valueOf(i4));
        if (str != null) {
            if (x8.b.f(i4 == 1 ? "[a-fA-F0-9]{40}" : "[a-fA-F0-9]{32}", "compile(...)", str)) {
                return new g(i4 == 1 ? AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1 : "MD5", str);
            }
        }
        throw new sc("MISSING_HASH", r.i(), u.f35061a);
    }

    public static final void e(Closeable closeable, Throwable th2) {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                a5.f(th2, th3);
            }
        }
    }

    public static final Object f(x xVar, String str, cg.c cVar) {
        Object objD = xVar.d(str, new l(11), cVar);
        return objD == bg.a.f2840a ? objD : vf.r.f34459a;
    }

    public static final f g() {
        f fVar = f34015a;
        if (fVar != null) {
            return fVar;
        }
        e eVar = new e("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        o0 o0Var = new o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(7.0f, 10.0f));
        arrayList.add(new v(5.0f, 5.0f));
        arrayList.add(new v(5.0f, -5.0f));
        f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f34015a = fVarF;
        return fVarF;
    }

    public static final f h() {
        f fVar = f34016b;
        if (fVar != null) {
            return fVar;
        }
        e eVar = new e("Filled.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        o0 o0Var = new o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(16.59f, 8.59f));
        arrayList.add(new n(12.0f, 13.17f));
        arrayList.add(new n(7.41f, 8.59f));
        arrayList.add(new n(6.0f, 10.0f));
        arrayList.add(new v(6.0f, 6.0f));
        arrayList.add(new v(6.0f, -6.0f));
        f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f34016b = fVarF;
        return fVarF;
    }

    public static final f j() {
        f fVar = f34017c;
        if (fVar != null) {
            return fVar;
        }
        e eVar = new e("Filled.Mail", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        o0 o0Var = new o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.0f, 4.0f);
        gVar.h(4.0f, 4.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
        gVar.h(2.0f, 18.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVar.g(16.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.h(22.0f, 6.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVar.c();
        gVar.j(20.0f, 8.0f);
        gVar.i(-8.0f, 5.0f);
        gVar.i(-8.0f, -5.0f);
        gVar.h(4.0f, 6.0f);
        gVar.i(8.0f, 5.0f);
        gVar.i(8.0f, -5.0f);
        gVar.o(2.0f);
        gVar.c();
        e.a(eVar, gVar.f22978a, o0Var);
        f fVarB = eVar.b();
        f34017c = fVarB;
        return fVarB;
    }

    public static final f k() {
        f fVar = f34018d;
        if (fVar != null) {
            return fVar;
        }
        e eVar = new e("Filled.Schedule", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        long j = d1.u.f19344b;
        o0 o0Var = new o0(j);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(11.99f, 2.0f);
        gVarG.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        gVarG.l(4.47f, 10.0f, 9.99f, 10.0f);
        gVarG.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        gVarG.k(17.52f, 2.0f, 11.99f, 2.0f);
        gVarG.c();
        gVarG.j(12.0f, 20.0f);
        gVarG.e(-4.42f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -8.0f, -3.58f, -8.0f, -8.0f);
        gVarG.l(3.58f, -8.0f, 8.0f, -8.0f);
        gVarG.l(8.0f, 3.58f, 8.0f, 8.0f);
        gVarG.l(-3.58f, 8.0f, -8.0f, 8.0f);
        gVarG.c();
        e.a(eVar, gVarG.f22978a, o0Var);
        o0 o0Var2 = new o0(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(12.5f, 7.0f));
        arrayList.add(new h1.m(11.0f));
        arrayList.add(new h1.a0(6.0f));
        arrayList.add(new v(5.25f, 3.15f));
        arrayList.add(new v(0.75f, -1.23f));
        arrayList.add(new v(-4.5f, -2.67f));
        f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var2);
        f34018d = fVarF;
        return fVarF;
    }

    public static String l(xd category) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        Object objI7;
        Object objI8;
        Object objI9;
        Object objI10;
        Object objI11;
        m.f(category, "category");
        switch (category.ordinal()) {
            case 0:
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.rz_cat_all);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    String str = (String) (objI instanceof h ? null : objI);
                    if (str != null) {
                        return str;
                    }
                    break;
                }
                return "All";
            case 1:
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.rz_cat_management);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    String str2 = (String) (objI2 instanceof h ? null : objI2);
                    if (str2 != null) {
                        return str2;
                    }
                    break;
                }
                return "Server management";
            case 2:
                Context context3 = qf.c.f30553c;
                if (context3 != null) {
                    try {
                        objI3 = context3.getString(R.string.rz_cat_protection);
                    } catch (Throwable th4) {
                        objI3 = n5.i(th4);
                    }
                    String str3 = (String) (objI3 instanceof h ? null : objI3);
                    if (str3 != null) {
                        return str3;
                    }
                    break;
                }
                return "World protection";
            case 3:
                Context context4 = qf.c.f30553c;
                if (context4 != null) {
                    try {
                        objI4 = context4.getString(R.string.rz_cat_economy);
                    } catch (Throwable th5) {
                        objI4 = n5.i(th5);
                    }
                    String str4 = (String) (objI4 instanceof h ? null : objI4);
                    if (str4 != null) {
                        return str4;
                    }
                    break;
                }
                return "Economy";
            case 4:
                Context context5 = qf.c.f30553c;
                if (context5 != null) {
                    try {
                        objI5 = context5.getString(R.string.rz_cat_social);
                    } catch (Throwable th6) {
                        objI5 = n5.i(th6);
                    }
                    String str5 = (String) (objI5 instanceof h ? null : objI5);
                    if (str5 != null) {
                        return str5;
                    }
                    break;
                }
                return "Chat & community";
            case 5:
                Context context6 = qf.c.f30553c;
                if (context6 != null) {
                    try {
                        objI6 = context6.getString(R.string.rz_cat_fun);
                    } catch (Throwable th7) {
                        objI6 = n5.i(th7);
                    }
                    String str6 = (String) (objI6 instanceof h ? null : objI6);
                    if (str6 != null) {
                        return str6;
                    }
                    break;
                }
                return "Minigames & fun";
            case 6:
                Context context7 = qf.c.f30553c;
                if (context7 != null) {
                    try {
                        objI7 = context7.getString(R.string.rz_cat_mechanics);
                    } catch (Throwable th8) {
                        objI7 = n5.i(th8);
                    }
                    String str7 = (String) (objI7 instanceof h ? null : objI7);
                    if (str7 != null) {
                        return str7;
                    }
                    break;
                }
                return "Game mechanics";
            case 7:
                Context context8 = qf.c.f30553c;
                if (context8 != null) {
                    try {
                        objI8 = context8.getString(R.string.rz_cat_travel);
                    } catch (Throwable th9) {
                        objI8 = n5.i(th9);
                    }
                    String str8 = (String) (objI8 instanceof h ? null : objI8);
                    if (str8 != null) {
                        return str8;
                    }
                    break;
                }
                return "Teleport & travel";
            case 8:
                Context context9 = qf.c.f30553c;
                if (context9 != null) {
                    try {
                        objI9 = context9.getString(R.string.rz_cat_world);
                    } catch (Throwable th10) {
                        objI9 = n5.i(th10);
                    }
                    String str9 = (String) (objI9 instanceof h ? null : objI9);
                    if (str9 != null) {
                        return str9;
                    }
                    break;
                }
                return "World & generation";
            case 9:
                Context context10 = qf.c.f30553c;
                if (context10 != null) {
                    try {
                        objI10 = context10.getString(R.string.rz_cat_libraries);
                    } catch (Throwable th11) {
                        objI10 = n5.i(th11);
                    }
                    String str10 = (String) (objI10 instanceof h ? null : objI10);
                    if (str10 != null) {
                        return str10;
                    }
                    break;
                }
                return "Libraries & tools";
            case 10:
                Context context11 = qf.c.f30553c;
                if (context11 != null) {
                    try {
                        objI11 = context11.getString(R.string.rz_cat_optimization);
                    } catch (Throwable th12) {
                        objI11 = n5.i(th12);
                    }
                    String str11 = (String) (objI11 instanceof h ? null : objI11);
                    if (str11 != null) {
                        return str11;
                    }
                    break;
                }
                return "Optimization";
            default:
                throw new bb.m(false);
        }
    }

    public static String m(ke sort) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        m.f(sort, "sort");
        int iOrdinal = sort.ordinal();
        if (iOrdinal == 0) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.rz_relevance);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                String str = (String) (objI instanceof h ? null : objI);
                if (str != null) {
                    return str;
                }
            }
            return "Most relevant";
        }
        if (iOrdinal == 1) {
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI2 = context2.getString(R.string.fl_popular);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                String str2 = (String) (objI2 instanceof h ? null : objI2);
                if (str2 != null) {
                    return str2;
                }
            }
            return "Popularity";
        }
        if (iOrdinal == 2) {
            Context context3 = qf.c.f30553c;
            if (context3 != null) {
                try {
                    objI3 = context3.getString(R.string.fl_downloads);
                } catch (Throwable th4) {
                    objI3 = n5.i(th4);
                }
                String str3 = (String) (objI3 instanceof h ? null : objI3);
                if (str3 != null) {
                    return str3;
                }
            }
            return "Downloads";
        }
        if (iOrdinal == 3) {
            Context context4 = qf.c.f30553c;
            if (context4 != null) {
                try {
                    objI4 = context4.getString(R.string.rz_newest);
                } catch (Throwable th5) {
                    objI4 = n5.i(th5);
                }
                String str4 = (String) (objI4 instanceof h ? null : objI4);
                if (str4 != null) {
                    return str4;
                }
            }
            return "Newest";
        }
        if (iOrdinal != 4) {
            throw new bb.m(false);
        }
        Context context5 = qf.c.f30553c;
        if (context5 != null) {
            try {
                objI5 = context5.getString(R.string.rz_updated);
            } catch (Throwable th6) {
                objI5 = n5.i(th6);
            }
            String str5 = (String) (objI5 instanceof h ? null : objI5);
            if (str5 != null) {
                return str5;
            }
        }
        return "Recently updated";
    }

    public static String n(le source) {
        Object objI;
        Object objI2;
        Object objI3;
        m.f(source, "source");
        int iOrdinal = source.ordinal();
        if (iOrdinal == 0) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.fl_verified);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                String str = (String) (objI instanceof h ? null : objI);
                if (str != null) {
                    return str;
                }
            }
            return "Verified by McHost";
        }
        if (iOrdinal == 1) {
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI2 = context2.getString(R.string.t_6c56e12e29);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                String str2 = (String) (objI2 instanceof h ? null : objI2);
                if (str2 != null) {
                    return str2;
                }
            }
            return "All plugins";
        }
        if (iOrdinal != 2) {
            throw new bb.m(false);
        }
        Context context3 = qf.c.f30553c;
        if (context3 != null) {
            try {
                objI3 = context3.getString(R.string.cf_source);
            } catch (Throwable th4) {
                objI3 = n5.i(th4);
            }
            String str3 = (String) (objI3 instanceof h ? null : objI3);
            if (str3 != null) {
                return str3;
            }
        }
        return "CurseForge";
    }

    public static int o(String query, String str, String str2) {
        m.f(query, "query");
        String string = sg.k.V0(query).toString();
        Locale locale = Locale.ROOT;
        String strC = x8.b.c(locale, "ROOT", string, locale, "toLowerCase(...)");
        if (strC.length() != 0) {
            String lowerCase = str.toLowerCase(locale);
            m.e(lowerCase, "toLowerCase(...)");
            String lowerCase2 = str2.toLowerCase(locale);
            m.e(lowerCase2, "toLowerCase(...)");
            if (lowerCase.equals(strC) || lowerCase2.equals(strC)) {
                return 4;
            }
            if (sg.r.Y(lowerCase, strC, false)) {
                return 3;
            }
            List listG0 = sg.k.G0(lowerCase, new char[]{' ', '-', '_'}, 6);
            if (!listG0.isEmpty()) {
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    if (sg.r.Y((String) it.next(), strC, false)) {
                        return 2;
                    }
                }
            }
            if (sg.k.e0(lowerCase, strC, false) || sg.k.e0(lowerCase2, strC, false)) {
                return 1;
            }
        }
        return 0;
    }

    public static List r(le leVar, String query) {
        m.f(query, "query");
        int iOrdinal = leVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return wf.m.A0(th.F(ke.f4158b, ke.f4159c, ke.f4160d, ke.f4161e), sg.k.s0(query) ? t.f35060a : th.E(ke.f4157a));
        }
        if (iOrdinal == 2) {
            return th.F(ke.f4158b, ke.f4159c, ke.f4160d, ke.f4161e);
        }
        throw new bb.m(false);
    }

    public static String s(le leVar, ke keVar, xd category) {
        m.f(category, "category");
        String strN = n(leVar);
        String strM = m(keVar);
        String strL = l(category);
        if (category == xd.f5285c) {
            strL = null;
        }
        String strS0 = wf.m.s0(wf.l.H(new String[]{strN, strM, strL}), " · ", null, null, null, 62);
        return leVar == le.f4260c ? qf.c.b(new Object[]{strS0}, R.string.cf_subtitle, "%1$s · Data from CurseForge") : strS0;
    }

    public static final k0 t(x2.c cVar) {
        return new k0(cVar.f35314a, cVar.f35315b, cVar.f35316c, cVar.f35317d);
    }

    public static void u(File file, w2 metadata) throws sc {
        Object objI;
        Object objI2;
        u uVar = u.f35061a;
        m.f(file, "file");
        m.f(metadata, "metadata");
        String str = "The download is damaged. Please retry.";
        if (!file.isFile() || file.length() <= 0 || file.length() != metadata.f5147f) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.cf_e_checksum);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                String str2 = (String) (objI instanceof h ? null : objI);
                if (str2 != null) {
                    str = str2;
                }
            }
            throw new sc("INCOMPLETE_DOWNLOAD", str, uVar);
        }
        g gVarD = d(metadata);
        String algorithm = (String) gVarD.f34445a;
        String str3 = (String) gVarD.f34446b;
        m.f(algorithm, "algorithm");
        if (sg.r.R(d.m(file, algorithm, new w0(8)), str3)) {
            d.m(file, "SHA-256", new w0(8));
            return;
        }
        Context context2 = qf.c.f30553c;
        if (context2 != null) {
            try {
                objI2 = context2.getString(R.string.cf_e_checksum);
            } catch (Throwable th3) {
                objI2 = n5.i(th3);
            }
            String str4 = (String) (objI2 instanceof h ? null : objI2);
            if (str4 != null) {
                str = str4;
            }
        }
        throw new sc("CHECKSUM_MISMATCH", str, uVar);
    }

    public static void v(c4 c4Var, BillingResult billingResult, u6.g gVar, int i4, int i10) {
        int i11 = zzcy.zza;
        ((s1.v) gVar).n(zzcy.zzb(c4Var, i4, billingResult, null, f4.BROADCAST_ACTION_UNSPECIFIED), i10);
    }

    public static void w(Object[] objArr, int i4) {
        for (int i10 = 0; i10 < i4; i10++) {
            if (objArr[i10] == null) {
                throw new NullPointerException(f0.m(i10, "at index ", new StringBuilder(String.valueOf(i10).length() + 9)));
            }
        }
    }

    public abstract InputFilter[] i(InputFilter[] inputFilterArr);

    public abstract void p(boolean z2);

    public abstract void q(boolean z2);
}
