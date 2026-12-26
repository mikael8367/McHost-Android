package tc;

import com.google.firebase.perf.session.gauges.GaugeManager;
import wc.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GaugeManager f32895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f32897d;

    public /* synthetic */ c(GaugeManager gaugeManager, String str, l lVar, int i4) {
        this.f32894a = i4;
        this.f32895b = gaugeManager;
        this.f32896c = str;
        this.f32897d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32894a) {
            case 0:
                this.f32895b.lambda$stopCollectingGauges$3(this.f32896c, this.f32897d);
                break;
            default:
                this.f32895b.lambda$startCollectingGauges$2(this.f32896c, this.f32897d);
                break;
        }
    }
}
