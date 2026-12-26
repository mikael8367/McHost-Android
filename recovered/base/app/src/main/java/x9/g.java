package x9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends ea.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f35529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f35530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f35531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f35532e;

    public final boolean A() {
        if (this.f35529b == null) {
            Boolean boolM = M("app_measurement_lite");
            this.f35529b = boolM;
            if (boolM == null) {
                this.f35529b = Boolean.FALSE;
            }
        }
        return this.f35529b.booleanValue() || !((j1) this.f20791a).f35595b;
    }

    public final String B(String str) {
        j1 j1Var = (j1) this.f20791a;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            w8.z.h(str2);
            return str2;
        } catch (ClassNotFoundException e10) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.f(e10, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e11) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.f35750f.f(e11, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e12) {
            t0 t0Var3 = j1Var.f35599f;
            j1.l(t0Var3);
            t0Var3.f35750f.f(e12, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e13) {
            t0 t0Var4 = j1Var.f35599f;
            j1.l(t0Var4);
            t0Var4.f35750f.f(e13, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    public final int D(String str, boolean z2) {
        int iMax = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        if (z2) {
            iMax = Math.max(Math.min(H(str, e0.g0), UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE), 100);
        }
        return Math.max(iMax, 256);
    }

    public final void E() {
        ((j1) this.f20791a).getClass();
    }

    public final String F(String str, d0 d0Var) {
        return TextUtils.isEmpty(str) ? (String) d0Var.a(null) : (String) d0Var.a(this.f35531d.I(str, d0Var.f35424a));
    }

    public final long G(String str, d0 d0Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) d0Var.a(null)).longValue();
        }
        String strI = this.f35531d.I(str, d0Var.f35424a);
        if (TextUtils.isEmpty(strI)) {
            return ((Long) d0Var.a(null)).longValue();
        }
        try {
            return ((Long) d0Var.a(Long.valueOf(Long.parseLong(strI)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) d0Var.a(null)).longValue();
        }
    }

    public final int H(String str, d0 d0Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) d0Var.a(null)).intValue();
        }
        String strI = this.f35531d.I(str, d0Var.f35424a);
        if (TextUtils.isEmpty(strI)) {
            return ((Integer) d0Var.a(null)).intValue();
        }
        try {
            return ((Integer) d0Var.a(Integer.valueOf(Integer.parseInt(strI)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) d0Var.a(null)).intValue();
        }
    }

    public final double J(String str, d0 d0Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) d0Var.a(null)).doubleValue();
        }
        String strI = this.f35531d.I(str, d0Var.f35424a);
        if (TextUtils.isEmpty(strI)) {
            return ((Double) d0Var.a(null)).doubleValue();
        }
        try {
            return ((Double) d0Var.a(Double.valueOf(Double.parseDouble(strI)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) d0Var.a(null)).doubleValue();
        }
    }

    public final boolean K(String str, d0 d0Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) d0Var.a(null)).booleanValue();
        }
        String strI = this.f35531d.I(str, d0Var.f35424a);
        return TextUtils.isEmpty(strI) ? ((Boolean) d0Var.a(null)).booleanValue() : ((Boolean) d0Var.a(Boolean.valueOf(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(strI)))).booleanValue();
    }

    public final Bundle L() {
        j1 j1Var = (j1) this.f20791a;
        try {
            Context context = j1Var.f35593a;
            Context context2 = j1Var.f35593a;
            t0 t0Var = j1Var.f35599f;
            if (context.getPackageManager() == null) {
                j1.l(t0Var);
                t0Var.f35750f.e("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoB = d9.b.a(context2).b(128, context2.getPackageName());
            if (applicationInfoB != null) {
                return applicationInfoB.metaData;
            }
            j1.l(t0Var);
            t0Var.f35750f.e("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.f35750f.f(e10, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final Boolean M(String str) {
        w8.z.e(str);
        Bundle bundleL = L();
        if (bundleL != null) {
            if (bundleL.containsKey(str)) {
                return Boolean.valueOf(bundleL.getBoolean(str));
            }
            return null;
        }
        t0 t0Var = ((j1) this.f20791a).f35599f;
        j1.l(t0Var);
        t0Var.f35750f.e("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    public final boolean N() {
        ((j1) this.f20791a).getClass();
        Boolean boolM = M("firebase_analytics_collection_deactivated");
        return boolM != null && boolM.booleanValue();
    }

    public final boolean O() {
        Boolean boolM = M("google_analytics_automatic_screen_reporting_enabled");
        return boolM == null || boolM.booleanValue();
    }

    public final s1 P(String str, boolean z2) {
        Object obj;
        w8.z.e(str);
        j1 j1Var = (j1) this.f20791a;
        Bundle bundleL = L();
        if (bundleL == null) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleL.get(str);
        }
        s1 s1Var = s1.UNINITIALIZED;
        if (obj == null) {
            return s1Var;
        }
        if (Boolean.TRUE.equals(obj)) {
            return s1.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return s1.DENIED;
        }
        if (z2 && "eu_consent_policy".equals(obj)) {
            return s1.POLICY;
        }
        t0 t0Var2 = j1Var.f35599f;
        j1.l(t0Var2);
        t0Var2.E.f(str, "Invalid manifest metadata for");
        return s1Var;
    }

    public final boolean y(String str) {
        j1.j(((j1) this.f20791a).E);
        if (e4.a0((String) e0.f35468g1.a(null), str) || e4.a0((String) e0.f35470h1.a(null), str) || e4.a0((String) e0.f35473i1.a(null), str)) {
            return true;
        }
        return UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(this.f35531d.I(str, "gaia_collection_enabled"));
    }

    public final boolean z(String str) {
        return UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(this.f35531d.I(str, "measurement.event_sampling_enabled"));
    }
}
