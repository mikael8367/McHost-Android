package wa;

import af.x2;
import android.os.Bundle;
import ea.z;
import java.util.Arrays;
import la.d;
import la.g;
import la.i;
import la.s;
import x9.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f34859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f34860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f34861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f34862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f34863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s f34864f;

    static {
        int i4 = i.f26569c;
        Object[] objArr = new Object[15];
        objArr[0] = "_in";
        objArr[1] = "_xa";
        objArr[2] = "_xu";
        objArr[3] = "_aq";
        objArr[4] = "_aa";
        objArr[5] = "_ai";
        System.arraycopy(new String[]{"_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"}, 0, objArr, 6, 9);
        f34859a = i.j(objArr, 15);
        d dVar = g.f26565b;
        Object[] objArr2 = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        x2.d(objArr2, 7);
        f34860b = g.i(objArr2, 7);
        Object[] objArr3 = {"auto", "app", "am"};
        x2.d(objArr3, 3);
        f34861c = g.i(objArr3, 3);
        Object[] objArr4 = {"_r", "_dbg"};
        x2.d(objArr4, 2);
        f34862d = g.i(objArr4, 2);
        z.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        String[] strArr = w1.f35800l;
        x2.d(strArr, 15);
        int i10 = 0 + 15;
        if (objArrCopyOf.length < i10) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, la.a.b(objArrCopyOf.length, i10));
        }
        System.arraycopy(strArr, 0, objArrCopyOf, 0, 15);
        int i11 = 0 + 15;
        String[] strArr2 = w1.f35801m;
        x2.d(strArr2, 15);
        int i12 = i11 + 15;
        if (objArrCopyOf.length < i12) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, la.a.b(objArrCopyOf.length, i12));
        }
        System.arraycopy(strArr2, 0, objArrCopyOf, i11, 15);
        f34863e = g.i(objArrCopyOf, i11 + 15);
        Object[] objArr5 = {"^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$"};
        x2.d(objArr5, 2);
        f34864f = g.i(objArr5, 2);
    }

    public static boolean a(String str) {
        return !f34861c.contains(str);
    }

    public static boolean b(Bundle bundle, String str) {
        if (!f34860b.contains(str)) {
            if (bundle == null) {
                return true;
            }
            s sVar = f34862d;
            int i4 = sVar.f26584d;
            int i10 = 0;
            while (i10 < i4) {
                boolean zContainsKey = bundle.containsKey((String) sVar.get(i10));
                i10++;
                if (zContainsKey) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean c(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            if (str.equals("fcm") || str.equals("frc")) {
                return true;
            }
        } else if ("_ln".equals(str2)) {
            if (str.equals("fcm") || str.equals("fiam")) {
                return true;
            }
        } else if (!f34863e.contains(str2)) {
            s sVar = f34864f;
            int i4 = sVar.f26584d;
            int i10 = 0;
            while (i10 < i4) {
                boolean zMatches = str2.matches((String) sVar.get(i10));
                i10++;
                if (zMatches) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean d(String str, Bundle bundle, String str2) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (a(str) && bundle != null) {
            s sVar = f34862d;
            int i4 = sVar.f26584d;
            int i10 = 0;
            while (i10 < i4) {
                boolean zContainsKey = bundle.containsKey((String) sVar.get(i10));
                i10++;
                if (zContainsKey) {
                }
            }
            int iHashCode = str.hashCode();
            if (iHashCode != 101200) {
                if (iHashCode != 101230) {
                    if (iHashCode == 3142703 && str.equals("fiam")) {
                        bundle.putString("_cis", "fiam_integration");
                        return true;
                    }
                } else if (str.equals("fdl")) {
                    bundle.putString("_cis", "fdl_integration");
                    return true;
                }
            } else if (str.equals("fcm")) {
                bundle.putString("_cis", "fcm_integration");
                return true;
            }
        }
        return false;
    }
}
