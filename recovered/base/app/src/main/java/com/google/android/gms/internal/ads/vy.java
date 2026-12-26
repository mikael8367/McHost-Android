package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.TextureView;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class vy extends TextureView implements fz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final az f14006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gz f14007b;

    public vy(Context context) {
        super(context);
        this.f14006a = new az();
        this.f14007b = new gz(context, this);
    }

    public void A(String str, String[] strArr, Integer num) {
        k(str);
    }

    public abstract String i();

    public abstract void j(yy yyVar);

    public abstract void k(String str);

    public abstract void l();

    public abstract void m();

    public abstract void n();

    public abstract int o();

    public abstract int p();

    public abstract void q(int i4);

    public abstract void r(float f10, float f11);

    public abstract int s();

    public abstract int t();

    public abstract long u();

    public abstract long v();

    public abstract long w();

    public abstract int y();

    public Integer z() {
        return null;
    }

    public void B(int i4) {
    }

    public void C(int i4) {
    }

    public void f(int i4) {
    }

    public void g(int i4) {
    }

    public void h(int i4) {
    }
}
