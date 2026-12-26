package a3;

import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f165a = 0;

    static {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            a.b(30);
        }
        if (i4 >= 30) {
            a.b(31);
        }
        if (i4 >= 30) {
            a.b(33);
        }
        if (i4 >= 30) {
            a.b(1000000);
        }
    }

    public static final boolean a(String str) {
        String buildCodename = Build.VERSION.CODENAME;
        m.f(buildCodename, "buildCodename");
        if ("REL".equals(buildCodename)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        m.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = str.toUpperCase(locale);
        m.e(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    public static final boolean b() {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            return true;
        }
        if (i4 < 34) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        m.e(CODENAME, "CODENAME");
        return a("VanillaIceCream");
    }
}
