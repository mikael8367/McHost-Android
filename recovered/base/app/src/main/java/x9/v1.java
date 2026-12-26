package x9;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v1 f35781c = new v1(100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f35782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35783b;

    public v1(int i4) {
        EnumMap enumMap = new EnumMap(u1.class);
        this.f35782a = enumMap;
        u1 u1Var = u1.AD_STORAGE;
        s1 s1Var = s1.UNINITIALIZED;
        enumMap.put(u1Var, s1Var);
        enumMap.put(u1.ANALYTICS_STORAGE, s1Var);
        this.f35783b = i4;
    }

    public static String a(int i4) {
        if (i4 == -30) {
            return "TCF";
        }
        if (i4 == -20) {
            return "API";
        }
        if (i4 == -10) {
            return "MANIFEST";
        }
        if (i4 == 0) {
            return "1P_API";
        }
        if (i4 == 30) {
            return "1P_INIT";
        }
        if (i4 != 90) {
            return i4 != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    public static v1 b(int i4, Bundle bundle) {
        if (bundle == null) {
            return new v1(i4);
        }
        EnumMap enumMap = new EnumMap(u1.class);
        for (u1 u1Var : t1.STORAGE.f35754a) {
            enumMap.put(u1Var, d(bundle.getString(u1Var.f35768a)));
        }
        return new v1(enumMap, i4);
    }

    public static v1 c(int i4, String str) {
        EnumMap enumMap = new EnumMap(u1.class);
        u1[] u1VarArr = t1.STORAGE.f35754a;
        for (int i10 = 0; i10 < u1VarArr.length; i10++) {
            String str2 = str == null ? "" : str;
            u1 u1Var = u1VarArr[i10];
            int i11 = i10 + 2;
            if (i11 < str2.length()) {
                enumMap.put(u1Var, e(str2.charAt(i11)));
            } else {
                enumMap.put(u1Var, s1.UNINITIALIZED);
            }
        }
        return new v1(enumMap, i4);
    }

    public static s1 d(String str) {
        s1 s1Var = s1.UNINITIALIZED;
        if (str == null) {
            return s1Var;
        }
        if (str.equals("granted")) {
            return s1.GRANTED;
        }
        return str.equals("denied") ? s1.DENIED : s1Var;
    }

    public static s1 e(char c10) {
        if (c10 == '+') {
            return s1.POLICY;
        }
        if (c10 != '0') {
            return c10 != '1' ? s1.UNINITIALIZED : s1.GRANTED;
        }
        return s1.DENIED;
    }

    public static char h(s1 s1Var) {
        if (s1Var == null) {
            return '-';
        }
        int iOrdinal = s1Var.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static boolean l(int i4, int i10) {
        int i11 = -30;
        if (i4 == -20) {
            if (i10 == -30) {
                return true;
            }
            i4 = -20;
        }
        if (i4 != -30) {
            i11 = i4;
        } else if (i10 == -20) {
            return true;
        }
        return i11 == i10 || i4 < i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        for (u1 u1Var : t1.STORAGE.f35754a) {
            if (this.f35782a.get(u1Var) != v1Var.f35782a.get(u1Var)) {
                return false;
            }
        }
        return this.f35783b == v1Var.f35783b;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    public final String f() {
        int iOrdinal;
        StringBuilder sb2 = new StringBuilder("G1");
        for (u1 u1Var : t1.STORAGE.f35754a) {
            s1 s1Var = (s1) this.f35782a.get(u1Var);
            char c10 = '-';
            if (s1Var != null && (iOrdinal = s1Var.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c10 = '1';
                } else if (iOrdinal == 2) {
                    c10 = '0';
                } else if (iOrdinal == 3) {
                    c10 = '1';
                }
            }
            sb2.append(c10);
        }
        return sb2.toString();
    }

    public final String g() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (u1 u1Var : t1.STORAGE.f35754a) {
            sb2.append(h((s1) this.f35782a.get(u1Var)));
        }
        return sb2.toString();
    }

    public final int hashCode() {
        Iterator it = this.f35782a.values().iterator();
        int iHashCode = this.f35783b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((s1) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean i(u1 u1Var) {
        return ((s1) this.f35782a.get(u1Var)) != s1.DENIED;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    public final v1 j(v1 v1Var) {
        EnumMap enumMap = new EnumMap(u1.class);
        for (u1 u1Var : t1.STORAGE.f35754a) {
            s1 s1Var = (s1) this.f35782a.get(u1Var);
            s1 s1Var2 = (s1) v1Var.f35782a.get(u1Var);
            if (s1Var == null) {
                s1Var = s1Var2;
            } else if (s1Var2 != null) {
                s1 s1Var3 = s1.UNINITIALIZED;
                if (s1Var == s1Var3) {
                    s1Var = s1Var2;
                } else if (s1Var2 != s1Var3) {
                    s1 s1Var4 = s1.POLICY;
                    if (s1Var == s1Var4) {
                        s1Var = s1Var2;
                    } else if (s1Var2 != s1Var4) {
                        s1 s1Var5 = s1.DENIED;
                        s1Var = (s1Var == s1Var5 || s1Var2 == s1Var5) ? s1Var5 : s1.GRANTED;
                    }
                }
            }
            if (s1Var != null) {
                enumMap.put(u1Var, s1Var);
            }
        }
        return new v1(enumMap, 100);
    }

    public final v1 k(v1 v1Var) {
        EnumMap enumMap = new EnumMap(u1.class);
        for (u1 u1Var : t1.STORAGE.f35754a) {
            s1 s1Var = (s1) this.f35782a.get(u1Var);
            if (s1Var == s1.UNINITIALIZED) {
                s1Var = (s1) v1Var.f35782a.get(u1Var);
            }
            if (s1Var != null) {
                enumMap.put(u1Var, s1Var);
            }
        }
        return new v1(enumMap, this.f35783b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(a(this.f35783b));
        for (u1 u1Var : t1.STORAGE.f35754a) {
            sb2.append(",");
            sb2.append(u1Var.f35768a);
            sb2.append("=");
            s1 s1Var = (s1) this.f35782a.get(u1Var);
            if (s1Var == null) {
                s1Var = s1.UNINITIALIZED;
            }
            sb2.append(s1Var);
        }
        return sb2.toString();
    }

    public v1(EnumMap enumMap, int i4) {
        EnumMap enumMap2 = new EnumMap(u1.class);
        this.f35782a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f35783b = i4;
    }
}
