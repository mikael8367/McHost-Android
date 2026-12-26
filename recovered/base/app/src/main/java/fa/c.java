package fa;

import af.c0;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.room.i0;
import androidx.room.z0;
import cf.c1;
import cf.j3;
import cf.l3;
import cf.pj;
import com.android.billingclient.api.InAppMessageResponseListener;
import com.android.billingclient.api.InAppMessageResult;
import com.google.android.gms.internal.play_billing.x;
import com.google.android.gms.tasks.TaskCompletionSource;
import e3.s;
import i3.o;
import java.util.concurrent.Executor;
import kf.y;
import kotlin.jvm.internal.m;
import lf.k6;
import lf.t4;
import lf.v;
import s5.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21696b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(o3.b bVar, Handler handler, int i4) {
        super(handler);
        this.f21695a = i4;
        this.f21696b = bVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i4, Bundle resultData) {
        String string;
        Bundle bundle;
        o oVar;
        j3.e eVarK;
        int i10 = this.f21695a;
        int i11 = 2;
        int i12 = 29;
        int i13 = 0;
        Object obj = this.f21696b;
        switch (i10) {
            case 0:
                ((TaskCompletionSource) obj).trySetResult(null);
                return;
            case 1:
                m.f(resultData, "resultData");
                p3.c cVar = (p3.c) obj;
                if (o3.b.b(resultData, new i0(2, o3.b.f28527a, o3.a.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, 8), cVar.e(), cVar.d(), cVar.f29625h)) {
                    return;
                }
                int i14 = resultData.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) resultData.getParcelable("RESULT_DATA");
                int i15 = o3.b.f28529c;
                if (i14 != i15) {
                    Log.w("BeginSignIn", "Returned request code " + i15 + " which  does not match what was given " + i14);
                    return;
                }
                if (pj.q(i4, new p3.b(i13), new y(cVar, 9), cVar.f29625h)) {
                    return;
                }
                try {
                    pj.i(cVar.f29625h, new c0(i12, cVar, cVar.c(r.l(cVar.f29622e).d(intent))));
                    return;
                } catch (com.google.android.gms.common.api.e e10) {
                    kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                    c0Var.f26126a = new j3.c(e10.getMessage(), 3);
                    if (e10.getStatusCode() == 16) {
                        c0Var.f26126a = new j3.c(e10.getMessage(), 0);
                    } else if (o3.b.f28528b.contains(Integer.valueOf(e10.getStatusCode()))) {
                        c0Var.f26126a = new j3.c(e10.getMessage(), 1);
                    }
                    CancellationSignal cancellationSignal = cVar.f29625h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (n3.h.a(cancellationSignal)) {
                        return;
                    }
                    cVar.e().execute(new z0(25, cVar, c0Var));
                    return;
                } catch (j3.e e11) {
                    CancellationSignal cancellationSignal2 = cVar.f29625h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (n3.h.a(cancellationSignal2)) {
                        return;
                    }
                    cVar.e().execute(new p3.a(cVar, e11, i11));
                    return;
                } catch (Throwable th2) {
                    j3.c cVar2 = new j3.c(th2.getMessage(), 3);
                    CancellationSignal cancellationSignal3 = cVar.f29625h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (n3.h.a(cancellationSignal3)) {
                        return;
                    }
                    cVar.e().execute(new z0(26, cVar, cVar2));
                    return;
                }
            case 2:
                m.f(resultData, "resultData");
                i0 i0Var = new i0(2, o3.b.f28527a, o3.a.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, 9);
                r3.a aVar = (r3.a) obj;
                Executor executor = aVar.f31269g;
                if (executor == null) {
                    m.l("executor");
                    throw null;
                }
                i3.f fVar = aVar.f31268f;
                if (fVar == null) {
                    m.l("callback");
                    throw null;
                }
                if (o3.b.b(resultData, i0Var, executor, fVar, aVar.f31270h)) {
                    return;
                }
                int i16 = resultData.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) j3.n(resultData, "RESULT_DATA", Intent.class);
                Executor executor2 = aVar.f31269g;
                if (executor2 == null) {
                    m.l("executor");
                    throw null;
                }
                i3.f fVar2 = aVar.f31268f;
                if (fVar2 == null) {
                    m.l("callback");
                    throw null;
                }
                CancellationSignal cancellationSignal4 = aVar.f31270h;
                int i17 = o3.b.f28529c;
                if (i16 != i17) {
                    Log.w("GetCredentialController", "Returned request code " + i17 + " which  does not match what was given " + i16);
                    return;
                }
                if (pj.q(i4, new v(i12), new k6(i11, executor2, fVar2), cancellationSignal4)) {
                    return;
                }
                if (intent2 == null) {
                    pj.i(cancellationSignal4, new c0(28, executor2, fVar2));
                    return;
                }
                int i18 = Build.VERSION.SDK_INT;
                if (i18 >= 34) {
                    oVar = s.b(intent2);
                } else {
                    Bundle bundleExtra = intent2.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                    oVar = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? null : new o(c1.c(bundle, string));
                }
                if (oVar != null) {
                    pj.i(cancellationSignal4, new t4(4, executor2, fVar2, oVar));
                    return;
                }
                if (i18 >= 34) {
                    eVarK = s.a(intent2);
                } else {
                    int i19 = j3.e.f24817b;
                    Bundle bundleExtra2 = intent2.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                    if (bundleExtra2 == null) {
                        eVarK = null;
                    } else {
                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                        if (string2 == null) {
                            throw new IllegalArgumentException("Bundle was missing exception type.");
                        }
                        eVarK = l3.K(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    }
                }
                pj.i(cancellationSignal4, new t4(5, executor2, fVar2, eVarK));
                return;
            default:
                InAppMessageResponseListener inAppMessageResponseListener = (InAppMessageResponseListener) obj;
                int i20 = x.f18143a;
                inAppMessageResponseListener.onInAppMessageResponse(resultData == null ? new InAppMessageResult(0, null) : new InAppMessageResult(resultData.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0), resultData.getString("IN_APP_MESSAGE_PURCHASE_TOKEN")));
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f21695a = 0;
        this.f21696b = taskCompletionSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(com.android.billingclient.api.a aVar, Handler handler, InAppMessageResponseListener inAppMessageResponseListener) {
        super(handler);
        this.f21695a = 3;
        this.f21696b = inAppMessageResponseListener;
    }
}
