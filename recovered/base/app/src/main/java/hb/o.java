package hb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f23310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.consent_sdk.d f23311c;

    public /* synthetic */ o(s sVar, com.google.android.gms.internal.consent_sdk.d dVar, int i4) {
        this.f23309a = i4;
        this.f23310b = sVar;
        this.f23311c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23309a) {
            case 0:
                this.f23310b.a(this.f23311c);
                break;
            default:
                this.f23310b.a(this.f23311c);
                break;
        }
    }
}
