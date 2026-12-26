package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j70 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final st1 f9311b;

    public /* synthetic */ j70(st1 st1Var, int i4) {
        this.f9310a = i4;
        this.f9311b = st1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f9310a) {
            case 0:
                return new i70(this.f9311b.zzb());
            case 1:
                return new p70(this.f9311b.zzb());
            case 2:
                s70 s70Var = new s70(this.f9311b.zzb());
                s70Var.f12702b = false;
                return s70Var;
            case 3:
                return new w70(this.f9311b.zzb());
            case 4:
                return new y70(this.f9311b.zzb());
            case 5:
                return new a80(this.f9311b.zzb());
            case 6:
                return new c80(this.f9311b.zzb());
            case 7:
                return new e80(this.f9311b.zzb());
            case 8:
                return new f80(this.f9311b.zzb());
            case 9:
                return new i80(this.f9311b.zzb());
            case 10:
                l80 l80Var = new l80(this.f9311b.zzb());
                l80Var.f10065b = false;
                return l80Var;
            case 11:
                return new q80(this.f9311b.zzb());
            case 12:
                return new u80(this.f9311b.zzb());
            case 13:
                return new w80(this.f9311b.zzb());
            case 14:
                return new z80(this.f9311b.zzb());
            case 15:
                return new b90(this.f9311b.zzb());
            case 16:
                return new d90(this.f9311b.zzb());
            case 17:
                return new j90(this.f9311b.zzb());
            case 18:
                return new p90(this.f9311b.zzb());
            case 19:
                return new q90(this.f9311b.zzb());
            case 20:
                return new u90(this.f9311b.zzb());
            case 21:
                return new w90(this.f9311b.zzb());
            case 22:
                return new y90(this.f9311b.zzb());
            case 23:
                return new aa0(this.f9311b.zzb());
            case 24:
                return new ca0(this.f9311b.zzb());
            default:
                return new ds0(this.f9311b.zzb());
        }
    }
}
