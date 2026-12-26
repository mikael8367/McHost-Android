package x9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.h00;
import com.google.android.gms.internal.measurement.v6;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e4 extends q1 {
    public static final String[] E = {"firebase_", "google_", "ga_"};
    public static final String[] F = {"_err"};
    public Boolean C;
    public Integer D;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SecureRandom f35516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f35517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v4.a f35519f;

    public e4(j1 j1Var) {
        super(j1Var);
        this.D = null;
        this.f35517d = new AtomicLong(0L);
    }

    public static boolean A0(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) {
            return true;
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return false;
        }
        try {
            String host = new URL(stringExtra).getHost();
            if (TextUtils.isEmpty(host)) {
                return false;
            }
            return host.matches("^(www\\.)?google(\\.com?)?(\\.[a-z]{2}t?)?$");
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public static String F(String str, boolean z2, int i4) {
        if (str != null) {
            if (str.codePointCount(0, str.length()) <= i4) {
                return str;
            }
            if (z2) {
                return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i4))).concat("...");
            }
        }
        return null;
    }

    public static boolean K0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static void R(n6.a aVar, String str, int i4, String str2, String str3, int i10) {
        Bundle bundle = new Bundle();
        W(i4, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i4 == 6 || i4 == 7 || i4 == 2) {
            bundle.putLong("_el", i10);
        }
        aVar.w(str, bundle, "_err");
    }

    public static MessageDigest S() {
        for (int i4 = 0; i4 < 2; i4++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static long T(byte[] bArr) {
        w8.z.h(bArr);
        int length = bArr.length;
        int i4 = 0;
        w8.z.k(length > 0);
        long j = 0;
        for (int i10 = length - 1; i10 >= 0 && i10 >= bArr.length - 8; i10--) {
            j += (((long) bArr[i10]) & 255) << i4;
            i4 += 8;
        }
        return j;
    }

    public static boolean U(Context context) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static final boolean W(int i4, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i4);
        return true;
    }

    public static boolean Z(String str, String[] strArr) {
        w8.z.h(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean a0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals("*") || Arrays.asList(str.split(",")).contains(str2);
    }

    public static boolean c0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static byte[] h0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static ArrayList s0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", eVar.f35443a);
            bundle.putString("origin", eVar.f35444b);
            bundle.putLong("creation_timestamp", eVar.f35446d);
            bundle.putString(MediationMetaData.KEY_NAME, eVar.f35445c.f35415b);
            Object objE = eVar.f35445c.e();
            w8.z.h(objE);
            w1.c(bundle, objE);
            bundle.putBoolean("active", eVar.f35447e);
            String str = eVar.f35448f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            u uVar = eVar.C;
            if (uVar != null) {
                bundle.putString("timed_out_event_name", uVar.f35758a);
                t tVar = uVar.f35759b;
                if (tVar != null) {
                    bundle.putBundle("timed_out_event_params", tVar.h());
                }
            }
            bundle.putLong("trigger_timeout", eVar.D);
            u uVar2 = eVar.E;
            if (uVar2 != null) {
                bundle.putString("triggered_event_name", uVar2.f35758a);
                t tVar2 = uVar2.f35759b;
                if (tVar2 != null) {
                    bundle.putBundle("triggered_event_params", tVar2.h());
                }
            }
            bundle.putLong("triggered_timestamp", eVar.f35445c.f35416c);
            bundle.putLong("time_to_live", eVar.F);
            u uVar3 = eVar.G;
            if (uVar3 != null) {
                bundle.putString("expired_event_name", uVar3.f35758a);
                t tVar3 = uVar3.f35759b;
                if (tVar3 != null) {
                    bundle.putBundle("expired_event_params", tVar3.h());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean t0(Context context) {
        ActivityInfo receiverInfo;
        w8.z.h(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static void u0(r2 r2Var, Bundle bundle, boolean z2) {
        if (bundle != null && r2Var != null) {
            if (!bundle.containsKey("_sc") || z2) {
                String str = r2Var.f35719a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = r2Var.f35720b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", r2Var.f35721c);
                return;
            }
            z2 = false;
        }
        if (bundle != null && r2Var == null && z2) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static boolean y0(String str) {
        w8.z.e(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public final boolean B(String str, String str2, int i4, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String string = obj.toString();
        if (string.codePointCount(0, string.length()) > i4) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.G.h("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
            return false;
        }
        return true;
    }

    public final boolean B0(String str, String str2) {
        j1 j1Var = (j1) this.f20791a;
        if (str2 == null) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.D.f(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.D.f(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            t0 t0Var3 = j1Var.f35599f;
            j1.l(t0Var3);
            t0Var3.D.g("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                t0 t0Var4 = j1Var.f35599f;
                j1.l(t0Var4);
                t0Var4.D.g("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean C0(String str, String str2) {
        j1 j1Var = (j1) this.f20791a;
        if (str2 == null) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.D.f(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.D.f(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                t0 t0Var3 = j1Var.f35599f;
                j1.l(t0Var3);
                t0Var3.D.g("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                t0 t0Var4 = j1Var.f35599f;
                j1.l(t0Var4);
                t0Var4.D.g("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final void D(String str, String str2, Bundle bundle, List list, boolean z2) {
        int iI0;
        int iG;
        list = list;
        if (bundle == null) {
            return;
        }
        j1 j1Var = (j1) this.f20791a;
        g gVar = j1Var.f35597d;
        t0 t0Var = j1Var.f35599f;
        p0 p0Var = j1Var.F;
        e4 e4Var = ((j1) gVar.f20791a).E;
        j1.j(e4Var);
        int i4 = true != e4Var.i0(231100000) ? 0 : 35;
        int i10 = 0;
        boolean z8 = false;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str3)) {
                iI0 = !z2 ? I0(str3) : 0;
                if (iI0 == 0) {
                    iI0 = J0(str3);
                }
            } else {
                iI0 = 0;
            }
            if (iI0 != 0) {
                N(bundle, iI0, str3, iI0 == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                if (K0(bundle.get(str3))) {
                    j1.l(t0Var);
                    t0Var.G.h("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str3);
                    iG = 22;
                } else {
                    iG = G(str, str3, bundle.get(str3), bundle, list, z2, false);
                }
                if (iG != 0 && !"_ev".equals(str3)) {
                    N(bundle, iG, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (y0(str3) && !Z(str3, w1.f35799k)) {
                    i10++;
                    if (!i0(231100000)) {
                        j1.l(t0Var);
                        t0Var.D.g("Item array not supported on client's version of Google Play Services (Android Only)", p0Var.a(str), p0Var.e(bundle));
                        W(23, bundle);
                        bundle.remove(str3);
                    } else if (i10 > i4) {
                        if (!z8) {
                            j1.l(t0Var);
                            t0Var.D.g(x8.b.a(new StringBuilder(String.valueOf(i4).length() + 55), "Item can't contain more than ", i4, " item-scoped custom params"), p0Var.a(str), p0Var.e(bundle));
                        }
                        W(28, bundle);
                        bundle.remove(str3);
                        z8 = true;
                    }
                }
            }
        }
    }

    public final boolean D0(String str, String[] strArr, String[] strArr2, String str2) {
        j1 j1Var = (j1) this.f20791a;
        if (str2 == null) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.D.f(str, "Name is required and can't be null. Type");
            return false;
        }
        for (int i4 = 0; i4 < 3; i4++) {
            if (str2.startsWith(E[i4])) {
                t0 t0Var2 = j1Var.f35599f;
                j1.l(t0Var2);
                t0Var2.D.g("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !Z(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && Z(str2, strArr2)) {
            return true;
        }
        t0 t0Var3 = j1Var.f35599f;
        j1.l(t0Var3);
        t0Var3.D.g("Name is reserved. Type, name", str, str2);
        return false;
    }

    public final boolean E(String str) {
        j1 j1Var = (j1) this.f20791a;
        if (TextUtils.isEmpty(str)) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.D.e("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        w8.z.h(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        t0 t0Var2 = j1Var.f35599f;
        j1.l(t0Var2);
        t0Var2.D.f(t0.G(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
        return false;
    }

    public final boolean E0(String str, int i4, String str2) {
        j1 j1Var = (j1) this.f20791a;
        if (str2 == null) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.D.f(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i4) {
            return true;
        }
        t0 t0Var2 = j1Var.f35599f;
        j1.l(t0Var2);
        t0Var2.D.h("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i4), str2);
        return false;
    }

    public final int F0(String str) {
        if (!C0("event", str)) {
            return 2;
        }
        if (D0("event", w1.f35790a, ((j1) this.f20791a).f35597d.K(null, e0.f35466f1) ? w1.f35792c : w1.f35791b, str)) {
            return !E0("event", 40, str) ? 2 : 0;
        }
        return 13;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    public final int G(String str, String str2, Object obj, Bundle bundle, List list, boolean z2, boolean z8) {
        int i4;
        int size;
        j1 j1Var = (j1) this.f20791a;
        x();
        int i10 = 0;
        if (!K0(obj)) {
            i4 = 0;
        } else {
            if (!z8) {
                return 21;
            }
            if (!Z(str2, w1.j)) {
                return 20;
            }
            c3 c3VarO = j1Var.o();
            c3VarO.x();
            c3VarO.y();
            if (c3VarO.F()) {
                e4 e4Var = ((j1) c3VarO.f20791a).E;
                j1.j(e4Var);
                if (e4Var.j0() < 200900) {
                    return 25;
                }
            }
            boolean z10 = obj instanceof Parcelable[];
            if (z10) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i4 = 0;
            }
            if (size > 200) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.G.h("Parameter array is too long; discarded. Value kind, name, array length", "param", str2, Integer.valueOf(size));
                i4 = 17;
                if (z10) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
            } else {
                i4 = 0;
            }
        }
        boolean zC0 = c0(str);
        int iMax = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        if (zC0 || c0(str2)) {
            j1Var.f35597d.getClass();
            iMax = Math.max(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 256);
        } else {
            j1Var.f35597d.getClass();
        }
        if (!B("param", str2, iMax, obj)) {
            if (!z8) {
                return 4;
            }
            if (obj instanceof Bundle) {
                D(str, str2, (Bundle) obj, list, z2);
                return i4;
            }
            if (obj instanceof Parcelable[]) {
                Parcelable[] parcelableArr2 = (Parcelable[]) obj;
                int length = parcelableArr2.length;
                while (i10 < length) {
                    Parcelable parcelable = parcelableArr2[i10];
                    if (!(parcelable instanceof Bundle)) {
                        t0 t0Var2 = j1Var.f35599f;
                        j1.l(t0Var2);
                        t0Var2.G.g("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str2);
                        return 4;
                    }
                    D(str, str2, (Bundle) parcelable, list, z2);
                    i10++;
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                while (i10 < size2) {
                    Object obj2 = arrayList2.get(i10);
                    if (!(obj2 instanceof Bundle)) {
                        t0 t0Var3 = j1Var.f35599f;
                        j1.l(t0Var3);
                        t0Var3.G.g("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str2);
                        return 4;
                    }
                    D(str, str2, (Bundle) obj2, list, z2);
                    i10++;
                }
            }
        }
        return i4;
    }

    public final boolean G0(String str) {
        return ((j1) this.f20791a).f35597d.K(null, e0.f35466f1) ? Z(str, w1.f35794e) : Z(str, w1.f35793d);
    }

    public final Object H(Object obj, String str) {
        j1 j1Var = (j1) this.f20791a;
        boolean zEquals = "_ev".equals(str);
        int iMax = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        if (zEquals) {
            j1Var.f35597d.getClass();
            return X(Math.max(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 256), obj, true, true);
        }
        if (c0(str)) {
            j1Var.f35597d.getClass();
            iMax = Math.max(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 256);
        } else {
            j1Var.f35597d.getClass();
        }
        return X(iMax, obj, false, true);
    }

    public final int H0(String str) {
        if (!C0("user property", str)) {
            return 6;
        }
        if (!D0("user property", w1.f35800l, null, str)) {
            return 15;
        }
        ((j1) this.f20791a).getClass();
        return !E0("user property", 24, str) ? 6 : 0;
    }

    public final int I0(String str) {
        if (!B0("event param", str)) {
            return 3;
        }
        if (!D0("event param", null, null, str)) {
            return 14;
        }
        ((j1) this.f20791a).getClass();
        return !E0("event param", 40, str) ? 3 : 0;
    }

    public final Bundle J(String str, Bundle bundle, List list, boolean z2) {
        int iI0;
        boolean Z = Z(str, w1.f35796g);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        j1 j1Var = (j1) this.f20791a;
        g gVar = j1Var.f35597d;
        p0 p0Var = j1Var.F;
        e4 e4Var = ((j1) gVar.f20791a).E;
        j1.j(e4Var);
        int i4 = e4Var.i0(201500000) ? 100 : 25;
        int i10 = 0;
        boolean z8 = false;
        for (String str2 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str2)) {
                iI0 = !z2 ? I0(str2) : 0;
                if (iI0 == 0) {
                    iI0 = J0(str2);
                }
            } else {
                iI0 = 0;
            }
            if (iI0 != 0) {
                N(bundle2, iI0, str2, iI0 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int iG = G(str, str2, bundle.get(str2), bundle2, list, z2, Z);
                if (iG == 17) {
                    N(bundle2, 17, str2, Boolean.FALSE);
                } else if (iG != 0 && !"_ev".equals(str2)) {
                    N(bundle2, iG, iG == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (y0(str2)) {
                    i10++;
                    if (i10 > i4) {
                        if (!z8) {
                            String strA = x8.b.a(new StringBuilder(String.valueOf(i4).length() + 37), "Event can't contain more than ", i4, " params");
                            t0 t0Var = j1Var.f35599f;
                            j1.l(t0Var);
                            t0Var.D.g(strA, p0Var.a(str), p0Var.e(bundle));
                        }
                        W(5, bundle2);
                        bundle2.remove(str2);
                        z8 = true;
                    }
                }
            }
        }
        return bundle2;
    }

    public final int J0(String str) {
        if (!C0("event param", str)) {
            return 3;
        }
        if (!D0("event param", null, null, str)) {
            return 14;
        }
        ((j1) this.f20791a).getClass();
        return !E0("event param", 40, str) ? 3 : 0;
    }

    public final void K(h00 h00Var, int i4) {
        Bundle bundle = (Bundle) h00Var.f8475f;
        int i10 = 0;
        boolean z2 = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (y0(str) && (i10 = i10 + 1) > i4) {
                if (!z2) {
                    String strA = x8.b.a(new StringBuilder(String.valueOf(i4).length() + 37), "Event can't contain more than ", i4, " params");
                    j1 j1Var = (j1) this.f20791a;
                    t0 t0Var = j1Var.f35599f;
                    p0 p0Var = j1Var.F;
                    j1.l(t0Var);
                    t0Var.D.g(strA, p0Var.a((String) h00Var.f8473d), p0Var.e(bundle));
                    W(5, bundle);
                }
                bundle.remove(str);
                z2 = true;
            }
        }
    }

    public final void L(Parcelable[] parcelableArr, int i4) {
        w8.z.h(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i10 = 0;
            boolean z2 = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (y0(str) && !Z(str, w1.f35799k) && (i10 = i10 + 1) > i4) {
                    if (!z2) {
                        j1 j1Var = (j1) this.f20791a;
                        t0 t0Var = j1Var.f35599f;
                        p0 p0Var = j1Var.F;
                        j1.l(t0Var);
                        t0Var.D.g(x8.b.a(new StringBuilder(String.valueOf(i4).length() + 60), "Param can't contain more than ", i4, " item-scoped custom parameters"), p0Var.b(str), p0Var.e(bundle));
                    }
                    W(28, bundle);
                    bundle.remove(str);
                    z2 = true;
                }
            }
        }
    }

    public final void M(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                e4 e4Var = ((j1) this.f20791a).E;
                j1.j(e4Var);
                e4Var.Q(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void N(Bundle bundle, int i4, String str, Object obj) {
        if (W(i4, bundle)) {
            ((j1) this.f20791a).getClass();
            bundle.putString("_ev", F(str, true, 40));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    public final int O(Object obj, String str) {
        return "_ldl".equals(str) ? B("user property referrer", str, Y(str), obj) : B("user property", str, Y(str), obj) ? 0 : 7;
    }

    public final Object P(Object obj, String str) {
        return "_ldl".equals(str) ? X(Y(str), obj, true, false) : X(Y(str), obj, false, false);
    }

    public final void Q(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
            return;
        }
        if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            j1 j1Var = (j1) this.f20791a;
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.G.g("Not putting event parameter. Invalid value type. name, type", j1Var.F.b(str), simpleName);
        }
    }

    public final long V() {
        long j;
        Object e10;
        Integer num;
        x();
        j1 j1Var = (j1) this.f20791a;
        m0 m0VarQ = j1Var.q();
        t0 t0Var = j1Var.f35599f;
        Integer num2 = null;
        if (!a0((String) e0.f35489q0.a(null), m0VarQ.E())) {
            return 0L;
        }
        int i4 = Build.VERSION.SDK_INT;
        boolean zBooleanValue = false;
        if (i4 < 30) {
            j = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j = 8;
        } else {
            j = ((i4 < 30 || SdkExtensions.getExtensionVersion(30) <= 3) ? 0 : SdkExtensions.getExtensionVersion(1000000)) < ((Integer) e0.f35477k0.a(null)).intValue() ? 16L : 0L;
        }
        if (!b0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j |= 2;
        }
        if (j == 0) {
            if (this.C != null) {
                zBooleanValue = this.C.booleanValue();
            } else {
                if (this.f35519f == null) {
                    this.f35519f = v4.a.b(j1Var.f35593a);
                }
                v4.a aVar = this.f35519f;
                if (aVar != null) {
                    try {
                        num = (Integer) aVar.c().get(10000L, TimeUnit.MILLISECONDS);
                        if (num != null) {
                            try {
                                if (num.intValue() == 1) {
                                    zBooleanValue = true;
                                }
                            } catch (InterruptedException e11) {
                                e10 = e11;
                                num2 = num;
                                j1.l(t0Var);
                                t0Var.E.f(e10, "Measurement manager api exception");
                                this.C = Boolean.FALSE;
                                num = num2;
                            } catch (CancellationException e12) {
                                e10 = e12;
                                num2 = num;
                                j1.l(t0Var);
                                t0Var.E.f(e10, "Measurement manager api exception");
                                this.C = Boolean.FALSE;
                                num = num2;
                            } catch (ExecutionException e13) {
                                e10 = e13;
                                num2 = num;
                                j1.l(t0Var);
                                t0Var.E.f(e10, "Measurement manager api exception");
                                this.C = Boolean.FALSE;
                                num = num2;
                            } catch (TimeoutException e14) {
                                e10 = e14;
                                num2 = num;
                                j1.l(t0Var);
                                t0Var.E.f(e10, "Measurement manager api exception");
                                this.C = Boolean.FALSE;
                                num = num2;
                            }
                        }
                        this.C = Boolean.valueOf(zBooleanValue);
                    } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e15) {
                        e10 = e15;
                    }
                    j1.l(t0Var);
                    t0Var.J.f(num, "Measurement manager api status result");
                    zBooleanValue = this.C.booleanValue();
                }
            }
            if (!zBooleanValue) {
                j = 64;
            }
        }
        if (j == 0) {
            return 1L;
        }
        return j;
    }

    public final Object X(int i4, Object obj, boolean z2, boolean z8) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return F(obj.toString(), z2, i4);
        }
        if (!z8) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleE0 = e0((Bundle) parcelable);
                if (!bundleE0.isEmpty()) {
                    arrayList.add(bundleE0);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final int Y(String str) {
        j1 j1Var = (j1) this.f20791a;
        if ("_ldl".equals(str)) {
            j1Var.getClass();
            return 2048;
        }
        if ("_id".equals(str)) {
            j1Var.getClass();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            j1Var.getClass();
            return 100;
        }
        j1Var.getClass();
        return 36;
    }

    public final boolean b0(String str) {
        x();
        j1 j1Var = (j1) this.f20791a;
        if (d9.b.a(j1Var.f35593a).f1976a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        t0 t0Var = j1Var.f35599f;
        j1.l(t0Var);
        t0Var.I.f(str, "Permission not granted");
        return false;
    }

    public final boolean d0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((j1) this.f20791a).f35597d.B("debug.firebase.analytics.app").equals(str);
    }

    public final Bundle e0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objH = H(bundle.get(str), str);
                if (objH == null) {
                    j1 j1Var = (j1) this.f20791a;
                    t0 t0Var = j1Var.f35599f;
                    j1.l(t0Var);
                    t0Var.G.f(j1Var.F.b(str), "Param value can't be null");
                } else {
                    Q(bundle2, str, objH);
                }
            }
        }
        return bundle2;
    }

    public final u f0(String str, Bundle bundle, String str2, long j, long j10, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (F0(str) != 0) {
            j1 j1Var = (j1) this.f20791a;
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.f(j1Var.F.c(str), "Invalid conditional property event name");
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleJ = J(str, bundle2, Collections.singletonList("_o"), true);
        if (z2) {
            bundleJ = e0(bundleJ);
        }
        w8.z.h(bundleJ);
        return new u(str, new t(bundleJ), str2, j, j10);
    }

    public final boolean g0(Context context, String str) {
        Signature[] signatureArr;
        j1 j1Var = (j1) this.f20791a;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoC = d9.b.a(context).c(64, str);
            if (packageInfoC == null || (signatureArr = packageInfoC.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e10) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.f(e10, "Package name not found");
            return true;
        } catch (CertificateException e11) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.f35750f.f(e11, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean i0(int i4) {
        Boolean bool = ((j1) this.f20791a).o().f35412e;
        if (j0() < i4 / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int j0() {
        if (this.D == null) {
            j1 j1Var = (j1) this.f20791a;
            v8.f fVar = v8.f.f34210b;
            Context context = j1Var.f35593a;
            fVar.getClass();
            this.D = Integer.valueOf(v8.f.a(context) / 1000);
        }
        return this.D.intValue();
    }

    public final void k0(Bundle bundle, long j) {
        long j10 = bundle.getLong("_et");
        if (j10 != 0) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.E.f(Long.valueOf(j10), "Params already contained engagement");
        } else {
            j10 = 0;
        }
        bundle.putLong("_et", j + j10);
    }

    public final void l0(String str, v6 v6Var) {
        Bundle bundle = new Bundle();
        bundle.putString(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, str);
        try {
            v6Var.N2(bundle);
        } catch (RemoteException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.E.f(e10, "Error returning string value to wrapper");
        }
    }

    public final void m0(v6 v6Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, j);
        try {
            v6Var.N2(bundle);
        } catch (RemoteException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.E.f(e10, "Error returning long value to wrapper");
        }
    }

    public final void n0(v6 v6Var, int i4) {
        Bundle bundle = new Bundle();
        bundle.putInt(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, i4);
        try {
            v6Var.N2(bundle);
        } catch (RemoteException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.E.f(e10, "Error returning int value to wrapper");
        }
    }

    public final void o0(v6 v6Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, bArr);
        try {
            v6Var.N2(bundle);
        } catch (RemoteException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.E.f(e10, "Error returning byte array to wrapper");
        }
    }

    public final void p0(v6 v6Var, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, z2);
        try {
            v6Var.N2(bundle);
        } catch (RemoteException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.E.f(e10, "Error returning boolean value to wrapper");
        }
    }

    public final void q0(v6 v6Var, Bundle bundle) {
        try {
            v6Var.N2(bundle);
        } catch (RemoteException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.E.f(e10, "Error returning bundle value to wrapper");
        }
    }

    public final void r0(v6 v6Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, arrayList);
        try {
            v6Var.N2(bundle);
        } catch (RemoteException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.E.f(e10, "Error returning bundle list to wrapper");
        }
    }

    public final String v0() {
        byte[] bArr = new byte[16];
        x0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final long w0() {
        long andIncrement;
        long j;
        AtomicLong atomicLong = this.f35517d;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f35517d;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNanoTime = System.nanoTime();
            ((j1) this.f20791a).G.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i4 = this.f35518e + 1;
            this.f35518e = i4;
            j = jNextLong + ((long) i4);
        }
        return j;
    }

    public final SecureRandom x0() {
        x();
        if (this.f35516c == null) {
            this.f35516c = new SecureRandom();
        }
        return this.f35516c;
    }

    @Override // x9.q1
    public final boolean y() {
        return true;
    }

    public final Bundle z0(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        j1 j1Var = (j1) this.f20791a;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter = uri.getQueryParameter("utm_campaign");
                    queryParameter2 = uri.getQueryParameter("utm_source");
                    queryParameter3 = uri.getQueryParameter("utm_medium");
                    queryParameter4 = uri.getQueryParameter("gclid");
                    queryParameter5 = uri.getQueryParameter("gbraid");
                    queryParameter6 = uri.getQueryParameter("utm_id");
                    queryParameter7 = uri.getQueryParameter("dclid");
                    queryParameter8 = uri.getQueryParameter("srsltid");
                    queryParameter9 = uri.getQueryParameter("sfmc_id");
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                    queryParameter8 = null;
                    queryParameter9 = null;
                }
                if (!TextUtils.isEmpty(queryParameter) || !TextUtils.isEmpty(queryParameter2) || !TextUtils.isEmpty(queryParameter3) || !TextUtils.isEmpty(queryParameter4) || !TextUtils.isEmpty(queryParameter5) || !TextUtils.isEmpty(queryParameter6) || !TextUtils.isEmpty(queryParameter7) || !TextUtils.isEmpty(queryParameter8) || !TextUtils.isEmpty(queryParameter9)) {
                    Bundle bundle = new Bundle();
                    if (!TextUtils.isEmpty(queryParameter)) {
                        bundle.putString("campaign", queryParameter);
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        bundle.putString("source", queryParameter2);
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        bundle.putString("medium", queryParameter3);
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        bundle.putString("gclid", queryParameter4);
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        bundle.putString("gbraid", queryParameter5);
                    }
                    String queryParameter10 = uri.getQueryParameter("gad_source");
                    if (!TextUtils.isEmpty(queryParameter10)) {
                        bundle.putString("gad_source", queryParameter10);
                    }
                    String queryParameter11 = uri.getQueryParameter("utm_term");
                    if (!TextUtils.isEmpty(queryParameter11)) {
                        bundle.putString("term", queryParameter11);
                    }
                    String queryParameter12 = uri.getQueryParameter("utm_content");
                    if (!TextUtils.isEmpty(queryParameter12)) {
                        bundle.putString(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, queryParameter12);
                    }
                    String queryParameter13 = uri.getQueryParameter("aclid");
                    if (!TextUtils.isEmpty(queryParameter13)) {
                        bundle.putString("aclid", queryParameter13);
                    }
                    String queryParameter14 = uri.getQueryParameter("cp1");
                    if (!TextUtils.isEmpty(queryParameter14)) {
                        bundle.putString("cp1", queryParameter14);
                    }
                    String queryParameter15 = uri.getQueryParameter("anid");
                    if (!TextUtils.isEmpty(queryParameter15)) {
                        bundle.putString("anid", queryParameter15);
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        bundle.putString("campaign_id", queryParameter6);
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        bundle.putString("dclid", queryParameter7);
                    }
                    String queryParameter16 = uri.getQueryParameter("utm_source_platform");
                    if (!TextUtils.isEmpty(queryParameter16)) {
                        bundle.putString("source_platform", queryParameter16);
                    }
                    String queryParameter17 = uri.getQueryParameter("utm_creative_format");
                    if (!TextUtils.isEmpty(queryParameter17)) {
                        bundle.putString("creative_format", queryParameter17);
                    }
                    String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
                    if (!TextUtils.isEmpty(queryParameter18)) {
                        bundle.putString("marketing_tactic", queryParameter18);
                    }
                    if (!TextUtils.isEmpty(queryParameter8)) {
                        bundle.putString("srsltid", queryParameter8);
                    }
                    if (!TextUtils.isEmpty(queryParameter9)) {
                        bundle.putString("sfmc_id", queryParameter9);
                    }
                    for (String str : uri.getQueryParameterNames()) {
                        if (str.startsWith("gad_")) {
                            String queryParameter19 = uri.getQueryParameter(str);
                            if (!TextUtils.isEmpty(queryParameter19)) {
                                bundle.putString(str, queryParameter19);
                            }
                        }
                    }
                    if (j1Var.f35597d.K(null, e0.f35451a1)) {
                        String string = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
                        j1Var.f35597d.getClass();
                        int iMax = Math.max(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 256);
                        if (string.length() > iMax) {
                            string = F(string, true, iMax - 3);
                        }
                        if (!TextUtils.isEmpty(string)) {
                            bundle.putString("deep_link_url", string);
                        }
                    }
                    return bundle;
                }
            } catch (UnsupportedOperationException e10) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.E.f(e10, "Install referrer url isn't a hierarchical URI");
                return null;
            }
        }
        return null;
    }
}
