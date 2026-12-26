package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zt extends zu {
    public final String C;
    public final long D;
    public final long E;
    public final String F;
    public final String G;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f15772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Activity f15773f;

    public zt(u00 u00Var, Map map) {
        long j;
        super(u00Var, "createCalendarEvent");
        this.f15772e = map;
        this.f15773f = u00Var.zzj();
        this.C = B("description");
        this.F = B("summary");
        String str = (String) map.get("start_ticks");
        long j10 = -1;
        if (str == null) {
            j = -1;
        } else {
            try {
                j = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                j = -1;
            }
        }
        this.D = j;
        String str2 = (String) this.f15772e.get("end_ticks");
        if (str2 != null) {
            try {
                j10 = Long.parseLong(str2);
            } catch (NumberFormatException unused2) {
            }
        }
        this.E = j10;
        this.G = B("location");
    }

    public final String B(String str) {
        Map map = this.f15772e;
        return TextUtils.isEmpty((CharSequence) map.get(str)) ? "" : (String) map.get(str);
    }
}
