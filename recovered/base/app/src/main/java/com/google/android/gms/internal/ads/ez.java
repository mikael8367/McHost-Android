package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ez {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final boolean f7790r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a8.a f7793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bm f7794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dm f7795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d1.g f7796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f7797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String[] f7798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7799i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public vy f7803n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7804o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7805p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7806q;

    static {
        f7790r = v7.p.f34156g.f34161e.nextInt(100) < ((Integer) v7.r.f34166e.f34169c.a(yl.Be)).intValue();
    }

    public ez(Context context, a8.a aVar, String str, dm dmVar, bm bmVar) {
        bf.x0 x0Var = new bf.x0(19);
        x0Var.B("min_1", Double.MIN_VALUE, 1.0d);
        x0Var.B("1_5", 1.0d, 5.0d);
        x0Var.B("5_10", 5.0d, 10.0d);
        x0Var.B("10_20", 10.0d, 20.0d);
        x0Var.B("20_30", 20.0d, 30.0d);
        x0Var.B("30_max", 30.0d, Double.MAX_VALUE);
        this.f7796f = new d1.g(x0Var);
        this.f7799i = false;
        this.j = false;
        this.f7800k = false;
        this.f7801l = false;
        this.f7806q = -1L;
        this.f7791a = context;
        this.f7793c = aVar;
        this.f7792b = str;
        this.f7795e = dmVar;
        this.f7794d = bmVar;
        String str2 = (String) v7.r.f34166e.f34169c.a(yl.f15226u0);
        if (str2 == null) {
            this.f7798h = new String[0];
            this.f7797g = new long[0];
            return;
        }
        String[] strArrSplit = TextUtils.split(str2, ",");
        int length = strArrSplit.length;
        this.f7798h = new String[length];
        this.f7797g = new long[length];
        for (int i4 = 0; i4 < strArrSplit.length; i4++) {
            try {
                this.f7797g[i4] = Long.parseLong(strArrSplit[i4]);
            } catch (NumberFormatException e10) {
                int i10 = z7.z.f37050b;
                a8.m.g("Unable to parse frame hash target time number.", e10);
                this.f7797g[i4] = -1;
            }
        }
    }

    public final void a(vy vyVar) {
        bm bmVar = this.f7794d;
        dm dmVar = this.f7795e;
        r41.l(dmVar, bmVar, "vpc2");
        this.f7799i = true;
        dmVar.c("vpn", vyVar.i());
        this.f7803n = vyVar;
    }

    public final void b() {
        Bundle bundleU;
        if (!f7790r || this.f7804o) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(HandleInvocationsFromAdViewer.KEY_AD_TYPE, "native-player-metrics");
        bundle.putString("request", this.f7792b);
        bundle.putString("player", this.f7803n.i());
        d1.g gVar = this.f7796f;
        String[] strArr = (String[]) gVar.f19306c;
        ArrayList arrayList = new ArrayList(strArr.length);
        int i4 = 0;
        while (i4 < strArr.length) {
            String str = strArr[i4];
            double[] dArr = (double[]) gVar.f19308e;
            double[] dArr2 = (double[]) gVar.f19307d;
            int[] iArr = (int[]) gVar.f19309f;
            double d10 = dArr[i4];
            double d11 = dArr2[i4];
            int i10 = iArr[i4];
            arrayList.add(new z7.n(str, d10, d11, ((double) i10) / ((double) gVar.f19305b), i10));
            i4++;
            gVar = gVar;
            strArr = strArr;
        }
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            z7.n nVar = (z7.n) obj;
            String str2 = nVar.f37027a;
            String strValueOf = String.valueOf(str2);
            bundle.putString("fps_c_".concat(strValueOf), Integer.toString(nVar.f37031e));
            String strValueOf2 = String.valueOf(str2);
            bundle.putString("fps_p_".concat(strValueOf2), Double.toString(nVar.f37030d));
        }
        int i12 = 0;
        while (true) {
            long[] jArr = this.f7797g;
            if (i12 >= jArr.length) {
                break;
            }
            String str3 = this.f7798h[i12];
            if (str3 != null) {
                Long lValueOf = Long.valueOf(jArr[i12]);
                new StringBuilder(lValueOf.toString().length() + 3);
                bundle.putString("fh_".concat(lValueOf.toString()), str3);
            }
            i12++;
        }
        final z7.d0 d0Var = u7.k.C.f33309c;
        String str4 = this.f7793c.f274a;
        AtomicReference atomicReference = d0Var.f36980c;
        bundle.putString("device", z7.d0.O());
        ul ulVar = yl.f14888a;
        v7.r rVar = v7.r.f34166e;
        bundle.putString("eids", TextUtils.join(",", rVar.f34167a.w()));
        boolean zIsEmpty = bundle.isEmpty();
        final Context context = this.f7791a;
        if (zIsEmpty) {
            int i13 = z7.z.f37050b;
            a8.m.a("Empty or null bundle.");
        } else {
            final String str5 = (String) rVar.f34169c.a(yl.f15121nc);
            if (!d0Var.f36981d.getAndSet(true)) {
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: z7.c0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str6) {
                        d0Var.f36980c.set(f9.f.u(context, str5));
                    }
                };
                if (TextUtils.isEmpty(str5)) {
                    bundleU = Bundle.EMPTY;
                } else {
                    PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                    bundleU = f9.f.u(context, str5);
                }
                atomicReference.set(bundleU);
            }
            bundle.putAll((Bundle) atomicReference.get());
        }
        a8.f fVar = v7.p.f34156g.f34157a;
        a8.f.a(context, str4, bundle, new s1.v(14, context, str4));
        this.f7804o = true;
    }

    public final void c(vy vyVar) {
        if (this.f7800k && !this.f7801l) {
            if (z7.z.m() && !this.f7801l) {
                z7.z.k("VideoMetricsMixin first frame");
            }
            r41.l(this.f7795e, this.f7794d, "vff2");
            this.f7801l = true;
        }
        u7.k.C.f33316k.getClass();
        long jNanoTime = System.nanoTime();
        if (this.f7802m && this.f7805p && this.f7806q != -1) {
            double nanos = TimeUnit.SECONDS.toNanos(1L) / (jNanoTime - this.f7806q);
            d1.g gVar = this.f7796f;
            gVar.f19305b++;
            int i4 = 0;
            while (true) {
                double[] dArr = (double[]) gVar.f19308e;
                if (i4 >= dArr.length) {
                    break;
                }
                double d10 = dArr[i4];
                if (d10 <= nanos && nanos < ((double[]) gVar.f19307d)[i4]) {
                    int[] iArr = (int[]) gVar.f19309f;
                    iArr[i4] = iArr[i4] + 1;
                }
                if (nanos < d10) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        this.f7805p = this.f7802m;
        this.f7806q = jNanoTime;
        long jLongValue = ((Long) v7.r.f34166e.f34169c.a(yl.f15242v0)).longValue();
        long jP = vyVar.p();
        int i10 = 0;
        while (true) {
            String[] strArr = this.f7798h;
            if (i10 >= strArr.length) {
                return;
            }
            if (strArr[i10] == null && jLongValue > Math.abs(jP - this.f7797g[i10])) {
                int i11 = 8;
                Bitmap bitmap = vyVar.getBitmap(8, 8);
                long j = 63;
                int i12 = 0;
                long j10 = 0;
                while (i12 < i11) {
                    int i13 = 0;
                    while (i13 < i11) {
                        int pixel = bitmap.getPixel(i13, i12);
                        j10 |= (Color.green(pixel) + (Color.red(pixel) + Color.blue(pixel)) > 128 ? 1L : 0L) << ((int) j);
                        j--;
                        i13++;
                        i11 = 8;
                    }
                    i12++;
                    i11 = 8;
                }
                strArr[i10] = String.format("%016X", Long.valueOf(j10));
                return;
            }
            i10++;
        }
    }

    public final void d() {
        this.f7802m = true;
        if (!this.j || this.f7800k) {
            return;
        }
        r41.l(this.f7795e, this.f7794d, "vfp2");
        this.f7800k = true;
    }
}
