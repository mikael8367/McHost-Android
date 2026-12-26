package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yb0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yd0 f14823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kd0 f14824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p40 f14825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ta0 f14826d;

    public yb0(yd0 yd0Var, kd0 kd0Var, p40 p40Var, ta0 ta0Var) {
        this.f14823a = yd0Var;
        this.f14824b = kd0Var;
        this.f14825c = p40Var;
        this.f14826d = ta0Var;
    }

    public final View a() {
        u00 u00VarA = this.f14823a.a(v7.e3.e(), null, null);
        u00VarA.B().setVisibility(8);
        final int i4 = 4;
        u00VarA.C0("/sendMessageToSdk", new tp(this) { // from class: com.google.android.gms.internal.ads.xb0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ yb0 f14506b;

            {
                this.f14506b = this;
            }

            @Override // com.google.android.gms.internal.ads.tp
            public final void e(Object obj, Map map) {
                int i10 = i4;
                yb0 yb0Var = this.f14506b;
                switch (i10) {
                    case 0:
                        yb0Var.f14826d.B();
                        break;
                    case 1:
                        u00 u00Var = (u00) obj;
                        u00Var.P().C = new u50(2, (Object) yb0Var, (Object) map, false);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            u00Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                        } else {
                            u00Var.loadData(str, "text/html", "UTF-8");
                        }
                        break;
                    case 2:
                        int i11 = z7.z.f37050b;
                        a8.m.e("Showing native ads overlay.");
                        ((u00) obj).B().setVisibility(0);
                        yb0Var.f14825c.f11521f = true;
                        break;
                    case 3:
                        int i12 = z7.z.f37050b;
                        a8.m.e("Hiding native ads overlay.");
                        ((u00) obj).B().setVisibility(8);
                        yb0Var.f14825c.f11521f = false;
                        break;
                    default:
                        yb0Var.f14824b.d(map);
                        break;
                }
            }
        });
        final int i10 = 0;
        u00VarA.C0("/adMuted", new tp(this) { // from class: com.google.android.gms.internal.ads.xb0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ yb0 f14506b;

            {
                this.f14506b = this;
            }

            @Override // com.google.android.gms.internal.ads.tp
            public final void e(Object obj, Map map) {
                int i11 = i10;
                yb0 yb0Var = this.f14506b;
                switch (i11) {
                    case 0:
                        yb0Var.f14826d.B();
                        break;
                    case 1:
                        u00 u00Var = (u00) obj;
                        u00Var.P().C = new u50(2, (Object) yb0Var, (Object) map, false);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            u00Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                        } else {
                            u00Var.loadData(str, "text/html", "UTF-8");
                        }
                        break;
                    case 2:
                        int i12 = z7.z.f37050b;
                        a8.m.e("Showing native ads overlay.");
                        ((u00) obj).B().setVisibility(0);
                        yb0Var.f14825c.f11521f = true;
                        break;
                    case 3:
                        int i13 = z7.z.f37050b;
                        a8.m.e("Hiding native ads overlay.");
                        ((u00) obj).B().setVisibility(8);
                        yb0Var.f14825c.f11521f = false;
                        break;
                    default:
                        yb0Var.f14824b.d(map);
                        break;
                }
            }
        });
        WeakReference weakReference = new WeakReference(u00VarA);
        final int i11 = 1;
        tp tpVar = new tp(this) { // from class: com.google.android.gms.internal.ads.xb0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ yb0 f14506b;

            {
                this.f14506b = this;
            }

            @Override // com.google.android.gms.internal.ads.tp
            public final void e(Object obj, Map map) {
                int i12 = i11;
                yb0 yb0Var = this.f14506b;
                switch (i12) {
                    case 0:
                        yb0Var.f14826d.B();
                        break;
                    case 1:
                        u00 u00Var = (u00) obj;
                        u00Var.P().C = new u50(2, (Object) yb0Var, (Object) map, false);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            u00Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                        } else {
                            u00Var.loadData(str, "text/html", "UTF-8");
                        }
                        break;
                    case 2:
                        int i13 = z7.z.f37050b;
                        a8.m.e("Showing native ads overlay.");
                        ((u00) obj).B().setVisibility(0);
                        yb0Var.f14825c.f11521f = true;
                        break;
                    case 3:
                        int i14 = z7.z.f37050b;
                        a8.m.e("Hiding native ads overlay.");
                        ((u00) obj).B().setVisibility(8);
                        yb0Var.f14825c.f11521f = false;
                        break;
                    default:
                        yb0Var.f14824b.d(map);
                        break;
                }
            }
        };
        kd0 kd0Var = this.f14824b;
        kd0Var.b("/loadHtml", new sa0(kd0Var, weakReference, "/loadHtml", tpVar));
        final int i12 = 2;
        kd0Var.b("/showOverlay", new sa0(kd0Var, new WeakReference(u00VarA), "/showOverlay", new tp(this) { // from class: com.google.android.gms.internal.ads.xb0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ yb0 f14506b;

            {
                this.f14506b = this;
            }

            @Override // com.google.android.gms.internal.ads.tp
            public final void e(Object obj, Map map) {
                int i13 = i12;
                yb0 yb0Var = this.f14506b;
                switch (i13) {
                    case 0:
                        yb0Var.f14826d.B();
                        break;
                    case 1:
                        u00 u00Var = (u00) obj;
                        u00Var.P().C = new u50(2, (Object) yb0Var, (Object) map, false);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            u00Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                        } else {
                            u00Var.loadData(str, "text/html", "UTF-8");
                        }
                        break;
                    case 2:
                        int i14 = z7.z.f37050b;
                        a8.m.e("Showing native ads overlay.");
                        ((u00) obj).B().setVisibility(0);
                        yb0Var.f14825c.f11521f = true;
                        break;
                    case 3:
                        int i15 = z7.z.f37050b;
                        a8.m.e("Hiding native ads overlay.");
                        ((u00) obj).B().setVisibility(8);
                        yb0Var.f14825c.f11521f = false;
                        break;
                    default:
                        yb0Var.f14824b.d(map);
                        break;
                }
            }
        }));
        final int i13 = 3;
        kd0Var.b("/hideOverlay", new sa0(kd0Var, new WeakReference(u00VarA), "/hideOverlay", new tp(this) { // from class: com.google.android.gms.internal.ads.xb0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ yb0 f14506b;

            {
                this.f14506b = this;
            }

            @Override // com.google.android.gms.internal.ads.tp
            public final void e(Object obj, Map map) {
                int i14 = i13;
                yb0 yb0Var = this.f14506b;
                switch (i14) {
                    case 0:
                        yb0Var.f14826d.B();
                        break;
                    case 1:
                        u00 u00Var = (u00) obj;
                        u00Var.P().C = new u50(2, (Object) yb0Var, (Object) map, false);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            u00Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                        } else {
                            u00Var.loadData(str, "text/html", "UTF-8");
                        }
                        break;
                    case 2:
                        int i15 = z7.z.f37050b;
                        a8.m.e("Showing native ads overlay.");
                        ((u00) obj).B().setVisibility(0);
                        yb0Var.f14825c.f11521f = true;
                        break;
                    case 3:
                        int i16 = z7.z.f37050b;
                        a8.m.e("Hiding native ads overlay.");
                        ((u00) obj).B().setVisibility(8);
                        yb0Var.f14825c.f11521f = false;
                        break;
                    default:
                        yb0Var.f14824b.d(map);
                        break;
                }
            }
        }));
        return u00VarA.B();
    }
}
