package u8;

import a6.r;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import bf.f1;
import cf.rc;
import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.internal.ads.cy;
import com.google.android.gms.internal.ads.lg;
import com.google.android.gms.internal.ads.nr;
import com.google.android.gms.internal.ads.oa;
import com.google.android.gms.internal.ads.ra1;
import com.google.android.gms.internal.ads.ur;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.internal.measurement.d7;
import com.google.android.gms.internal.measurement.i6;
import com.google.android.gms.internal.measurement.j6;
import com.google.android.gms.internal.measurement.l6;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.measurement.v6;
import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.unity3d.services.UnityAdsConstants;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import s1.r0;
import s5.a0;
import v7.f2;
import x9.a1;
import x9.a3;
import x9.b1;
import x9.b3;
import x9.c3;
import x9.e0;
import x9.e4;
import x9.h0;
import x9.h1;
import x9.j1;
import x9.k2;
import x9.k3;
import x9.m0;
import x9.o;
import x9.o0;
import x9.o2;
import x9.p;
import x9.r2;
import x9.s1;
import x9.t0;
import x9.u1;
import x9.v1;
import x9.w1;
import x9.y2;
import x9.z0;
import x9.z1;
import x9.z3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33360c;

    public /* synthetic */ j(int i4, Object obj, Object obj2) {
        this.f33358a = i4;
        this.f33359b = obj;
        this.f33360c = obj2;
    }

    private final void a() {
        z7.g gVar = (z7.g) this.f33359b;
        ra1 ra1Var = (ra1) this.f33360c;
        u7.k kVar = u7.k.C;
        z7.j jVar = kVar.f33320o;
        Context context = gVar.f36999a;
        if (jVar.b(context, gVar.f37002d, gVar.f37003e)) {
            ra1Var.execute(new z7.c(gVar, 3));
        } else {
            kVar.f33320o.c(context, gVar.f37002d, gVar.f37003e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x040d A[Catch: NameNotFoundException -> 0x042d, TryCatch #3 {NameNotFoundException -> 0x042d, blocks: (B:134:0x0402, B:136:0x040d, B:138:0x0419), top: B:414:0x0402 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0419 A[Catch: NameNotFoundException -> 0x042d, TRY_LEAVE, TryCatch #3 {NameNotFoundException -> 0x042d, blocks: (B:134:0x0402, B:136:0x040d, B:138:0x0419), top: B:414:0x0402 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x041e  */
    /* JADX WARN: Code duplicated, block: B:150:0x045a  */
    /* JADX WARN: Code duplicated, block: B:152:0x045d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0460  */
    /* JADX WARN: Code duplicated, block: B:156:0x0463  */
    /* JADX WARN: Code duplicated, block: B:158:0x0466  */
    /* JADX WARN: Code duplicated, block: B:160:0x0469  */
    /* JADX WARN: Code duplicated, block: B:162:0x046d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0482  */
    /* JADX WARN: Code duplicated, block: B:164:0x048d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0498  */
    /* JADX WARN: Code duplicated, block: B:166:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:167:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:168:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:169:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:173:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:174:0x04d9 A[Catch: IllegalStateException -> 0x04fa, TryCatch #2 {IllegalStateException -> 0x04fa, blocks: (B:171:0x04d0, B:175:0x04df, B:179:0x04e7, B:181:0x04eb, B:174:0x04d9), top: B:412:0x04d0 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:178:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:181:0x04eb A[Catch: IllegalStateException -> 0x04fa, TRY_LEAVE, TryCatch #2 {IllegalStateException -> 0x04fa, blocks: (B:171:0x04d0, B:175:0x04df, B:179:0x04e7, B:181:0x04eb, B:174:0x04d9), top: B:412:0x04d0 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x051d  */
    /* JADX WARN: Code duplicated, block: B:189:0x052b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0532  */
    /* JADX WARN: Code duplicated, block: B:196:0x054c  */
    /* JADX WARN: Code duplicated, block: B:197:0x054d A[Catch: NotFoundException -> 0x0552, TRY_LEAVE, TryCatch #11 {NotFoundException -> 0x0552, blocks: (B:194:0x053c, B:197:0x054d), top: B:429:0x053c }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0562  */
    /* JADX WARN: Code duplicated, block: B:205:0x0568  */
    /* JADX WARN: Code duplicated, block: B:206:0x0573  */
    /* JADX WARN: Code duplicated, block: B:209:0x057d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0591  */
    /* JADX WARN: Code duplicated, block: B:214:0x0595  */
    /* JADX WARN: Code duplicated, block: B:215:0x059c  */
    /* JADX WARN: Code duplicated, block: B:218:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:220:0x0603  */
    /* JADX WARN: Code duplicated, block: B:221:0x060c  */
    /* JADX WARN: Code duplicated, block: B:224:0x062e  */
    /* JADX WARN: Code duplicated, block: B:227:0x0679  */
    /* JADX WARN: Code duplicated, block: B:228:0x067b  */
    /* JADX WARN: Code duplicated, block: B:231:0x0680  */
    /* JADX WARN: Code duplicated, block: B:234:0x068c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x068e  */
    /* JADX WARN: Code duplicated, block: B:236:0x068f A[PHI: r11
      0x068f: PHI (r11v14 boolean) = (r11v7 boolean), (r11v6 boolean) binds: [B:235:0x068e, B:232:0x0689] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:238:0x06be  */
    /* JADX WARN: Code duplicated, block: B:239:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:242:0x06f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:245:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:247:0x0717  */
    /* JADX WARN: Code duplicated, block: B:249:0x072c A[PHI: r29 r30
      0x072c: PHI (r29v3 x9.j1) = (r29v0 x9.j1), (r29v4 x9.j1) binds: [B:246:0x0715, B:244:0x06fa] A[DONT_GENERATE, DONT_INLINE]
      0x072c: PHI (r30v3 x9.e4) = (r30v0 x9.e4), (r30v4 x9.e4) binds: [B:246:0x0715, B:244:0x06fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:251:0x073a  */
    /* JADX WARN: Code duplicated, block: B:252:0x073c  */
    /* JADX WARN: Code duplicated, block: B:262:0x075b  */
    /* JADX WARN: Code duplicated, block: B:264:0x075f  */
    /* JADX WARN: Code duplicated, block: B:265:0x0767  */
    /* JADX WARN: Code duplicated, block: B:268:0x0790  */
    /* JADX WARN: Code duplicated, block: B:271:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:274:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:276:0x07cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:282:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:284:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:286:0x080e  */
    /* JADX WARN: Code duplicated, block: B:290:0x083b  */
    /* JADX WARN: Code duplicated, block: B:293:0x0855  */
    /* JADX WARN: Code duplicated, block: B:298:0x0870  */
    /* JADX WARN: Code duplicated, block: B:300:0x0876  */
    /* JADX WARN: Code duplicated, block: B:302:0x0880  */
    /* JADX WARN: Code duplicated, block: B:303:0x088b  */
    /* JADX WARN: Code duplicated, block: B:306:0x0895  */
    /* JADX WARN: Code duplicated, block: B:309:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:313:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:316:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:319:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:320:0x08de  */
    /* JADX WARN: Code duplicated, block: B:322:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:324:0x0910 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:335:0x0986  */
    /* JADX WARN: Code duplicated, block: B:337:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:340:0x09ae  */
    /* JADX WARN: Code duplicated, block: B:349:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:351:0x0a00  */
    /* JADX WARN: Code duplicated, block: B:352:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:354:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:358:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:362:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:364:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:365:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:367:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:369:0x0a8d  */
    /* JADX WARN: Code duplicated, block: B:372:0x0aa3  */
    /* JADX WARN: Code duplicated, block: B:376:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:425:0x026c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x053c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x0591 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x025f  */
    /* JADX WARN: Type inference failed for: r0v68, types: [x9.j2] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String str3;
        String string;
        String str4;
        int i4;
        String str5;
        PackageInfo packageInfo;
        CharSequence applicationLabel;
        int iD;
        List listAsList;
        j1 j1Var;
        Bundle bundleL;
        Integer numValueOf;
        String[] stringArray;
        o2 o2Var;
        xs xsVar;
        xs xsVar2;
        xs xsVar3;
        xs xsVar4;
        String strE;
        int i10;
        AtomicInteger atomicInteger;
        long j;
        u1 u1Var;
        final k2 k2Var;
        int iD2;
        boolean zK;
        boolean z2;
        xs xsVar5;
        z zVar;
        v1 v1VarF;
        int i11;
        s1 s1VarP;
        s1 s1VarP2;
        s1 s1Var;
        j1 j1Var2;
        e4 e4Var;
        v1 v1Var;
        boolean z8;
        j1 j1Var3;
        s1 s1VarP3;
        s1 s1VarP4;
        Boolean boolM;
        z0 z0Var;
        n6.a aVar;
        j1 j1Var4;
        e4 e4Var2;
        z zVar2;
        t0 t0Var;
        boolean zA;
        SharedPreferences sharedPreferences;
        boolean zContains;
        boolean zIsEmpty;
        boolean z10;
        long jMax;
        xs xsVar6;
        Context context;
        boolean z11;
        Iterator it;
        String str6;
        e4 e4Var3;
        String strB;
        Bundle bundle;
        Long lValueOf;
        r rVar;
        switch (this.f33358a) {
            case 0:
                l lVar = (l) this.f33360c;
                k kVar = (k) this.f33359b;
                int i12 = lVar.f33367a;
                synchronized (kVar) {
                    SparseArray sparseArray = kVar.f33365e;
                    l lVar2 = (l) sparseArray.get(i12);
                    if (lVar2 != null) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 20);
                        sb2.append("Timing out request: ");
                        sb2.append(i12);
                        Log.w("MessengerIpcClient", sb2.toString());
                        sparseArray.remove(i12);
                        lVar2.c(new ur(11, "Timed out waiting for response", null));
                        kVar.d();
                    }
                    break;
                }
                return;
            case 1:
                ((f2) this.f33359b).f34083l.addView((View) e9.b.G1((e9.a) this.f33360c));
                return;
            case 2:
                oa oaVar = (oa) this.f33360c;
                j1 j1Var5 = ((b1) oaVar.f11255c).f35389a;
                h1 h1Var = j1Var5.C;
                j1.l(h1Var);
                h1Var.x();
                Bundle bundle2 = new Bundle();
                bundle2.putString("package_name", (String) oaVar.f11254b);
                try {
                    j6 j6Var = (j6) ((l6) this.f33359b);
                    Parcel parcelU0 = j6Var.u0();
                    i6.b(parcelU0, bundle2);
                    Parcel parcelM0 = j6Var.m0(parcelU0, 1);
                    Bundle bundle3 = (Bundle) i6.a(parcelM0, Bundle.CREATOR);
                    parcelM0.recycle();
                    if (bundle3 == null) {
                        t0 t0Var2 = j1Var5.f35599f;
                        j1.l(t0Var2);
                        t0Var2.f35750f.e("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e10) {
                    t0 t0Var3 = j1Var5.f35599f;
                    j1.l(t0Var3);
                    t0Var3.f35750f.f(e10.getMessage(), "Exception occurred while retrieving the Install Referrer");
                }
                h1 h1Var2 = j1Var5.C;
                j1.l(h1Var2);
                h1Var2.x();
                throw new IllegalStateException("Unexpected call on client side");
            case 3:
                j1 j1Var6 = (j1) this.f33360c;
                r0 r0Var = (r0) this.f33359b;
                String string2 = "";
                h1 h1Var3 = j1Var6.C;
                t0 t0Var4 = j1Var6.f35599f;
                a1 a1Var = j1Var6.f35598e;
                e4 e4Var4 = j1Var6.E;
                j1.l(h1Var3);
                h1Var3.x();
                x9.g gVar = j1Var6.f35597d;
                ((j1) gVar.f20791a).getClass();
                p pVar = new p(j1Var6);
                pVar.A();
                j1Var6.O = pVar;
                d7 d7Var = (d7) r0Var.f31897e;
                long j10 = d7Var == null ? 0L : d7Var.f17115a;
                if (d7Var != null && (bundle = d7Var.f17118d) != null) {
                    string2 = bundle.getString("runtime_google_app_id", "");
                }
                m0 m0Var = new m0(j1Var6, r0Var.f31893a, j10, string2);
                m0Var.z();
                j1Var6.P = m0Var;
                o0 o0Var = new o0(j1Var6);
                o0Var.z();
                j1Var6.M = o0Var;
                c3 c3Var = new c3(j1Var6);
                c3Var.z();
                j1Var6.N = c3Var;
                boolean z12 = e4Var4.f35695b;
                j1 j1Var7 = (j1) e4Var4.f20791a;
                if (z12) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                e4Var4.x();
                SecureRandom secureRandom = new SecureRandom();
                long jNextLong = secureRandom.nextLong();
                if (jNextLong == 0) {
                    jNextLong = secureRandom.nextLong();
                    if (jNextLong == 0) {
                        t0 t0Var5 = ((j1) e4Var4.f20791a).f35599f;
                        j1.l(t0Var5);
                        t0Var5.E.e("Utils falling back to Random for random id");
                    }
                }
                e4Var4.f35517d.set(jNextLong);
                j1Var7.Y.incrementAndGet();
                e4Var4.f35695b = true;
                if (a1Var.f35695b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                SharedPreferences sharedPreferences2 = ((j1) a1Var.f20791a).f35593a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
                a1Var.f35353c = sharedPreferences2;
                boolean z13 = sharedPreferences2.getBoolean("has_been_opened", false);
                a1Var.N = z13;
                if (!z13) {
                    SharedPreferences.Editor editorEdit = a1Var.f35353c.edit();
                    editorEdit.putBoolean("has_been_opened", true);
                    editorEdit.apply();
                }
                a1Var.f35355e = new nr(a1Var, Math.max(0L, ((Long) e0.f35458d.a(null)).longValue()));
                ((j1) a1Var.f20791a).Y.incrementAndGet();
                a1Var.f35695b = true;
                m0 m0Var2 = j1Var6.P;
                if (m0Var2.f35533b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                String str7 = "";
                j1 j1Var8 = (j1) m0Var2.f20791a;
                t0 t0Var6 = j1Var8.f35599f;
                t0 t0Var7 = j1Var8.f35599f;
                j1.l(t0Var6);
                t0Var6.J.g("sdkVersion bundled with app, dynamiteVersion", Long.valueOf(m0Var2.F), Long.valueOf(m0Var2.E));
                Context context2 = j1Var8.f35593a;
                String packageName = context2.getPackageName();
                PackageManager packageManager = context2.getPackageManager();
                String installerPackageName = "unknown";
                try {
                    if (packageManager != null) {
                        str = "Can't initialize twice";
                        str2 = "Unknown";
                        try {
                            installerPackageName = packageManager.getInstallerPackageName(packageName);
                            break;
                        } catch (IllegalArgumentException unused) {
                            j1.l(t0Var7);
                            t0Var7.f35750f.f(t0.G(packageName), "Error retrieving app installer package name. appId");
                        }
                        String str8 = installerPackageName;
                        try {
                            if (str8 != null) {
                                if ("com.android.vending".equals(str8)) {
                                    installerPackageName = "";
                                }
                                packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                                if (packageInfo != null) {
                                    applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                                    if (!TextUtils.isEmpty(applicationLabel)) {
                                        string = applicationLabel.toString();
                                    } else {
                                        string = str2;
                                    }
                                    try {
                                        str5 = packageInfo.versionName;
                                        try {
                                            i4 = packageInfo.versionCode;
                                            str4 = installerPackageName;
                                        } catch (PackageManager.NameNotFoundException unused2) {
                                            str2 = str5;
                                            str3 = string;
                                            j1.l(t0Var7);
                                            t0Var7.f35750f.g("Error retrieving package info. appId, appName", t0.G(packageName), str3);
                                            string = str3;
                                            str4 = installerPackageName;
                                            i4 = Integer.MIN_VALUE;
                                            str5 = str2;
                                        }
                                    } catch (PackageManager.NameNotFoundException unused3) {
                                    }
                                    break;
                                }
                                m0Var2.f35627c = packageName;
                                m0Var2.f35630f = str4;
                                m0Var2.f35628d = str5;
                                m0Var2.f35629e = i4;
                                m0Var2.C = string;
                                m0Var2.D = 0L;
                                iD = j1Var8.d();
                                if (iD == 0) {
                                    j1.l(t0Var7);
                                    t0Var7.J.e("App measurement collection enabled");
                                } else if (iD == 1) {
                                    j1.l(t0Var7);
                                    t0Var7.H.e("App measurement deactivated via the manifest");
                                } else if (iD == 3) {
                                    j1.l(t0Var7);
                                    t0Var7.H.e("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                                } else if (iD == 4) {
                                    j1.l(t0Var7);
                                    t0Var7.H.e("App measurement disabled via the manifest");
                                } else if (iD == 6) {
                                    j1.l(t0Var7);
                                    t0Var7.G.e("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                                } else if (iD == 7) {
                                    j1.l(t0Var7);
                                    t0Var7.H.e("App measurement disabled via the global data collection setting");
                                } else if (iD != 8) {
                                    j1.l(t0Var7);
                                    t0Var7.H.e("App measurement disabled");
                                    j1.l(t0Var7);
                                    t0Var7.C.e("Invalid scion state in identity");
                                } else {
                                    j1.l(t0Var7);
                                    t0Var7.H.e("App measurement disabled due to denied storage consent");
                                }
                                m0Var2.K = "";
                                strB = m0Var2.I;
                                if (TextUtils.isEmpty(strB)) {
                                    strB = w1.b(context2, j1Var8.L);
                                }
                                if (!TextUtils.isEmpty(strB)) {
                                    str7 = strB;
                                }
                                m0Var2.K = str7;
                                if (iD == 0) {
                                    j1.l(t0Var7);
                                    t0Var7.J.g("App measurement enabled for app package, google app id", m0Var2.f35627c, m0Var2.K);
                                    break;
                                }
                                listAsList = null;
                                m0Var2.G = null;
                                x9.g gVar2 = j1Var8.f35597d;
                                j1Var = (j1) gVar2.f20791a;
                                w8.z.e("analytics.safelisted_events");
                                bundleL = gVar2.L();
                                if (bundleL != null) {
                                    if (bundleL.containsKey("analytics.safelisted_events")) {
                                        numValueOf = Integer.valueOf(bundleL.getInt("analytics.safelisted_events"));
                                    }
                                    if (numValueOf != null) {
                                        try {
                                            stringArray = j1Var.f35593a.getResources().getStringArray(numValueOf.intValue());
                                            if (stringArray == null) {
                                                listAsList = Arrays.asList(stringArray);
                                                break;
                                            }
                                        } catch (Resources.NotFoundException e11) {
                                            t0 t0Var8 = j1Var.f35599f;
                                            j1.l(t0Var8);
                                            t0Var8.f35750f.f(e11, "Failed to load string array from metadata: resource not found");
                                        }
                                    }
                                    if (listAsList != null) {
                                        m0Var2.G = listAsList;
                                    } else if (listAsList.isEmpty()) {
                                        j1.l(t0Var7);
                                        t0Var7.G.e("Safelisted event list is empty. Ignoring");
                                    } else {
                                        it = listAsList.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                str6 = (String) it.next();
                                                e4Var3 = j1Var8.E;
                                                j1.j(e4Var3);
                                            } else {
                                                m0Var2.G = listAsList;
                                            }
                                        } while (e4Var3.C0("safelisted event", str6));
                                    }
                                    if (packageManager != null) {
                                        m0Var2.J = d9.a.n(context2) ? 1 : 0;
                                    } else {
                                        m0Var2.J = 0;
                                    }
                                    ((j1) m0Var2.f20791a).Y.incrementAndGet();
                                    m0Var2.f35533b = true;
                                    o2Var = new o2(j1Var6);
                                    o2Var.z();
                                    j1Var6.Q = o2Var;
                                    if (!o2Var.f35533b) {
                                        throw new IllegalStateException(str);
                                    }
                                    o2Var.f35666c = (JobScheduler) ((j1) o2Var.f20791a).f35593a.getSystemService("jobscheduler");
                                    ((j1) o2Var.f20791a).Y.incrementAndGet();
                                    o2Var.f35533b = true;
                                    j1.l(t0Var4);
                                    xsVar = t0Var4.I;
                                    xsVar2 = t0Var4.H;
                                    xsVar3 = t0Var4.J;
                                    xsVar4 = t0Var4.f35750f;
                                    gVar.E();
                                    xsVar2.f(161000L, "App measurement initialized, version");
                                    j1.l(t0Var4);
                                    xsVar2.e("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                                    strE = m0Var.E();
                                    if (e4Var4.d0(strE, gVar.f35530c)) {
                                        j1.l(t0Var4);
                                        xsVar2.e("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                    } else {
                                        j1.l(t0Var4);
                                        xsVar2.e("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strE)));
                                    }
                                    j1.l(t0Var4);
                                    xsVar.e("Debug-level message logging enabled");
                                    i10 = j1Var6.W;
                                    atomicInteger = j1Var6.Y;
                                    if (i10 != atomicInteger.get()) {
                                        j1.l(t0Var4);
                                        xsVar4.g("Not all components initialized", Integer.valueOf(j1Var6.W), Integer.valueOf(atomicInteger.get()));
                                    }
                                    j1Var6.R = true;
                                    j = j1Var6.Z;
                                    u1Var = u1.ANALYTICS_STORAGE;
                                    k2Var = j1Var6.I;
                                    h1 h1Var4 = j1Var6.C;
                                    j1.l(h1Var4);
                                    h1Var4.x();
                                    j1.g(j1Var6.Q);
                                    iD2 = j1Var6.Q.D();
                                    r4.a();
                                    zK = gVar.K(null, e0.P0);
                                    if (iD2 == 2) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (zK) {
                                        e4Var4.x();
                                        if (e4Var4.V() == 1) {
                                            e4Var4.x();
                                            IntentFilter intentFilter = new IntentFilter();
                                            intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                            intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                            z11 = z2;
                                            xsVar5 = xsVar4;
                                            u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter, 2);
                                            t0 t0Var9 = j1Var7.f35599f;
                                            j1.l(t0Var9);
                                            t0Var9.I.e("Registered app receiver");
                                            if (z11) {
                                                j1.g(j1Var6.Q);
                                                j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                            }
                                        } else if (z2) {
                                            z2 = true;
                                            e4Var4.x();
                                            IntentFilter intentFilter2 = new IntentFilter();
                                            intentFilter2.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                            intentFilter2.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                            z11 = z2;
                                            xsVar5 = xsVar4;
                                            u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter2, 2);
                                            t0 t0Var10 = j1Var7.f35599f;
                                            j1.l(t0Var10);
                                            t0Var10.I.e("Registered app receiver");
                                            if (z11) {
                                                j1.g(j1Var6.Q);
                                                j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                            }
                                        } else {
                                            xsVar5 = xsVar4;
                                        }
                                    } else if (z2) {
                                        z2 = true;
                                        e4Var4.x();
                                        IntentFilter intentFilter3 = new IntentFilter();
                                        intentFilter3.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                        intentFilter3.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                        z11 = z2;
                                        xsVar5 = xsVar4;
                                        u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter3, 2);
                                        t0 t0Var11 = j1Var7.f35599f;
                                        j1.l(t0Var11);
                                        t0Var11.I.e("Registered app receiver");
                                        if (z11) {
                                            j1.g(j1Var6.Q);
                                            j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                        }
                                    } else {
                                        xsVar5 = xsVar4;
                                    }
                                    zVar = a1Var.C;
                                    v1VarF = a1Var.F();
                                    i11 = v1VarF.f35783b;
                                    s1VarP = gVar.P("google_analytics_default_allow_ad_storage", false);
                                    s1VarP2 = gVar.P("google_analytics_default_allow_analytics_storage", false);
                                    s1Var = s1.UNINITIALIZED;
                                    if (s1VarP == s1Var || s1VarP2 != s1Var) {
                                        j1Var2 = j1Var6;
                                        e4Var = e4Var4;
                                        if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                                            EnumMap enumMap = new EnumMap(u1.class);
                                            enumMap.put(u1.AD_STORAGE, s1VarP);
                                            enumMap.put(u1Var, s1VarP2);
                                            v1Var = new v1(enumMap, -10);
                                        }
                                        z8 = false;
                                        if (v1Var != null) {
                                            j1.k(k2Var);
                                            k2Var.V(v1Var, true);
                                        } else {
                                            v1Var = v1VarF;
                                        }
                                        j1.k(k2Var);
                                        j1Var3 = (j1) k2Var.f20791a;
                                        k2Var.Z(v1Var);
                                        a1Var.x();
                                        int i13 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                                        s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                                        if (s1VarP3 != s1Var) {
                                            j1.l(t0Var4);
                                            xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                                        }
                                        s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                                        if (s1VarP4 == s1Var && v1.l(-10, i13)) {
                                            j1.k(k2Var);
                                            EnumMap enumMap2 = new EnumMap(u1.class);
                                            enumMap2.put(u1.AD_USER_DATA, s1VarP4);
                                            k2Var.U(new o(enumMap2, -10, (Boolean) null, (String) null), true);
                                        } else if (!TextUtils.isEmpty(j1Var2.q().F()) && (i13 == 0 || i13 == 30)) {
                                            j1.k(k2Var);
                                            k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                        }
                                        boolM = gVar.M("google_analytics_tcf_data_enabled");
                                        if (boolM != null || boolM.booleanValue()) {
                                            j1.l(t0Var4);
                                            xsVar.e("TCF client enabled.");
                                            j1.k(k2Var);
                                            k2Var.x();
                                            t0 t0Var12 = j1Var3.f35599f;
                                            j1.l(t0Var12);
                                            t0Var12.I.e("Register tcfPrefChangeListener.");
                                            if (k2Var.P == null) {
                                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                        k2 k2Var2 = k2Var;
                                                        k2Var2.getClass();
                                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                            t0 t0Var13 = ((j1) k2Var2.f20791a).f35599f;
                                                            j1.l(t0Var13);
                                                            t0Var13.J.e("IABTCF_TCString change picked up in listener.");
                                                            z1 z1Var = k2Var2.Q;
                                                            w8.z.h(z1Var);
                                                            z1Var.b(500L);
                                                        }
                                                    }
                                                };
                                            }
                                            a1 a1Var2 = j1Var3.f35598e;
                                            j1.j(a1Var2);
                                            a1Var2.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                            j1.k(k2Var);
                                            k2Var.E();
                                        }
                                        z0Var = a1Var.f35356f;
                                        if (z0Var.a() == 0) {
                                            j1.l(t0Var4);
                                            xsVar3.f(Long.valueOf(j), "Persisting first open");
                                            z0Var.b(j);
                                        }
                                        j1.k(k2Var);
                                        aVar = k2Var.M;
                                        if (aVar.A() && aVar.z()) {
                                            a1 a1Var3 = ((j1) aVar.f28395b).f35598e;
                                            j1.j(a1Var3);
                                            a1Var3.S.o(null);
                                        }
                                        if (j1Var2.e()) {
                                            j1Var4 = j1Var2;
                                            e4Var2 = e4Var;
                                            if (TextUtils.isEmpty(j1Var4.q().F())) {
                                                zVar2 = zVar;
                                            } else {
                                                String strF = j1Var4.q().F();
                                                a1Var.x();
                                                String string3 = a1Var.B().getString("gmp_app_id", null);
                                                zIsEmpty = TextUtils.isEmpty(strF);
                                                boolean zIsEmpty2 = TextUtils.isEmpty(string3);
                                                if (!zIsEmpty || zIsEmpty2) {
                                                    zVar2 = zVar;
                                                } else {
                                                    w8.z.h(strF);
                                                    if (strF.equals(string3)) {
                                                        zVar2 = zVar;
                                                    } else {
                                                        j1.l(t0Var4);
                                                        xsVar2.e("Rechecking which service to use due to a GMP App Id change");
                                                        a1Var.x();
                                                        a1Var.x();
                                                        Boolean boolValueOf = a1Var.B().contains("measurement_enabled") ? Boolean.valueOf(a1Var.B().getBoolean("measurement_enabled", true)) : null;
                                                        SharedPreferences.Editor editorEdit2 = a1Var.B().edit();
                                                        editorEdit2.clear();
                                                        editorEdit2.apply();
                                                        if (boolValueOf != null) {
                                                            a1Var.x();
                                                            SharedPreferences.Editor editorEdit3 = a1Var.B().edit();
                                                            editorEdit3.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                            editorEdit3.apply();
                                                        }
                                                        j1Var4.n().B();
                                                        j1Var4.N.G();
                                                        j1Var4.N.E();
                                                        z0Var.b(j);
                                                        zVar2 = zVar;
                                                        zVar2.o(null);
                                                    }
                                                }
                                                String strF2 = j1Var4.q().F();
                                                a1Var.x();
                                                SharedPreferences.Editor editorEdit4 = a1Var.B().edit();
                                                editorEdit4.putString("gmp_app_id", strF2);
                                                editorEdit4.apply();
                                            }
                                            if (!a1Var.F().i(u1Var)) {
                                                zVar2.o(null);
                                            }
                                            j1.k(k2Var);
                                            k2Var.C.set(zVar2.n());
                                            try {
                                                j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                            } catch (ClassNotFoundException unused4) {
                                                z zVar3 = a1Var.R;
                                                if (!TextUtils.isEmpty(zVar3.n())) {
                                                    j1.l(t0Var4);
                                                    t0Var = t0Var4;
                                                    t0Var.E.e("Remote config removed with active feature rollouts");
                                                    zVar3.o(null);
                                                }
                                                if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                                    zA = j1Var4.a();
                                                    sharedPreferences = a1Var.f35353c;
                                                    if (sharedPreferences == null) {
                                                        zContains = z8;
                                                    } else {
                                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                    }
                                                    if (!zContains) {
                                                        a1Var.G(!zA);
                                                    }
                                                    if (zA) {
                                                        j1.k(k2Var);
                                                        k2Var.L();
                                                    }
                                                    k3 k3Var = j1Var4.D;
                                                    j1.k(k3Var);
                                                    k3Var.f35616e.n();
                                                    j1Var4.o().B(new AtomicReference());
                                                    j1Var4.o().D(a1Var.U.o());
                                                }
                                                r4.a();
                                                if (gVar.K(null, e0.P0)) {
                                                    e4Var2.x();
                                                    if (e4Var2.V() == 1) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = z8;
                                                    }
                                                    if (z10) {
                                                        long jIntValue = ((Integer) e0.f35501w0.a(null)).intValue();
                                                        long jNextInt = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                                        j1Var4.G.getClass();
                                                        jMax = Math.max(500L, ((jIntValue * 1000) + jNextInt) - SystemClock.elapsedRealtime());
                                                        if (jMax > 500) {
                                                            j1.l(t0Var);
                                                            xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                                        }
                                                        j1.k(k2Var);
                                                        k2Var.x();
                                                        if (k2Var.H == null) {
                                                            k2Var.H = new z1(k2Var, j1Var3, 0);
                                                        }
                                                        k2Var.H.b(jMax);
                                                    }
                                                }
                                                a1Var.K.b(true);
                                                return;
                                            }
                                            t0Var = t0Var4;
                                            if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                                zA = j1Var4.a();
                                                sharedPreferences = a1Var.f35353c;
                                                if (sharedPreferences == null) {
                                                    zContains = z8;
                                                } else {
                                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                }
                                                if (!zContains && !gVar.N()) {
                                                    a1Var.G(!zA);
                                                }
                                                if (zA) {
                                                    j1.k(k2Var);
                                                    k2Var.L();
                                                }
                                                k3 k3Var2 = j1Var4.D;
                                                j1.k(k3Var2);
                                                k3Var2.f35616e.n();
                                                j1Var4.o().B(new AtomicReference());
                                                j1Var4.o().D(a1Var.U.o());
                                            }
                                            break;
                                        } else {
                                            if (j1Var2.a()) {
                                                e4Var2 = e4Var;
                                                if (e4Var2.b0("android.permission.INTERNET")) {
                                                    xsVar6 = xsVar5;
                                                } else {
                                                    j1.l(t0Var4);
                                                    xsVar6 = xsVar5;
                                                    xsVar6.e("App is missing INTERNET permission");
                                                }
                                                if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                                    j1.l(t0Var4);
                                                    xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                                }
                                                j1Var4 = j1Var2;
                                                context = j1Var4.f35593a;
                                                if (!d9.b.a(context).d() && !gVar.A()) {
                                                    if (!e4.t0(context)) {
                                                        j1.l(t0Var4);
                                                        xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                                    }
                                                    if (!e4.U(context)) {
                                                        j1.l(t0Var4);
                                                        xsVar6.e("AppMeasurementService not registered/enabled");
                                                    }
                                                }
                                                j1.l(t0Var4);
                                                xsVar6.e("Uploading is not possible. App measurement disabled");
                                            } else {
                                                j1Var4 = j1Var2;
                                                e4Var2 = e4Var;
                                            }
                                            t0Var = t0Var4;
                                        }
                                        r4.a();
                                        if (gVar.K(null, e0.P0)) {
                                            e4Var2.x();
                                            if (e4Var2.V() == 1) {
                                                z10 = true;
                                            } else {
                                                z10 = z8;
                                            }
                                            if (z10) {
                                                long jIntValue2 = ((Integer) e0.f35501w0.a(null)).intValue();
                                                long jNextInt2 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                                j1Var4.G.getClass();
                                                jMax = Math.max(500L, ((jIntValue2 * 1000) + jNextInt2) - SystemClock.elapsedRealtime());
                                                if (jMax > 500) {
                                                    j1.l(t0Var);
                                                    xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                                }
                                                j1.k(k2Var);
                                                k2Var.x();
                                                if (k2Var.H == null) {
                                                    k2Var.H = new z1(k2Var, j1Var3, 0);
                                                }
                                                k2Var.H.b(jMax);
                                            }
                                        }
                                        a1Var.K.b(true);
                                        return;
                                    }
                                    j1Var2 = j1Var6;
                                    e4Var = e4Var4;
                                    if (TextUtils.isEmpty(j1Var2.q().F())) {
                                        z8 = false;
                                    } else {
                                        if (i11 == 0 && i11 != 30 && i11 != 10 && i11 != 40) {
                                            v1Var = null;
                                            z8 = false;
                                            if (v1Var != null) {
                                                j1.k(k2Var);
                                                k2Var.V(v1Var, true);
                                            } else {
                                                v1Var = v1VarF;
                                            }
                                            j1.k(k2Var);
                                            j1Var3 = (j1) k2Var.f20791a;
                                            k2Var.Z(v1Var);
                                            a1Var.x();
                                            int i14 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                                            s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                                            if (s1VarP3 != s1Var) {
                                                j1.l(t0Var4);
                                                xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                                            }
                                            s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                                            if (s1VarP4 == s1Var) {
                                                if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                                    j1.k(k2Var);
                                                    k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                                }
                                            } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                                j1.k(k2Var);
                                                k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                            }
                                            boolM = gVar.M("google_analytics_tcf_data_enabled");
                                            if (boolM != null) {
                                                j1.l(t0Var4);
                                                xsVar.e("TCF client enabled.");
                                                j1.k(k2Var);
                                                k2Var.x();
                                                t0 t0Var13 = j1Var3.f35599f;
                                                j1.l(t0Var13);
                                                t0Var13.I.e("Register tcfPrefChangeListener.");
                                                if (k2Var.P == null) {
                                                    k2Var.Q = new z1(k2Var, j1Var3, 2);
                                                    k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                            k2 k2Var2 = k2Var;
                                                            k2Var2.getClass();
                                                            if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                                t0 t0Var14 = ((j1) k2Var2.f20791a).f35599f;
                                                                j1.l(t0Var14);
                                                                t0Var14.J.e("IABTCF_TCString change picked up in listener.");
                                                                z1 z1Var = k2Var2.Q;
                                                                w8.z.h(z1Var);
                                                                z1Var.b(500L);
                                                            }
                                                        }
                                                    };
                                                }
                                                a1 a1Var4 = j1Var3.f35598e;
                                                j1.j(a1Var4);
                                                a1Var4.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                                j1.k(k2Var);
                                                k2Var.E();
                                            } else {
                                                j1.l(t0Var4);
                                                xsVar.e("TCF client enabled.");
                                                j1.k(k2Var);
                                                k2Var.x();
                                                t0 t0Var14 = j1Var3.f35599f;
                                                j1.l(t0Var14);
                                                t0Var14.I.e("Register tcfPrefChangeListener.");
                                                if (k2Var.P == null) {
                                                    k2Var.Q = new z1(k2Var, j1Var3, 2);
                                                    k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                            k2 k2Var2 = k2Var;
                                                            k2Var2.getClass();
                                                            if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                                t0 t0Var15 = ((j1) k2Var2.f20791a).f35599f;
                                                                j1.l(t0Var15);
                                                                t0Var15.J.e("IABTCF_TCString change picked up in listener.");
                                                                z1 z1Var = k2Var2.Q;
                                                                w8.z.h(z1Var);
                                                                z1Var.b(500L);
                                                            }
                                                        }
                                                    };
                                                }
                                                a1 a1Var5 = j1Var3.f35598e;
                                                j1.j(a1Var5);
                                                a1Var5.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                                j1.k(k2Var);
                                                k2Var.E();
                                            }
                                            z0Var = a1Var.f35356f;
                                            if (z0Var.a() == 0) {
                                                j1.l(t0Var4);
                                                xsVar3.f(Long.valueOf(j), "Persisting first open");
                                                z0Var.b(j);
                                            }
                                            j1.k(k2Var);
                                            aVar = k2Var.M;
                                            if (aVar.A()) {
                                                a1 a1Var6 = ((j1) aVar.f28395b).f35598e;
                                                j1.j(a1Var6);
                                                a1Var6.S.o(null);
                                            }
                                            if (j1Var2.e()) {
                                                if (j1Var2.a()) {
                                                    e4Var2 = e4Var;
                                                    if (e4Var2.b0("android.permission.INTERNET")) {
                                                        j1.l(t0Var4);
                                                        xsVar6 = xsVar5;
                                                        xsVar6.e("App is missing INTERNET permission");
                                                    } else {
                                                        xsVar6 = xsVar5;
                                                    }
                                                    if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                                        j1.l(t0Var4);
                                                        xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                                    }
                                                    j1Var4 = j1Var2;
                                                    context = j1Var4.f35593a;
                                                    if (!d9.b.a(context).d()) {
                                                        if (!e4.t0(context)) {
                                                            j1.l(t0Var4);
                                                            xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                                        }
                                                        if (!e4.U(context)) {
                                                            j1.l(t0Var4);
                                                            xsVar6.e("AppMeasurementService not registered/enabled");
                                                        }
                                                    }
                                                    j1.l(t0Var4);
                                                    xsVar6.e("Uploading is not possible. App measurement disabled");
                                                } else {
                                                    j1Var4 = j1Var2;
                                                    e4Var2 = e4Var;
                                                }
                                                t0Var = t0Var4;
                                            } else {
                                                j1Var4 = j1Var2;
                                                e4Var2 = e4Var;
                                                if (TextUtils.isEmpty(j1Var4.q().F())) {
                                                    String strF3 = j1Var4.q().F();
                                                    a1Var.x();
                                                    String string4 = a1Var.B().getString("gmp_app_id", null);
                                                    zIsEmpty = TextUtils.isEmpty(strF3);
                                                    boolean zIsEmpty3 = TextUtils.isEmpty(string4);
                                                    if (zIsEmpty) {
                                                        zVar2 = zVar;
                                                    } else {
                                                        zVar2 = zVar;
                                                    }
                                                    String strF4 = j1Var4.q().F();
                                                    a1Var.x();
                                                    SharedPreferences.Editor editorEdit5 = a1Var.B().edit();
                                                    editorEdit5.putString("gmp_app_id", strF4);
                                                    editorEdit5.apply();
                                                } else {
                                                    zVar2 = zVar;
                                                }
                                                if (!a1Var.F().i(u1Var)) {
                                                    zVar2.o(null);
                                                }
                                                j1.k(k2Var);
                                                k2Var.C.set(zVar2.n());
                                                j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                                t0Var = t0Var4;
                                                if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                                    zA = j1Var4.a();
                                                    sharedPreferences = a1Var.f35353c;
                                                    if (sharedPreferences == null) {
                                                        zContains = z8;
                                                    } else {
                                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                    }
                                                    if (!zContains) {
                                                        a1Var.G(!zA);
                                                    }
                                                    if (zA) {
                                                        j1.k(k2Var);
                                                        k2Var.L();
                                                    }
                                                    k3 k3Var3 = j1Var4.D;
                                                    j1.k(k3Var3);
                                                    k3Var3.f35616e.n();
                                                    j1Var4.o().B(new AtomicReference());
                                                    j1Var4.o().D(a1Var.U.o());
                                                }
                                            }
                                            r4.a();
                                            if (gVar.K(null, e0.P0)) {
                                                e4Var2.x();
                                                if (e4Var2.V() == 1) {
                                                    z10 = true;
                                                } else {
                                                    z10 = z8;
                                                }
                                                if (z10) {
                                                    long jIntValue3 = ((Integer) e0.f35501w0.a(null)).intValue();
                                                    long jNextInt3 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                                    j1Var4.G.getClass();
                                                    jMax = Math.max(500L, ((jIntValue3 * 1000) + jNextInt3) - SystemClock.elapsedRealtime());
                                                    if (jMax > 500) {
                                                        j1.l(t0Var);
                                                        xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                                    }
                                                    j1.k(k2Var);
                                                    k2Var.x();
                                                    if (k2Var.H == null) {
                                                        k2Var.H = new z1(k2Var, j1Var3, 0);
                                                    }
                                                    k2Var.H.b(jMax);
                                                }
                                            }
                                            a1Var.K.b(true);
                                            return;
                                        }
                                        j1.k(k2Var);
                                        z8 = false;
                                        k2Var.V(new v1(-10), false);
                                    }
                                    v1Var = null;
                                    if (v1Var != null) {
                                        j1.k(k2Var);
                                        k2Var.V(v1Var, true);
                                    } else {
                                        v1Var = v1VarF;
                                    }
                                    j1.k(k2Var);
                                    j1Var3 = (j1) k2Var.f20791a;
                                    k2Var.Z(v1Var);
                                    a1Var.x();
                                    int i15 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                                    s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                                    if (s1VarP3 != s1Var) {
                                        j1.l(t0Var4);
                                        xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                                    }
                                    s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                                    if (s1VarP4 == s1Var) {
                                        if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                            j1.k(k2Var);
                                            k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                        }
                                    } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                        j1.k(k2Var);
                                        k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                    }
                                    boolM = gVar.M("google_analytics_tcf_data_enabled");
                                    if (boolM != null) {
                                        j1.l(t0Var4);
                                        xsVar.e("TCF client enabled.");
                                        j1.k(k2Var);
                                        k2Var.x();
                                        t0 t0Var15 = j1Var3.f35599f;
                                        j1.l(t0Var15);
                                        t0Var15.I.e("Register tcfPrefChangeListener.");
                                        if (k2Var.P == null) {
                                            k2Var.Q = new z1(k2Var, j1Var3, 2);
                                            k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                    k2 k2Var2 = k2Var;
                                                    k2Var2.getClass();
                                                    if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                        t0 t0Var16 = ((j1) k2Var2.f20791a).f35599f;
                                                        j1.l(t0Var16);
                                                        t0Var16.J.e("IABTCF_TCString change picked up in listener.");
                                                        z1 z1Var = k2Var2.Q;
                                                        w8.z.h(z1Var);
                                                        z1Var.b(500L);
                                                    }
                                                }
                                            };
                                        }
                                        a1 a1Var7 = j1Var3.f35598e;
                                        j1.j(a1Var7);
                                        a1Var7.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                        j1.k(k2Var);
                                        k2Var.E();
                                    } else {
                                        j1.l(t0Var4);
                                        xsVar.e("TCF client enabled.");
                                        j1.k(k2Var);
                                        k2Var.x();
                                        t0 t0Var16 = j1Var3.f35599f;
                                        j1.l(t0Var16);
                                        t0Var16.I.e("Register tcfPrefChangeListener.");
                                        if (k2Var.P == null) {
                                            k2Var.Q = new z1(k2Var, j1Var3, 2);
                                            k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                    k2 k2Var2 = k2Var;
                                                    k2Var2.getClass();
                                                    if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                        t0 t0Var17 = ((j1) k2Var2.f20791a).f35599f;
                                                        j1.l(t0Var17);
                                                        t0Var17.J.e("IABTCF_TCString change picked up in listener.");
                                                        z1 z1Var = k2Var2.Q;
                                                        w8.z.h(z1Var);
                                                        z1Var.b(500L);
                                                    }
                                                }
                                            };
                                        }
                                        a1 a1Var8 = j1Var3.f35598e;
                                        j1.j(a1Var8);
                                        a1Var8.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                        j1.k(k2Var);
                                        k2Var.E();
                                    }
                                    z0Var = a1Var.f35356f;
                                    if (z0Var.a() == 0) {
                                        j1.l(t0Var4);
                                        xsVar3.f(Long.valueOf(j), "Persisting first open");
                                        z0Var.b(j);
                                    }
                                    j1.k(k2Var);
                                    aVar = k2Var.M;
                                    if (aVar.A()) {
                                        a1 a1Var9 = ((j1) aVar.f28395b).f35598e;
                                        j1.j(a1Var9);
                                        a1Var9.S.o(null);
                                    }
                                    if (j1Var2.e()) {
                                        if (j1Var2.a()) {
                                            e4Var2 = e4Var;
                                            if (e4Var2.b0("android.permission.INTERNET")) {
                                                j1.l(t0Var4);
                                                xsVar6 = xsVar5;
                                                xsVar6.e("App is missing INTERNET permission");
                                            } else {
                                                xsVar6 = xsVar5;
                                            }
                                            if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                                j1.l(t0Var4);
                                                xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                            }
                                            j1Var4 = j1Var2;
                                            context = j1Var4.f35593a;
                                            if (!d9.b.a(context).d()) {
                                                if (!e4.t0(context)) {
                                                    j1.l(t0Var4);
                                                    xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                                }
                                                if (!e4.U(context)) {
                                                    j1.l(t0Var4);
                                                    xsVar6.e("AppMeasurementService not registered/enabled");
                                                }
                                            }
                                            j1.l(t0Var4);
                                            xsVar6.e("Uploading is not possible. App measurement disabled");
                                        } else {
                                            j1Var4 = j1Var2;
                                            e4Var2 = e4Var;
                                        }
                                        t0Var = t0Var4;
                                    } else {
                                        j1Var4 = j1Var2;
                                        e4Var2 = e4Var;
                                        if (TextUtils.isEmpty(j1Var4.q().F())) {
                                            String strF5 = j1Var4.q().F();
                                            a1Var.x();
                                            String string5 = a1Var.B().getString("gmp_app_id", null);
                                            zIsEmpty = TextUtils.isEmpty(strF5);
                                            boolean zIsEmpty4 = TextUtils.isEmpty(string5);
                                            if (zIsEmpty) {
                                                zVar2 = zVar;
                                            } else {
                                                zVar2 = zVar;
                                            }
                                            String strF6 = j1Var4.q().F();
                                            a1Var.x();
                                            SharedPreferences.Editor editorEdit6 = a1Var.B().edit();
                                            editorEdit6.putString("gmp_app_id", strF6);
                                            editorEdit6.apply();
                                        } else {
                                            zVar2 = zVar;
                                        }
                                        if (!a1Var.F().i(u1Var)) {
                                            zVar2.o(null);
                                        }
                                        j1.k(k2Var);
                                        k2Var.C.set(zVar2.n());
                                        j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                        t0Var = t0Var4;
                                        if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                            zA = j1Var4.a();
                                            sharedPreferences = a1Var.f35353c;
                                            if (sharedPreferences == null) {
                                                zContains = z8;
                                            } else {
                                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                                            }
                                            if (!zContains) {
                                                a1Var.G(!zA);
                                            }
                                            if (zA) {
                                                j1.k(k2Var);
                                                k2Var.L();
                                            }
                                            k3 k3Var4 = j1Var4.D;
                                            j1.k(k3Var4);
                                            k3Var4.f35616e.n();
                                            j1Var4.o().B(new AtomicReference());
                                            j1Var4.o().D(a1Var.U.o());
                                        }
                                    }
                                    r4.a();
                                    if (gVar.K(null, e0.P0)) {
                                        e4Var2.x();
                                        if (e4Var2.V() == 1) {
                                            z10 = true;
                                        } else {
                                            z10 = z8;
                                        }
                                        if (z10) {
                                            long jIntValue4 = ((Integer) e0.f35501w0.a(null)).intValue();
                                            long jNextInt4 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                            j1Var4.G.getClass();
                                            jMax = Math.max(500L, ((jIntValue4 * 1000) + jNextInt4) - SystemClock.elapsedRealtime());
                                            if (jMax > 500) {
                                                j1.l(t0Var);
                                                xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                            }
                                            j1.k(k2Var);
                                            k2Var.x();
                                            if (k2Var.H == null) {
                                                k2Var.H = new z1(k2Var, j1Var3, 0);
                                            }
                                            k2Var.H.b(jMax);
                                        }
                                    }
                                    a1Var.K.b(true);
                                    return;
                                }
                                t0 t0Var17 = j1Var.f35599f;
                                j1.l(t0Var17);
                                t0Var17.f35750f.e("Failed to load metadata: Metadata bundle is null");
                                numValueOf = null;
                                if (numValueOf != null) {
                                    stringArray = j1Var.f35593a.getResources().getStringArray(numValueOf.intValue());
                                    if (stringArray == null) {
                                        listAsList = Arrays.asList(stringArray);
                                        break;
                                    }
                                }
                                if (listAsList != null) {
                                    m0Var2.G = listAsList;
                                } else if (listAsList.isEmpty()) {
                                    j1.l(t0Var7);
                                    t0Var7.G.e("Safelisted event list is empty. Ignoring");
                                } else {
                                    it = listAsList.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            str6 = (String) it.next();
                                            e4Var3 = j1Var8.E;
                                            j1.j(e4Var3);
                                        } else {
                                            m0Var2.G = listAsList;
                                        }
                                    } while (e4Var3.C0("safelisted event", str6));
                                }
                                if (packageManager != null) {
                                    m0Var2.J = d9.a.n(context2) ? 1 : 0;
                                } else {
                                    m0Var2.J = 0;
                                }
                                ((j1) m0Var2.f20791a).Y.incrementAndGet();
                                m0Var2.f35533b = true;
                                o2Var = new o2(j1Var6);
                                o2Var.z();
                                j1Var6.Q = o2Var;
                                if (!o2Var.f35533b) {
                                    throw new IllegalStateException(str);
                                }
                                o2Var.f35666c = (JobScheduler) ((j1) o2Var.f20791a).f35593a.getSystemService("jobscheduler");
                                ((j1) o2Var.f20791a).Y.incrementAndGet();
                                o2Var.f35533b = true;
                                j1.l(t0Var4);
                                xsVar = t0Var4.I;
                                xsVar2 = t0Var4.H;
                                xsVar3 = t0Var4.J;
                                xsVar4 = t0Var4.f35750f;
                                gVar.E();
                                xsVar2.f(161000L, "App measurement initialized, version");
                                j1.l(t0Var4);
                                xsVar2.e("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                                strE = m0Var.E();
                                if (e4Var4.d0(strE, gVar.f35530c)) {
                                    j1.l(t0Var4);
                                    xsVar2.e("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                } else {
                                    j1.l(t0Var4);
                                    xsVar2.e("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strE)));
                                }
                                j1.l(t0Var4);
                                xsVar.e("Debug-level message logging enabled");
                                i10 = j1Var6.W;
                                atomicInteger = j1Var6.Y;
                                if (i10 != atomicInteger.get()) {
                                    j1.l(t0Var4);
                                    xsVar4.g("Not all components initialized", Integer.valueOf(j1Var6.W), Integer.valueOf(atomicInteger.get()));
                                }
                                j1Var6.R = true;
                                j = j1Var6.Z;
                                u1Var = u1.ANALYTICS_STORAGE;
                                k2Var = j1Var6.I;
                                h1 h1Var5 = j1Var6.C;
                                j1.l(h1Var5);
                                h1Var5.x();
                                j1.g(j1Var6.Q);
                                iD2 = j1Var6.Q.D();
                                r4.a();
                                zK = gVar.K(null, e0.P0);
                                if (iD2 == 2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (zK) {
                                    e4Var4.x();
                                    if (e4Var4.V() == 1) {
                                        e4Var4.x();
                                        IntentFilter intentFilter4 = new IntentFilter();
                                        intentFilter4.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                        intentFilter4.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                        z11 = z2;
                                        xsVar5 = xsVar4;
                                        u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter4, 2);
                                        t0 t0Var18 = j1Var7.f35599f;
                                        j1.l(t0Var18);
                                        t0Var18.I.e("Registered app receiver");
                                        if (z11) {
                                            j1.g(j1Var6.Q);
                                            j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                        }
                                    } else if (z2) {
                                        z2 = true;
                                        e4Var4.x();
                                        IntentFilter intentFilter5 = new IntentFilter();
                                        intentFilter5.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                        intentFilter5.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                        z11 = z2;
                                        xsVar5 = xsVar4;
                                        u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter5, 2);
                                        t0 t0Var19 = j1Var7.f35599f;
                                        j1.l(t0Var19);
                                        t0Var19.I.e("Registered app receiver");
                                        if (z11) {
                                            j1.g(j1Var6.Q);
                                            j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                        }
                                    } else {
                                        xsVar5 = xsVar4;
                                    }
                                } else if (z2) {
                                    z2 = true;
                                    e4Var4.x();
                                    IntentFilter intentFilter6 = new IntentFilter();
                                    intentFilter6.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                    intentFilter6.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                    z11 = z2;
                                    xsVar5 = xsVar4;
                                    u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter6, 2);
                                    t0 t0Var110 = j1Var7.f35599f;
                                    j1.l(t0Var110);
                                    t0Var110.I.e("Registered app receiver");
                                    if (z11) {
                                        j1.g(j1Var6.Q);
                                        j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                    }
                                } else {
                                    xsVar5 = xsVar4;
                                }
                                zVar = a1Var.C;
                                v1VarF = a1Var.F();
                                i11 = v1VarF.f35783b;
                                s1VarP = gVar.P("google_analytics_default_allow_ad_storage", false);
                                s1VarP2 = gVar.P("google_analytics_default_allow_analytics_storage", false);
                                s1Var = s1.UNINITIALIZED;
                                if (s1VarP == s1Var) {
                                    j1Var2 = j1Var6;
                                    e4Var = e4Var4;
                                    if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                                        if (TextUtils.isEmpty(j1Var2.q().F())) {
                                            if (i11 == 0) {
                                            }
                                            j1.k(k2Var);
                                            z8 = false;
                                            k2Var.V(new v1(-10), false);
                                        } else {
                                            z8 = false;
                                        }
                                        v1Var = null;
                                        if (v1Var != null) {
                                            j1.k(k2Var);
                                            k2Var.V(v1Var, true);
                                        } else {
                                            v1Var = v1VarF;
                                        }
                                        j1.k(k2Var);
                                        j1Var3 = (j1) k2Var.f20791a;
                                        k2Var.Z(v1Var);
                                        a1Var.x();
                                        int i16 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                                        s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                                        if (s1VarP3 != s1Var) {
                                            j1.l(t0Var4);
                                            xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                                        }
                                        s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                                        if (s1VarP4 == s1Var) {
                                            if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                                j1.k(k2Var);
                                                k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                            }
                                        } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                            j1.k(k2Var);
                                            k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                        }
                                        boolM = gVar.M("google_analytics_tcf_data_enabled");
                                        if (boolM != null) {
                                            j1.l(t0Var4);
                                            xsVar.e("TCF client enabled.");
                                            j1.k(k2Var);
                                            k2Var.x();
                                            t0 t0Var111 = j1Var3.f35599f;
                                            j1.l(t0Var111);
                                            t0Var111.I.e("Register tcfPrefChangeListener.");
                                            if (k2Var.P == null) {
                                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                        k2 k2Var2 = k2Var;
                                                        k2Var2.getClass();
                                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                            t0 t0Var112 = ((j1) k2Var2.f20791a).f35599f;
                                                            j1.l(t0Var112);
                                                            t0Var112.J.e("IABTCF_TCString change picked up in listener.");
                                                            z1 z1Var = k2Var2.Q;
                                                            w8.z.h(z1Var);
                                                            z1Var.b(500L);
                                                        }
                                                    }
                                                };
                                            }
                                            a1 a1Var10 = j1Var3.f35598e;
                                            j1.j(a1Var10);
                                            a1Var10.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                            j1.k(k2Var);
                                            k2Var.E();
                                        } else {
                                            j1.l(t0Var4);
                                            xsVar.e("TCF client enabled.");
                                            j1.k(k2Var);
                                            k2Var.x();
                                            t0 t0Var112 = j1Var3.f35599f;
                                            j1.l(t0Var112);
                                            t0Var112.I.e("Register tcfPrefChangeListener.");
                                            if (k2Var.P == null) {
                                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                        k2 k2Var2 = k2Var;
                                                        k2Var2.getClass();
                                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                            t0 t0Var113 = ((j1) k2Var2.f20791a).f35599f;
                                                            j1.l(t0Var113);
                                                            t0Var113.J.e("IABTCF_TCString change picked up in listener.");
                                                            z1 z1Var = k2Var2.Q;
                                                            w8.z.h(z1Var);
                                                            z1Var.b(500L);
                                                        }
                                                    }
                                                };
                                            }
                                            a1 a1Var11 = j1Var3.f35598e;
                                            j1.j(a1Var11);
                                            a1Var11.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                            j1.k(k2Var);
                                            k2Var.E();
                                        }
                                        z0Var = a1Var.f35356f;
                                        if (z0Var.a() == 0) {
                                            j1.l(t0Var4);
                                            xsVar3.f(Long.valueOf(j), "Persisting first open");
                                            z0Var.b(j);
                                        }
                                        j1.k(k2Var);
                                        aVar = k2Var.M;
                                        if (aVar.A()) {
                                            a1 a1Var12 = ((j1) aVar.f28395b).f35598e;
                                            j1.j(a1Var12);
                                            a1Var12.S.o(null);
                                        }
                                        if (j1Var2.e()) {
                                            if (j1Var2.a()) {
                                                e4Var2 = e4Var;
                                                if (e4Var2.b0("android.permission.INTERNET")) {
                                                    j1.l(t0Var4);
                                                    xsVar6 = xsVar5;
                                                    xsVar6.e("App is missing INTERNET permission");
                                                } else {
                                                    xsVar6 = xsVar5;
                                                }
                                                if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                                    j1.l(t0Var4);
                                                    xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                                }
                                                j1Var4 = j1Var2;
                                                context = j1Var4.f35593a;
                                                if (!d9.b.a(context).d()) {
                                                    if (!e4.t0(context)) {
                                                        j1.l(t0Var4);
                                                        xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                                    }
                                                    if (!e4.U(context)) {
                                                        j1.l(t0Var4);
                                                        xsVar6.e("AppMeasurementService not registered/enabled");
                                                    }
                                                }
                                                j1.l(t0Var4);
                                                xsVar6.e("Uploading is not possible. App measurement disabled");
                                            } else {
                                                j1Var4 = j1Var2;
                                                e4Var2 = e4Var;
                                            }
                                            t0Var = t0Var4;
                                        } else {
                                            j1Var4 = j1Var2;
                                            e4Var2 = e4Var;
                                            if (TextUtils.isEmpty(j1Var4.q().F())) {
                                                String strF7 = j1Var4.q().F();
                                                a1Var.x();
                                                String string6 = a1Var.B().getString("gmp_app_id", null);
                                                zIsEmpty = TextUtils.isEmpty(strF7);
                                                boolean zIsEmpty5 = TextUtils.isEmpty(string6);
                                                if (zIsEmpty) {
                                                    zVar2 = zVar;
                                                } else {
                                                    zVar2 = zVar;
                                                }
                                                String strF8 = j1Var4.q().F();
                                                a1Var.x();
                                                SharedPreferences.Editor editorEdit7 = a1Var.B().edit();
                                                editorEdit7.putString("gmp_app_id", strF8);
                                                editorEdit7.apply();
                                            } else {
                                                zVar2 = zVar;
                                            }
                                            if (!a1Var.F().i(u1Var)) {
                                                zVar2.o(null);
                                            }
                                            j1.k(k2Var);
                                            k2Var.C.set(zVar2.n());
                                            j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                            t0Var = t0Var4;
                                            if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                                zA = j1Var4.a();
                                                sharedPreferences = a1Var.f35353c;
                                                if (sharedPreferences == null) {
                                                    zContains = z8;
                                                } else {
                                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                }
                                                if (!zContains) {
                                                    a1Var.G(!zA);
                                                }
                                                if (zA) {
                                                    j1.k(k2Var);
                                                    k2Var.L();
                                                }
                                                k3 k3Var5 = j1Var4.D;
                                                j1.k(k3Var5);
                                                k3Var5.f35616e.n();
                                                j1Var4.o().B(new AtomicReference());
                                                j1Var4.o().D(a1Var.U.o());
                                            }
                                        }
                                        r4.a();
                                        if (gVar.K(null, e0.P0)) {
                                            e4Var2.x();
                                            if (e4Var2.V() == 1) {
                                                z10 = true;
                                            } else {
                                                z10 = z8;
                                            }
                                            if (z10) {
                                                long jIntValue5 = ((Integer) e0.f35501w0.a(null)).intValue();
                                                long jNextInt5 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                                j1Var4.G.getClass();
                                                jMax = Math.max(500L, ((jIntValue5 * 1000) + jNextInt5) - SystemClock.elapsedRealtime());
                                                if (jMax > 500) {
                                                    j1.l(t0Var);
                                                    xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                                }
                                                j1.k(k2Var);
                                                k2Var.x();
                                                if (k2Var.H == null) {
                                                    k2Var.H = new z1(k2Var, j1Var3, 0);
                                                }
                                                k2Var.H.b(jMax);
                                            }
                                        }
                                        a1Var.K.b(true);
                                        return;
                                    }
                                    EnumMap enumMap3 = new EnumMap(u1.class);
                                    enumMap3.put(u1.AD_STORAGE, s1VarP);
                                    enumMap3.put(u1Var, s1VarP2);
                                    v1Var = new v1(enumMap3, -10);
                                } else {
                                    j1Var2 = j1Var6;
                                    e4Var = e4Var4;
                                    if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                                        if (TextUtils.isEmpty(j1Var2.q().F())) {
                                            if (i11 == 0) {
                                            }
                                            j1.k(k2Var);
                                            z8 = false;
                                            k2Var.V(new v1(-10), false);
                                        } else {
                                            z8 = false;
                                        }
                                        v1Var = null;
                                        if (v1Var != null) {
                                            j1.k(k2Var);
                                            k2Var.V(v1Var, true);
                                        } else {
                                            v1Var = v1VarF;
                                        }
                                        j1.k(k2Var);
                                        j1Var3 = (j1) k2Var.f20791a;
                                        k2Var.Z(v1Var);
                                        a1Var.x();
                                        int i17 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                                        s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                                        if (s1VarP3 != s1Var) {
                                            j1.l(t0Var4);
                                            xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                                        }
                                        s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                                        if (s1VarP4 == s1Var) {
                                            if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                                j1.k(k2Var);
                                                k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                            }
                                        } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                            j1.k(k2Var);
                                            k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                        }
                                        boolM = gVar.M("google_analytics_tcf_data_enabled");
                                        if (boolM != null) {
                                            j1.l(t0Var4);
                                            xsVar.e("TCF client enabled.");
                                            j1.k(k2Var);
                                            k2Var.x();
                                            t0 t0Var113 = j1Var3.f35599f;
                                            j1.l(t0Var113);
                                            t0Var113.I.e("Register tcfPrefChangeListener.");
                                            if (k2Var.P == null) {
                                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                        k2 k2Var2 = k2Var;
                                                        k2Var2.getClass();
                                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                            t0 t0Var114 = ((j1) k2Var2.f20791a).f35599f;
                                                            j1.l(t0Var114);
                                                            t0Var114.J.e("IABTCF_TCString change picked up in listener.");
                                                            z1 z1Var = k2Var2.Q;
                                                            w8.z.h(z1Var);
                                                            z1Var.b(500L);
                                                        }
                                                    }
                                                };
                                            }
                                            a1 a1Var13 = j1Var3.f35598e;
                                            j1.j(a1Var13);
                                            a1Var13.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                            j1.k(k2Var);
                                            k2Var.E();
                                        } else {
                                            j1.l(t0Var4);
                                            xsVar.e("TCF client enabled.");
                                            j1.k(k2Var);
                                            k2Var.x();
                                            t0 t0Var114 = j1Var3.f35599f;
                                            j1.l(t0Var114);
                                            t0Var114.I.e("Register tcfPrefChangeListener.");
                                            if (k2Var.P == null) {
                                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                        k2 k2Var2 = k2Var;
                                                        k2Var2.getClass();
                                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                            t0 t0Var115 = ((j1) k2Var2.f20791a).f35599f;
                                                            j1.l(t0Var115);
                                                            t0Var115.J.e("IABTCF_TCString change picked up in listener.");
                                                            z1 z1Var = k2Var2.Q;
                                                            w8.z.h(z1Var);
                                                            z1Var.b(500L);
                                                        }
                                                    }
                                                };
                                            }
                                            a1 a1Var14 = j1Var3.f35598e;
                                            j1.j(a1Var14);
                                            a1Var14.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                            j1.k(k2Var);
                                            k2Var.E();
                                        }
                                        z0Var = a1Var.f35356f;
                                        if (z0Var.a() == 0) {
                                            j1.l(t0Var4);
                                            xsVar3.f(Long.valueOf(j), "Persisting first open");
                                            z0Var.b(j);
                                        }
                                        j1.k(k2Var);
                                        aVar = k2Var.M;
                                        if (aVar.A()) {
                                            a1 a1Var15 = ((j1) aVar.f28395b).f35598e;
                                            j1.j(a1Var15);
                                            a1Var15.S.o(null);
                                        }
                                        if (j1Var2.e()) {
                                            if (j1Var2.a()) {
                                                e4Var2 = e4Var;
                                                if (e4Var2.b0("android.permission.INTERNET")) {
                                                    j1.l(t0Var4);
                                                    xsVar6 = xsVar5;
                                                    xsVar6.e("App is missing INTERNET permission");
                                                } else {
                                                    xsVar6 = xsVar5;
                                                }
                                                if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                                    j1.l(t0Var4);
                                                    xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                                }
                                                j1Var4 = j1Var2;
                                                context = j1Var4.f35593a;
                                                if (!d9.b.a(context).d()) {
                                                    if (!e4.t0(context)) {
                                                        j1.l(t0Var4);
                                                        xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                                    }
                                                    if (!e4.U(context)) {
                                                        j1.l(t0Var4);
                                                        xsVar6.e("AppMeasurementService not registered/enabled");
                                                    }
                                                }
                                                j1.l(t0Var4);
                                                xsVar6.e("Uploading is not possible. App measurement disabled");
                                            } else {
                                                j1Var4 = j1Var2;
                                                e4Var2 = e4Var;
                                            }
                                            t0Var = t0Var4;
                                        } else {
                                            j1Var4 = j1Var2;
                                            e4Var2 = e4Var;
                                            if (TextUtils.isEmpty(j1Var4.q().F())) {
                                                String strF9 = j1Var4.q().F();
                                                a1Var.x();
                                                String string7 = a1Var.B().getString("gmp_app_id", null);
                                                zIsEmpty = TextUtils.isEmpty(strF9);
                                                boolean zIsEmpty6 = TextUtils.isEmpty(string7);
                                                if (zIsEmpty) {
                                                    zVar2 = zVar;
                                                } else {
                                                    zVar2 = zVar;
                                                }
                                                String strF10 = j1Var4.q().F();
                                                a1Var.x();
                                                SharedPreferences.Editor editorEdit8 = a1Var.B().edit();
                                                editorEdit8.putString("gmp_app_id", strF10);
                                                editorEdit8.apply();
                                            } else {
                                                zVar2 = zVar;
                                            }
                                            if (!a1Var.F().i(u1Var)) {
                                                zVar2.o(null);
                                            }
                                            j1.k(k2Var);
                                            k2Var.C.set(zVar2.n());
                                            j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                            t0Var = t0Var4;
                                            if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                                zA = j1Var4.a();
                                                sharedPreferences = a1Var.f35353c;
                                                if (sharedPreferences == null) {
                                                    zContains = z8;
                                                } else {
                                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                }
                                                if (!zContains) {
                                                    a1Var.G(!zA);
                                                }
                                                if (zA) {
                                                    j1.k(k2Var);
                                                    k2Var.L();
                                                }
                                                k3 k3Var6 = j1Var4.D;
                                                j1.k(k3Var6);
                                                k3Var6.f35616e.n();
                                                j1Var4.o().B(new AtomicReference());
                                                j1Var4.o().D(a1Var.U.o());
                                            }
                                        }
                                        r4.a();
                                        if (gVar.K(null, e0.P0)) {
                                            e4Var2.x();
                                            if (e4Var2.V() == 1) {
                                                z10 = true;
                                            } else {
                                                z10 = z8;
                                            }
                                            if (z10) {
                                                long jIntValue6 = ((Integer) e0.f35501w0.a(null)).intValue();
                                                long jNextInt6 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                                j1Var4.G.getClass();
                                                jMax = Math.max(500L, ((jIntValue6 * 1000) + jNextInt6) - SystemClock.elapsedRealtime());
                                                if (jMax > 500) {
                                                    j1.l(t0Var);
                                                    xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                                }
                                                j1.k(k2Var);
                                                k2Var.x();
                                                if (k2Var.H == null) {
                                                    k2Var.H = new z1(k2Var, j1Var3, 0);
                                                }
                                                k2Var.H.b(jMax);
                                            }
                                        }
                                        a1Var.K.b(true);
                                        return;
                                    }
                                    EnumMap enumMap4 = new EnumMap(u1.class);
                                    enumMap4.put(u1.AD_STORAGE, s1VarP);
                                    enumMap4.put(u1Var, s1VarP2);
                                    v1Var = new v1(enumMap4, -10);
                                }
                                z8 = false;
                                if (v1Var != null) {
                                    j1.k(k2Var);
                                    k2Var.V(v1Var, true);
                                } else {
                                    v1Var = v1VarF;
                                }
                                j1.k(k2Var);
                                j1Var3 = (j1) k2Var.f20791a;
                                k2Var.Z(v1Var);
                                a1Var.x();
                                int i18 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                                s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                                if (s1VarP3 != s1Var) {
                                    j1.l(t0Var4);
                                    xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                                }
                                s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                                if (s1VarP4 == s1Var) {
                                    if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                        j1.k(k2Var);
                                        k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                    }
                                } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                    j1.k(k2Var);
                                    k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                }
                                boolM = gVar.M("google_analytics_tcf_data_enabled");
                                if (boolM != null) {
                                    j1.l(t0Var4);
                                    xsVar.e("TCF client enabled.");
                                    j1.k(k2Var);
                                    k2Var.x();
                                    t0 t0Var115 = j1Var3.f35599f;
                                    j1.l(t0Var115);
                                    t0Var115.I.e("Register tcfPrefChangeListener.");
                                    if (k2Var.P == null) {
                                        k2Var.Q = new z1(k2Var, j1Var3, 2);
                                        k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                k2 k2Var2 = k2Var;
                                                k2Var2.getClass();
                                                if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                    t0 t0Var116 = ((j1) k2Var2.f20791a).f35599f;
                                                    j1.l(t0Var116);
                                                    t0Var116.J.e("IABTCF_TCString change picked up in listener.");
                                                    z1 z1Var = k2Var2.Q;
                                                    w8.z.h(z1Var);
                                                    z1Var.b(500L);
                                                }
                                            }
                                        };
                                    }
                                    a1 a1Var16 = j1Var3.f35598e;
                                    j1.j(a1Var16);
                                    a1Var16.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                    j1.k(k2Var);
                                    k2Var.E();
                                } else {
                                    j1.l(t0Var4);
                                    xsVar.e("TCF client enabled.");
                                    j1.k(k2Var);
                                    k2Var.x();
                                    t0 t0Var116 = j1Var3.f35599f;
                                    j1.l(t0Var116);
                                    t0Var116.I.e("Register tcfPrefChangeListener.");
                                    if (k2Var.P == null) {
                                        k2Var.Q = new z1(k2Var, j1Var3, 2);
                                        k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                k2 k2Var2 = k2Var;
                                                k2Var2.getClass();
                                                if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                    t0 t0Var117 = ((j1) k2Var2.f20791a).f35599f;
                                                    j1.l(t0Var117);
                                                    t0Var117.J.e("IABTCF_TCString change picked up in listener.");
                                                    z1 z1Var = k2Var2.Q;
                                                    w8.z.h(z1Var);
                                                    z1Var.b(500L);
                                                }
                                            }
                                        };
                                    }
                                    a1 a1Var17 = j1Var3.f35598e;
                                    j1.j(a1Var17);
                                    a1Var17.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                    j1.k(k2Var);
                                    k2Var.E();
                                }
                                z0Var = a1Var.f35356f;
                                if (z0Var.a() == 0) {
                                    j1.l(t0Var4);
                                    xsVar3.f(Long.valueOf(j), "Persisting first open");
                                    z0Var.b(j);
                                }
                                j1.k(k2Var);
                                aVar = k2Var.M;
                                if (aVar.A()) {
                                    a1 a1Var18 = ((j1) aVar.f28395b).f35598e;
                                    j1.j(a1Var18);
                                    a1Var18.S.o(null);
                                }
                                if (j1Var2.e()) {
                                    if (j1Var2.a()) {
                                        e4Var2 = e4Var;
                                        if (e4Var2.b0("android.permission.INTERNET")) {
                                            j1.l(t0Var4);
                                            xsVar6 = xsVar5;
                                            xsVar6.e("App is missing INTERNET permission");
                                        } else {
                                            xsVar6 = xsVar5;
                                        }
                                        if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                            j1.l(t0Var4);
                                            xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                        }
                                        j1Var4 = j1Var2;
                                        context = j1Var4.f35593a;
                                        if (!d9.b.a(context).d()) {
                                            if (!e4.t0(context)) {
                                                j1.l(t0Var4);
                                                xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                            }
                                            if (!e4.U(context)) {
                                                j1.l(t0Var4);
                                                xsVar6.e("AppMeasurementService not registered/enabled");
                                            }
                                        }
                                        j1.l(t0Var4);
                                        xsVar6.e("Uploading is not possible. App measurement disabled");
                                    } else {
                                        j1Var4 = j1Var2;
                                        e4Var2 = e4Var;
                                    }
                                    t0Var = t0Var4;
                                } else {
                                    j1Var4 = j1Var2;
                                    e4Var2 = e4Var;
                                    if (TextUtils.isEmpty(j1Var4.q().F())) {
                                        String strF11 = j1Var4.q().F();
                                        a1Var.x();
                                        String string8 = a1Var.B().getString("gmp_app_id", null);
                                        zIsEmpty = TextUtils.isEmpty(strF11);
                                        boolean zIsEmpty7 = TextUtils.isEmpty(string8);
                                        if (zIsEmpty) {
                                            zVar2 = zVar;
                                        } else {
                                            zVar2 = zVar;
                                        }
                                        String strF12 = j1Var4.q().F();
                                        a1Var.x();
                                        SharedPreferences.Editor editorEdit9 = a1Var.B().edit();
                                        editorEdit9.putString("gmp_app_id", strF12);
                                        editorEdit9.apply();
                                    } else {
                                        zVar2 = zVar;
                                    }
                                    if (!a1Var.F().i(u1Var)) {
                                        zVar2.o(null);
                                    }
                                    j1.k(k2Var);
                                    k2Var.C.set(zVar2.n());
                                    j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                    t0Var = t0Var4;
                                    if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                        zA = j1Var4.a();
                                        sharedPreferences = a1Var.f35353c;
                                        if (sharedPreferences == null) {
                                            zContains = z8;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (!zContains) {
                                            a1Var.G(!zA);
                                        }
                                        if (zA) {
                                            j1.k(k2Var);
                                            k2Var.L();
                                        }
                                        k3 k3Var7 = j1Var4.D;
                                        j1.k(k3Var7);
                                        k3Var7.f35616e.n();
                                        j1Var4.o().B(new AtomicReference());
                                        j1Var4.o().D(a1Var.U.o());
                                    }
                                }
                                r4.a();
                                if (gVar.K(null, e0.P0)) {
                                    e4Var2.x();
                                    if (e4Var2.V() == 1) {
                                        z10 = true;
                                    } else {
                                        z10 = z8;
                                    }
                                    if (z10) {
                                        long jIntValue7 = ((Integer) e0.f35501w0.a(null)).intValue();
                                        long jNextInt7 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                        j1Var4.G.getClass();
                                        jMax = Math.max(500L, ((jIntValue7 * 1000) + jNextInt7) - SystemClock.elapsedRealtime());
                                        if (jMax > 500) {
                                            j1.l(t0Var);
                                            xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                        }
                                        j1.k(k2Var);
                                        k2Var.x();
                                        if (k2Var.H == null) {
                                            k2Var.H = new z1(k2Var, j1Var3, 0);
                                        }
                                        k2Var.H.b(jMax);
                                    }
                                }
                                a1Var.K.b(true);
                                return;
                            }
                            str8 = "manual_install";
                            packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                            if (packageInfo != null) {
                                applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                                if (!TextUtils.isEmpty(applicationLabel)) {
                                    string = applicationLabel.toString();
                                } else {
                                    string = str2;
                                }
                                str5 = packageInfo.versionName;
                                i4 = packageInfo.versionCode;
                                str4 = installerPackageName;
                            }
                            break;
                        } catch (PackageManager.NameNotFoundException unused5) {
                            str3 = str2;
                        }
                        installerPackageName = str8;
                        m0Var2.f35627c = packageName;
                        m0Var2.f35630f = str4;
                        m0Var2.f35628d = str5;
                        m0Var2.f35629e = i4;
                        m0Var2.C = string;
                        m0Var2.D = 0L;
                        iD = j1Var8.d();
                        if (iD == 0) {
                            j1.l(t0Var7);
                            t0Var7.J.e("App measurement collection enabled");
                        } else if (iD == 1) {
                            j1.l(t0Var7);
                            t0Var7.H.e("App measurement deactivated via the manifest");
                        } else if (iD == 3) {
                            j1.l(t0Var7);
                            t0Var7.H.e("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                        } else if (iD == 4) {
                            j1.l(t0Var7);
                            t0Var7.H.e("App measurement disabled via the manifest");
                        } else if (iD == 6) {
                            j1.l(t0Var7);
                            t0Var7.G.e("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                        } else if (iD == 7) {
                            j1.l(t0Var7);
                            t0Var7.H.e("App measurement disabled via the global data collection setting");
                        } else if (iD != 8) {
                            j1.l(t0Var7);
                            t0Var7.H.e("App measurement disabled");
                            j1.l(t0Var7);
                            t0Var7.C.e("Invalid scion state in identity");
                        } else {
                            j1.l(t0Var7);
                            t0Var7.H.e("App measurement disabled due to denied storage consent");
                        }
                        m0Var2.K = "";
                        strB = m0Var2.I;
                        if (TextUtils.isEmpty(strB)) {
                            strB = w1.b(context2, j1Var8.L);
                        }
                        if (!TextUtils.isEmpty(strB)) {
                            str7 = strB;
                        }
                        m0Var2.K = str7;
                        if (iD == 0) {
                            j1.l(t0Var7);
                            t0Var7.J.g("App measurement enabled for app package, google app id", m0Var2.f35627c, m0Var2.K);
                            break;
                        }
                        listAsList = null;
                        m0Var2.G = null;
                        x9.g gVar3 = j1Var8.f35597d;
                        j1Var = (j1) gVar3.f20791a;
                        w8.z.e("analytics.safelisted_events");
                        bundleL = gVar3.L();
                        if (bundleL != null) {
                            if (bundleL.containsKey("analytics.safelisted_events")) {
                                numValueOf = Integer.valueOf(bundleL.getInt("analytics.safelisted_events"));
                            }
                            if (numValueOf != null) {
                                stringArray = j1Var.f35593a.getResources().getStringArray(numValueOf.intValue());
                                if (stringArray == null) {
                                    listAsList = Arrays.asList(stringArray);
                                    break;
                                }
                            }
                            if (listAsList != null) {
                                m0Var2.G = listAsList;
                            } else if (listAsList.isEmpty()) {
                                j1.l(t0Var7);
                                t0Var7.G.e("Safelisted event list is empty. Ignoring");
                            } else {
                                it = listAsList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        str6 = (String) it.next();
                                        e4Var3 = j1Var8.E;
                                        j1.j(e4Var3);
                                    } else {
                                        m0Var2.G = listAsList;
                                    }
                                } while (e4Var3.C0("safelisted event", str6));
                            }
                            if (packageManager != null) {
                                m0Var2.J = d9.a.n(context2) ? 1 : 0;
                            } else {
                                m0Var2.J = 0;
                            }
                            ((j1) m0Var2.f20791a).Y.incrementAndGet();
                            m0Var2.f35533b = true;
                            o2Var = new o2(j1Var6);
                            o2Var.z();
                            j1Var6.Q = o2Var;
                            if (!o2Var.f35533b) {
                                throw new IllegalStateException(str);
                            }
                            o2Var.f35666c = (JobScheduler) ((j1) o2Var.f20791a).f35593a.getSystemService("jobscheduler");
                            ((j1) o2Var.f20791a).Y.incrementAndGet();
                            o2Var.f35533b = true;
                            j1.l(t0Var4);
                            xsVar = t0Var4.I;
                            xsVar2 = t0Var4.H;
                            xsVar3 = t0Var4.J;
                            xsVar4 = t0Var4.f35750f;
                            gVar.E();
                            xsVar2.f(161000L, "App measurement initialized, version");
                            j1.l(t0Var4);
                            xsVar2.e("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                            strE = m0Var.E();
                            if (e4Var4.d0(strE, gVar.f35530c)) {
                                j1.l(t0Var4);
                                xsVar2.e("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                            } else {
                                j1.l(t0Var4);
                                xsVar2.e("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strE)));
                            }
                            j1.l(t0Var4);
                            xsVar.e("Debug-level message logging enabled");
                            i10 = j1Var6.W;
                            atomicInteger = j1Var6.Y;
                            if (i10 != atomicInteger.get()) {
                                j1.l(t0Var4);
                                xsVar4.g("Not all components initialized", Integer.valueOf(j1Var6.W), Integer.valueOf(atomicInteger.get()));
                            }
                            j1Var6.R = true;
                            j = j1Var6.Z;
                            u1Var = u1.ANALYTICS_STORAGE;
                            k2Var = j1Var6.I;
                            h1 h1Var6 = j1Var6.C;
                            j1.l(h1Var6);
                            h1Var6.x();
                            j1.g(j1Var6.Q);
                            iD2 = j1Var6.Q.D();
                            r4.a();
                            zK = gVar.K(null, e0.P0);
                            if (iD2 == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (zK) {
                                e4Var4.x();
                                if (e4Var4.V() == 1) {
                                    e4Var4.x();
                                    IntentFilter intentFilter7 = new IntentFilter();
                                    intentFilter7.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                    intentFilter7.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                    z11 = z2;
                                    xsVar5 = xsVar4;
                                    u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter7, 2);
                                    t0 t0Var117 = j1Var7.f35599f;
                                    j1.l(t0Var117);
                                    t0Var117.I.e("Registered app receiver");
                                    if (z11) {
                                        j1.g(j1Var6.Q);
                                        j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                    }
                                } else if (z2) {
                                    z2 = true;
                                    e4Var4.x();
                                    IntentFilter intentFilter8 = new IntentFilter();
                                    intentFilter8.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                    intentFilter8.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                    z11 = z2;
                                    xsVar5 = xsVar4;
                                    u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter8, 2);
                                    t0 t0Var118 = j1Var7.f35599f;
                                    j1.l(t0Var118);
                                    t0Var118.I.e("Registered app receiver");
                                    if (z11) {
                                        j1.g(j1Var6.Q);
                                        j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                    }
                                } else {
                                    xsVar5 = xsVar4;
                                }
                            } else if (z2) {
                                z2 = true;
                                e4Var4.x();
                                IntentFilter intentFilter9 = new IntentFilter();
                                intentFilter9.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                intentFilter9.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                z11 = z2;
                                xsVar5 = xsVar4;
                                u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter9, 2);
                                t0 t0Var119 = j1Var7.f35599f;
                                j1.l(t0Var119);
                                t0Var119.I.e("Registered app receiver");
                                if (z11) {
                                    j1.g(j1Var6.Q);
                                    j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                }
                            } else {
                                xsVar5 = xsVar4;
                            }
                            zVar = a1Var.C;
                            v1VarF = a1Var.F();
                            i11 = v1VarF.f35783b;
                            s1VarP = gVar.P("google_analytics_default_allow_ad_storage", false);
                            s1VarP2 = gVar.P("google_analytics_default_allow_analytics_storage", false);
                            s1Var = s1.UNINITIALIZED;
                            if (s1VarP == s1Var) {
                                j1Var2 = j1Var6;
                                e4Var = e4Var4;
                                if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                                    if (TextUtils.isEmpty(j1Var2.q().F())) {
                                        if (i11 == 0) {
                                        }
                                        j1.k(k2Var);
                                        z8 = false;
                                        k2Var.V(new v1(-10), false);
                                    } else {
                                        z8 = false;
                                    }
                                    v1Var = null;
                                    if (v1Var != null) {
                                        j1.k(k2Var);
                                        k2Var.V(v1Var, true);
                                    } else {
                                        v1Var = v1VarF;
                                    }
                                    j1.k(k2Var);
                                    j1Var3 = (j1) k2Var.f20791a;
                                    k2Var.Z(v1Var);
                                    a1Var.x();
                                    int i19 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                                    s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                                    if (s1VarP3 != s1Var) {
                                        j1.l(t0Var4);
                                        xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                                    }
                                    s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                                    if (s1VarP4 == s1Var) {
                                        if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                            j1.k(k2Var);
                                            k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                        }
                                    } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                        j1.k(k2Var);
                                        k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                    }
                                    boolM = gVar.M("google_analytics_tcf_data_enabled");
                                    if (boolM != null) {
                                        j1.l(t0Var4);
                                        xsVar.e("TCF client enabled.");
                                        j1.k(k2Var);
                                        k2Var.x();
                                        t0 t0Var1110 = j1Var3.f35599f;
                                        j1.l(t0Var1110);
                                        t0Var1110.I.e("Register tcfPrefChangeListener.");
                                        if (k2Var.P == null) {
                                            k2Var.Q = new z1(k2Var, j1Var3, 2);
                                            k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                    k2 k2Var2 = k2Var;
                                                    k2Var2.getClass();
                                                    if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                        t0 t0Var1111 = ((j1) k2Var2.f20791a).f35599f;
                                                        j1.l(t0Var1111);
                                                        t0Var1111.J.e("IABTCF_TCString change picked up in listener.");
                                                        z1 z1Var = k2Var2.Q;
                                                        w8.z.h(z1Var);
                                                        z1Var.b(500L);
                                                    }
                                                }
                                            };
                                        }
                                        a1 a1Var19 = j1Var3.f35598e;
                                        j1.j(a1Var19);
                                        a1Var19.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                        j1.k(k2Var);
                                        k2Var.E();
                                    } else {
                                        j1.l(t0Var4);
                                        xsVar.e("TCF client enabled.");
                                        j1.k(k2Var);
                                        k2Var.x();
                                        t0 t0Var1111 = j1Var3.f35599f;
                                        j1.l(t0Var1111);
                                        t0Var1111.I.e("Register tcfPrefChangeListener.");
                                        if (k2Var.P == null) {
                                            k2Var.Q = new z1(k2Var, j1Var3, 2);
                                            k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                    k2 k2Var2 = k2Var;
                                                    k2Var2.getClass();
                                                    if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                        t0 t0Var1112 = ((j1) k2Var2.f20791a).f35599f;
                                                        j1.l(t0Var1112);
                                                        t0Var1112.J.e("IABTCF_TCString change picked up in listener.");
                                                        z1 z1Var = k2Var2.Q;
                                                        w8.z.h(z1Var);
                                                        z1Var.b(500L);
                                                    }
                                                }
                                            };
                                        }
                                        a1 a1Var110 = j1Var3.f35598e;
                                        j1.j(a1Var110);
                                        a1Var110.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                        j1.k(k2Var);
                                        k2Var.E();
                                    }
                                    z0Var = a1Var.f35356f;
                                    if (z0Var.a() == 0) {
                                        j1.l(t0Var4);
                                        xsVar3.f(Long.valueOf(j), "Persisting first open");
                                        z0Var.b(j);
                                    }
                                    j1.k(k2Var);
                                    aVar = k2Var.M;
                                    if (aVar.A()) {
                                        a1 a1Var111 = ((j1) aVar.f28395b).f35598e;
                                        j1.j(a1Var111);
                                        a1Var111.S.o(null);
                                    }
                                    if (j1Var2.e()) {
                                        if (j1Var2.a()) {
                                            e4Var2 = e4Var;
                                            if (e4Var2.b0("android.permission.INTERNET")) {
                                                j1.l(t0Var4);
                                                xsVar6 = xsVar5;
                                                xsVar6.e("App is missing INTERNET permission");
                                            } else {
                                                xsVar6 = xsVar5;
                                            }
                                            if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                                j1.l(t0Var4);
                                                xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                            }
                                            j1Var4 = j1Var2;
                                            context = j1Var4.f35593a;
                                            if (!d9.b.a(context).d()) {
                                                if (!e4.t0(context)) {
                                                    j1.l(t0Var4);
                                                    xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                                }
                                                if (!e4.U(context)) {
                                                    j1.l(t0Var4);
                                                    xsVar6.e("AppMeasurementService not registered/enabled");
                                                }
                                            }
                                            j1.l(t0Var4);
                                            xsVar6.e("Uploading is not possible. App measurement disabled");
                                        } else {
                                            j1Var4 = j1Var2;
                                            e4Var2 = e4Var;
                                        }
                                        t0Var = t0Var4;
                                    } else {
                                        j1Var4 = j1Var2;
                                        e4Var2 = e4Var;
                                        if (TextUtils.isEmpty(j1Var4.q().F())) {
                                            String strF13 = j1Var4.q().F();
                                            a1Var.x();
                                            String string9 = a1Var.B().getString("gmp_app_id", null);
                                            zIsEmpty = TextUtils.isEmpty(strF13);
                                            boolean zIsEmpty8 = TextUtils.isEmpty(string9);
                                            if (zIsEmpty) {
                                                zVar2 = zVar;
                                            } else {
                                                zVar2 = zVar;
                                            }
                                            String strF14 = j1Var4.q().F();
                                            a1Var.x();
                                            SharedPreferences.Editor editorEdit10 = a1Var.B().edit();
                                            editorEdit10.putString("gmp_app_id", strF14);
                                            editorEdit10.apply();
                                        } else {
                                            zVar2 = zVar;
                                        }
                                        if (!a1Var.F().i(u1Var)) {
                                            zVar2.o(null);
                                        }
                                        j1.k(k2Var);
                                        k2Var.C.set(zVar2.n());
                                        j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                        t0Var = t0Var4;
                                        if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                            zA = j1Var4.a();
                                            sharedPreferences = a1Var.f35353c;
                                            if (sharedPreferences == null) {
                                                zContains = z8;
                                            } else {
                                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                                            }
                                            if (!zContains) {
                                                a1Var.G(!zA);
                                            }
                                            if (zA) {
                                                j1.k(k2Var);
                                                k2Var.L();
                                            }
                                            k3 k3Var8 = j1Var4.D;
                                            j1.k(k3Var8);
                                            k3Var8.f35616e.n();
                                            j1Var4.o().B(new AtomicReference());
                                            j1Var4.o().D(a1Var.U.o());
                                        }
                                    }
                                    r4.a();
                                    if (gVar.K(null, e0.P0)) {
                                        e4Var2.x();
                                        if (e4Var2.V() == 1) {
                                            z10 = true;
                                        } else {
                                            z10 = z8;
                                        }
                                        if (z10) {
                                            long jIntValue8 = ((Integer) e0.f35501w0.a(null)).intValue();
                                            long jNextInt8 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                            j1Var4.G.getClass();
                                            jMax = Math.max(500L, ((jIntValue8 * 1000) + jNextInt8) - SystemClock.elapsedRealtime());
                                            if (jMax > 500) {
                                                j1.l(t0Var);
                                                xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                            }
                                            j1.k(k2Var);
                                            k2Var.x();
                                            if (k2Var.H == null) {
                                                k2Var.H = new z1(k2Var, j1Var3, 0);
                                            }
                                            k2Var.H.b(jMax);
                                        }
                                    }
                                    a1Var.K.b(true);
                                    return;
                                }
                                EnumMap enumMap5 = new EnumMap(u1.class);
                                enumMap5.put(u1.AD_STORAGE, s1VarP);
                                enumMap5.put(u1Var, s1VarP2);
                                v1Var = new v1(enumMap5, -10);
                            } else {
                                j1Var2 = j1Var6;
                                e4Var = e4Var4;
                                if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                                    if (TextUtils.isEmpty(j1Var2.q().F())) {
                                        if (i11 == 0) {
                                        }
                                        j1.k(k2Var);
                                        z8 = false;
                                        k2Var.V(new v1(-10), false);
                                    } else {
                                        z8 = false;
                                    }
                                    v1Var = null;
                                    if (v1Var != null) {
                                        j1.k(k2Var);
                                        k2Var.V(v1Var, true);
                                    } else {
                                        v1Var = v1VarF;
                                    }
                                    j1.k(k2Var);
                                    j1Var3 = (j1) k2Var.f20791a;
                                    k2Var.Z(v1Var);
                                    a1Var.x();
                                    int i110 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                                    s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                                    if (s1VarP3 != s1Var) {
                                        j1.l(t0Var4);
                                        xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                                    }
                                    s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                                    if (s1VarP4 == s1Var) {
                                        if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                            j1.k(k2Var);
                                            k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                        }
                                    } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                        j1.k(k2Var);
                                        k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                    }
                                    boolM = gVar.M("google_analytics_tcf_data_enabled");
                                    if (boolM != null) {
                                        j1.l(t0Var4);
                                        xsVar.e("TCF client enabled.");
                                        j1.k(k2Var);
                                        k2Var.x();
                                        t0 t0Var1112 = j1Var3.f35599f;
                                        j1.l(t0Var1112);
                                        t0Var1112.I.e("Register tcfPrefChangeListener.");
                                        if (k2Var.P == null) {
                                            k2Var.Q = new z1(k2Var, j1Var3, 2);
                                            k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                    k2 k2Var2 = k2Var;
                                                    k2Var2.getClass();
                                                    if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                        t0 t0Var1113 = ((j1) k2Var2.f20791a).f35599f;
                                                        j1.l(t0Var1113);
                                                        t0Var1113.J.e("IABTCF_TCString change picked up in listener.");
                                                        z1 z1Var = k2Var2.Q;
                                                        w8.z.h(z1Var);
                                                        z1Var.b(500L);
                                                    }
                                                }
                                            };
                                        }
                                        a1 a1Var112 = j1Var3.f35598e;
                                        j1.j(a1Var112);
                                        a1Var112.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                        j1.k(k2Var);
                                        k2Var.E();
                                    } else {
                                        j1.l(t0Var4);
                                        xsVar.e("TCF client enabled.");
                                        j1.k(k2Var);
                                        k2Var.x();
                                        t0 t0Var1113 = j1Var3.f35599f;
                                        j1.l(t0Var1113);
                                        t0Var1113.I.e("Register tcfPrefChangeListener.");
                                        if (k2Var.P == null) {
                                            k2Var.Q = new z1(k2Var, j1Var3, 2);
                                            k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                    k2 k2Var2 = k2Var;
                                                    k2Var2.getClass();
                                                    if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                        t0 t0Var1114 = ((j1) k2Var2.f20791a).f35599f;
                                                        j1.l(t0Var1114);
                                                        t0Var1114.J.e("IABTCF_TCString change picked up in listener.");
                                                        z1 z1Var = k2Var2.Q;
                                                        w8.z.h(z1Var);
                                                        z1Var.b(500L);
                                                    }
                                                }
                                            };
                                        }
                                        a1 a1Var113 = j1Var3.f35598e;
                                        j1.j(a1Var113);
                                        a1Var113.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                        j1.k(k2Var);
                                        k2Var.E();
                                    }
                                    z0Var = a1Var.f35356f;
                                    if (z0Var.a() == 0) {
                                        j1.l(t0Var4);
                                        xsVar3.f(Long.valueOf(j), "Persisting first open");
                                        z0Var.b(j);
                                    }
                                    j1.k(k2Var);
                                    aVar = k2Var.M;
                                    if (aVar.A()) {
                                        a1 a1Var114 = ((j1) aVar.f28395b).f35598e;
                                        j1.j(a1Var114);
                                        a1Var114.S.o(null);
                                    }
                                    if (j1Var2.e()) {
                                        if (j1Var2.a()) {
                                            e4Var2 = e4Var;
                                            if (e4Var2.b0("android.permission.INTERNET")) {
                                                j1.l(t0Var4);
                                                xsVar6 = xsVar5;
                                                xsVar6.e("App is missing INTERNET permission");
                                            } else {
                                                xsVar6 = xsVar5;
                                            }
                                            if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                                j1.l(t0Var4);
                                                xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                            }
                                            j1Var4 = j1Var2;
                                            context = j1Var4.f35593a;
                                            if (!d9.b.a(context).d()) {
                                                if (!e4.t0(context)) {
                                                    j1.l(t0Var4);
                                                    xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                                }
                                                if (!e4.U(context)) {
                                                    j1.l(t0Var4);
                                                    xsVar6.e("AppMeasurementService not registered/enabled");
                                                }
                                            }
                                            j1.l(t0Var4);
                                            xsVar6.e("Uploading is not possible. App measurement disabled");
                                        } else {
                                            j1Var4 = j1Var2;
                                            e4Var2 = e4Var;
                                        }
                                        t0Var = t0Var4;
                                    } else {
                                        j1Var4 = j1Var2;
                                        e4Var2 = e4Var;
                                        if (TextUtils.isEmpty(j1Var4.q().F())) {
                                            String strF15 = j1Var4.q().F();
                                            a1Var.x();
                                            String string10 = a1Var.B().getString("gmp_app_id", null);
                                            zIsEmpty = TextUtils.isEmpty(strF15);
                                            boolean zIsEmpty9 = TextUtils.isEmpty(string10);
                                            if (zIsEmpty) {
                                                zVar2 = zVar;
                                            } else {
                                                zVar2 = zVar;
                                            }
                                            String strF16 = j1Var4.q().F();
                                            a1Var.x();
                                            SharedPreferences.Editor editorEdit11 = a1Var.B().edit();
                                            editorEdit11.putString("gmp_app_id", strF16);
                                            editorEdit11.apply();
                                        } else {
                                            zVar2 = zVar;
                                        }
                                        if (!a1Var.F().i(u1Var)) {
                                            zVar2.o(null);
                                        }
                                        j1.k(k2Var);
                                        k2Var.C.set(zVar2.n());
                                        j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                        t0Var = t0Var4;
                                        if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                            zA = j1Var4.a();
                                            sharedPreferences = a1Var.f35353c;
                                            if (sharedPreferences == null) {
                                                zContains = z8;
                                            } else {
                                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                                            }
                                            if (!zContains) {
                                                a1Var.G(!zA);
                                            }
                                            if (zA) {
                                                j1.k(k2Var);
                                                k2Var.L();
                                            }
                                            k3 k3Var9 = j1Var4.D;
                                            j1.k(k3Var9);
                                            k3Var9.f35616e.n();
                                            j1Var4.o().B(new AtomicReference());
                                            j1Var4.o().D(a1Var.U.o());
                                        }
                                    }
                                    r4.a();
                                    if (gVar.K(null, e0.P0)) {
                                        e4Var2.x();
                                        if (e4Var2.V() == 1) {
                                            z10 = true;
                                        } else {
                                            z10 = z8;
                                        }
                                        if (z10) {
                                            long jIntValue9 = ((Integer) e0.f35501w0.a(null)).intValue();
                                            long jNextInt9 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                            j1Var4.G.getClass();
                                            jMax = Math.max(500L, ((jIntValue9 * 1000) + jNextInt9) - SystemClock.elapsedRealtime());
                                            if (jMax > 500) {
                                                j1.l(t0Var);
                                                xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                            }
                                            j1.k(k2Var);
                                            k2Var.x();
                                            if (k2Var.H == null) {
                                                k2Var.H = new z1(k2Var, j1Var3, 0);
                                            }
                                            k2Var.H.b(jMax);
                                        }
                                    }
                                    a1Var.K.b(true);
                                    return;
                                }
                                EnumMap enumMap6 = new EnumMap(u1.class);
                                enumMap6.put(u1.AD_STORAGE, s1VarP);
                                enumMap6.put(u1Var, s1VarP2);
                                v1Var = new v1(enumMap6, -10);
                            }
                            z8 = false;
                            if (v1Var != null) {
                                j1.k(k2Var);
                                k2Var.V(v1Var, true);
                            } else {
                                v1Var = v1VarF;
                            }
                            j1.k(k2Var);
                            j1Var3 = (j1) k2Var.f20791a;
                            k2Var.Z(v1Var);
                            a1Var.x();
                            int i111 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                            s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                            if (s1VarP3 != s1Var) {
                                j1.l(t0Var4);
                                xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                            }
                            s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                            if (s1VarP4 == s1Var) {
                                if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                    j1.k(k2Var);
                                    k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                }
                            } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                j1.k(k2Var);
                                k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                            }
                            boolM = gVar.M("google_analytics_tcf_data_enabled");
                            if (boolM != null) {
                                j1.l(t0Var4);
                                xsVar.e("TCF client enabled.");
                                j1.k(k2Var);
                                k2Var.x();
                                t0 t0Var1114 = j1Var3.f35599f;
                                j1.l(t0Var1114);
                                t0Var1114.I.e("Register tcfPrefChangeListener.");
                                if (k2Var.P == null) {
                                    k2Var.Q = new z1(k2Var, j1Var3, 2);
                                    k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                            k2 k2Var2 = k2Var;
                                            k2Var2.getClass();
                                            if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                t0 t0Var1115 = ((j1) k2Var2.f20791a).f35599f;
                                                j1.l(t0Var1115);
                                                t0Var1115.J.e("IABTCF_TCString change picked up in listener.");
                                                z1 z1Var = k2Var2.Q;
                                                w8.z.h(z1Var);
                                                z1Var.b(500L);
                                            }
                                        }
                                    };
                                }
                                a1 a1Var115 = j1Var3.f35598e;
                                j1.j(a1Var115);
                                a1Var115.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                j1.k(k2Var);
                                k2Var.E();
                            } else {
                                j1.l(t0Var4);
                                xsVar.e("TCF client enabled.");
                                j1.k(k2Var);
                                k2Var.x();
                                t0 t0Var1115 = j1Var3.f35599f;
                                j1.l(t0Var1115);
                                t0Var1115.I.e("Register tcfPrefChangeListener.");
                                if (k2Var.P == null) {
                                    k2Var.Q = new z1(k2Var, j1Var3, 2);
                                    k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                            k2 k2Var2 = k2Var;
                                            k2Var2.getClass();
                                            if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                t0 t0Var1116 = ((j1) k2Var2.f20791a).f35599f;
                                                j1.l(t0Var1116);
                                                t0Var1116.J.e("IABTCF_TCString change picked up in listener.");
                                                z1 z1Var = k2Var2.Q;
                                                w8.z.h(z1Var);
                                                z1Var.b(500L);
                                            }
                                        }
                                    };
                                }
                                a1 a1Var116 = j1Var3.f35598e;
                                j1.j(a1Var116);
                                a1Var116.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                j1.k(k2Var);
                                k2Var.E();
                            }
                            z0Var = a1Var.f35356f;
                            if (z0Var.a() == 0) {
                                j1.l(t0Var4);
                                xsVar3.f(Long.valueOf(j), "Persisting first open");
                                z0Var.b(j);
                            }
                            j1.k(k2Var);
                            aVar = k2Var.M;
                            if (aVar.A()) {
                                a1 a1Var117 = ((j1) aVar.f28395b).f35598e;
                                j1.j(a1Var117);
                                a1Var117.S.o(null);
                            }
                            if (j1Var2.e()) {
                                if (j1Var2.a()) {
                                    e4Var2 = e4Var;
                                    if (e4Var2.b0("android.permission.INTERNET")) {
                                        j1.l(t0Var4);
                                        xsVar6 = xsVar5;
                                        xsVar6.e("App is missing INTERNET permission");
                                    } else {
                                        xsVar6 = xsVar5;
                                    }
                                    if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                        j1.l(t0Var4);
                                        xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                    }
                                    j1Var4 = j1Var2;
                                    context = j1Var4.f35593a;
                                    if (!d9.b.a(context).d()) {
                                        if (!e4.t0(context)) {
                                            j1.l(t0Var4);
                                            xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                        }
                                        if (!e4.U(context)) {
                                            j1.l(t0Var4);
                                            xsVar6.e("AppMeasurementService not registered/enabled");
                                        }
                                    }
                                    j1.l(t0Var4);
                                    xsVar6.e("Uploading is not possible. App measurement disabled");
                                } else {
                                    j1Var4 = j1Var2;
                                    e4Var2 = e4Var;
                                }
                                t0Var = t0Var4;
                            } else {
                                j1Var4 = j1Var2;
                                e4Var2 = e4Var;
                                if (TextUtils.isEmpty(j1Var4.q().F())) {
                                    String strF17 = j1Var4.q().F();
                                    a1Var.x();
                                    String string11 = a1Var.B().getString("gmp_app_id", null);
                                    zIsEmpty = TextUtils.isEmpty(strF17);
                                    boolean zIsEmpty10 = TextUtils.isEmpty(string11);
                                    if (zIsEmpty) {
                                        zVar2 = zVar;
                                    } else {
                                        zVar2 = zVar;
                                    }
                                    String strF18 = j1Var4.q().F();
                                    a1Var.x();
                                    SharedPreferences.Editor editorEdit12 = a1Var.B().edit();
                                    editorEdit12.putString("gmp_app_id", strF18);
                                    editorEdit12.apply();
                                } else {
                                    zVar2 = zVar;
                                }
                                if (!a1Var.F().i(u1Var)) {
                                    zVar2.o(null);
                                }
                                j1.k(k2Var);
                                k2Var.C.set(zVar2.n());
                                j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                t0Var = t0Var4;
                                if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                    zA = j1Var4.a();
                                    sharedPreferences = a1Var.f35353c;
                                    if (sharedPreferences == null) {
                                        zContains = z8;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains) {
                                        a1Var.G(!zA);
                                    }
                                    if (zA) {
                                        j1.k(k2Var);
                                        k2Var.L();
                                    }
                                    k3 k3Var10 = j1Var4.D;
                                    j1.k(k3Var10);
                                    k3Var10.f35616e.n();
                                    j1Var4.o().B(new AtomicReference());
                                    j1Var4.o().D(a1Var.U.o());
                                }
                            }
                            r4.a();
                            if (gVar.K(null, e0.P0)) {
                                e4Var2.x();
                                if (e4Var2.V() == 1) {
                                    z10 = true;
                                } else {
                                    z10 = z8;
                                }
                                if (z10) {
                                    long jIntValue10 = ((Integer) e0.f35501w0.a(null)).intValue();
                                    long jNextInt10 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                    j1Var4.G.getClass();
                                    jMax = Math.max(500L, ((jIntValue10 * 1000) + jNextInt10) - SystemClock.elapsedRealtime());
                                    if (jMax > 500) {
                                        j1.l(t0Var);
                                        xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                    }
                                    j1.k(k2Var);
                                    k2Var.x();
                                    if (k2Var.H == null) {
                                        k2Var.H = new z1(k2Var, j1Var3, 0);
                                    }
                                    k2Var.H.b(jMax);
                                }
                            }
                            a1Var.K.b(true);
                            return;
                        }
                        t0 t0Var120 = j1Var.f35599f;
                        j1.l(t0Var120);
                        t0Var120.f35750f.e("Failed to load metadata: Metadata bundle is null");
                        numValueOf = null;
                        if (numValueOf != null) {
                            stringArray = j1Var.f35593a.getResources().getStringArray(numValueOf.intValue());
                            if (stringArray == null) {
                                listAsList = Arrays.asList(stringArray);
                                break;
                            }
                        }
                        if (listAsList != null) {
                            m0Var2.G = listAsList;
                        } else if (listAsList.isEmpty()) {
                            j1.l(t0Var7);
                            t0Var7.G.e("Safelisted event list is empty. Ignoring");
                        } else {
                            it = listAsList.iterator();
                            do {
                                if (it.hasNext()) {
                                    str6 = (String) it.next();
                                    e4Var3 = j1Var8.E;
                                    j1.j(e4Var3);
                                } else {
                                    m0Var2.G = listAsList;
                                }
                            } while (e4Var3.C0("safelisted event", str6));
                        }
                        if (packageManager != null) {
                            m0Var2.J = d9.a.n(context2) ? 1 : 0;
                        } else {
                            m0Var2.J = 0;
                        }
                        ((j1) m0Var2.f20791a).Y.incrementAndGet();
                        m0Var2.f35533b = true;
                        o2Var = new o2(j1Var6);
                        o2Var.z();
                        j1Var6.Q = o2Var;
                        if (!o2Var.f35533b) {
                            throw new IllegalStateException(str);
                        }
                        o2Var.f35666c = (JobScheduler) ((j1) o2Var.f20791a).f35593a.getSystemService("jobscheduler");
                        ((j1) o2Var.f20791a).Y.incrementAndGet();
                        o2Var.f35533b = true;
                        j1.l(t0Var4);
                        xsVar = t0Var4.I;
                        xsVar2 = t0Var4.H;
                        xsVar3 = t0Var4.J;
                        xsVar4 = t0Var4.f35750f;
                        gVar.E();
                        xsVar2.f(161000L, "App measurement initialized, version");
                        j1.l(t0Var4);
                        xsVar2.e("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                        strE = m0Var.E();
                        if (e4Var4.d0(strE, gVar.f35530c)) {
                            j1.l(t0Var4);
                            xsVar2.e("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                        } else {
                            j1.l(t0Var4);
                            xsVar2.e("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strE)));
                        }
                        j1.l(t0Var4);
                        xsVar.e("Debug-level message logging enabled");
                        i10 = j1Var6.W;
                        atomicInteger = j1Var6.Y;
                        if (i10 != atomicInteger.get()) {
                            j1.l(t0Var4);
                            xsVar4.g("Not all components initialized", Integer.valueOf(j1Var6.W), Integer.valueOf(atomicInteger.get()));
                        }
                        j1Var6.R = true;
                        j = j1Var6.Z;
                        u1Var = u1.ANALYTICS_STORAGE;
                        k2Var = j1Var6.I;
                        h1 h1Var7 = j1Var6.C;
                        j1.l(h1Var7);
                        h1Var7.x();
                        j1.g(j1Var6.Q);
                        iD2 = j1Var6.Q.D();
                        r4.a();
                        zK = gVar.K(null, e0.P0);
                        if (iD2 == 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (zK) {
                            e4Var4.x();
                            if (e4Var4.V() == 1) {
                                e4Var4.x();
                                IntentFilter intentFilter10 = new IntentFilter();
                                intentFilter10.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                intentFilter10.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                z11 = z2;
                                xsVar5 = xsVar4;
                                u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter10, 2);
                                t0 t0Var1116 = j1Var7.f35599f;
                                j1.l(t0Var1116);
                                t0Var1116.I.e("Registered app receiver");
                                if (z11) {
                                    j1.g(j1Var6.Q);
                                    j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                }
                            } else if (z2) {
                                z2 = true;
                                e4Var4.x();
                                IntentFilter intentFilter11 = new IntentFilter();
                                intentFilter11.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                intentFilter11.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                z11 = z2;
                                xsVar5 = xsVar4;
                                u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter11, 2);
                                t0 t0Var1117 = j1Var7.f35599f;
                                j1.l(t0Var1117);
                                t0Var1117.I.e("Registered app receiver");
                                if (z11) {
                                    j1.g(j1Var6.Q);
                                    j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                                }
                            } else {
                                xsVar5 = xsVar4;
                            }
                        } else if (z2) {
                            z2 = true;
                            e4Var4.x();
                            IntentFilter intentFilter12 = new IntentFilter();
                            intentFilter12.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                            intentFilter12.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            z11 = z2;
                            xsVar5 = xsVar4;
                            u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter12, 2);
                            t0 t0Var1118 = j1Var7.f35599f;
                            j1.l(t0Var1118);
                            t0Var1118.I.e("Registered app receiver");
                            if (z11) {
                                j1.g(j1Var6.Q);
                                j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                            }
                        } else {
                            xsVar5 = xsVar4;
                        }
                        zVar = a1Var.C;
                        v1VarF = a1Var.F();
                        i11 = v1VarF.f35783b;
                        s1VarP = gVar.P("google_analytics_default_allow_ad_storage", false);
                        s1VarP2 = gVar.P("google_analytics_default_allow_analytics_storage", false);
                        s1Var = s1.UNINITIALIZED;
                        if (s1VarP == s1Var) {
                            j1Var2 = j1Var6;
                            e4Var = e4Var4;
                            if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                                if (TextUtils.isEmpty(j1Var2.q().F())) {
                                    if (i11 == 0) {
                                    }
                                    j1.k(k2Var);
                                    z8 = false;
                                    k2Var.V(new v1(-10), false);
                                } else {
                                    z8 = false;
                                }
                                v1Var = null;
                                if (v1Var != null) {
                                    j1.k(k2Var);
                                    k2Var.V(v1Var, true);
                                } else {
                                    v1Var = v1VarF;
                                }
                                j1.k(k2Var);
                                j1Var3 = (j1) k2Var.f20791a;
                                k2Var.Z(v1Var);
                                a1Var.x();
                                int i112 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                                s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                                if (s1VarP3 != s1Var) {
                                    j1.l(t0Var4);
                                    xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                                }
                                s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                                if (s1VarP4 == s1Var) {
                                    if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                        j1.k(k2Var);
                                        k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                    }
                                } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                    j1.k(k2Var);
                                    k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                }
                                boolM = gVar.M("google_analytics_tcf_data_enabled");
                                if (boolM != null) {
                                    j1.l(t0Var4);
                                    xsVar.e("TCF client enabled.");
                                    j1.k(k2Var);
                                    k2Var.x();
                                    t0 t0Var1119 = j1Var3.f35599f;
                                    j1.l(t0Var1119);
                                    t0Var1119.I.e("Register tcfPrefChangeListener.");
                                    if (k2Var.P == null) {
                                        k2Var.Q = new z1(k2Var, j1Var3, 2);
                                        k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                k2 k2Var2 = k2Var;
                                                k2Var2.getClass();
                                                if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                    t0 t0Var11110 = ((j1) k2Var2.f20791a).f35599f;
                                                    j1.l(t0Var11110);
                                                    t0Var11110.J.e("IABTCF_TCString change picked up in listener.");
                                                    z1 z1Var = k2Var2.Q;
                                                    w8.z.h(z1Var);
                                                    z1Var.b(500L);
                                                }
                                            }
                                        };
                                    }
                                    a1 a1Var118 = j1Var3.f35598e;
                                    j1.j(a1Var118);
                                    a1Var118.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                    j1.k(k2Var);
                                    k2Var.E();
                                } else {
                                    j1.l(t0Var4);
                                    xsVar.e("TCF client enabled.");
                                    j1.k(k2Var);
                                    k2Var.x();
                                    t0 t0Var11110 = j1Var3.f35599f;
                                    j1.l(t0Var11110);
                                    t0Var11110.I.e("Register tcfPrefChangeListener.");
                                    if (k2Var.P == null) {
                                        k2Var.Q = new z1(k2Var, j1Var3, 2);
                                        k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                k2 k2Var2 = k2Var;
                                                k2Var2.getClass();
                                                if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                    t0 t0Var11111 = ((j1) k2Var2.f20791a).f35599f;
                                                    j1.l(t0Var11111);
                                                    t0Var11111.J.e("IABTCF_TCString change picked up in listener.");
                                                    z1 z1Var = k2Var2.Q;
                                                    w8.z.h(z1Var);
                                                    z1Var.b(500L);
                                                }
                                            }
                                        };
                                    }
                                    a1 a1Var119 = j1Var3.f35598e;
                                    j1.j(a1Var119);
                                    a1Var119.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                    j1.k(k2Var);
                                    k2Var.E();
                                }
                                z0Var = a1Var.f35356f;
                                if (z0Var.a() == 0) {
                                    j1.l(t0Var4);
                                    xsVar3.f(Long.valueOf(j), "Persisting first open");
                                    z0Var.b(j);
                                }
                                j1.k(k2Var);
                                aVar = k2Var.M;
                                if (aVar.A()) {
                                    a1 a1Var1110 = ((j1) aVar.f28395b).f35598e;
                                    j1.j(a1Var1110);
                                    a1Var1110.S.o(null);
                                }
                                if (j1Var2.e()) {
                                    if (j1Var2.a()) {
                                        e4Var2 = e4Var;
                                        if (e4Var2.b0("android.permission.INTERNET")) {
                                            j1.l(t0Var4);
                                            xsVar6 = xsVar5;
                                            xsVar6.e("App is missing INTERNET permission");
                                        } else {
                                            xsVar6 = xsVar5;
                                        }
                                        if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                            j1.l(t0Var4);
                                            xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                        }
                                        j1Var4 = j1Var2;
                                        context = j1Var4.f35593a;
                                        if (!d9.b.a(context).d()) {
                                            if (!e4.t0(context)) {
                                                j1.l(t0Var4);
                                                xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                            }
                                            if (!e4.U(context)) {
                                                j1.l(t0Var4);
                                                xsVar6.e("AppMeasurementService not registered/enabled");
                                            }
                                        }
                                        j1.l(t0Var4);
                                        xsVar6.e("Uploading is not possible. App measurement disabled");
                                    } else {
                                        j1Var4 = j1Var2;
                                        e4Var2 = e4Var;
                                    }
                                    t0Var = t0Var4;
                                } else {
                                    j1Var4 = j1Var2;
                                    e4Var2 = e4Var;
                                    if (TextUtils.isEmpty(j1Var4.q().F())) {
                                        String strF19 = j1Var4.q().F();
                                        a1Var.x();
                                        String string12 = a1Var.B().getString("gmp_app_id", null);
                                        zIsEmpty = TextUtils.isEmpty(strF19);
                                        boolean zIsEmpty11 = TextUtils.isEmpty(string12);
                                        if (zIsEmpty) {
                                            zVar2 = zVar;
                                        } else {
                                            zVar2 = zVar;
                                        }
                                        String strF110 = j1Var4.q().F();
                                        a1Var.x();
                                        SharedPreferences.Editor editorEdit13 = a1Var.B().edit();
                                        editorEdit13.putString("gmp_app_id", strF110);
                                        editorEdit13.apply();
                                    } else {
                                        zVar2 = zVar;
                                    }
                                    if (!a1Var.F().i(u1Var)) {
                                        zVar2.o(null);
                                    }
                                    j1.k(k2Var);
                                    k2Var.C.set(zVar2.n());
                                    j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                    t0Var = t0Var4;
                                    if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                        zA = j1Var4.a();
                                        sharedPreferences = a1Var.f35353c;
                                        if (sharedPreferences == null) {
                                            zContains = z8;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (!zContains) {
                                            a1Var.G(!zA);
                                        }
                                        if (zA) {
                                            j1.k(k2Var);
                                            k2Var.L();
                                        }
                                        k3 k3Var11 = j1Var4.D;
                                        j1.k(k3Var11);
                                        k3Var11.f35616e.n();
                                        j1Var4.o().B(new AtomicReference());
                                        j1Var4.o().D(a1Var.U.o());
                                    }
                                }
                                r4.a();
                                if (gVar.K(null, e0.P0)) {
                                    e4Var2.x();
                                    if (e4Var2.V() == 1) {
                                        z10 = true;
                                    } else {
                                        z10 = z8;
                                    }
                                    if (z10) {
                                        long jIntValue11 = ((Integer) e0.f35501w0.a(null)).intValue();
                                        long jNextInt11 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                        j1Var4.G.getClass();
                                        jMax = Math.max(500L, ((jIntValue11 * 1000) + jNextInt11) - SystemClock.elapsedRealtime());
                                        if (jMax > 500) {
                                            j1.l(t0Var);
                                            xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                        }
                                        j1.k(k2Var);
                                        k2Var.x();
                                        if (k2Var.H == null) {
                                            k2Var.H = new z1(k2Var, j1Var3, 0);
                                        }
                                        k2Var.H.b(jMax);
                                    }
                                }
                                a1Var.K.b(true);
                                return;
                            }
                            EnumMap enumMap7 = new EnumMap(u1.class);
                            enumMap7.put(u1.AD_STORAGE, s1VarP);
                            enumMap7.put(u1Var, s1VarP2);
                            v1Var = new v1(enumMap7, -10);
                        } else {
                            j1Var2 = j1Var6;
                            e4Var = e4Var4;
                            if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                                if (TextUtils.isEmpty(j1Var2.q().F())) {
                                    if (i11 == 0) {
                                    }
                                    j1.k(k2Var);
                                    z8 = false;
                                    k2Var.V(new v1(-10), false);
                                } else {
                                    z8 = false;
                                }
                                v1Var = null;
                                if (v1Var != null) {
                                    j1.k(k2Var);
                                    k2Var.V(v1Var, true);
                                } else {
                                    v1Var = v1VarF;
                                }
                                j1.k(k2Var);
                                j1Var3 = (j1) k2Var.f20791a;
                                k2Var.Z(v1Var);
                                a1Var.x();
                                int i113 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                                s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                                if (s1VarP3 != s1Var) {
                                    j1.l(t0Var4);
                                    xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                                }
                                s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                                if (s1VarP4 == s1Var) {
                                    if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                        j1.k(k2Var);
                                        k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                    }
                                } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                    j1.k(k2Var);
                                    k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                }
                                boolM = gVar.M("google_analytics_tcf_data_enabled");
                                if (boolM != null) {
                                    j1.l(t0Var4);
                                    xsVar.e("TCF client enabled.");
                                    j1.k(k2Var);
                                    k2Var.x();
                                    t0 t0Var11111 = j1Var3.f35599f;
                                    j1.l(t0Var11111);
                                    t0Var11111.I.e("Register tcfPrefChangeListener.");
                                    if (k2Var.P == null) {
                                        k2Var.Q = new z1(k2Var, j1Var3, 2);
                                        k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                k2 k2Var2 = k2Var;
                                                k2Var2.getClass();
                                                if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                    t0 t0Var11112 = ((j1) k2Var2.f20791a).f35599f;
                                                    j1.l(t0Var11112);
                                                    t0Var11112.J.e("IABTCF_TCString change picked up in listener.");
                                                    z1 z1Var = k2Var2.Q;
                                                    w8.z.h(z1Var);
                                                    z1Var.b(500L);
                                                }
                                            }
                                        };
                                    }
                                    a1 a1Var1111 = j1Var3.f35598e;
                                    j1.j(a1Var1111);
                                    a1Var1111.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                    j1.k(k2Var);
                                    k2Var.E();
                                } else {
                                    j1.l(t0Var4);
                                    xsVar.e("TCF client enabled.");
                                    j1.k(k2Var);
                                    k2Var.x();
                                    t0 t0Var11112 = j1Var3.f35599f;
                                    j1.l(t0Var11112);
                                    t0Var11112.I.e("Register tcfPrefChangeListener.");
                                    if (k2Var.P == null) {
                                        k2Var.Q = new z1(k2Var, j1Var3, 2);
                                        k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                                k2 k2Var2 = k2Var;
                                                k2Var2.getClass();
                                                if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                    t0 t0Var11113 = ((j1) k2Var2.f20791a).f35599f;
                                                    j1.l(t0Var11113);
                                                    t0Var11113.J.e("IABTCF_TCString change picked up in listener.");
                                                    z1 z1Var = k2Var2.Q;
                                                    w8.z.h(z1Var);
                                                    z1Var.b(500L);
                                                }
                                            }
                                        };
                                    }
                                    a1 a1Var1112 = j1Var3.f35598e;
                                    j1.j(a1Var1112);
                                    a1Var1112.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                    j1.k(k2Var);
                                    k2Var.E();
                                }
                                z0Var = a1Var.f35356f;
                                if (z0Var.a() == 0) {
                                    j1.l(t0Var4);
                                    xsVar3.f(Long.valueOf(j), "Persisting first open");
                                    z0Var.b(j);
                                }
                                j1.k(k2Var);
                                aVar = k2Var.M;
                                if (aVar.A()) {
                                    a1 a1Var1113 = ((j1) aVar.f28395b).f35598e;
                                    j1.j(a1Var1113);
                                    a1Var1113.S.o(null);
                                }
                                if (j1Var2.e()) {
                                    if (j1Var2.a()) {
                                        e4Var2 = e4Var;
                                        if (e4Var2.b0("android.permission.INTERNET")) {
                                            j1.l(t0Var4);
                                            xsVar6 = xsVar5;
                                            xsVar6.e("App is missing INTERNET permission");
                                        } else {
                                            xsVar6 = xsVar5;
                                        }
                                        if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                            j1.l(t0Var4);
                                            xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                        }
                                        j1Var4 = j1Var2;
                                        context = j1Var4.f35593a;
                                        if (!d9.b.a(context).d()) {
                                            if (!e4.t0(context)) {
                                                j1.l(t0Var4);
                                                xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                            }
                                            if (!e4.U(context)) {
                                                j1.l(t0Var4);
                                                xsVar6.e("AppMeasurementService not registered/enabled");
                                            }
                                        }
                                        j1.l(t0Var4);
                                        xsVar6.e("Uploading is not possible. App measurement disabled");
                                    } else {
                                        j1Var4 = j1Var2;
                                        e4Var2 = e4Var;
                                    }
                                    t0Var = t0Var4;
                                } else {
                                    j1Var4 = j1Var2;
                                    e4Var2 = e4Var;
                                    if (TextUtils.isEmpty(j1Var4.q().F())) {
                                        String strF111 = j1Var4.q().F();
                                        a1Var.x();
                                        String string13 = a1Var.B().getString("gmp_app_id", null);
                                        zIsEmpty = TextUtils.isEmpty(strF111);
                                        boolean zIsEmpty12 = TextUtils.isEmpty(string13);
                                        if (zIsEmpty) {
                                            zVar2 = zVar;
                                        } else {
                                            zVar2 = zVar;
                                        }
                                        String strF112 = j1Var4.q().F();
                                        a1Var.x();
                                        SharedPreferences.Editor editorEdit14 = a1Var.B().edit();
                                        editorEdit14.putString("gmp_app_id", strF112);
                                        editorEdit14.apply();
                                    } else {
                                        zVar2 = zVar;
                                    }
                                    if (!a1Var.F().i(u1Var)) {
                                        zVar2.o(null);
                                    }
                                    j1.k(k2Var);
                                    k2Var.C.set(zVar2.n());
                                    j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                    t0Var = t0Var4;
                                    if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                        zA = j1Var4.a();
                                        sharedPreferences = a1Var.f35353c;
                                        if (sharedPreferences == null) {
                                            zContains = z8;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (!zContains) {
                                            a1Var.G(!zA);
                                        }
                                        if (zA) {
                                            j1.k(k2Var);
                                            k2Var.L();
                                        }
                                        k3 k3Var12 = j1Var4.D;
                                        j1.k(k3Var12);
                                        k3Var12.f35616e.n();
                                        j1Var4.o().B(new AtomicReference());
                                        j1Var4.o().D(a1Var.U.o());
                                    }
                                }
                                r4.a();
                                if (gVar.K(null, e0.P0)) {
                                    e4Var2.x();
                                    if (e4Var2.V() == 1) {
                                        z10 = true;
                                    } else {
                                        z10 = z8;
                                    }
                                    if (z10) {
                                        long jIntValue12 = ((Integer) e0.f35501w0.a(null)).intValue();
                                        long jNextInt12 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                        j1Var4.G.getClass();
                                        jMax = Math.max(500L, ((jIntValue12 * 1000) + jNextInt12) - SystemClock.elapsedRealtime());
                                        if (jMax > 500) {
                                            j1.l(t0Var);
                                            xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                        }
                                        j1.k(k2Var);
                                        k2Var.x();
                                        if (k2Var.H == null) {
                                            k2Var.H = new z1(k2Var, j1Var3, 0);
                                        }
                                        k2Var.H.b(jMax);
                                    }
                                }
                                a1Var.K.b(true);
                                return;
                            }
                            EnumMap enumMap8 = new EnumMap(u1.class);
                            enumMap8.put(u1.AD_STORAGE, s1VarP);
                            enumMap8.put(u1Var, s1VarP2);
                            v1Var = new v1(enumMap8, -10);
                        }
                        z8 = false;
                        if (v1Var != null) {
                            j1.k(k2Var);
                            k2Var.V(v1Var, true);
                        } else {
                            v1Var = v1VarF;
                        }
                        j1.k(k2Var);
                        j1Var3 = (j1) k2Var.f20791a;
                        k2Var.Z(v1Var);
                        a1Var.x();
                        int i114 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                        s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                        if (s1VarP3 != s1Var) {
                            j1.l(t0Var4);
                            xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                        }
                        s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                        if (s1VarP4 == s1Var) {
                            if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                j1.k(k2Var);
                                k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                            }
                        } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                            j1.k(k2Var);
                            k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                        }
                        boolM = gVar.M("google_analytics_tcf_data_enabled");
                        if (boolM != null) {
                            j1.l(t0Var4);
                            xsVar.e("TCF client enabled.");
                            j1.k(k2Var);
                            k2Var.x();
                            t0 t0Var11113 = j1Var3.f35599f;
                            j1.l(t0Var11113);
                            t0Var11113.I.e("Register tcfPrefChangeListener.");
                            if (k2Var.P == null) {
                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                        k2 k2Var2 = k2Var;
                                        k2Var2.getClass();
                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                            t0 t0Var11114 = ((j1) k2Var2.f20791a).f35599f;
                                            j1.l(t0Var11114);
                                            t0Var11114.J.e("IABTCF_TCString change picked up in listener.");
                                            z1 z1Var = k2Var2.Q;
                                            w8.z.h(z1Var);
                                            z1Var.b(500L);
                                        }
                                    }
                                };
                            }
                            a1 a1Var1114 = j1Var3.f35598e;
                            j1.j(a1Var1114);
                            a1Var1114.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                            j1.k(k2Var);
                            k2Var.E();
                        } else {
                            j1.l(t0Var4);
                            xsVar.e("TCF client enabled.");
                            j1.k(k2Var);
                            k2Var.x();
                            t0 t0Var11114 = j1Var3.f35599f;
                            j1.l(t0Var11114);
                            t0Var11114.I.e("Register tcfPrefChangeListener.");
                            if (k2Var.P == null) {
                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                        k2 k2Var2 = k2Var;
                                        k2Var2.getClass();
                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                            t0 t0Var11115 = ((j1) k2Var2.f20791a).f35599f;
                                            j1.l(t0Var11115);
                                            t0Var11115.J.e("IABTCF_TCString change picked up in listener.");
                                            z1 z1Var = k2Var2.Q;
                                            w8.z.h(z1Var);
                                            z1Var.b(500L);
                                        }
                                    }
                                };
                            }
                            a1 a1Var1115 = j1Var3.f35598e;
                            j1.j(a1Var1115);
                            a1Var1115.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                            j1.k(k2Var);
                            k2Var.E();
                        }
                        z0Var = a1Var.f35356f;
                        if (z0Var.a() == 0) {
                            j1.l(t0Var4);
                            xsVar3.f(Long.valueOf(j), "Persisting first open");
                            z0Var.b(j);
                        }
                        j1.k(k2Var);
                        aVar = k2Var.M;
                        if (aVar.A()) {
                            a1 a1Var1116 = ((j1) aVar.f28395b).f35598e;
                            j1.j(a1Var1116);
                            a1Var1116.S.o(null);
                        }
                        if (j1Var2.e()) {
                            if (j1Var2.a()) {
                                e4Var2 = e4Var;
                                if (e4Var2.b0("android.permission.INTERNET")) {
                                    j1.l(t0Var4);
                                    xsVar6 = xsVar5;
                                    xsVar6.e("App is missing INTERNET permission");
                                } else {
                                    xsVar6 = xsVar5;
                                }
                                if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                    j1.l(t0Var4);
                                    xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                }
                                j1Var4 = j1Var2;
                                context = j1Var4.f35593a;
                                if (!d9.b.a(context).d()) {
                                    if (!e4.t0(context)) {
                                        j1.l(t0Var4);
                                        xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                    }
                                    if (!e4.U(context)) {
                                        j1.l(t0Var4);
                                        xsVar6.e("AppMeasurementService not registered/enabled");
                                    }
                                }
                                j1.l(t0Var4);
                                xsVar6.e("Uploading is not possible. App measurement disabled");
                            } else {
                                j1Var4 = j1Var2;
                                e4Var2 = e4Var;
                            }
                            t0Var = t0Var4;
                        } else {
                            j1Var4 = j1Var2;
                            e4Var2 = e4Var;
                            if (TextUtils.isEmpty(j1Var4.q().F())) {
                                String strF113 = j1Var4.q().F();
                                a1Var.x();
                                String string14 = a1Var.B().getString("gmp_app_id", null);
                                zIsEmpty = TextUtils.isEmpty(strF113);
                                boolean zIsEmpty13 = TextUtils.isEmpty(string14);
                                if (zIsEmpty) {
                                    zVar2 = zVar;
                                } else {
                                    zVar2 = zVar;
                                }
                                String strF114 = j1Var4.q().F();
                                a1Var.x();
                                SharedPreferences.Editor editorEdit15 = a1Var.B().edit();
                                editorEdit15.putString("gmp_app_id", strF114);
                                editorEdit15.apply();
                            } else {
                                zVar2 = zVar;
                            }
                            if (!a1Var.F().i(u1Var)) {
                                zVar2.o(null);
                            }
                            j1.k(k2Var);
                            k2Var.C.set(zVar2.n());
                            j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                            t0Var = t0Var4;
                            if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                zA = j1Var4.a();
                                sharedPreferences = a1Var.f35353c;
                                if (sharedPreferences == null) {
                                    zContains = z8;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (!zContains) {
                                    a1Var.G(!zA);
                                }
                                if (zA) {
                                    j1.k(k2Var);
                                    k2Var.L();
                                }
                                k3 k3Var13 = j1Var4.D;
                                j1.k(k3Var13);
                                k3Var13.f35616e.n();
                                j1Var4.o().B(new AtomicReference());
                                j1Var4.o().D(a1Var.U.o());
                            }
                        }
                        r4.a();
                        if (gVar.K(null, e0.P0)) {
                            e4Var2.x();
                            if (e4Var2.V() == 1) {
                                z10 = true;
                            } else {
                                z10 = z8;
                            }
                            if (z10) {
                                long jIntValue13 = ((Integer) e0.f35501w0.a(null)).intValue();
                                long jNextInt13 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                j1Var4.G.getClass();
                                jMax = Math.max(500L, ((jIntValue13 * 1000) + jNextInt13) - SystemClock.elapsedRealtime());
                                if (jMax > 500) {
                                    j1.l(t0Var);
                                    xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                }
                                j1.k(k2Var);
                                k2Var.x();
                                if (k2Var.H == null) {
                                    k2Var.H = new z1(k2Var, j1Var3, 0);
                                }
                                k2Var.H.b(jMax);
                            }
                        }
                        a1Var.K.b(true);
                        return;
                    }
                    j1.l(t0Var7);
                    str = "Can't initialize twice";
                    str2 = "Unknown";
                    t0Var7.f35750f.f(t0.G(packageName), "PackageManager is null, app identity information might be inaccurate. appId");
                    strB = m0Var2.I;
                    if (TextUtils.isEmpty(strB)) {
                        strB = w1.b(context2, j1Var8.L);
                    }
                    if (!TextUtils.isEmpty(strB)) {
                        str7 = strB;
                    }
                    m0Var2.K = str7;
                    if (iD == 0) {
                        j1.l(t0Var7);
                        t0Var7.J.g("App measurement enabled for app package, google app id", m0Var2.f35627c, m0Var2.K);
                    }
                    break;
                } catch (IllegalStateException e12) {
                    j1.l(t0Var7);
                    t0Var7.f35750f.g("Fetching Google App Id failed with exception. appId", t0.G(packageName), e12);
                }
                str4 = installerPackageName;
                i4 = Integer.MIN_VALUE;
                string = str2;
                str5 = string;
                m0Var2.f35627c = packageName;
                m0Var2.f35630f = str4;
                m0Var2.f35628d = str5;
                m0Var2.f35629e = i4;
                m0Var2.C = string;
                m0Var2.D = 0L;
                iD = j1Var8.d();
                if (iD == 0) {
                    j1.l(t0Var7);
                    t0Var7.J.e("App measurement collection enabled");
                } else if (iD == 1) {
                    j1.l(t0Var7);
                    t0Var7.H.e("App measurement deactivated via the manifest");
                } else if (iD == 3) {
                    j1.l(t0Var7);
                    t0Var7.H.e("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                } else if (iD == 4) {
                    j1.l(t0Var7);
                    t0Var7.H.e("App measurement disabled via the manifest");
                } else if (iD == 6) {
                    j1.l(t0Var7);
                    t0Var7.G.e("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                } else if (iD == 7) {
                    j1.l(t0Var7);
                    t0Var7.H.e("App measurement disabled via the global data collection setting");
                } else if (iD != 8) {
                    j1.l(t0Var7);
                    t0Var7.H.e("App measurement disabled");
                    j1.l(t0Var7);
                    t0Var7.C.e("Invalid scion state in identity");
                } else {
                    j1.l(t0Var7);
                    t0Var7.H.e("App measurement disabled due to denied storage consent");
                }
                m0Var2.K = "";
                listAsList = null;
                m0Var2.G = null;
                x9.g gVar4 = j1Var8.f35597d;
                j1Var = (j1) gVar4.f20791a;
                w8.z.e("analytics.safelisted_events");
                bundleL = gVar4.L();
                if (bundleL != null) {
                    if (bundleL.containsKey("analytics.safelisted_events")) {
                        numValueOf = Integer.valueOf(bundleL.getInt("analytics.safelisted_events"));
                    }
                    if (numValueOf != null) {
                        stringArray = j1Var.f35593a.getResources().getStringArray(numValueOf.intValue());
                        if (stringArray == null) {
                            listAsList = Arrays.asList(stringArray);
                            break;
                        }
                    }
                    if (listAsList != null) {
                        m0Var2.G = listAsList;
                    } else if (listAsList.isEmpty()) {
                        j1.l(t0Var7);
                        t0Var7.G.e("Safelisted event list is empty. Ignoring");
                    } else {
                        it = listAsList.iterator();
                        do {
                            if (it.hasNext()) {
                                str6 = (String) it.next();
                                e4Var3 = j1Var8.E;
                                j1.j(e4Var3);
                            } else {
                                m0Var2.G = listAsList;
                            }
                        } while (e4Var3.C0("safelisted event", str6));
                    }
                    if (packageManager != null) {
                        m0Var2.J = d9.a.n(context2) ? 1 : 0;
                    } else {
                        m0Var2.J = 0;
                    }
                    ((j1) m0Var2.f20791a).Y.incrementAndGet();
                    m0Var2.f35533b = true;
                    o2Var = new o2(j1Var6);
                    o2Var.z();
                    j1Var6.Q = o2Var;
                    if (!o2Var.f35533b) {
                        throw new IllegalStateException(str);
                    }
                    o2Var.f35666c = (JobScheduler) ((j1) o2Var.f20791a).f35593a.getSystemService("jobscheduler");
                    ((j1) o2Var.f20791a).Y.incrementAndGet();
                    o2Var.f35533b = true;
                    j1.l(t0Var4);
                    xsVar = t0Var4.I;
                    xsVar2 = t0Var4.H;
                    xsVar3 = t0Var4.J;
                    xsVar4 = t0Var4.f35750f;
                    gVar.E();
                    xsVar2.f(161000L, "App measurement initialized, version");
                    j1.l(t0Var4);
                    xsVar2.e("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                    strE = m0Var.E();
                    if (e4Var4.d0(strE, gVar.f35530c)) {
                        j1.l(t0Var4);
                        xsVar2.e("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                    } else {
                        j1.l(t0Var4);
                        xsVar2.e("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strE)));
                    }
                    j1.l(t0Var4);
                    xsVar.e("Debug-level message logging enabled");
                    i10 = j1Var6.W;
                    atomicInteger = j1Var6.Y;
                    if (i10 != atomicInteger.get()) {
                        j1.l(t0Var4);
                        xsVar4.g("Not all components initialized", Integer.valueOf(j1Var6.W), Integer.valueOf(atomicInteger.get()));
                    }
                    j1Var6.R = true;
                    j = j1Var6.Z;
                    u1Var = u1.ANALYTICS_STORAGE;
                    k2Var = j1Var6.I;
                    h1 h1Var8 = j1Var6.C;
                    j1.l(h1Var8);
                    h1Var8.x();
                    j1.g(j1Var6.Q);
                    iD2 = j1Var6.Q.D();
                    r4.a();
                    zK = gVar.K(null, e0.P0);
                    if (iD2 == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (zK) {
                        e4Var4.x();
                        if (e4Var4.V() == 1) {
                            e4Var4.x();
                            IntentFilter intentFilter13 = new IntentFilter();
                            intentFilter13.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                            intentFilter13.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            z11 = z2;
                            xsVar5 = xsVar4;
                            u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter13, 2);
                            t0 t0Var11115 = j1Var7.f35599f;
                            j1.l(t0Var11115);
                            t0Var11115.I.e("Registered app receiver");
                            if (z11) {
                                j1.g(j1Var6.Q);
                                j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                            }
                        } else if (z2) {
                            z2 = true;
                            e4Var4.x();
                            IntentFilter intentFilter14 = new IntentFilter();
                            intentFilter14.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                            intentFilter14.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            z11 = z2;
                            xsVar5 = xsVar4;
                            u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter14, 2);
                            t0 t0Var11116 = j1Var7.f35599f;
                            j1.l(t0Var11116);
                            t0Var11116.I.e("Registered app receiver");
                            if (z11) {
                                j1.g(j1Var6.Q);
                                j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                            }
                        } else {
                            xsVar5 = xsVar4;
                        }
                    } else if (z2) {
                        z2 = true;
                        e4Var4.x();
                        IntentFilter intentFilter15 = new IntentFilter();
                        intentFilter15.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        intentFilter15.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        z11 = z2;
                        xsVar5 = xsVar4;
                        u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter15, 2);
                        t0 t0Var11117 = j1Var7.f35599f;
                        j1.l(t0Var11117);
                        t0Var11117.I.e("Registered app receiver");
                        if (z11) {
                            j1.g(j1Var6.Q);
                            j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                        }
                    } else {
                        xsVar5 = xsVar4;
                    }
                    zVar = a1Var.C;
                    v1VarF = a1Var.F();
                    i11 = v1VarF.f35783b;
                    s1VarP = gVar.P("google_analytics_default_allow_ad_storage", false);
                    s1VarP2 = gVar.P("google_analytics_default_allow_analytics_storage", false);
                    s1Var = s1.UNINITIALIZED;
                    if (s1VarP == s1Var) {
                        j1Var2 = j1Var6;
                        e4Var = e4Var4;
                        if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                            if (TextUtils.isEmpty(j1Var2.q().F())) {
                                if (i11 == 0) {
                                }
                                j1.k(k2Var);
                                z8 = false;
                                k2Var.V(new v1(-10), false);
                            } else {
                                z8 = false;
                            }
                            v1Var = null;
                            if (v1Var != null) {
                                j1.k(k2Var);
                                k2Var.V(v1Var, true);
                            } else {
                                v1Var = v1VarF;
                            }
                            j1.k(k2Var);
                            j1Var3 = (j1) k2Var.f20791a;
                            k2Var.Z(v1Var);
                            a1Var.x();
                            int i115 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                            s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                            if (s1VarP3 != s1Var) {
                                j1.l(t0Var4);
                                xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                            }
                            s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                            if (s1VarP4 == s1Var) {
                                if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                    j1.k(k2Var);
                                    k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                }
                            } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                j1.k(k2Var);
                                k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                            }
                            boolM = gVar.M("google_analytics_tcf_data_enabled");
                            if (boolM != null) {
                                j1.l(t0Var4);
                                xsVar.e("TCF client enabled.");
                                j1.k(k2Var);
                                k2Var.x();
                                t0 t0Var11118 = j1Var3.f35599f;
                                j1.l(t0Var11118);
                                t0Var11118.I.e("Register tcfPrefChangeListener.");
                                if (k2Var.P == null) {
                                    k2Var.Q = new z1(k2Var, j1Var3, 2);
                                    k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                            k2 k2Var2 = k2Var;
                                            k2Var2.getClass();
                                            if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                t0 t0Var11119 = ((j1) k2Var2.f20791a).f35599f;
                                                j1.l(t0Var11119);
                                                t0Var11119.J.e("IABTCF_TCString change picked up in listener.");
                                                z1 z1Var = k2Var2.Q;
                                                w8.z.h(z1Var);
                                                z1Var.b(500L);
                                            }
                                        }
                                    };
                                }
                                a1 a1Var1117 = j1Var3.f35598e;
                                j1.j(a1Var1117);
                                a1Var1117.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                j1.k(k2Var);
                                k2Var.E();
                            } else {
                                j1.l(t0Var4);
                                xsVar.e("TCF client enabled.");
                                j1.k(k2Var);
                                k2Var.x();
                                t0 t0Var11119 = j1Var3.f35599f;
                                j1.l(t0Var11119);
                                t0Var11119.I.e("Register tcfPrefChangeListener.");
                                if (k2Var.P == null) {
                                    k2Var.Q = new z1(k2Var, j1Var3, 2);
                                    k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                            k2 k2Var2 = k2Var;
                                            k2Var2.getClass();
                                            if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                t0 t0Var111110 = ((j1) k2Var2.f20791a).f35599f;
                                                j1.l(t0Var111110);
                                                t0Var111110.J.e("IABTCF_TCString change picked up in listener.");
                                                z1 z1Var = k2Var2.Q;
                                                w8.z.h(z1Var);
                                                z1Var.b(500L);
                                            }
                                        }
                                    };
                                }
                                a1 a1Var1118 = j1Var3.f35598e;
                                j1.j(a1Var1118);
                                a1Var1118.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                j1.k(k2Var);
                                k2Var.E();
                            }
                            z0Var = a1Var.f35356f;
                            if (z0Var.a() == 0) {
                                j1.l(t0Var4);
                                xsVar3.f(Long.valueOf(j), "Persisting first open");
                                z0Var.b(j);
                            }
                            j1.k(k2Var);
                            aVar = k2Var.M;
                            if (aVar.A()) {
                                a1 a1Var1119 = ((j1) aVar.f28395b).f35598e;
                                j1.j(a1Var1119);
                                a1Var1119.S.o(null);
                            }
                            if (j1Var2.e()) {
                                if (j1Var2.a()) {
                                    e4Var2 = e4Var;
                                    if (e4Var2.b0("android.permission.INTERNET")) {
                                        j1.l(t0Var4);
                                        xsVar6 = xsVar5;
                                        xsVar6.e("App is missing INTERNET permission");
                                    } else {
                                        xsVar6 = xsVar5;
                                    }
                                    if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                        j1.l(t0Var4);
                                        xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                    }
                                    j1Var4 = j1Var2;
                                    context = j1Var4.f35593a;
                                    if (!d9.b.a(context).d()) {
                                        if (!e4.t0(context)) {
                                            j1.l(t0Var4);
                                            xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                        }
                                        if (!e4.U(context)) {
                                            j1.l(t0Var4);
                                            xsVar6.e("AppMeasurementService not registered/enabled");
                                        }
                                    }
                                    j1.l(t0Var4);
                                    xsVar6.e("Uploading is not possible. App measurement disabled");
                                } else {
                                    j1Var4 = j1Var2;
                                    e4Var2 = e4Var;
                                }
                                t0Var = t0Var4;
                            } else {
                                j1Var4 = j1Var2;
                                e4Var2 = e4Var;
                                if (TextUtils.isEmpty(j1Var4.q().F())) {
                                    String strF115 = j1Var4.q().F();
                                    a1Var.x();
                                    String string15 = a1Var.B().getString("gmp_app_id", null);
                                    zIsEmpty = TextUtils.isEmpty(strF115);
                                    boolean zIsEmpty14 = TextUtils.isEmpty(string15);
                                    if (zIsEmpty) {
                                        zVar2 = zVar;
                                    } else {
                                        zVar2 = zVar;
                                    }
                                    String strF116 = j1Var4.q().F();
                                    a1Var.x();
                                    SharedPreferences.Editor editorEdit16 = a1Var.B().edit();
                                    editorEdit16.putString("gmp_app_id", strF116);
                                    editorEdit16.apply();
                                } else {
                                    zVar2 = zVar;
                                }
                                if (!a1Var.F().i(u1Var)) {
                                    zVar2.o(null);
                                }
                                j1.k(k2Var);
                                k2Var.C.set(zVar2.n());
                                j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                t0Var = t0Var4;
                                if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                    zA = j1Var4.a();
                                    sharedPreferences = a1Var.f35353c;
                                    if (sharedPreferences == null) {
                                        zContains = z8;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains) {
                                        a1Var.G(!zA);
                                    }
                                    if (zA) {
                                        j1.k(k2Var);
                                        k2Var.L();
                                    }
                                    k3 k3Var14 = j1Var4.D;
                                    j1.k(k3Var14);
                                    k3Var14.f35616e.n();
                                    j1Var4.o().B(new AtomicReference());
                                    j1Var4.o().D(a1Var.U.o());
                                }
                            }
                            r4.a();
                            if (gVar.K(null, e0.P0)) {
                                e4Var2.x();
                                if (e4Var2.V() == 1) {
                                    z10 = true;
                                } else {
                                    z10 = z8;
                                }
                                if (z10) {
                                    long jIntValue14 = ((Integer) e0.f35501w0.a(null)).intValue();
                                    long jNextInt14 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                    j1Var4.G.getClass();
                                    jMax = Math.max(500L, ((jIntValue14 * 1000) + jNextInt14) - SystemClock.elapsedRealtime());
                                    if (jMax > 500) {
                                        j1.l(t0Var);
                                        xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                    }
                                    j1.k(k2Var);
                                    k2Var.x();
                                    if (k2Var.H == null) {
                                        k2Var.H = new z1(k2Var, j1Var3, 0);
                                    }
                                    k2Var.H.b(jMax);
                                }
                            }
                            a1Var.K.b(true);
                            return;
                        }
                        EnumMap enumMap9 = new EnumMap(u1.class);
                        enumMap9.put(u1.AD_STORAGE, s1VarP);
                        enumMap9.put(u1Var, s1VarP2);
                        v1Var = new v1(enumMap9, -10);
                    } else {
                        j1Var2 = j1Var6;
                        e4Var = e4Var4;
                        if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                            if (TextUtils.isEmpty(j1Var2.q().F())) {
                                if (i11 == 0) {
                                }
                                j1.k(k2Var);
                                z8 = false;
                                k2Var.V(new v1(-10), false);
                            } else {
                                z8 = false;
                            }
                            v1Var = null;
                            if (v1Var != null) {
                                j1.k(k2Var);
                                k2Var.V(v1Var, true);
                            } else {
                                v1Var = v1VarF;
                            }
                            j1.k(k2Var);
                            j1Var3 = (j1) k2Var.f20791a;
                            k2Var.Z(v1Var);
                            a1Var.x();
                            int i116 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                            s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                            if (s1VarP3 != s1Var) {
                                j1.l(t0Var4);
                                xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                            }
                            s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                            if (s1VarP4 == s1Var) {
                                if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                    j1.k(k2Var);
                                    k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                                }
                            } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                j1.k(k2Var);
                                k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                            }
                            boolM = gVar.M("google_analytics_tcf_data_enabled");
                            if (boolM != null) {
                                j1.l(t0Var4);
                                xsVar.e("TCF client enabled.");
                                j1.k(k2Var);
                                k2Var.x();
                                t0 t0Var111110 = j1Var3.f35599f;
                                j1.l(t0Var111110);
                                t0Var111110.I.e("Register tcfPrefChangeListener.");
                                if (k2Var.P == null) {
                                    k2Var.Q = new z1(k2Var, j1Var3, 2);
                                    k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                            k2 k2Var2 = k2Var;
                                            k2Var2.getClass();
                                            if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                t0 t0Var111111 = ((j1) k2Var2.f20791a).f35599f;
                                                j1.l(t0Var111111);
                                                t0Var111111.J.e("IABTCF_TCString change picked up in listener.");
                                                z1 z1Var = k2Var2.Q;
                                                w8.z.h(z1Var);
                                                z1Var.b(500L);
                                            }
                                        }
                                    };
                                }
                                a1 a1Var11110 = j1Var3.f35598e;
                                j1.j(a1Var11110);
                                a1Var11110.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                j1.k(k2Var);
                                k2Var.E();
                            } else {
                                j1.l(t0Var4);
                                xsVar.e("TCF client enabled.");
                                j1.k(k2Var);
                                k2Var.x();
                                t0 t0Var111111 = j1Var3.f35599f;
                                j1.l(t0Var111111);
                                t0Var111111.I.e("Register tcfPrefChangeListener.");
                                if (k2Var.P == null) {
                                    k2Var.Q = new z1(k2Var, j1Var3, 2);
                                    k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                            k2 k2Var2 = k2Var;
                                            k2Var2.getClass();
                                            if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                                t0 t0Var111112 = ((j1) k2Var2.f20791a).f35599f;
                                                j1.l(t0Var111112);
                                                t0Var111112.J.e("IABTCF_TCString change picked up in listener.");
                                                z1 z1Var = k2Var2.Q;
                                                w8.z.h(z1Var);
                                                z1Var.b(500L);
                                            }
                                        }
                                    };
                                }
                                a1 a1Var11111 = j1Var3.f35598e;
                                j1.j(a1Var11111);
                                a1Var11111.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                                j1.k(k2Var);
                                k2Var.E();
                            }
                            z0Var = a1Var.f35356f;
                            if (z0Var.a() == 0) {
                                j1.l(t0Var4);
                                xsVar3.f(Long.valueOf(j), "Persisting first open");
                                z0Var.b(j);
                            }
                            j1.k(k2Var);
                            aVar = k2Var.M;
                            if (aVar.A()) {
                                a1 a1Var11112 = ((j1) aVar.f28395b).f35598e;
                                j1.j(a1Var11112);
                                a1Var11112.S.o(null);
                            }
                            if (j1Var2.e()) {
                                if (j1Var2.a()) {
                                    e4Var2 = e4Var;
                                    if (e4Var2.b0("android.permission.INTERNET")) {
                                        j1.l(t0Var4);
                                        xsVar6 = xsVar5;
                                        xsVar6.e("App is missing INTERNET permission");
                                    } else {
                                        xsVar6 = xsVar5;
                                    }
                                    if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                        j1.l(t0Var4);
                                        xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                    }
                                    j1Var4 = j1Var2;
                                    context = j1Var4.f35593a;
                                    if (!d9.b.a(context).d()) {
                                        if (!e4.t0(context)) {
                                            j1.l(t0Var4);
                                            xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                        }
                                        if (!e4.U(context)) {
                                            j1.l(t0Var4);
                                            xsVar6.e("AppMeasurementService not registered/enabled");
                                        }
                                    }
                                    j1.l(t0Var4);
                                    xsVar6.e("Uploading is not possible. App measurement disabled");
                                } else {
                                    j1Var4 = j1Var2;
                                    e4Var2 = e4Var;
                                }
                                t0Var = t0Var4;
                            } else {
                                j1Var4 = j1Var2;
                                e4Var2 = e4Var;
                                if (TextUtils.isEmpty(j1Var4.q().F())) {
                                    String strF117 = j1Var4.q().F();
                                    a1Var.x();
                                    String string16 = a1Var.B().getString("gmp_app_id", null);
                                    zIsEmpty = TextUtils.isEmpty(strF117);
                                    boolean zIsEmpty15 = TextUtils.isEmpty(string16);
                                    if (zIsEmpty) {
                                        zVar2 = zVar;
                                    } else {
                                        zVar2 = zVar;
                                    }
                                    String strF118 = j1Var4.q().F();
                                    a1Var.x();
                                    SharedPreferences.Editor editorEdit17 = a1Var.B().edit();
                                    editorEdit17.putString("gmp_app_id", strF118);
                                    editorEdit17.apply();
                                } else {
                                    zVar2 = zVar;
                                }
                                if (!a1Var.F().i(u1Var)) {
                                    zVar2.o(null);
                                }
                                j1.k(k2Var);
                                k2Var.C.set(zVar2.n());
                                j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                t0Var = t0Var4;
                                if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                    zA = j1Var4.a();
                                    sharedPreferences = a1Var.f35353c;
                                    if (sharedPreferences == null) {
                                        zContains = z8;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains) {
                                        a1Var.G(!zA);
                                    }
                                    if (zA) {
                                        j1.k(k2Var);
                                        k2Var.L();
                                    }
                                    k3 k3Var15 = j1Var4.D;
                                    j1.k(k3Var15);
                                    k3Var15.f35616e.n();
                                    j1Var4.o().B(new AtomicReference());
                                    j1Var4.o().D(a1Var.U.o());
                                }
                            }
                            r4.a();
                            if (gVar.K(null, e0.P0)) {
                                e4Var2.x();
                                if (e4Var2.V() == 1) {
                                    z10 = true;
                                } else {
                                    z10 = z8;
                                }
                                if (z10) {
                                    long jIntValue15 = ((Integer) e0.f35501w0.a(null)).intValue();
                                    long jNextInt15 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                    j1Var4.G.getClass();
                                    jMax = Math.max(500L, ((jIntValue15 * 1000) + jNextInt15) - SystemClock.elapsedRealtime());
                                    if (jMax > 500) {
                                        j1.l(t0Var);
                                        xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                    }
                                    j1.k(k2Var);
                                    k2Var.x();
                                    if (k2Var.H == null) {
                                        k2Var.H = new z1(k2Var, j1Var3, 0);
                                    }
                                    k2Var.H.b(jMax);
                                }
                            }
                            a1Var.K.b(true);
                            return;
                        }
                        EnumMap enumMap10 = new EnumMap(u1.class);
                        enumMap10.put(u1.AD_STORAGE, s1VarP);
                        enumMap10.put(u1Var, s1VarP2);
                        v1Var = new v1(enumMap10, -10);
                    }
                    z8 = false;
                    if (v1Var != null) {
                        j1.k(k2Var);
                        k2Var.V(v1Var, true);
                    } else {
                        v1Var = v1VarF;
                    }
                    j1.k(k2Var);
                    j1Var3 = (j1) k2Var.f20791a;
                    k2Var.Z(v1Var);
                    a1Var.x();
                    int i117 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                    s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                    if (s1VarP3 != s1Var) {
                        j1.l(t0Var4);
                        xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                    }
                    s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                    if (s1VarP4 == s1Var) {
                        if (!TextUtils.isEmpty(j1Var2.q().F())) {
                            j1.k(k2Var);
                            k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                        }
                    } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                        j1.k(k2Var);
                        k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                    }
                    boolM = gVar.M("google_analytics_tcf_data_enabled");
                    if (boolM != null) {
                        j1.l(t0Var4);
                        xsVar.e("TCF client enabled.");
                        j1.k(k2Var);
                        k2Var.x();
                        t0 t0Var111112 = j1Var3.f35599f;
                        j1.l(t0Var111112);
                        t0Var111112.I.e("Register tcfPrefChangeListener.");
                        if (k2Var.P == null) {
                            k2Var.Q = new z1(k2Var, j1Var3, 2);
                            k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                    k2 k2Var2 = k2Var;
                                    k2Var2.getClass();
                                    if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                        t0 t0Var111113 = ((j1) k2Var2.f20791a).f35599f;
                                        j1.l(t0Var111113);
                                        t0Var111113.J.e("IABTCF_TCString change picked up in listener.");
                                        z1 z1Var = k2Var2.Q;
                                        w8.z.h(z1Var);
                                        z1Var.b(500L);
                                    }
                                }
                            };
                        }
                        a1 a1Var11113 = j1Var3.f35598e;
                        j1.j(a1Var11113);
                        a1Var11113.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                        j1.k(k2Var);
                        k2Var.E();
                    } else {
                        j1.l(t0Var4);
                        xsVar.e("TCF client enabled.");
                        j1.k(k2Var);
                        k2Var.x();
                        t0 t0Var111113 = j1Var3.f35599f;
                        j1.l(t0Var111113);
                        t0Var111113.I.e("Register tcfPrefChangeListener.");
                        if (k2Var.P == null) {
                            k2Var.Q = new z1(k2Var, j1Var3, 2);
                            k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                    k2 k2Var2 = k2Var;
                                    k2Var2.getClass();
                                    if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                        t0 t0Var111114 = ((j1) k2Var2.f20791a).f35599f;
                                        j1.l(t0Var111114);
                                        t0Var111114.J.e("IABTCF_TCString change picked up in listener.");
                                        z1 z1Var = k2Var2.Q;
                                        w8.z.h(z1Var);
                                        z1Var.b(500L);
                                    }
                                }
                            };
                        }
                        a1 a1Var11114 = j1Var3.f35598e;
                        j1.j(a1Var11114);
                        a1Var11114.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                        j1.k(k2Var);
                        k2Var.E();
                    }
                    z0Var = a1Var.f35356f;
                    if (z0Var.a() == 0) {
                        j1.l(t0Var4);
                        xsVar3.f(Long.valueOf(j), "Persisting first open");
                        z0Var.b(j);
                    }
                    j1.k(k2Var);
                    aVar = k2Var.M;
                    if (aVar.A()) {
                        a1 a1Var11115 = ((j1) aVar.f28395b).f35598e;
                        j1.j(a1Var11115);
                        a1Var11115.S.o(null);
                    }
                    if (j1Var2.e()) {
                        if (j1Var2.a()) {
                            e4Var2 = e4Var;
                            if (e4Var2.b0("android.permission.INTERNET")) {
                                j1.l(t0Var4);
                                xsVar6 = xsVar5;
                                xsVar6.e("App is missing INTERNET permission");
                            } else {
                                xsVar6 = xsVar5;
                            }
                            if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                j1.l(t0Var4);
                                xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                            }
                            j1Var4 = j1Var2;
                            context = j1Var4.f35593a;
                            if (!d9.b.a(context).d()) {
                                if (!e4.t0(context)) {
                                    j1.l(t0Var4);
                                    xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                }
                                if (!e4.U(context)) {
                                    j1.l(t0Var4);
                                    xsVar6.e("AppMeasurementService not registered/enabled");
                                }
                            }
                            j1.l(t0Var4);
                            xsVar6.e("Uploading is not possible. App measurement disabled");
                        } else {
                            j1Var4 = j1Var2;
                            e4Var2 = e4Var;
                        }
                        t0Var = t0Var4;
                    } else {
                        j1Var4 = j1Var2;
                        e4Var2 = e4Var;
                        if (TextUtils.isEmpty(j1Var4.q().F())) {
                            String strF119 = j1Var4.q().F();
                            a1Var.x();
                            String string17 = a1Var.B().getString("gmp_app_id", null);
                            zIsEmpty = TextUtils.isEmpty(strF119);
                            boolean zIsEmpty16 = TextUtils.isEmpty(string17);
                            if (zIsEmpty) {
                                zVar2 = zVar;
                            } else {
                                zVar2 = zVar;
                            }
                            String strF1110 = j1Var4.q().F();
                            a1Var.x();
                            SharedPreferences.Editor editorEdit18 = a1Var.B().edit();
                            editorEdit18.putString("gmp_app_id", strF1110);
                            editorEdit18.apply();
                        } else {
                            zVar2 = zVar;
                        }
                        if (!a1Var.F().i(u1Var)) {
                            zVar2.o(null);
                        }
                        j1.k(k2Var);
                        k2Var.C.set(zVar2.n());
                        j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                        t0Var = t0Var4;
                        if (!TextUtils.isEmpty(j1Var4.q().F())) {
                            zA = j1Var4.a();
                            sharedPreferences = a1Var.f35353c;
                            if (sharedPreferences == null) {
                                zContains = z8;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains) {
                                a1Var.G(!zA);
                            }
                            if (zA) {
                                j1.k(k2Var);
                                k2Var.L();
                            }
                            k3 k3Var16 = j1Var4.D;
                            j1.k(k3Var16);
                            k3Var16.f35616e.n();
                            j1Var4.o().B(new AtomicReference());
                            j1Var4.o().D(a1Var.U.o());
                        }
                    }
                    r4.a();
                    if (gVar.K(null, e0.P0)) {
                        e4Var2.x();
                        if (e4Var2.V() == 1) {
                            z10 = true;
                        } else {
                            z10 = z8;
                        }
                        if (z10) {
                            long jIntValue16 = ((Integer) e0.f35501w0.a(null)).intValue();
                            long jNextInt16 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                            j1Var4.G.getClass();
                            jMax = Math.max(500L, ((jIntValue16 * 1000) + jNextInt16) - SystemClock.elapsedRealtime());
                            if (jMax > 500) {
                                j1.l(t0Var);
                                xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                            }
                            j1.k(k2Var);
                            k2Var.x();
                            if (k2Var.H == null) {
                                k2Var.H = new z1(k2Var, j1Var3, 0);
                            }
                            k2Var.H.b(jMax);
                        }
                    }
                    a1Var.K.b(true);
                    return;
                }
                t0 t0Var121 = j1Var.f35599f;
                j1.l(t0Var121);
                t0Var121.f35750f.e("Failed to load metadata: Metadata bundle is null");
                numValueOf = null;
                if (numValueOf != null) {
                    stringArray = j1Var.f35593a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = Arrays.asList(stringArray);
                        break;
                    }
                }
                if (listAsList != null) {
                    m0Var2.G = listAsList;
                } else if (listAsList.isEmpty()) {
                    j1.l(t0Var7);
                    t0Var7.G.e("Safelisted event list is empty. Ignoring");
                } else {
                    it = listAsList.iterator();
                    do {
                        if (it.hasNext()) {
                            str6 = (String) it.next();
                            e4Var3 = j1Var8.E;
                            j1.j(e4Var3);
                        } else {
                            m0Var2.G = listAsList;
                        }
                    } while (e4Var3.C0("safelisted event", str6));
                }
                if (packageManager != null) {
                    m0Var2.J = d9.a.n(context2) ? 1 : 0;
                } else {
                    m0Var2.J = 0;
                }
                ((j1) m0Var2.f20791a).Y.incrementAndGet();
                m0Var2.f35533b = true;
                o2Var = new o2(j1Var6);
                o2Var.z();
                j1Var6.Q = o2Var;
                if (!o2Var.f35533b) {
                    throw new IllegalStateException(str);
                }
                o2Var.f35666c = (JobScheduler) ((j1) o2Var.f20791a).f35593a.getSystemService("jobscheduler");
                ((j1) o2Var.f20791a).Y.incrementAndGet();
                o2Var.f35533b = true;
                j1.l(t0Var4);
                xsVar = t0Var4.I;
                xsVar2 = t0Var4.H;
                xsVar3 = t0Var4.J;
                xsVar4 = t0Var4.f35750f;
                gVar.E();
                xsVar2.f(161000L, "App measurement initialized, version");
                j1.l(t0Var4);
                xsVar2.e("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                strE = m0Var.E();
                if (e4Var4.d0(strE, gVar.f35530c)) {
                    j1.l(t0Var4);
                    xsVar2.e("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                } else {
                    j1.l(t0Var4);
                    xsVar2.e("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strE)));
                }
                j1.l(t0Var4);
                xsVar.e("Debug-level message logging enabled");
                i10 = j1Var6.W;
                atomicInteger = j1Var6.Y;
                if (i10 != atomicInteger.get()) {
                    j1.l(t0Var4);
                    xsVar4.g("Not all components initialized", Integer.valueOf(j1Var6.W), Integer.valueOf(atomicInteger.get()));
                }
                j1Var6.R = true;
                j = j1Var6.Z;
                u1Var = u1.ANALYTICS_STORAGE;
                k2Var = j1Var6.I;
                h1 h1Var9 = j1Var6.C;
                j1.l(h1Var9);
                h1Var9.x();
                j1.g(j1Var6.Q);
                iD2 = j1Var6.Q.D();
                r4.a();
                zK = gVar.K(null, e0.P0);
                if (iD2 == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (zK) {
                    e4Var4.x();
                    if (e4Var4.V() == 1) {
                        e4Var4.x();
                        IntentFilter intentFilter16 = new IntentFilter();
                        intentFilter16.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        intentFilter16.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        z11 = z2;
                        xsVar5 = xsVar4;
                        u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter16, 2);
                        t0 t0Var111114 = j1Var7.f35599f;
                        j1.l(t0Var111114);
                        t0Var111114.I.e("Registered app receiver");
                        if (z11) {
                            j1.g(j1Var6.Q);
                            j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                        }
                    } else if (z2) {
                        z2 = true;
                        e4Var4.x();
                        IntentFilter intentFilter17 = new IntentFilter();
                        intentFilter17.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        intentFilter17.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        z11 = z2;
                        xsVar5 = xsVar4;
                        u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter17, 2);
                        t0 t0Var111115 = j1Var7.f35599f;
                        j1.l(t0Var111115);
                        t0Var111115.I.e("Registered app receiver");
                        if (z11) {
                            j1.g(j1Var6.Q);
                            j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                        }
                    } else {
                        xsVar5 = xsVar4;
                    }
                } else if (z2) {
                    z2 = true;
                    e4Var4.x();
                    IntentFilter intentFilter18 = new IntentFilter();
                    intentFilter18.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intentFilter18.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    z11 = z2;
                    xsVar5 = xsVar4;
                    u2.b.b(j1Var7.f35593a, new lg(j1Var7), intentFilter18, 2);
                    t0 t0Var111116 = j1Var7.f35599f;
                    j1.l(t0Var111116);
                    t0Var111116.I.e("Registered app receiver");
                    if (z11) {
                        j1.g(j1Var6.Q);
                        j1Var6.Q.B(((Long) e0.C.a(null)).longValue());
                    }
                } else {
                    xsVar5 = xsVar4;
                }
                zVar = a1Var.C;
                v1VarF = a1Var.F();
                i11 = v1VarF.f35783b;
                s1VarP = gVar.P("google_analytics_default_allow_ad_storage", false);
                s1VarP2 = gVar.P("google_analytics_default_allow_analytics_storage", false);
                s1Var = s1.UNINITIALIZED;
                if (s1VarP == s1Var) {
                    j1Var2 = j1Var6;
                    e4Var = e4Var4;
                    if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                        if (TextUtils.isEmpty(j1Var2.q().F())) {
                            if (i11 == 0) {
                            }
                            j1.k(k2Var);
                            z8 = false;
                            k2Var.V(new v1(-10), false);
                        } else {
                            z8 = false;
                        }
                        v1Var = null;
                        if (v1Var != null) {
                            j1.k(k2Var);
                            k2Var.V(v1Var, true);
                        } else {
                            v1Var = v1VarF;
                        }
                        j1.k(k2Var);
                        j1Var3 = (j1) k2Var.f20791a;
                        k2Var.Z(v1Var);
                        a1Var.x();
                        int i118 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                        s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                        if (s1VarP3 != s1Var) {
                            j1.l(t0Var4);
                            xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                        }
                        s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                        if (s1VarP4 == s1Var) {
                            if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                j1.k(k2Var);
                                k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                            }
                        } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                            j1.k(k2Var);
                            k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                        }
                        boolM = gVar.M("google_analytics_tcf_data_enabled");
                        if (boolM != null) {
                            j1.l(t0Var4);
                            xsVar.e("TCF client enabled.");
                            j1.k(k2Var);
                            k2Var.x();
                            t0 t0Var111117 = j1Var3.f35599f;
                            j1.l(t0Var111117);
                            t0Var111117.I.e("Register tcfPrefChangeListener.");
                            if (k2Var.P == null) {
                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                        k2 k2Var2 = k2Var;
                                        k2Var2.getClass();
                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                            t0 t0Var111118 = ((j1) k2Var2.f20791a).f35599f;
                                            j1.l(t0Var111118);
                                            t0Var111118.J.e("IABTCF_TCString change picked up in listener.");
                                            z1 z1Var = k2Var2.Q;
                                            w8.z.h(z1Var);
                                            z1Var.b(500L);
                                        }
                                    }
                                };
                            }
                            a1 a1Var11116 = j1Var3.f35598e;
                            j1.j(a1Var11116);
                            a1Var11116.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                            j1.k(k2Var);
                            k2Var.E();
                        } else {
                            j1.l(t0Var4);
                            xsVar.e("TCF client enabled.");
                            j1.k(k2Var);
                            k2Var.x();
                            t0 t0Var111118 = j1Var3.f35599f;
                            j1.l(t0Var111118);
                            t0Var111118.I.e("Register tcfPrefChangeListener.");
                            if (k2Var.P == null) {
                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                        k2 k2Var2 = k2Var;
                                        k2Var2.getClass();
                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                            t0 t0Var111119 = ((j1) k2Var2.f20791a).f35599f;
                                            j1.l(t0Var111119);
                                            t0Var111119.J.e("IABTCF_TCString change picked up in listener.");
                                            z1 z1Var = k2Var2.Q;
                                            w8.z.h(z1Var);
                                            z1Var.b(500L);
                                        }
                                    }
                                };
                            }
                            a1 a1Var11117 = j1Var3.f35598e;
                            j1.j(a1Var11117);
                            a1Var11117.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                            j1.k(k2Var);
                            k2Var.E();
                        }
                        z0Var = a1Var.f35356f;
                        if (z0Var.a() == 0) {
                            j1.l(t0Var4);
                            xsVar3.f(Long.valueOf(j), "Persisting first open");
                            z0Var.b(j);
                        }
                        j1.k(k2Var);
                        aVar = k2Var.M;
                        if (aVar.A()) {
                            a1 a1Var11118 = ((j1) aVar.f28395b).f35598e;
                            j1.j(a1Var11118);
                            a1Var11118.S.o(null);
                        }
                        if (j1Var2.e()) {
                            if (j1Var2.a()) {
                                e4Var2 = e4Var;
                                if (e4Var2.b0("android.permission.INTERNET")) {
                                    j1.l(t0Var4);
                                    xsVar6 = xsVar5;
                                    xsVar6.e("App is missing INTERNET permission");
                                } else {
                                    xsVar6 = xsVar5;
                                }
                                if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                    j1.l(t0Var4);
                                    xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                }
                                j1Var4 = j1Var2;
                                context = j1Var4.f35593a;
                                if (!d9.b.a(context).d()) {
                                    if (!e4.t0(context)) {
                                        j1.l(t0Var4);
                                        xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                    }
                                    if (!e4.U(context)) {
                                        j1.l(t0Var4);
                                        xsVar6.e("AppMeasurementService not registered/enabled");
                                    }
                                }
                                j1.l(t0Var4);
                                xsVar6.e("Uploading is not possible. App measurement disabled");
                            } else {
                                j1Var4 = j1Var2;
                                e4Var2 = e4Var;
                            }
                            t0Var = t0Var4;
                        } else {
                            j1Var4 = j1Var2;
                            e4Var2 = e4Var;
                            if (TextUtils.isEmpty(j1Var4.q().F())) {
                                String strF1111 = j1Var4.q().F();
                                a1Var.x();
                                String string18 = a1Var.B().getString("gmp_app_id", null);
                                zIsEmpty = TextUtils.isEmpty(strF1111);
                                boolean zIsEmpty17 = TextUtils.isEmpty(string18);
                                if (zIsEmpty) {
                                    zVar2 = zVar;
                                } else {
                                    zVar2 = zVar;
                                }
                                String strF1112 = j1Var4.q().F();
                                a1Var.x();
                                SharedPreferences.Editor editorEdit19 = a1Var.B().edit();
                                editorEdit19.putString("gmp_app_id", strF1112);
                                editorEdit19.apply();
                            } else {
                                zVar2 = zVar;
                            }
                            if (!a1Var.F().i(u1Var)) {
                                zVar2.o(null);
                            }
                            j1.k(k2Var);
                            k2Var.C.set(zVar2.n());
                            j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                            t0Var = t0Var4;
                            if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                zA = j1Var4.a();
                                sharedPreferences = a1Var.f35353c;
                                if (sharedPreferences == null) {
                                    zContains = z8;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (!zContains) {
                                    a1Var.G(!zA);
                                }
                                if (zA) {
                                    j1.k(k2Var);
                                    k2Var.L();
                                }
                                k3 k3Var17 = j1Var4.D;
                                j1.k(k3Var17);
                                k3Var17.f35616e.n();
                                j1Var4.o().B(new AtomicReference());
                                j1Var4.o().D(a1Var.U.o());
                            }
                        }
                        r4.a();
                        if (gVar.K(null, e0.P0)) {
                            e4Var2.x();
                            if (e4Var2.V() == 1) {
                                z10 = true;
                            } else {
                                z10 = z8;
                            }
                            if (z10) {
                                long jIntValue17 = ((Integer) e0.f35501w0.a(null)).intValue();
                                long jNextInt17 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                j1Var4.G.getClass();
                                jMax = Math.max(500L, ((jIntValue17 * 1000) + jNextInt17) - SystemClock.elapsedRealtime());
                                if (jMax > 500) {
                                    j1.l(t0Var);
                                    xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                }
                                j1.k(k2Var);
                                k2Var.x();
                                if (k2Var.H == null) {
                                    k2Var.H = new z1(k2Var, j1Var3, 0);
                                }
                                k2Var.H.b(jMax);
                            }
                        }
                        a1Var.K.b(true);
                        return;
                    }
                    EnumMap enumMap11 = new EnumMap(u1.class);
                    enumMap11.put(u1.AD_STORAGE, s1VarP);
                    enumMap11.put(u1Var, s1VarP2);
                    v1Var = new v1(enumMap11, -10);
                } else {
                    j1Var2 = j1Var6;
                    e4Var = e4Var4;
                    if (v1.l(-10, a1Var.B().getInt("consent_source", 100))) {
                        if (TextUtils.isEmpty(j1Var2.q().F())) {
                            if (i11 == 0) {
                            }
                            j1.k(k2Var);
                            z8 = false;
                            k2Var.V(new v1(-10), false);
                        } else {
                            z8 = false;
                        }
                        v1Var = null;
                        if (v1Var != null) {
                            j1.k(k2Var);
                            k2Var.V(v1Var, true);
                        } else {
                            v1Var = v1VarF;
                        }
                        j1.k(k2Var);
                        j1Var3 = (j1) k2Var.f20791a;
                        k2Var.Z(v1Var);
                        a1Var.x();
                        int i119 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                        s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                        if (s1VarP3 != s1Var) {
                            j1.l(t0Var4);
                            xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                        }
                        s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                        if (s1VarP4 == s1Var) {
                            if (!TextUtils.isEmpty(j1Var2.q().F())) {
                                j1.k(k2Var);
                                k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                            }
                        } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                            j1.k(k2Var);
                            k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                        }
                        boolM = gVar.M("google_analytics_tcf_data_enabled");
                        if (boolM != null) {
                            j1.l(t0Var4);
                            xsVar.e("TCF client enabled.");
                            j1.k(k2Var);
                            k2Var.x();
                            t0 t0Var111119 = j1Var3.f35599f;
                            j1.l(t0Var111119);
                            t0Var111119.I.e("Register tcfPrefChangeListener.");
                            if (k2Var.P == null) {
                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                        k2 k2Var2 = k2Var;
                                        k2Var2.getClass();
                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                            t0 t0Var1111110 = ((j1) k2Var2.f20791a).f35599f;
                                            j1.l(t0Var1111110);
                                            t0Var1111110.J.e("IABTCF_TCString change picked up in listener.");
                                            z1 z1Var = k2Var2.Q;
                                            w8.z.h(z1Var);
                                            z1Var.b(500L);
                                        }
                                    }
                                };
                            }
                            a1 a1Var11119 = j1Var3.f35598e;
                            j1.j(a1Var11119);
                            a1Var11119.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                            j1.k(k2Var);
                            k2Var.E();
                        } else {
                            j1.l(t0Var4);
                            xsVar.e("TCF client enabled.");
                            j1.k(k2Var);
                            k2Var.x();
                            t0 t0Var1111110 = j1Var3.f35599f;
                            j1.l(t0Var1111110);
                            t0Var1111110.I.e("Register tcfPrefChangeListener.");
                            if (k2Var.P == null) {
                                k2Var.Q = new z1(k2Var, j1Var3, 2);
                                k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                        k2 k2Var2 = k2Var;
                                        k2Var2.getClass();
                                        if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                            t0 t0Var1111111 = ((j1) k2Var2.f20791a).f35599f;
                                            j1.l(t0Var1111111);
                                            t0Var1111111.J.e("IABTCF_TCString change picked up in listener.");
                                            z1 z1Var = k2Var2.Q;
                                            w8.z.h(z1Var);
                                            z1Var.b(500L);
                                        }
                                    }
                                };
                            }
                            a1 a1Var111110 = j1Var3.f35598e;
                            j1.j(a1Var111110);
                            a1Var111110.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                            j1.k(k2Var);
                            k2Var.E();
                        }
                        z0Var = a1Var.f35356f;
                        if (z0Var.a() == 0) {
                            j1.l(t0Var4);
                            xsVar3.f(Long.valueOf(j), "Persisting first open");
                            z0Var.b(j);
                        }
                        j1.k(k2Var);
                        aVar = k2Var.M;
                        if (aVar.A()) {
                            a1 a1Var111111 = ((j1) aVar.f28395b).f35598e;
                            j1.j(a1Var111111);
                            a1Var111111.S.o(null);
                        }
                        if (j1Var2.e()) {
                            if (j1Var2.a()) {
                                e4Var2 = e4Var;
                                if (e4Var2.b0("android.permission.INTERNET")) {
                                    j1.l(t0Var4);
                                    xsVar6 = xsVar5;
                                    xsVar6.e("App is missing INTERNET permission");
                                } else {
                                    xsVar6 = xsVar5;
                                }
                                if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                                    j1.l(t0Var4);
                                    xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                                }
                                j1Var4 = j1Var2;
                                context = j1Var4.f35593a;
                                if (!d9.b.a(context).d()) {
                                    if (!e4.t0(context)) {
                                        j1.l(t0Var4);
                                        xsVar6.e("AppMeasurementReceiver not registered/enabled");
                                    }
                                    if (!e4.U(context)) {
                                        j1.l(t0Var4);
                                        xsVar6.e("AppMeasurementService not registered/enabled");
                                    }
                                }
                                j1.l(t0Var4);
                                xsVar6.e("Uploading is not possible. App measurement disabled");
                            } else {
                                j1Var4 = j1Var2;
                                e4Var2 = e4Var;
                            }
                            t0Var = t0Var4;
                        } else {
                            j1Var4 = j1Var2;
                            e4Var2 = e4Var;
                            if (TextUtils.isEmpty(j1Var4.q().F())) {
                                String strF1113 = j1Var4.q().F();
                                a1Var.x();
                                String string19 = a1Var.B().getString("gmp_app_id", null);
                                zIsEmpty = TextUtils.isEmpty(strF1113);
                                boolean zIsEmpty18 = TextUtils.isEmpty(string19);
                                if (zIsEmpty) {
                                    zVar2 = zVar;
                                } else {
                                    zVar2 = zVar;
                                }
                                String strF1114 = j1Var4.q().F();
                                a1Var.x();
                                SharedPreferences.Editor editorEdit110 = a1Var.B().edit();
                                editorEdit110.putString("gmp_app_id", strF1114);
                                editorEdit110.apply();
                            } else {
                                zVar2 = zVar;
                            }
                            if (!a1Var.F().i(u1Var)) {
                                zVar2.o(null);
                            }
                            j1.k(k2Var);
                            k2Var.C.set(zVar2.n());
                            j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                            t0Var = t0Var4;
                            if (!TextUtils.isEmpty(j1Var4.q().F())) {
                                zA = j1Var4.a();
                                sharedPreferences = a1Var.f35353c;
                                if (sharedPreferences == null) {
                                    zContains = z8;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (!zContains) {
                                    a1Var.G(!zA);
                                }
                                if (zA) {
                                    j1.k(k2Var);
                                    k2Var.L();
                                }
                                k3 k3Var18 = j1Var4.D;
                                j1.k(k3Var18);
                                k3Var18.f35616e.n();
                                j1Var4.o().B(new AtomicReference());
                                j1Var4.o().D(a1Var.U.o());
                            }
                        }
                        r4.a();
                        if (gVar.K(null, e0.P0)) {
                            e4Var2.x();
                            if (e4Var2.V() == 1) {
                                z10 = true;
                            } else {
                                z10 = z8;
                            }
                            if (z10) {
                                long jIntValue18 = ((Integer) e0.f35501w0.a(null)).intValue();
                                long jNextInt18 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                                j1Var4.G.getClass();
                                jMax = Math.max(500L, ((jIntValue18 * 1000) + jNextInt18) - SystemClock.elapsedRealtime());
                                if (jMax > 500) {
                                    j1.l(t0Var);
                                    xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                }
                                j1.k(k2Var);
                                k2Var.x();
                                if (k2Var.H == null) {
                                    k2Var.H = new z1(k2Var, j1Var3, 0);
                                }
                                k2Var.H.b(jMax);
                            }
                        }
                        a1Var.K.b(true);
                        return;
                    }
                    EnumMap enumMap12 = new EnumMap(u1.class);
                    enumMap12.put(u1.AD_STORAGE, s1VarP);
                    enumMap12.put(u1Var, s1VarP2);
                    v1Var = new v1(enumMap12, -10);
                }
                z8 = false;
                if (v1Var != null) {
                    j1.k(k2Var);
                    k2Var.V(v1Var, true);
                } else {
                    v1Var = v1VarF;
                }
                j1.k(k2Var);
                j1Var3 = (j1) k2Var.f20791a;
                k2Var.Z(v1Var);
                a1Var.x();
                int i1110 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35654a;
                s1VarP3 = gVar.P("google_analytics_default_allow_ad_personalization_signals", true);
                if (s1VarP3 != s1Var) {
                    j1.l(t0Var4);
                    xsVar3.f(s1VarP3, "Default ad personalization consent from Manifest");
                }
                s1VarP4 = gVar.P("google_analytics_default_allow_ad_user_data", true);
                if (s1VarP4 == s1Var) {
                    if (!TextUtils.isEmpty(j1Var2.q().F())) {
                        j1.k(k2Var);
                        k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                    }
                } else if (!TextUtils.isEmpty(j1Var2.q().F())) {
                    j1.k(k2Var);
                    k2Var.U(new o((Boolean) null, -10, (Boolean) null, (String) null), true);
                }
                boolM = gVar.M("google_analytics_tcf_data_enabled");
                if (boolM != null) {
                    j1.l(t0Var4);
                    xsVar.e("TCF client enabled.");
                    j1.k(k2Var);
                    k2Var.x();
                    t0 t0Var1111111 = j1Var3.f35599f;
                    j1.l(t0Var1111111);
                    t0Var1111111.I.e("Register tcfPrefChangeListener.");
                    if (k2Var.P == null) {
                        k2Var.Q = new z1(k2Var, j1Var3, 2);
                        k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                k2 k2Var2 = k2Var;
                                k2Var2.getClass();
                                if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                    t0 t0Var1111112 = ((j1) k2Var2.f20791a).f35599f;
                                    j1.l(t0Var1111112);
                                    t0Var1111112.J.e("IABTCF_TCString change picked up in listener.");
                                    z1 z1Var = k2Var2.Q;
                                    w8.z.h(z1Var);
                                    z1Var.b(500L);
                                }
                            }
                        };
                    }
                    a1 a1Var111112 = j1Var3.f35598e;
                    j1.j(a1Var111112);
                    a1Var111112.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                    j1.k(k2Var);
                    k2Var.E();
                } else {
                    j1.l(t0Var4);
                    xsVar.e("TCF client enabled.");
                    j1.k(k2Var);
                    k2Var.x();
                    t0 t0Var1111112 = j1Var3.f35599f;
                    j1.l(t0Var1111112);
                    t0Var1111112.I.e("Register tcfPrefChangeListener.");
                    if (k2Var.P == null) {
                        k2Var.Q = new z1(k2Var, j1Var3, 2);
                        k2Var.P = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: x9.j2
                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str9) {
                                k2 k2Var2 = k2Var;
                                k2Var2.getClass();
                                if (Objects.equals(str9, AndroidTcfDataSource.TCF_TCSTRING_KEY) || Objects.equals(str9, "IABTCF_gdprApplies") || Objects.equals(str9, "IABTCF_EnableAdvertiserConsentMode")) {
                                    t0 t0Var1111113 = ((j1) k2Var2.f20791a).f35599f;
                                    j1.l(t0Var1111113);
                                    t0Var1111113.J.e("IABTCF_TCString change picked up in listener.");
                                    z1 z1Var = k2Var2.Q;
                                    w8.z.h(z1Var);
                                    z1Var.b(500L);
                                }
                            }
                        };
                    }
                    a1 a1Var111113 = j1Var3.f35598e;
                    j1.j(a1Var111113);
                    a1Var111113.D().registerOnSharedPreferenceChangeListener(k2Var.P);
                    j1.k(k2Var);
                    k2Var.E();
                }
                z0Var = a1Var.f35356f;
                if (z0Var.a() == 0) {
                    j1.l(t0Var4);
                    xsVar3.f(Long.valueOf(j), "Persisting first open");
                    z0Var.b(j);
                }
                j1.k(k2Var);
                aVar = k2Var.M;
                if (aVar.A()) {
                    a1 a1Var111114 = ((j1) aVar.f28395b).f35598e;
                    j1.j(a1Var111114);
                    a1Var111114.S.o(null);
                }
                if (j1Var2.e()) {
                    if (j1Var2.a()) {
                        e4Var2 = e4Var;
                        if (e4Var2.b0("android.permission.INTERNET")) {
                            j1.l(t0Var4);
                            xsVar6 = xsVar5;
                            xsVar6.e("App is missing INTERNET permission");
                        } else {
                            xsVar6 = xsVar5;
                        }
                        if (!e4Var2.b0("android.permission.ACCESS_NETWORK_STATE")) {
                            j1.l(t0Var4);
                            xsVar6.e("App is missing ACCESS_NETWORK_STATE permission");
                        }
                        j1Var4 = j1Var2;
                        context = j1Var4.f35593a;
                        if (!d9.b.a(context).d()) {
                            if (!e4.t0(context)) {
                                j1.l(t0Var4);
                                xsVar6.e("AppMeasurementReceiver not registered/enabled");
                            }
                            if (!e4.U(context)) {
                                j1.l(t0Var4);
                                xsVar6.e("AppMeasurementService not registered/enabled");
                            }
                        }
                        j1.l(t0Var4);
                        xsVar6.e("Uploading is not possible. App measurement disabled");
                    } else {
                        j1Var4 = j1Var2;
                        e4Var2 = e4Var;
                    }
                    t0Var = t0Var4;
                } else {
                    j1Var4 = j1Var2;
                    e4Var2 = e4Var;
                    if (TextUtils.isEmpty(j1Var4.q().F())) {
                        String strF1115 = j1Var4.q().F();
                        a1Var.x();
                        String string110 = a1Var.B().getString("gmp_app_id", null);
                        zIsEmpty = TextUtils.isEmpty(strF1115);
                        boolean zIsEmpty19 = TextUtils.isEmpty(string110);
                        if (zIsEmpty) {
                            zVar2 = zVar;
                        } else {
                            zVar2 = zVar;
                        }
                        String strF1116 = j1Var4.q().F();
                        a1Var.x();
                        SharedPreferences.Editor editorEdit111 = a1Var.B().edit();
                        editorEdit111.putString("gmp_app_id", strF1116);
                        editorEdit111.apply();
                    } else {
                        zVar2 = zVar;
                    }
                    if (!a1Var.F().i(u1Var)) {
                        zVar2.o(null);
                    }
                    j1.k(k2Var);
                    k2Var.C.set(zVar2.n());
                    j1Var7.f35593a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    t0Var = t0Var4;
                    if (!TextUtils.isEmpty(j1Var4.q().F())) {
                        zA = j1Var4.a();
                        sharedPreferences = a1Var.f35353c;
                        if (sharedPreferences == null) {
                            zContains = z8;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            a1Var.G(!zA);
                        }
                        if (zA) {
                            j1.k(k2Var);
                            k2Var.L();
                        }
                        k3 k3Var19 = j1Var4.D;
                        j1.k(k3Var19);
                        k3Var19.f35616e.n();
                        j1Var4.o().B(new AtomicReference());
                        j1Var4.o().D(a1Var.U.o());
                    }
                }
                r4.a();
                if (gVar.K(null, e0.P0)) {
                    e4Var2.x();
                    if (e4Var2.V() == 1) {
                        z10 = true;
                    } else {
                        z10 = z8;
                    }
                    if (z10) {
                        long jIntValue19 = ((Integer) e0.f35501w0.a(null)).intValue();
                        long jNextInt19 = new Random().nextInt(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                        j1Var4.G.getClass();
                        jMax = Math.max(500L, ((jIntValue19 * 1000) + jNextInt19) - SystemClock.elapsedRealtime());
                        if (jMax > 500) {
                            j1.l(t0Var);
                            xsVar3.f(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                        }
                        j1.k(k2Var);
                        k2Var.x();
                        if (k2Var.H == null) {
                            k2Var.H = new z1(k2Var, j1Var3, 0);
                        }
                        k2Var.H.b(jMax);
                    }
                }
                a1Var.K.b(true);
                return;
            case 4:
                v6 v6Var = (v6) this.f33359b;
                k2 k2Var2 = (k2) this.f33360c;
                j1 j1Var9 = (j1) k2Var2.f20791a;
                j1 j1Var10 = (j1) k2Var2.f20791a;
                k3 k3Var20 = j1Var9.D;
                j1.k(k3Var20);
                j1 j1Var11 = (j1) k3Var20.f20791a;
                a1 a1Var20 = j1Var11.f35598e;
                j1.j(a1Var20);
                if (a1Var20.F().i(u1.ANALYTICS_STORAGE)) {
                    j1.j(a1Var20);
                    z0 z0Var2 = a1Var20.M;
                    j1Var11.G.getClass();
                    if (!a1Var20.H(System.currentTimeMillis()) && z0Var2.a() != 0) {
                        lValueOf = Long.valueOf(z0Var2.a());
                    }
                    if (lValueOf == null) {
                        e4 e4Var5 = j1Var10.E;
                        j1.j(e4Var5);
                        e4Var5.m0(v6Var, lValueOf.longValue());
                        return;
                    } else {
                        try {
                            v6Var.N2(null);
                            return;
                        } catch (RemoteException e13) {
                            t0 t0Var20 = j1Var10.f35599f;
                            j1.l(t0Var20);
                            t0Var20.f35750f.f(e13, "getSessionId failed with exception");
                            return;
                        }
                    }
                }
                t0 t0Var21 = j1Var11.f35599f;
                j1.l(t0Var21);
                t0Var21.G.e("Analytics storage consent denied; will not get session id");
                lValueOf = null;
                if (lValueOf == null) {
                    v6Var.N2(null);
                    return;
                }
                e4 e4Var6 = j1Var10.E;
                j1.j(e4Var6);
                e4Var6.m0(v6Var, lValueOf.longValue());
                return;
            case 5:
                k2 k2Var3 = (k2) this.f33360c;
                j1 j1Var12 = (j1) k2Var3.f20791a;
                a1 a1Var21 = j1Var12.f35598e;
                t0 t0Var22 = j1Var12.f35599f;
                j1.j(a1Var21);
                a1Var21.x();
                a1Var21.x();
                o oVarB = o.b(a1Var21.B().getString("dma_consent_settings", null));
                o oVar = (o) this.f33359b;
                int i20 = oVar.f35654a;
                if (!v1.l(i20, oVarB.f35654a)) {
                    j1.l(t0Var22);
                    t0Var22.H.f(Integer.valueOf(i20), "Lower precedence consent source ignored, proposed source");
                    return;
                }
                SharedPreferences.Editor editorEdit20 = a1Var21.B().edit();
                editorEdit20.putString("dma_consent_settings", oVar.f35655b);
                editorEdit20.apply();
                j1.l(t0Var22);
                t0Var22.J.f(oVar, "Setting DMA consent(FE)");
                j1 j1Var13 = (j1) k2Var3.f20791a;
                if (j1Var13.o().J()) {
                    c3 c3VarO = j1Var13.o();
                    c3VarO.x();
                    c3VarO.y();
                    c3VarO.N(new a3(c3VarO, 1));
                    return;
                }
                c3 c3VarO2 = j1Var13.o();
                c3VarO2.x();
                c3VarO2.y();
                if (c3VarO2.H()) {
                    c3VarO2.N(new y2(c3VarO2, c3VarO2.P(false), 1));
                    return;
                }
                return;
            case 6:
                c3 c3Var2 = (c3) this.f33360c;
                h0 h0Var = c3Var2.f35411d;
                j1 j1Var14 = (j1) c3Var2.f20791a;
                if (h0Var == null) {
                    t0 t0Var23 = j1Var14.f35599f;
                    j1.l(t0Var23);
                    t0Var23.f35750f.e("Failed to send current screen to service");
                    return;
                }
                try {
                    r2 r2Var = (r2) this.f33359b;
                    if (r2Var == null) {
                        h0Var.C0(0L, null, null, j1Var14.f35593a.getPackageName());
                    } else {
                        h0Var.C0(r2Var.f35721c, r2Var.f35719a, r2Var.f35720b, j1Var14.f35593a.getPackageName());
                    }
                    c3Var2.M();
                    return;
                } catch (RemoteException e14) {
                    t0 t0Var24 = ((j1) c3Var2.f20791a).f35599f;
                    j1.l(t0Var24);
                    t0Var24.f35750f.f(e14, "Failed to send current screen to the service");
                    return;
                }
            case 7:
                ((b3) this.f33360c).f35395c.K((ComponentName) this.f33359b);
                return;
            case 8:
                b3 b3Var = (b3) this.f33360c;
                synchronized (b3Var) {
                    try {
                        b3Var.f35393a = false;
                        c3 c3Var3 = b3Var.f35395c;
                        if (!c3Var3.Q()) {
                            t0 t0Var25 = ((j1) c3Var3.f20791a).f35599f;
                            j1.l(t0Var25);
                            t0Var25.I.e("Connected to remote service");
                            h0 h0Var2 = (h0) this.f33359b;
                            c3Var3.x();
                            c3Var3.f35411d = h0Var2;
                            c3Var3.M();
                            c3Var3.O();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                c3 c3Var4 = ((b3) this.f33360c).f35395c;
                ScheduledExecutorService scheduledExecutorService = c3Var4.C;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    c3Var4.C = null;
                    return;
                }
                return;
            case 9:
                z3 z3Var = (z3) this.f33359b;
                z3Var.V();
                Runnable runnable = (Runnable) this.f33360c;
                z3Var.h().x();
                if (z3Var.L == null) {
                    z3Var.L = new ArrayList();
                }
                z3Var.L.add(runnable);
                z3Var.q();
                return;
            case 10:
                ((y7.d) ((cy) this.f33359b).f7040c).f36527b.getWindow().setBackgroundDrawable((BitmapDrawable) this.f33360c);
                return;
            case 11:
                s5.c cVar = ((z5.a) this.f33360c).f36927a.f32029f;
                String str9 = (String) this.f33359b;
                synchronized (cVar.f31995k) {
                    try {
                        a0 a0VarC = cVar.c(str9);
                        rVar = a0VarC != null ? a0VarC.f31961a : null;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (rVar == null || !rVar.b()) {
                    return;
                }
                synchronized (((z5.a) this.f33360c).f36929c) {
                    ((z5.a) this.f33360c).f36932f.put(rc.k(rVar), rVar);
                    z5.a aVar2 = (z5.a) this.f33360c;
                    ((z5.a) this.f33360c).C.put(rc.k(rVar), w5.i.a(aVar2.D, rVar, ((c6.c) aVar2.f36928b).f2972b, aVar2));
                    break;
                }
                return;
            case 12:
                a();
                return;
            default:
                ((f1) this.f33359b).a((FirebaseAuth) this.f33360c);
                return;
        }
    }

    public /* synthetic */ j(int i4, Object obj, Object obj2, boolean z2) {
        this.f33358a = i4;
        this.f33359b = obj2;
        this.f33360c = obj;
    }

    public j(oa oaVar, l6 l6Var, oa oaVar2) {
        this.f33358a = 2;
        this.f33359b = l6Var;
        this.f33360c = oaVar;
    }

    public j(n6.d dVar, z3 z3Var, Runnable runnable) {
        this.f33358a = 9;
        this.f33359b = z3Var;
        this.f33360c = runnable;
    }

    public j(k2 k2Var, v6 v6Var) {
        this.f33358a = 4;
        this.f33359b = v6Var;
        Objects.requireNonNull(k2Var);
        this.f33360c = k2Var;
    }

    public j(c3 c3Var, r2 r2Var) {
        this.f33358a = 6;
        this.f33359b = r2Var;
        Objects.requireNonNull(c3Var);
        this.f33360c = c3Var;
    }
}
