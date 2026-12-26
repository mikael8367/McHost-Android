package b7;

import af.x2;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import c7.a0;
import c7.b0;
import c7.c0;
import c7.d0;
import c7.e;
import c7.e0;
import c7.f;
import c7.f0;
import c7.g0;
import c7.h;
import c7.h0;
import c7.i;
import c7.i0;
import c7.j;
import c7.k;
import c7.l;
import c7.m;
import c7.n;
import c7.o;
import c7.p;
import c7.q;
import c7.r;
import c7.s;
import c7.t;
import c7.v;
import c7.w;
import c7.y;
import com.google.android.gms.internal.ads.p20;
import e7.g;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oj.a f2185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f2186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final URL f2188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m7.a f2189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m7.a f2190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2191g;

    public d(Context context, m7.a aVar, m7.a aVar2) {
        wb.d dVar = new wb.d();
        c7.c cVar = c7.c.f2987a;
        dVar.a(w.class, cVar);
        dVar.a(m.class, cVar);
        j jVar = j.f3015a;
        dVar.a(f0.class, jVar);
        dVar.a(t.class, jVar);
        c7.d dVar2 = c7.d.f2989a;
        dVar.a(y.class, dVar2);
        dVar.a(n.class, dVar2);
        c7.b bVar = c7.b.f2975a;
        dVar.a(c7.a.class, bVar);
        dVar.a(l.class, bVar);
        i iVar = i.f3006a;
        dVar.a(e0.class, iVar);
        dVar.a(s.class, iVar);
        e eVar = e.f2992a;
        dVar.a(a0.class, eVar);
        dVar.a(o.class, eVar);
        h hVar = h.f3002a;
        dVar.a(d0.class, hVar);
        dVar.a(r.class, hVar);
        c7.g gVar = c7.g.f2998a;
        dVar.a(c0.class, gVar);
        dVar.a(q.class, gVar);
        k kVar = k.f3025a;
        dVar.a(i0.class, kVar);
        dVar.a(v.class, kVar);
        f fVar = f.f2995a;
        dVar.a(b0.class, fVar);
        dVar.a(p.class, fVar);
        dVar.f34877d = true;
        this.f2185a = new oj.a(dVar, 15);
        this.f2187c = context;
        this.f2186b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f2188d = b(a.f2173c);
        this.f2189e = aVar2;
        this.f2190f = aVar;
        this.f2191g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException(l.c.h("Invalid url: ", str), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00af  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:34:0x010f  */
    public final d7.h a(d7.h hVar) {
        int type;
        int subtype;
        HashMap map;
        String simOperator;
        NetworkInfo activeNetworkInfo = this.f2186b.getActiveNetworkInfo();
        p20 p20VarC = hVar.c();
        int i4 = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) p20VarC.f11499f;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("sdk-version", String.valueOf(i4));
        p20VarC.a("model", Build.MODEL);
        p20VarC.a("hardware", Build.HARDWARE);
        p20VarC.a("device", Build.DEVICE);
        p20VarC.a("product", Build.PRODUCT);
        p20VarC.a("os-uild", Build.ID);
        p20VarC.a("manufacturer", Build.MANUFACTURER);
        p20VarC.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) p20VarC.f11499f;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i10 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = h0.f3004a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) p20VarC.f11499f;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = g0.f3000a;
                subtype = 100;
            } else if (((g0) g0.f3000a.get(subtype)) == null) {
            }
            map = (HashMap) p20VarC.f11499f;
            if (map != null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            p20VarC.a("country", Locale.getDefault().getCountry());
            p20VarC.a("locale", Locale.getDefault().getLanguage());
            Context context = this.f2187c;
            simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (simOperator == null) {
                simOperator = "";
            }
            p20VarC.a("mcc_mnc", simOperator);
            try {
                i10 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e10) {
                x2.g(e10, "CctTransportBackend", "Unable to find version code for package");
            }
            p20VarC.a("application_build", Integer.toString(i10));
            return p20VarC.b();
        }
        SparseArray sparseArray3 = g0.f3000a;
        subtype = 0;
        map = (HashMap) p20VarC.f11499f;
        if (map != null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        p20VarC.a("country", Locale.getDefault().getCountry());
        p20VarC.a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.f2187c;
        simOperator = ((TelephonyManager) context2.getSystemService("phone")).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        p20VarC.a("mcc_mnc", simOperator);
        i10 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        p20VarC.a("application_build", Integer.toString(i10));
        return p20VarC.b();
    }
}
