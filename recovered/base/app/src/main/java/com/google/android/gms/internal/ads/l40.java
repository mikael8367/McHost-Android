package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l40 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10032a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u00 f10033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f10034c;

    public /* synthetic */ l40(u00 u00Var, JSONObject jSONObject) {
        this.f10033b = u00Var;
        this.f10034c = jSONObject;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i4 = this.f10032a;
        JSONObject jSONObject = this.f10034c;
        u00 u00Var = this.f10033b;
        switch (i4) {
            case 0:
                String string = jSONObject.toString();
                String strJ = a4.a.j(new StringBuilder(string.length() + 31), "Calling AFMA_updateActiveView(", string, ")");
                int i10 = z7.z.f37050b;
                a8.m.a(strJ);
                u00Var.b("AFMA_updateActiveView", jSONObject);
                break;
            default:
                r71 r71Var = db0.J;
                u00Var.e("onVideoEvent", jSONObject);
                break;
        }
    }

    public /* synthetic */ l40(JSONObject jSONObject, u00 u00Var) {
        this.f10034c = jSONObject;
        this.f10033b = u00Var;
    }
}
