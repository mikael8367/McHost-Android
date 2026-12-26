package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ty0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f13369h = new UUID(0, 0).toString();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f13374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u50 f13375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ry0 f13376g;

    public ty0(Context context, String str, String str2, String str3) {
        if (u50.f13489d == null) {
            u50.f13489d = new u50(context, 14);
        }
        this.f13375f = u50.f13489d;
        this.f13376g = ry0.h(context);
        this.f13370a = str;
        this.f13371b = str.concat("_3p");
        this.f13372c = str2;
        this.f13373d = str2.concat("_3p");
        this.f13374e = str3;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    public final qy0 a(String str, String str2, long j, boolean z2) throws IOException {
        String str3 = this.f13371b;
        u50 u50Var = this.f13375f;
        if (str != null) {
            try {
                UUID.fromString(str);
                if (!str.equals(f13369h)) {
                    String string = ((SharedPreferences) u50Var.f13492c).getString(str3, null);
                    String string2 = ((SharedPreferences) u50Var.f13492c).getString("paid_3p_hash_key", null);
                    if (string != null && string2 != null) {
                        if (!string.equals(e(str, str2, string2))) {
                            return b(str, str2);
                        }
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            return new qy0();
        }
        boolean z8 = str != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            throw new IllegalStateException(this.f13374e.concat(": Invalid negative current timestamp. Updating PAID failed"));
        }
        String str4 = this.f13372c;
        String str5 = this.f13373d;
        long j10 = ((SharedPreferences) u50Var.f13492c).getLong(z8 ? str5 : str4, -1L);
        if (j10 != -1) {
            if (jCurrentTimeMillis < j10) {
                u50Var.x(Long.valueOf(jCurrentTimeMillis), z8 ? str5 : str4);
            } else if (jCurrentTimeMillis >= j10 + j) {
                return b(str, str2);
            }
        }
        if (!z8) {
            str3 = this.f13370a;
        }
        String string3 = ((SharedPreferences) u50Var.f13492c).getString(str3, null);
        if (string3 == null && !z2) {
            return b(str, str2);
        }
        if (z8) {
            str4 = str5;
        }
        return new qy0(string3, ((SharedPreferences) u50Var.f13492c).getLong(str4, -1L));
    }

    public final qy0 b(String str, String str2) throws IOException {
        if (str == null) {
            return d(UUID.randomUUID().toString(), false);
        }
        String string = UUID.randomUUID().toString();
        this.f13375f.x(string, "paid_3p_hash_key");
        return d(e(str, str2, string), true);
    }

    public final void c(boolean z2) throws IOException {
        String str = z2 ? this.f13373d : this.f13372c;
        u50 u50Var = this.f13375f;
        u50Var.C(str);
        u50Var.C(z2 ? this.f13371b : this.f13370a);
    }

    public final qy0 d(String str, boolean z2) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            throw new IllegalStateException(this.f13374e.concat(": Invalid negative current timestamp. Updating PAID failed"));
        }
        String str2 = z2 ? this.f13373d : this.f13372c;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        u50 u50Var = this.f13375f;
        u50Var.x(lValueOf, str2);
        u50Var.x(str, z2 ? this.f13371b : this.f13370a);
        return new qy0(str, jCurrentTimeMillis);
    }

    public final String e(String str, String str2, String str3) {
        if (str2 != null) {
            return UUID.nameUUIDFromBytes(a4.a.j(new StringBuilder(str2.length() + str.length() + str3.length()), str, str2, str3).getBytes(StandardCharsets.UTF_8)).toString();
        }
        String str4 = str2 == null ? "null" : "not null";
        StringBuilder sb2 = new StringBuilder("not null".length() + str4.length() + 120);
        a4.a.u(sb2, this.f13374e, ": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is ", str4, ", hashKey is ");
        sb2.append("not null");
        throw new IllegalArgumentException(sb2.toString());
    }
}
