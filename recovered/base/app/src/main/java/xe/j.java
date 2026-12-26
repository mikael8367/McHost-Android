package xe;

import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import s.f0;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f35985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f35986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f35987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f35988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f35990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f35993i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f35994k;

    public j(Double d10, double d11, double d12, Integer num, int i4, Long l10, boolean z2, boolean z8, Integer num2, boolean z10, List list) {
        this.f35985a = d10;
        this.f35986b = d11;
        this.f35987c = d12;
        this.f35988d = num;
        this.f35989e = i4;
        this.f35990f = l10;
        this.f35991g = z2;
        this.f35992h = z8;
        this.f35993i = num2;
        this.j = z10;
        this.f35994k = list;
    }

    public static j a(j jVar, Double d10, double d11, double d12, Integer num, int i4, Long l10, boolean z2, boolean z8, Integer num2, boolean z10, List list, int i10) {
        if ((i10 & 1) != 0) {
            d10 = jVar.f35985a;
        }
        Double d13 = d10;
        double d14 = (i10 & 2) != 0 ? jVar.f35986b : d11;
        double d15 = (i10 & 4) != 0 ? jVar.f35987c : d12;
        jVar.getClass();
        Integer num3 = (i10 & 16) != 0 ? jVar.f35988d : num;
        int i11 = (i10 & 32) != 0 ? jVar.f35989e : i4;
        jVar.getClass();
        Long l11 = (i10 & 128) != 0 ? jVar.f35990f : l10;
        boolean z11 = (i10 & 256) != 0 ? jVar.f35991g : z2;
        boolean z12 = (i10 & 512) != 0 ? jVar.f35992h : z8;
        Integer num4 = (i10 & 1024) != 0 ? jVar.f35993i : num2;
        boolean z13 = (i10 & 2048) != 0 ? jVar.j : z10;
        List history = (i10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? jVar.f35994k : list;
        jVar.getClass();
        kotlin.jvm.internal.m.f(history, "history");
        return new j(d13, d14, d15, num3, i11, l11, z11, z12, num4, z13, history);
    }

    public final int b() {
        return this.f35989e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.m.a(this.f35985a, jVar.f35985a) && Double.compare(this.f35986b, jVar.f35986b) == 0 && Double.compare(this.f35987c, jVar.f35987c) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && kotlin.jvm.internal.m.a(this.f35988d, jVar.f35988d) && this.f35989e == jVar.f35989e && kotlin.jvm.internal.m.a(this.f35990f, jVar.f35990f) && this.f35991g == jVar.f35991g && this.f35992h == jVar.f35992h && kotlin.jvm.internal.m.a(this.f35993i, jVar.f35993i) && this.j == jVar.j && kotlin.jvm.internal.m.a(this.f35994k, jVar.f35994k);
    }

    public final int hashCode() {
        Double d10 = this.f35985a;
        int iD = f0.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (Double.hashCode(this.f35987c) + ((Double.hashCode(this.f35986b) + ((d10 == null ? 0 : d10.hashCode()) * 31)) * 31)) * 31, 31);
        Integer num = this.f35988d;
        int iU = com.google.android.recaptcha.internal.a.u(this.f35989e, (iD + (num == null ? 0 : num.hashCode())) * 31, 961);
        Long l10 = this.f35990f;
        int iF = f0.f(f0.f((iU + (l10 == null ? 0 : l10.hashCode())) * 31, 31, this.f35991g), 31, this.f35992h);
        Integer num2 = this.f35993i;
        return this.f35994k.hashCode() + f0.f((iF + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.j);
    }

    public final String toString() {
        return "ServerStats(tps=" + this.f35985a + ", ramUsageMb=" + this.f35986b + ", cpuUsagePercent=" + this.f35987c + ", tempCelsius=0.0, pingMs=" + this.f35988d + ", onlinePlayers=" + this.f35989e + ", mspt=null, uptimeSeconds=" + this.f35990f + ", cpuSustainedHigh=" + this.f35991g + ", processMetricsAvailable=" + this.f35992h + ", thermalStatus=" + this.f35993i + ", overloaded=" + this.j + ", history=" + this.f35994k + ')';
    }

    public /* synthetic */ j() {
        this(null, 0.0d, 0.0d, null, 0, null, false, false, null, false, t.f35060a);
    }
}
