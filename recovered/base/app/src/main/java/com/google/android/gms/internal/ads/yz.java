package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class yz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f15471c;

    public yz(u00 u00Var) {
        Context context = u00Var.getContext();
        this.f15469a = context;
        this.f15470b = u7.k.C.f33309c.E(context, u00Var.zzs().f274a);
        this.f15471c = new WeakReference(u00Var);
    }

    public abstract boolean h(String str);

    public boolean j(String str, String[] strArr) {
        return h(str);
    }

    public boolean k(String str, String[] strArr, pz pzVar) {
        return h(str);
    }

    public abstract void p();

    public final void q(String str, String str2, String str3, String str4) {
        a8.f.f287b.post(new xz(this, str, str2, str3, str4));
    }

    public final /* synthetic */ void r(HashMap map) {
        u00 u00Var = (u00) this.f15471c.get();
        if (u00Var != null) {
            u00Var.c("onPrecacheEvent", map);
        }
    }

    public void a() {
    }

    public void l(int i4) {
    }

    public void m(int i4) {
    }

    public void n(int i4) {
    }

    public void o(int i4) {
    }
}
