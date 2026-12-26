package z7;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.CookieManager;
import androidx.room.n0;
import androidx.room.p0;
import cf.n5;
import cf.th;
import cf.vk;
import cf.wk;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.rq0;
import com.google.android.gms.internal.ads.xe0;
import com.google.android.gms.internal.ads.yl;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.services.UnityAdsConstants;
import d1.o0;
import h1.i0;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;
import v7.b3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f36993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f36994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f36995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f36996d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [wf.t] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean a(ArrayList arrayList) {
        ?? arrayList2;
        long j;
        if (arrayList.size() >= 2) {
            if (arrayList.size() == 0 || arrayList.size() == 1) {
                arrayList2 = wf.t.f35060a;
            } else {
                arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int iB = th.B(arrayList);
                int i4 = 0;
                while (i4 < iB) {
                    i4++;
                    Object obj2 = arrayList.get(i4);
                    y1.n nVar = (y1.n) obj2;
                    y1.n nVar2 = (y1.n) obj;
                    arrayList2.add(new c1.c(d9.a.a(Math.abs(c1.c.d(nVar2.e().b()) - c1.c.d(nVar.e().b())), Math.abs(c1.c.e(nVar2.e().b()) - c1.c.e(nVar.e().b())))));
                    obj = obj2;
                }
            }
            if (arrayList2.size() == 1) {
                j = ((c1.c) wf.m.k0(arrayList2)).f2940a;
            } else {
                if (arrayList2.isEmpty()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object objK0 = wf.m.k0(arrayList2);
                int iB2 = th.B(arrayList2);
                if (1 <= iB2) {
                    int i10 = 1;
                    while (true) {
                        objK0 = new c1.c(c1.c.g(((c1.c) objK0).f2940a, ((c1.c) arrayList2.get(i10)).f2940a));
                        if (i10 == iB2) {
                            break;
                        }
                        i10++;
                    }
                }
                j = ((c1.c) objK0).f2940a;
            }
            if (c1.c.e(j) >= c1.c.d(j)) {
                return false;
            }
        }
        return true;
    }

    public static final void b(int i4, int i10) {
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
    }

    public static final void c(int i4, int i10) {
        if (i4 < 0 || i4 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
    }

    public static final void d(int i4, int i10, int i11) {
        if (i4 >= 0 && i10 <= i11) {
            if (i4 > i10) {
                throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("fromIndex: ", i4, i10, " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i4 + ", toIndex: " + i10 + ", size: " + i11);
    }

    public static final androidx.room.d0 e(Context context, Class cls, String str) {
        kotlin.jvm.internal.m.f(context, "context");
        if (sg.k.s0(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (str.equals(":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new androidx.room.d0(context, cls, str);
    }

    public static final float f(Layout layout, int i4, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i4);
        b2.w wVar = b2.y.f1909a;
        if (layout.getEllipsisCount(i4) <= 0 || layout.getParagraphDirection(i4) != 1 || lineLeft >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i4) + layout.getLineStart(i4)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i4);
        if ((paragraphAlignment == null ? -1 : d2.d.f19363a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float g(Layout layout, int i4, Paint paint) {
        float width;
        float width2;
        b2.w wVar = b2.y.f1909a;
        if (layout.getEllipsisCount(i4) <= 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (layout.getParagraphDirection(i4) != -1 || layout.getWidth() >= layout.getLineRight(i4)) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i4) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i4) + layout.getLineStart(i4)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i4);
        if ((paragraphAlignment != null ? d2.d.f19363a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i4);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i4);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static final h1.f h() {
        h1.f fVar = f36995c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        o0 o0Var = new o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(18.0f, 8.0f);
        gVar.g(-1.0f);
        gVar.h(17.0f, 6.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        gVar.k(7.0f, 3.24f, 7.0f, 6.0f);
        gVar.o(2.0f);
        gVar.h(6.0f, 8.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 0.9f, -2.0f, 2.0f);
        gVar.o(10.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVar.g(12.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.h(20.0f, 10.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVar.c();
        gVar.j(12.0f, 17.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, -0.9f, -2.0f, -2.0f);
        gVar.l(0.9f, -2.0f, 2.0f, -2.0f);
        gVar.l(2.0f, 0.9f, 2.0f, 2.0f);
        gVar.l(-0.9f, 2.0f, -2.0f, 2.0f);
        gVar.c();
        gVar.j(15.1f, 8.0f);
        gVar.h(8.9f, 8.0f);
        gVar.h(8.9f, 6.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f);
        gVar.e(1.71f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.1f, 1.39f, 3.1f, 3.1f);
        gVar.o(2.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f36995c = fVarB;
        return fVarB;
    }

    public static final int i(int i4, int i10, int i11) {
        if (i11 > 0) {
            if (i4 < i10) {
                int i12 = i10 % i11;
                if (i12 < 0) {
                    i12 += i11;
                }
                int i13 = i4 % i11;
                if (i13 < 0) {
                    i13 += i11;
                }
                int i14 = (i12 - i13) % i11;
                if (i14 < 0) {
                    i14 += i11;
                }
                return i10 - i14;
            }
        } else {
            if (i11 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i4 > i10) {
                int i15 = -i11;
                int i16 = i4 % i15;
                if (i16 < 0) {
                    i16 += i15;
                }
                int i17 = i10 % i15;
                if (i17 < 0) {
                    i17 += i15;
                }
                int i18 = (i16 - i17) % i15;
                if (i18 < 0) {
                    i18 += i15;
                }
                return i18 + i10;
            }
        }
        return i10;
    }

    public static int j(Set set) {
        Iterator it = set.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i4 = ~(~(i4 + (next != null ? next.hashCode() : 0)));
        }
        return i4;
    }

    public static final x0.o k(x0.o oVar) {
        return x0.a.b(oVar, new x.d0(3, 11));
    }

    public static boolean l(String str) {
        q5.b bVar = q5.n.f30341a;
        Set<q5.d> setUnmodifiableSet = Collections.unmodifiableSet(q5.c.f30326c);
        HashSet hashSet = new HashSet();
        for (q5.d dVar : setUnmodifiableSet) {
            if (((q5.c) dVar).f30327a.equals(str)) {
                hashSet.add(dVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            q5.c cVar = (q5.c) ((q5.d) it.next());
            if (cVar.a() || cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public static cf.b0 m(Context context) {
        Object objI;
        kotlin.jvm.internal.m.f(context, "context");
        try {
            InputStream inputStreamOpen = context.getAssets().open("plugin-compatibility/catalog-preflight.json");
            kotlin.jvm.internal.m.e(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, sg.a.f32172a), 8192);
            try {
                objI = new JSONObject(p0.n(bufferedReader));
                bufferedReader.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            objI = n5.i(th4);
        }
        if (vf.i.b(objI) != null) {
            objI = new JSONObject();
        }
        return new cf.b0((JSONObject) objI);
    }

    public static HashSet n(int i4) {
        int i10;
        if (i4 < 3) {
            ea.z.d(i4, "expectedSize");
            i10 = i4 + 1;
        } else {
            i10 = i4 < 1073741824 ? (int) ((i4 / 0.75f) + 1.0f) : Integer.MAX_VALUE;
        }
        return new HashSet(i10);
    }

    public static void o(xe.g parent, wk wkVar) {
        kotlin.jvm.internal.m.f(parent, "parent");
        vk vkVar = wkVar.f5225c;
        if (vkVar == null) {
            throw new IllegalStateException("This backup has no recorded server version. Automatic restore is unavailable.");
        }
        if (parent.f35958e != xe.k.f35995a || parent.E != null || !kotlin.jvm.internal.m.a(parent.f35978z, "READY")) {
            throw new IllegalStateException("Restore requires a ready managed Paper server.");
        }
        if (kotlin.jvm.internal.m.a(vkVar.f5123a, parent.f35954a) && kotlin.jvm.internal.m.a(vkVar.f5124b, parent.f35973u)) {
            int i4 = vkVar.f5125c;
            Integer num = parent.A;
            if (num != null && i4 == num.intValue()) {
                int i10 = vkVar.f5126d;
                Integer num2 = parent.C;
                if (i10 <= (num2 != null ? num2.intValue() : i10) && sg.r.R(vkVar.f5127e, parent.B)) {
                    return;
                }
            }
        }
        throw new IllegalStateException("The original Paper version has changed. Automatic restore is unavailable.");
    }

    public static final x0.o p(x0.o oVar) {
        return x0.a.b(oVar, new x.d0(3, 14));
    }

    public static String r(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unspecified";
        }
        switch (str.hashCode()) {
            case 1743582862:
                return str.equals("requester_type_0") ? "0" : str;
            case 1743582863:
                return str.equals("requester_type_1") ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : str;
            case 1743582864:
                return str.equals("requester_type_2") ? CommonGetHeaderBiddingToken.HB_TOKEN_VERSION : str;
            case 1743582865:
                return str.equals("requester_type_3") ? "3" : str;
            case 1743582866:
                return str.equals("requester_type_4") ? "4" : str;
            case 1743582867:
                return str.equals("requester_type_5") ? "5" : str;
            case 1743582868:
                return str.equals("requester_type_6") ? "6" : str;
            case 1743582869:
                return str.equals("requester_type_7") ? "7" : str;
            case 1743582870:
                return str.equals("requester_type_8") ? "8" : str;
            default:
                return str;
        }
    }

    public static String s(b3 b3Var) {
        Bundle bundle;
        return (b3Var == null || (bundle = b3Var.f34026c) == null) ? "unspecified" : bundle.getString("query_info_type");
    }

    public static int t(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle2 != null) {
            bundle = bundle2;
        }
        String string = bundle.getString("query_info_type");
        if (TextUtils.isEmpty(string)) {
            return 2;
        }
        switch (string.hashCode()) {
            case 1743582862:
                return string.equals("requester_type_0") ? 1 : 2;
            case 1743582863:
                return string.equals("requester_type_1") ? 3 : 2;
            case 1743582864:
                return string.equals("requester_type_2") ? 4 : 2;
            case 1743582865:
                return string.equals("requester_type_3") ? 5 : 2;
            case 1743582866:
                return string.equals("requester_type_4") ? 6 : 2;
            case 1743582867:
                return string.equals("requester_type_5") ? 7 : 2;
            case 1743582868:
                return string.equals("requester_type_6") ? 8 : 2;
            case 1743582869:
                return string.equals("requester_type_7") ? 9 : 2;
            case 1743582870:
                return string.equals("requester_type_8") ? 10 : 2;
            default:
                return 2;
        }
    }

    public static void u(xe0 xe0Var, String str, Pair... pairArr) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15002g8)).booleanValue()) {
            ky.f9963a.execute(new n0(11, xe0Var, str, pairArr));
        }
    }

    public static int v(rq0 rq0Var) {
        if (rq0Var.f12504s) {
            return 2;
        }
        b3 b3Var = rq0Var.f12490d;
        v7.o0 o0Var = b3Var.O;
        String str = b3Var.T;
        if (o0Var == null && str == null) {
            return 1;
        }
        if (o0Var == null || str == null) {
            return o0Var != null ? 3 : 4;
        }
        return 5;
    }

    public final CookieManager q() {
        u7.k kVar = u7.k.C;
        d0 d0Var = kVar.f33309c;
        int iMyUid = Process.myUid();
        if (iMyUid != 0 && iMyUid != 1000) {
            try {
                return CookieManager.getInstance();
            } catch (Throwable th2) {
                int i4 = z.f37050b;
                a8.m.d("Failed to obtain CookieManager.", th2);
                kVar.f33314h.e("ApiLevelUtil.getCookieManager", th2);
            }
        }
        return null;
    }

    public int x(AudioManager audioManager) {
        return 0;
    }

    public int y(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
    }

    public void w(Activity activity) {
    }
}
