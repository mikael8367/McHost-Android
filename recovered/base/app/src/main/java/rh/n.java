package rh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f31668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f31669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f31670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f31671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31672e;

    public n(p pVar, g gVar, m mVar) {
        this.f31672e = -1;
        this.f31668a = pVar;
        this.f31670c = gVar;
        this.f31669b = mVar;
        if (pVar != null) {
            this.f31672e = pVar.f31675c;
        }
    }
}
