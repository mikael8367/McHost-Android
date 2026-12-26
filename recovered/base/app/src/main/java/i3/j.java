package i3;

import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import cf.c1;
import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements OutcomeReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23624a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f23625b;

    public j(r8.i iVar, k kVar) {
        this.f23625b = iVar;
    }

    public final void onError(Throwable th2) {
        switch (this.f23624a) {
            case 0:
                kotlin.jvm.internal.m.f(i.p(th2), "error");
                Log.i("CredManProvService", "ClearCredentialStateException error returned from framework");
                ((q5.j) this.f23625b).a(new j3.a(null));
                break;
            default:
                GetCredentialException error = i.q(th2);
                kotlin.jvm.internal.m.f(error, "error");
                Log.i("CredManProvService", "GetCredentialResponse error returned from framework");
                r8.i iVar = (r8.i) this.f23625b;
                String type = error.getType();
                kotlin.jvm.internal.m.e(type, "getType(...)");
                iVar.a(l3.K(error.getMessage(), type));
                break;
        }
    }

    public final void onResult(Object obj) {
        switch (this.f23624a) {
            case 0:
                Log.i("CredManProvService", "Clear result returned from framework: ");
                ((q5.j) this.f23625b).onResult((Void) obj);
                break;
            default:
                GetCredentialResponse response = i.r(obj);
                kotlin.jvm.internal.m.f(response, "response");
                Log.i("CredManProvService", "GetCredentialResponse returned from framework");
                r8.i iVar = (r8.i) this.f23625b;
                Credential credential = response.getCredential();
                kotlin.jvm.internal.m.e(credential, "getCredential(...)");
                String type = credential.getType();
                kotlin.jvm.internal.m.e(type, "getType(...)");
                Bundle data = credential.getData();
                kotlin.jvm.internal.m.e(data, "getData(...)");
                iVar.onResult(new o(c1.c(data, type)));
                break;
        }
    }

    public j(q5.j jVar) {
        this.f23625b = jVar;
    }
}
