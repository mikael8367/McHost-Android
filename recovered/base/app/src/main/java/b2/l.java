package b2;

import android.os.Build;
import android.text.StaticLayout;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements r {
    @Override // b2.r
    public StaticLayout a(s sVar) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(sVar.f1879a, 0, sVar.f1880b, sVar.f1881c, sVar.f1882d);
        builderObtain.setTextDirection(sVar.f1883e);
        builderObtain.setAlignment(sVar.f1884f);
        builderObtain.setMaxLines(sVar.f1885g);
        builderObtain.setEllipsize(sVar.f1886h);
        builderObtain.setEllipsizedWidth(sVar.f1887i);
        builderObtain.setLineSpacing(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        builderObtain.setIncludePad(sVar.f1888k);
        builderObtain.setBreakStrategy(sVar.f1889l);
        builderObtain.setHyphenationFrequency(sVar.f1892o);
        builderObtain.setIndents(null, null);
        int i4 = Build.VERSION.SDK_INT;
        m.a(builderObtain, sVar.j);
        if (i4 >= 28) {
            o.a(builderObtain, true);
        }
        if (i4 >= 33) {
            p.b(builderObtain, sVar.f1890m, sVar.f1891n);
        }
        return builderObtain.build();
    }
}
