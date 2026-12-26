package i3;

import android.content.Context;
import android.credentials.CredentialManager;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialRequest;
import android.credentials.GetCredentialResponse;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.OutcomeReceiver;
import android.util.Log;
import com.google.android.gms.internal.ads.pa;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CredentialManager f23626a;

    public k(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f23626a = pa.g(context.getSystemService("credential"));
    }

    @Override // i3.h
    public final boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.f23626a != null;
    }

    @Override // i3.h
    public final void onClearCredential(a aVar, CancellationSignal cancellationSignal, Executor executor, f fVar) {
        Log.i("CredManProvService", "In CredentialProviderFrameworkImpl onClearCredential");
        q5.j jVar = (q5.j) fVar;
        CredentialManager credentialManager = this.f23626a;
        if (credentialManager == null) {
            jVar.a(new j3.a("Your device doesn't support credential manager", "androidx.credentials.TYPE_CLEAR_CREDENTIAL_UNSUPPORTED_EXCEPTION"));
            return;
        }
        j jVar2 = new j(jVar);
        kotlin.jvm.internal.m.c(credentialManager);
        pa.q();
        credentialManager.clearCredentialState(pa.e(new Bundle()), cancellationSignal, (d) executor, jVar2);
    }

    @Override // i3.h
    public final void onGetCredential(Context context, n nVar, CancellationSignal cancellationSignal, Executor executor, f fVar) {
        kotlin.jvm.internal.m.f(context, "context");
        r8.i iVar = (r8.i) fVar;
        CredentialManager credentialManager = this.f23626a;
        if (credentialManager == null) {
            iVar.a(new j3.c("Your device doesn't support credential manager", 4));
            return;
        }
        j jVar = new j(iVar, this);
        kotlin.jvm.internal.m.c(credentialManager);
        pa.C();
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builderL = pa.l(bundle);
        for (ca.a aVar : nVar.f23627a) {
            pa.D();
            aVar.getClass();
            builderL.addCredentialOption(pa.j(aVar.f3077a, aVar.f3078b).setIsSystemProviderRequired(true).setAllowedProviders(aVar.f3079c).build());
        }
        GetCredentialRequest getCredentialRequestBuild = builderL.build();
        kotlin.jvm.internal.m.e(getCredentialRequestBuild, "build(...)");
        credentialManager.getCredential(context, getCredentialRequestBuild, cancellationSignal, (d) executor, (OutcomeReceiver<GetCredentialResponse, GetCredentialException>) jVar);
    }
}
