package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11021a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f11022b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f11023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oa0 f11024d;

    public nx(Context context, oa0 oa0Var) {
        this.f11023c = context;
        this.f11024d = oa0Var;
    }

    public final synchronized void a(String str) {
        try {
            HashMap map = this.f11021a;
            if (map.containsKey(str)) {
                return;
            }
            SharedPreferences defaultSharedPreferences = Objects.equals(str, "__default__") ? PreferenceManager.getDefaultSharedPreferences(this.f11023c) : this.f11023c.getSharedPreferences(str, 0);
            lx lxVar = new lx(this, str);
            map.put(str, lxVar);
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(lxVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
