package com.google.android.gms.internal.ads;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tn extends zn {
    public static final int E;
    public static final int F;
    public final int C;
    public final int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f13283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f13284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13287f;

    static {
        int iRgb = Color.rgb(12, 174, 206);
        E = Color.rgb(204, 204, 204);
        F = iRgb;
    }

    public tn(String str, List list, Integer num, Integer num2, Integer num3, int i4, int i10) {
        super("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        this.f13283b = new ArrayList();
        this.f13284c = new ArrayList();
        this.f13282a = str;
        for (int i11 = 0; i11 < list.size(); i11++) {
            vn vnVar = (vn) list.get(i11);
            this.f13283b.add(vnVar);
            this.f13284c.add(vnVar);
        }
        this.f13285d = num != null ? num.intValue() : E;
        this.f13286e = num2 != null ? num2.intValue() : F;
        this.f13287f = num3 != null ? num3.intValue() : 12;
        this.C = i4;
        this.D = i10;
    }

    @Override // com.google.android.gms.internal.ads.ao
    public final String zza() {
        return this.f13282a;
    }

    @Override // com.google.android.gms.internal.ads.ao
    public final ArrayList zzb() {
        return this.f13284c;
    }
}
