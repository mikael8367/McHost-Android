package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o00 extends vy {
    public int C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ez f11071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public wy0 f11072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public yy f11073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11074f;

    public o00(Context context, ez ezVar) {
        super(context);
        this.C = 1;
        this.f11074f = false;
        this.f11071c = ezVar;
        ezVar.a(this);
    }

    public final boolean D() {
        int i4 = this.C;
        return (i4 == 1 || i4 == 2 || this.f11072d == null) ? false : true;
    }

    public final void E(int i4) {
        gz gzVar = this.f14007b;
        ez ezVar = this.f11071c;
        if (i4 == 4) {
            ezVar.d();
            gzVar.f8458d = true;
            gzVar.a();
        } else if (this.C == 4) {
            ezVar.f7802m = false;
            gzVar.f8458d = false;
            gzVar.a();
        }
        this.C = i4;
    }

    @Override // com.google.android.gms.internal.ads.fz
    public final void a() {
        if (this.f11072d != null) {
            this.f14007b.getClass();
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final String i() {
        return "ImmersivePlayer";
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void j(yy yyVar) {
        this.f11073e = yyVar;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void k(String str) {
        if (str != null) {
            Uri.parse(str).toString();
            this.f11072d = new wy0(14);
            E(3);
            z7.d0.f36977l.post(new n00(this, 2));
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void l() {
        z7.z.k("AdImmersivePlayerView stop");
        wy0 wy0Var = this.f11072d;
        if (wy0Var != null) {
            ((AtomicBoolean) wy0Var.f14356b).set(false);
            this.f11072d = null;
            E(1);
        }
        this.f11071c.b();
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void m() {
        z7.z.k("AdImmersivePlayerView play");
        if (D()) {
            ((AtomicBoolean) this.f11072d.f14356b).set(true);
            E(4);
            this.f14006a.f6384c = true;
            z7.d0.f36977l.post(new n00(this, 0));
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void n() {
        z7.z.k("AdImmersivePlayerView pause");
        if (D() && ((AtomicBoolean) this.f11072d.f14356b).get()) {
            ((AtomicBoolean) this.f11072d.f14356b).set(false);
            E(5);
            z7.d0.f36977l.post(new n00(this, 1));
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int o() {
        return D() ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int p() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void q(int i4) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 27);
        sb2.append("AdImmersivePlayerView seek ");
        sb2.append(i4);
        z7.z.k(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int s() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int t() {
        return 0;
    }

    @Override // android.view.View
    public final String toString() {
        String name = o00.class.getName();
        String hexString = Integer.toHexString(hashCode());
        return a4.a.j(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final long u() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final long v() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final long w() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int y() {
        return D() ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void r(float f10, float f11) {
    }
}
