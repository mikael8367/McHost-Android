package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ul {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f13611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13612e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ul(int i4, int i10, Object obj, Object obj2, String str) {
        this(obj, str, i4, obj2);
        this.f13612e = i10;
    }

    public static ul e(int i4, int i10, String str) {
        return new ul(1, 1, Integer.valueOf(i4), Integer.valueOf(i10), str);
    }

    public static ul f(String str, long j, long j10) {
        return new ul(1, 2, Long.valueOf(j), Long.valueOf(j10), str);
    }

    public static ul g(String str, float f10, float f11) {
        return new ul(1, 3, Float.valueOf(f10), Float.valueOf(f11), str);
    }

    public static void h() {
        Object obj = null;
        ((ArrayList) v7.r.f34166e.f34167a.f15753c).add(new ul(1, 4, obj, obj, "gads:sdk_core_constants:experiment_id"));
    }

    public static void i() {
        Object obj = null;
        ((ArrayList) v7.r.f34166e.f34167a.f15754d).add(new ul(1, 4, obj, obj, "gads:sdk_core_constants_service:experiment_id"));
    }

    public final Object a(JSONObject jSONObject) {
        switch (this.f13612e) {
            case 0:
                return Boolean.valueOf(jSONObject.optBoolean(this.f13609b, ((Boolean) c()).booleanValue()));
            case 1:
                return Integer.valueOf(jSONObject.optInt(this.f13609b, ((Integer) c()).intValue()));
            case 2:
                return Long.valueOf(jSONObject.optLong(this.f13609b, ((Long) c()).longValue()));
            case 3:
                return Float.valueOf((float) jSONObject.optDouble(this.f13609b, ((Float) c()).floatValue()));
            default:
                return jSONObject.optString(this.f13609b, (String) c());
        }
    }

    public final Object b(SharedPreferences sharedPreferences) {
        switch (this.f13612e) {
            case 0:
                return Boolean.valueOf(sharedPreferences.getBoolean(this.f13609b, ((Boolean) c()).booleanValue()));
            case 1:
                return Integer.valueOf(sharedPreferences.getInt(this.f13609b, ((Integer) c()).intValue()));
            case 2:
                return Long.valueOf(sharedPreferences.getLong(this.f13609b, ((Long) c()).longValue()));
            case 3:
                return Float.valueOf(sharedPreferences.getFloat(this.f13609b, ((Float) c()).floatValue()));
            default:
                return sharedPreferences.getString(this.f13609b, (String) c());
        }
    }

    public final Object c() {
        return v7.r.f34166e.f34169c.f14235i ? this.f13611d : this.f13610c;
    }

    public final Object d() {
        return v7.r.f34166e.f34169c.a(this);
    }

    public ul(Object obj, String str, int i4, Object obj2) {
        this.f13608a = i4;
        this.f13609b = str;
        this.f13610c = obj;
        this.f13611d = obj2;
        ((ArrayList) v7.r.f34166e.f34167a.f15752b).add(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ul(String str, String str2, String str3) {
        this(str2, str, 1, str3);
        this.f13612e = 4;
    }
}
