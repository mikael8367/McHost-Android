package jb;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f24924a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24925b = 64;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24926c;

    public e(int i4) {
        this.f24926c = i4;
    }

    public static String a(int i4, String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() > i4) {
                return str.substring(0, i4);
            }
        }
        return str;
    }

    public final synchronized boolean b(String str, String str2) {
        boolean zEquals;
        String strA = a(this.f24926c, str);
        if (this.f24924a.size() >= this.f24925b && !this.f24924a.containsKey(strA)) {
            Log.w("FirebaseCrashlytics", "Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f24925b, null);
            return false;
        }
        String strA2 = a(this.f24926c, str2);
        String str3 = (String) this.f24924a.get(strA);
        if (str3 == null) {
            zEquals = strA2 == null;
        } else {
            zEquals = str3.equals(strA2);
        }
        if (zEquals) {
            return false;
        }
        this.f24924a.put(strA, strA2);
        return true;
    }

    public final synchronized void c(Map map) {
        try {
            int i4 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
                String strA = a(this.f24926c, str);
                if (this.f24924a.size() < this.f24925b || this.f24924a.containsKey(strA)) {
                    String str2 = (String) entry.getValue();
                    this.f24924a.put(strA, str2 == null ? "" : a(this.f24926c, str2));
                } else {
                    i4++;
                }
            }
            if (i4 > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i4 + " entries when adding custom keys. Maximum allowable: " + this.f24925b, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
