package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vb0 implements View.OnClickListener {
    public WeakReference C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kd0 f13839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b9.a f13840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public cp f13841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public qp f13842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f13844f;

    public vb0(kd0 kd0Var, b9.a aVar) {
        this.f13839a = kd0Var;
        this.f13840b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2;
        WeakReference weakReference = this.C;
        if (weakReference == null || weakReference.get() != view) {
            return;
        }
        if (this.f13843e != null && this.f13844f != null) {
            HashMap map = new HashMap();
            map.put("id", this.f13843e);
            this.f13840b.getClass();
            map.put("time_interval", String.valueOf(System.currentTimeMillis() - this.f13844f.longValue()));
            map.put("messageType", "onePointFiveClick");
            this.f13839a.d(map);
        }
        this.f13843e = null;
        this.f13844f = null;
        WeakReference weakReference2 = this.C;
        if (weakReference2 == null || (view2 = (View) weakReference2.get()) == null) {
            return;
        }
        view2.setClickable(false);
        view2.setOnClickListener(null);
        this.C = null;
    }
}
