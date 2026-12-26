package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fu extends zu implements tp {
    public final WindowManager C;
    public final rl D;
    public DisplayMetrics E;
    public float F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f10 f8086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f8087f;

    public fu(f10 f10Var, Context context, rl rlVar) {
        super(f10Var, "");
        this.G = -1;
        this.H = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.f8086e = f10Var;
        this.f8087f = context;
        this.D = rlVar;
        this.C = (WindowManager) context.getSystemService("window");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[PHI: r5
      0x0063: PHI (r5v2 int) = (r5v1 int), (r5v5 int) binds: [B:11:0x0042, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    public final void B(int i4, int i10) {
        int i11;
        Context context = this.f8087f;
        int i12 = 0;
        if (context instanceof Activity) {
            z7.d0 d0Var = u7.k.C.f33309c;
            i11 = z7.d0.q((Activity) context)[0];
        } else {
            i11 = 0;
        }
        f10 f10Var = this.f8086e;
        k10 k10Var = f10Var.f7826a;
        if (k10Var.zzN() == null || !k10Var.zzN().b()) {
            int width = f10Var.getWidth();
            int height = f10Var.getHeight();
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.L0)).booleanValue()) {
                if (width == 0) {
                    width = k10Var.zzN() != null ? k10Var.zzN().f14687c : 0;
                }
                if (height != 0) {
                    i12 = height;
                } else if (k10Var.zzN() != null) {
                    i12 = k10Var.zzN().f14686b;
                }
            } else {
                i12 = height;
            }
            v7.p pVar = v7.p.f34156g;
            this.L = pVar.f34157a.h(context, width);
            this.M = pVar.f34157a.h(context, i12);
        }
        try {
            ((u00) this.f15778a).e("onDefaultPositionReceived", new JSONObject().put("x", i4).put("y", i10 - i11).put("width", this.L).put("height", this.M));
        } catch (JSONException e10) {
            int i13 = z7.z.f37050b;
            a8.m.d("Error occurred while dispatching default position.", e10);
        }
        cu cuVar = k10Var.J.T;
        if (cuVar != null) {
            cuVar.C = i4;
            cuVar.D = i10;
        }
    }

    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        JSONObject jSONObjectPut;
        this.E = new DisplayMetrics();
        Display defaultDisplay = this.C.getDefaultDisplay();
        defaultDisplay.getMetrics(this.E);
        this.F = this.E.density;
        this.I = defaultDisplay.getRotation();
        a8.f fVar = v7.p.f34156g.f34157a;
        DisplayMetrics displayMetrics = this.E;
        this.G = Math.round(displayMetrics.widthPixels / displayMetrics.density);
        DisplayMetrics displayMetrics2 = this.E;
        this.H = Math.round(displayMetrics2.heightPixels / displayMetrics2.density);
        f10 f10Var = this.f8086e;
        k10 k10Var = f10Var.f7826a;
        Activity activityZzj = f10Var.zzj();
        if (activityZzj == null || activityZzj.getWindow() == null) {
            this.J = this.G;
            this.K = this.H;
        } else {
            z7.d0 d0Var = u7.k.C.f33309c;
            int[] iArrP = z7.d0.p(activityZzj);
            this.J = Math.round(iArrP[0] / this.E.density);
            this.K = Math.round(iArrP[1] / this.E.density);
        }
        if (k10Var.zzN().b()) {
            this.L = this.G;
            this.M = this.H;
        } else {
            f10Var.measure(0, 0);
        }
        A(this.G, this.H, this.J, this.K, this.F, this.I);
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:"));
        rl rlVar = this.D;
        boolean zA = rlVar.a(intent);
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("sms:"));
        boolean zA2 = rlVar.a(intent2);
        boolean zA3 = rlVar.a(new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event"));
        Context context = rlVar.f12433b;
        try {
            jSONObjectPut = new JSONObject().put("sms", zA2).put("tel", zA).put("calendar", zA3).put("storePicture", ((Boolean) we.c.q(context, ql.f12078b)).booleanValue() && d9.b.a(context).f1976a.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0).put("inlineVideo", true);
        } catch (JSONException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Error occurred while obtaining the MRAID capabilities.", e10);
            jSONObjectPut = null;
        }
        f10Var.e("onDeviceFeaturesReceived", jSONObjectPut);
        int[] iArr = new int[2];
        f10Var.getLocationOnScreen(iArr);
        v7.p pVar = v7.p.f34156g;
        a8.f fVar2 = pVar.f34157a;
        int i10 = iArr[0];
        Context context2 = this.f8087f;
        B(fVar2.h(context2, i10), pVar.f34157a.h(context2, iArr[1]));
        if (a8.m.j(2)) {
            a8.m.e("Dispatching Ready Event.");
        }
        try {
            ((u00) this.f15778a).e("onReadyEventReceived", new JSONObject().put("js", k10Var.f9619e.f274a));
        } catch (JSONException e11) {
            int i11 = z7.z.f37050b;
            a8.m.d("Error occurred while dispatching ready Event.", e11);
        }
    }
}
