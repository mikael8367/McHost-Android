package x9;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.ads.xs;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends q1 {
    public final xs C;
    public final xs D;
    public final xs E;
    public final xs F;
    public final xs G;
    public final xs H;
    public final xs I;
    public final xs J;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f35747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f35748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f35749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xs f35750f;

    public t0(j1 j1Var) {
        super(j1Var);
        this.f35747c = (char) 0;
        this.f35748d = -1L;
        this.f35750f = new xs(this, 6, false, false);
        this.C = new xs(this, 6, true, false);
        this.D = new xs(this, 6, false, true);
        this.E = new xs(this, 5, false, false);
        this.F = new xs(this, 5, true, false);
        this.G = new xs(this, 5, false, true);
        this.H = new xs(this, 4, false, false);
        this.I = new xs(this, 3, false, false);
        this.J = new xs(this, 2, false, false);
    }

    public static s0 G(String str) {
        if (str == null) {
            return null;
        }
        return new s0(str);
    }

    public static String K(boolean z2, String str, Object obj, Object obj2, Object obj3) {
        String strL = L(obj, z2);
        String strL2 = L(obj2, z2);
        String strL3 = L(obj3, z2);
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strL)) {
            sb2.append(str2);
            sb2.append(strL);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strL2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strL2);
        }
        if (!TextUtils.isEmpty(strL3)) {
            sb2.append(str3);
            sb2.append(strL3);
        }
        return sb2.toString();
    }

    public static String L(Object obj, boolean z2) {
        int iLastIndexOf;
        String className;
        int iLastIndexOf2;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z2) {
                return obj.toString();
            }
            Long l10 = (Long) obj;
            if (Math.abs(l10.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l10.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            String str = cCharAt == '-' ? "-" : "";
            StringBuilder sb2 = new StringBuilder(a4.a.c(str.length() + length + 3, String.valueOf(jRound2).length(), str));
            s.f0.x(sb2, str, jRound, "...");
            sb2.append(str);
            sb2.append(jRound2);
            return sb2.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof s0) {
                return ((s0) obj).f35733a;
            }
            return z2 ? "-" : obj.toString();
        }
        Throwable th2 = (Throwable) obj;
        StringBuilder sb3 = new StringBuilder(z2 ? th2.getClass().getName() : th2.toString());
        String canonicalName = j1.class.getCanonicalName();
        String strSubstring = (TextUtils.isEmpty(canonicalName) || (iLastIndexOf = canonicalName.lastIndexOf(46)) == -1) ? "" : canonicalName.substring(0, iLastIndexOf);
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (iLastIndexOf2 = className.lastIndexOf(46)) == -1) ? "" : className.substring(0, iLastIndexOf2)).equals(strSubstring)) {
                    sb3.append(": ");
                    sb3.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb3.toString();
    }

    public final xs B() {
        return this.f35750f;
    }

    public final xs D() {
        return this.E;
    }

    public final xs E() {
        return this.I;
    }

    public final xs F() {
        return this.J;
    }

    public final void H(int i4, boolean z2, boolean z8, String str, Object obj, Object obj2, Object obj3) {
        if (!z2 && Log.isLoggable(J(), i4)) {
            Log.println(i4, J(), K(false, str, obj, obj2, obj3));
        }
        if (z8 || i4 < 5) {
            return;
        }
        w8.z.h(str);
        h1 h1Var = ((j1) this.f20791a).C;
        if (h1Var == null) {
            Log.println(6, J(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!h1Var.f35695b) {
                Log.println(6, J(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i4 >= 9) {
                i4 = 8;
            }
            h1Var.H(new r0(this, i4, str, obj, obj2, obj3));
        }
    }

    public final String J() {
        String str;
        synchronized (this) {
            try {
                if (this.f35749e == null) {
                    ((j1) ((j1) this.f20791a).f35597d.f20791a).getClass();
                    this.f35749e = "FA";
                }
                w8.z.h(this.f35749e);
                str = this.f35749e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    @Override // x9.q1
    public final boolean y() {
        return false;
    }
}
