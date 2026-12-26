package com.google.android.gms.internal.ads;

import android.content.Context;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e60 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f7568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g70 f7569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f7570d;

    public e60(g70 g70Var, mt1 mt1Var, b20 b20Var) {
        this.f7567a = 3;
        this.f7569c = g70Var;
        this.f7568b = mt1Var;
        this.f7570d = b20Var;
    }

    public dm0 a() {
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new dm0(jyVar, (ie0) this.f7568b.zzb(), this.f7569c.a(), (String) this.f7570d.zzb(), 3);
    }

    public dm0 b() {
        Context contextA = ((e20) this.f7568b).a();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new dm0(contextA, jyVar, this.f7569c.a(), ((k20) this.f7570d).a());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        String string;
        switch (this.f7567a) {
            case 0:
                b9.a aVar = (b9.a) this.f7568b.zzb();
                gy gyVarZzb = ((l20) this.f7570d).zzb();
                String str = this.f7569c.a().f12493g;
                zu zuVar = gyVarZzb.f8447c;
                synchronized (zuVar) {
                    string = ((BigInteger) zuVar.f15778a).toString();
                    zuVar.f15778a = ((BigInteger) zuVar.f15778a).add(BigInteger.ONE);
                    zuVar.f15779b = string;
                }
                return new zx(aVar, gyVarZzb, string, str);
            case 1:
                return new fm0((b9.a) this.f7568b.zzb(), this.f7569c.a(), ((Long) this.f7570d.zzb()).longValue());
            case 2:
                return a();
            case 3:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new dm0((Object) jyVar, this.f7569c.a(), this.f7568b.zzb(), (Object) ((b20) this.f7570d).zzb(), 5);
            default:
                return b();
        }
    }

    public e60(mt1 mt1Var, l20 l20Var, g70 g70Var) {
        this.f7567a = 0;
        this.f7568b = mt1Var;
        this.f7570d = l20Var;
        this.f7569c = g70Var;
    }

    public /* synthetic */ e60(rt1 rt1Var, g70 g70Var, rt1 rt1Var2, int i4) {
        this.f7567a = i4;
        this.f7568b = rt1Var;
        this.f7569c = g70Var;
        this.f7570d = rt1Var2;
    }
}
