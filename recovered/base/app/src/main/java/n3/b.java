package n3;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i3.f f28367b;

    public /* synthetic */ b(i3.f fVar, int i4) {
        this.f28366a = i4;
        this.f28367b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28366a) {
            case 0:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$0$0(this.f28367b);
                break;
            case 1:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$0(this.f28367b);
                break;
            case 2:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$0$0(this.f28367b);
                break;
            case 3:
                this.f28367b.onResult(null);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$0$0(this.f28367b);
                break;
            case 5:
                this.f28367b.onResult(null);
                break;
            case 6:
                this.f28367b.onResult(null);
                break;
            case 7:
                this.f28367b.a(new j3.c("No provider data returned.", 3));
                break;
            default:
                this.f28367b.a(new j3.c("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", 3));
                break;
        }
    }
}
