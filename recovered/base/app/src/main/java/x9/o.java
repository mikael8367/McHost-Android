package x9;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f35653f = new o((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f35656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EnumMap f35658e;

    public o(Boolean bool, int i4, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(u1.class);
        this.f35658e = enumMap;
        enumMap.put(u1.AD_USER_DATA, bool == null ? s1.UNINITIALIZED : bool.booleanValue() ? s1.GRANTED : s1.DENIED);
        this.f35654a = i4;
        this.f35655b = d();
        this.f35656c = bool2;
        this.f35657d = str;
    }

    public static o b(String str) {
        if (str == null || str.length() <= 0) {
            return f35653f;
        }
        String[] strArrSplit = str.split(":");
        int i4 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(u1.class);
        u1[] u1VarArr = t1.DMA.f35754a;
        int length = u1VarArr.length;
        int i10 = 1;
        int i11 = 0;
        while (i11 < length) {
            enumMap.put(u1VarArr[i11], v1.e(strArrSplit[i10].charAt(0)));
            i11++;
            i10++;
        }
        return new o(enumMap, i4, (Boolean) null, (String) null);
    }

    public static o c(int i4, Bundle bundle) {
        if (bundle == null) {
            return new o((Boolean) null, i4, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(u1.class);
        for (u1 u1Var : t1.DMA.f35754a) {
            enumMap.put(u1Var, v1.d(bundle.getString(u1Var.f35768a)));
        }
        return new o(enumMap, i4, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public final s1 a() {
        s1 s1Var = (s1) this.f35658e.get(u1.AD_USER_DATA);
        return s1Var == null ? s1.UNINITIALIZED : s1Var;
    }

    public final String d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f35654a);
        for (u1 u1Var : t1.DMA.f35754a) {
            sb2.append(":");
            sb2.append(v1.h((s1) this.f35658e.get(u1Var)));
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f35655b.equalsIgnoreCase(oVar.f35655b) && Objects.equals(this.f35656c, oVar.f35656c)) {
            return Objects.equals(this.f35657d, oVar.f35657d);
        }
        return false;
    }

    public final int hashCode() {
        int i4;
        Boolean bool = this.f35656c;
        if (bool == null) {
            i4 = 3;
        } else {
            i4 = true != bool.booleanValue() ? 13 : 7;
        }
        String str = this.f35657d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.f35655b.hashCode() + (i4 * 29);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(v1.a(this.f35654a));
        for (u1 u1Var : t1.DMA.f35754a) {
            sb2.append(",");
            sb2.append(u1Var.f35768a);
            sb2.append("=");
            s1 s1Var = (s1) this.f35658e.get(u1Var);
            if (s1Var == null) {
                sb2.append("uninitialized");
            } else {
                int iOrdinal = s1Var.ordinal();
                if (iOrdinal == 0) {
                    sb2.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb2.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb2.append("denied");
                } else if (iOrdinal == 3) {
                    sb2.append("granted");
                }
            }
        }
        Boolean bool = this.f35656c;
        if (bool != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(bool);
        }
        String str = this.f35657d;
        if (str != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(str);
        }
        return sb2.toString();
    }

    public o(EnumMap enumMap, int i4, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(u1.class);
        this.f35658e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f35654a = i4;
        this.f35655b = d();
        this.f35656c = bool;
        this.f35657d = str;
    }
}
