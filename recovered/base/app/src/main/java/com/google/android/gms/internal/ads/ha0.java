package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ha0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8599a;

    public /* synthetic */ ha0(int i4) {
        this.f8599a = i4;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f8599a) {
            case 0:
                return "interstitial";
            case 1:
                return qj.AD_LOADER;
            case 2:
                return "native";
            case 3:
                return null;
            case 4:
                return new sl0();
            case 5:
                return null;
            case 6:
                return null;
            case 7:
                return null;
            case 8:
                return new nd0();
            case 9:
                return new be0();
            case 10:
                return new fe0();
            case 11:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new ie0(jyVar);
            case 12:
                return new ke0(11, 12, 1007);
            case 13:
                return new ke0(19, 20, 1008);
            case 14:
                return new ke0(13, 14, 1004);
            case 15:
                return new ke0(1001, 1002, 1003);
            case 16:
                return new ke0(15, 16, 1005);
            case 17:
                return new ke0(17, 18, 1006);
            case 18:
                return new te0(cs0.SIGNALS, "ttc");
            case 19:
                return new te0(cs0.PRELOADED_LOADER, "t_load_as");
            case 20:
                return new df0();
            case 21:
                return new uf0();
            case 22:
                z7.d0 d0Var = u7.k.C.f33309c;
                String string = UUID.randomUUID().toString();
                nn1.c(string);
                return string;
            case 23:
                return new di0();
            case 24:
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new jl0(jyVar2);
            case 25:
                return new tl0();
            case 26:
                return new om0();
            case 27:
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                return new gn0(jyVar3, 0);
            case 28:
                Object arrayList = new ArrayList();
                ul ulVar = yl.Dd;
                v7.r rVar = v7.r.f34166e;
                if (!((String) rVar.f34169c.a(ulVar)).isEmpty()) {
                    arrayList = Arrays.asList(((String) rVar.f34169c.a(ulVar)).split(","));
                }
                nn1.c(arrayList);
                return arrayList;
            default:
                jy jyVar4 = ky.f9963a;
                nn1.c(jyVar4);
                return new gn0(jyVar4, 1);
        }
    }
}
