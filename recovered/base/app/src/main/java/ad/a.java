package ad;

import cd.d;
import eb.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f395c;

    public /* synthetic */ a(c cVar, d dVar, int i4) {
        this.f393a = i4;
        this.f394b = cVar;
        this.f395c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f393a) {
            case 0:
                this.f394b.a(this.f395c);
                break;
            default:
                this.f394b.a(this.f395c);
                break;
        }
    }
}
