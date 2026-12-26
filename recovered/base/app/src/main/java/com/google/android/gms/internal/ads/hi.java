package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hi implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8662a;

    public /* synthetic */ hi(int i4) {
        this.f8662a = i4;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f8662a) {
            case 0:
                return new gi();
            case 1:
                s10 s10Var = new s10();
                s10Var.f12591a = null;
                return s10Var;
            case 2:
                return u7.k.C.f33314h;
            case 3:
                ExecutorService executorService = ky.f9969g;
                nn1.c(executorService);
                return new fl0(executorService, 8);
            case 4:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setPackage("com.android.vending");
                intent.setData(Uri.parse("https://play.google.com/d"));
                return intent;
            case 5:
                String str = v7.p.f34156g.f34162f;
                nn1.c(str);
                return str;
            case 6:
                return new ArrayDeque();
            case 7:
                return new bc1(28);
            case 8:
                return new mr(9);
            case 9:
                return new mr(13);
            case 10:
                return u7.k.C.f33330y;
            case 11:
                return new s30();
            case 12:
                return qj.APP_OPEN;
            case 13:
                return "app_open_ad";
            case 14:
                return qj.BANNER;
            case 15:
                return "banner";
            case 16:
                return new j60();
            case 17:
                return new t60();
            case 18:
                return new t80();
            case 19:
                a90 a90Var = new a90();
                ul ulVar = yl.f14891a2;
                v7.r rVar = v7.r.f34166e;
                a90Var.f6188a = ((Integer) rVar.f34169c.a(ulVar)).intValue();
                a90Var.f6189b = ((Integer) rVar.f34169c.a(yl.Ue)).intValue();
                return a90Var;
            case 20:
                Set set = Collections.EMPTY_SET;
                nn1.c(set);
                return set;
            case 21:
                Set set2 = Collections.EMPTY_SET;
                nn1.c(set2);
                return set2;
            case 22:
                Set set3 = Collections.EMPTY_SET;
                nn1.c(set3);
                return set3;
            case 23:
                Set set4 = Collections.EMPTY_SET;
                nn1.c(set4);
                return set4;
            case 24:
                Set set5 = Collections.EMPTY_SET;
                nn1.c(set5);
                return set5;
            case 25:
                Set set6 = Collections.EMPTY_SET;
                nn1.c(set6);
                return set6;
            case 26:
                Set set7 = Collections.EMPTY_SET;
                nn1.c(set7);
                return set7;
            case 27:
                Set set8 = Collections.EMPTY_SET;
                nn1.c(set8);
                return set8;
            case 28:
                return new m90();
            default:
                return qj.INTERSTITIAL;
        }
    }

    public hi(g90 g90Var) {
        this.f8662a = 21;
    }
}
