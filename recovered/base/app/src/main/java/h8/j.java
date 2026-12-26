package h8;

import com.google.android.gms.internal.ads.nn1;
import com.google.android.gms.internal.ads.nt1;
import com.google.android.gms.internal.ads.qj;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b4.s f23170b;

    public /* synthetic */ j(b4.s sVar, int i4) {
        this.f23169a = i4;
        this.f23170b = sVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f23169a) {
            case 0:
                String str = this.f23170b.f1983a;
                switch (str.hashCode()) {
                    case -1999289321:
                        if (str.equals("NATIVE")) {
                            return qj.AD_LOADER;
                        }
                        break;
                    case -1372958932:
                        if (str.equals("INTERSTITIAL")) {
                            return qj.INTERSTITIAL;
                        }
                        break;
                    case 543046670:
                        if (str.equals("REWARDED")) {
                            return qj.REWARD_BASED_VIDEO_AD;
                        }
                        break;
                    case 1951953708:
                        if (str.equals("BANNER")) {
                            return qj.BANNER;
                        }
                        break;
                }
                return qj.AD_INITIATER_UNSPECIFIED;
            case 1:
                String lowerCase = this.f23170b.f1983a.toLowerCase(Locale.ROOT);
                nn1.c(lowerCase);
                return lowerCase;
            default:
                b4.s sVar = this.f23170b;
                sVar.getClass();
                HashSet hashSet = new HashSet();
                hashSet.add(sVar.f1983a.toLowerCase(Locale.ROOT));
                return hashSet;
        }
    }
}
