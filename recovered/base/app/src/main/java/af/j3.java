package af;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j3 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f635c;

    public /* synthetic */ j3(kg.a aVar, l0.t0 t0Var, int i4) {
        this.f633a = i4;
        this.f634b = aVar;
        this.f635c = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f633a) {
            case 0:
                if (!((Boolean) this.f635c.getValue()).booleanValue()) {
                    this.f634b.invoke();
                }
                return vf.r.f34459a;
            case 1:
                this.f635c.setValue(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE);
                this.f634b.invoke();
                break;
            case 2:
                lf.x.N(this.f635c, false);
                this.f634b.invoke();
                break;
            case 3:
                lf.x.N(this.f635c, false);
                this.f634b.invoke();
                break;
            case 4:
                lf.x.N(this.f635c, false);
                this.f634b.invoke();
                break;
            case 5:
                lf.x.N(this.f635c, false);
                this.f634b.invoke();
                break;
            case 6:
                this.f634b.invoke();
                this.f635c.setValue(Boolean.TRUE);
                break;
            case 7:
                this.f634b.invoke();
                this.f635c.setValue(Boolean.TRUE);
                break;
            case 8:
                if (!((Boolean) this.f635c.getValue()).booleanValue()) {
                    this.f634b.invoke();
                }
                return vf.r.f34459a;
            case 9:
                this.f635c.setValue(null);
                this.f634b.invoke();
                break;
            case 10:
                this.f635c.setValue(null);
                this.f634b.invoke();
                break;
            case 11:
                this.f635c.setValue(Boolean.FALSE);
                this.f634b.invoke();
                break;
            case 12:
                if (!x6.d(this.f635c)) {
                    this.f634b.invoke();
                }
                return vf.r.f34459a;
            default:
                if (((String) this.f635c.getValue()) == null) {
                    this.f634b.invoke();
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }
}
