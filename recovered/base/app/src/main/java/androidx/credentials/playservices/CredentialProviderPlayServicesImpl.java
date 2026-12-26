package androidx.credentials.playservices;

import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.room.z0;
import cf.pf;
import com.google.android.gms.common.api.l;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import h9.c;
import i3.f;
import i3.h;
import i3.n;
import i3.p;
import i3.q;
import i9.g;
import j3.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.m;
import n3.b;
import q5.j;
import r8.i;
import v8.d;
import v8.e;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements h {
    public static final n3.h Companion = new n3.h();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int MIN_GMS_APK_VERSION_SIGNAL_API = 254625000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private e googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        m.f(context, "context");
        this.context = context;
        this.googleApiAvailability = e.f34207e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i4) {
        return this.googleApiAvailability.d(context, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r onClearCredential$lambda$0(Executor executor, f fVar) {
        executor.execute(new b(fVar, 0));
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$0$0(f fVar) {
        fVar.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r onClearCredential$lambda$1(CancellationSignal cancellationSignal, Executor executor, f fVar, Boolean bool) {
        Companion.getClass();
        if (!n3.h.a(cancellationSignal)) {
            onClearCredential$lambda$1$0(executor, fVar);
        }
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r onClearCredential$lambda$1$0(Executor executor, f fVar) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new b(fVar, 5));
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$3(CancellationSignal cancellationSignal, Executor executor, f fVar, Exception e10) {
        m.f(e10, "e");
        Log.w(TAG, "Clearing restore credential failed", e10);
        c0 c0Var = new c0();
        c0Var.f26126a = new a("Clear restore credential failed for unknown reason.");
        if ((e10 instanceof com.google.android.gms.common.api.e) && ((com.google.android.gms.common.api.e) e10).getStatusCode() == 40201) {
            c0Var.f26126a = new a("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (n3.h.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$3$0(executor, fVar, c0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r onClearCredential$lambda$3$0(Executor executor, f fVar, c0 c0Var) {
        executor.execute(new z0(21, fVar, c0Var));
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$3$0$0(f fVar, c0 c0Var) {
        fVar.a(c0Var.f26126a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r onClearCredential$lambda$4(CancellationSignal cancellationSignal, Executor executor, f fVar, c cVar) {
        Companion.getClass();
        if (!n3.h.a(cancellationSignal)) {
            onClearCredential$lambda$4$0(executor, fVar);
        }
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r onClearCredential$lambda$4$0(Executor executor, f fVar) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new b(fVar, 3));
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$6(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, i3.a aVar, CancellationSignal cancellationSignal, Executor executor, f fVar, Exception it) {
        m.f(it, "it");
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(aVar, cancellationSignal, executor, fVar);
    }

    private static final r onCreateCredential$lambda$0(Executor executor, f fVar) {
        executor.execute(new b(fVar, 4));
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$0$0(f fVar) {
        fVar.a(new j3.b("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", "androidx.credentials.TYPE_CREATE_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION"));
    }

    private static final r onGetCredential$lambda$0(Executor executor, f fVar) {
        executor.execute(new b(fVar, 2));
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$0$0(f fVar) {
        fVar.a(new j3.c("this device requires a Google Play Services update for the given feature to be supported", 2));
    }

    private static final r onGetCredential$lambda$1(Executor executor, f fVar) {
        executor.execute(new b(fVar, 1));
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$0(f fVar) {
        fVar.a(new j3.c("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", 2));
    }

    private final void runFallbackClearCredFlow(i3.a aVar, final CancellationSignal cancellationSignal, final Executor executor, final f fVar) {
        l9.c cVarL = s5.r.l(this.context);
        cVarL.f5954a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = l.f6060a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((l) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
        com.google.android.gms.common.api.internal.e.a();
        com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
        mVarD.f6018a = new d[]{l9.e.f26548a};
        mVarD.f6021d = new i(cVarL);
        mVarD.f6019b = false;
        mVarD.f6020c = 1554;
        cVarL.c(1, mVarD.c()).addOnSuccessListener(new b7.b(new kg.c() { // from class: n3.d
            @Override // kg.c
            public final Object invoke(Object obj) {
                return CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$0(cancellationSignal, executor, fVar, (Void) obj);
            }
        }, 21)).addOnFailureListener(new OnFailureListener() { // from class: n3.e
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$2(this.f28377a, cancellationSignal, executor, fVar, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r runFallbackClearCredFlow$lambda$0(CancellationSignal cancellationSignal, Executor executor, f fVar, Void r7) {
        Companion.getClass();
        if (!n3.h.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$0$0(executor, fVar);
        }
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r runFallbackClearCredFlow$lambda$0$0(Executor executor, f fVar) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new b(fVar, 6));
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$2(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, f fVar, Exception e10) {
        m.f(e10, "e");
        Companion.getClass();
        if (n3.h.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$2$0$0(e10, executor, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r runFallbackClearCredFlow$lambda$2$0$0(Exception exc, Executor executor, f fVar) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new z0(20, fVar, exc));
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$2$0$0$0(f fVar, Exception exc) {
        fVar.a(new a(exc.getMessage()));
    }

    public final e getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    @Override // i3.h
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // i3.h
    public void onClearCredential(i3.a request, final CancellationSignal cancellationSignal, final Executor executor, final f callback) {
        m.f(request, "request");
        m.f(executor, "executor");
        m.f(callback, "callback");
        Companion.getClass();
        if (n3.h.a(cancellationSignal)) {
            return;
        }
        boolean zEquals = request.f23616a.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL");
        com.google.android.gms.common.api.a aVar = com.google.android.gms.common.api.b.f5942l;
        if (!zEquals) {
            if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                runFallbackClearCredFlow(request, cancellationSignal, executor, callback);
                return;
            }
            Context context = this.context;
            m.f(context, "context");
            g gVar = new g(context, g.H, aVar, com.google.android.gms.common.api.h.f5951c);
            h9.b bVar = new h9.b();
            com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
            mVarD.f6018a = new d[]{r9.b.f31515b};
            mVarD.f6021d = new xc.c(bVar, 18);
            mVarD.f6020c = 32708;
            Task taskC = gVar.c(1, mVarD.c());
            m.e(taskC, "doWrite(...)");
            m.c(taskC.addOnSuccessListener(new b7.b(new kg.c() { // from class: n3.g
                @Override // kg.c
                public final Object invoke(Object obj) {
                    return CredentialProviderPlayServicesImpl.onClearCredential$lambda$4(cancellationSignal, executor, callback, (h9.c) obj);
                }
            }, 23)).addOnFailureListener(new n3.c(this, request, cancellationSignal, executor, callback, 0)));
            return;
        }
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_RESTORE_CRED)) {
            if (n3.h.a(cancellationSignal)) {
                return;
            }
            onClearCredential$lambda$0(executor, callback);
            return;
        }
        Context context2 = this.context;
        m.f(context2, "context");
        t8.e eVar = new t8.e(context2, t8.e.H, aVar, com.google.android.gms.common.api.h.f5951c);
        s8.a aVar2 = new s8.a(request.f23617b);
        com.google.android.gms.common.api.internal.m mVarD2 = com.google.android.gms.common.api.internal.m.d();
        mVarD2.f6018a = new d[]{m9.a.f28132a};
        n6.a aVar3 = new n6.a(12, false);
        aVar3.f28395b = aVar2;
        mVarD2.f6021d = aVar3;
        mVarD2.f6020c = 1694;
        Task taskC2 = eVar.c(0, mVarD2.c());
        m.e(taskC2, "doRead(...)");
        m.c(taskC2.addOnSuccessListener(new b7.b(new kg.c() { // from class: n3.f
            @Override // kg.c
            public final Object invoke(Object obj) {
                return CredentialProviderPlayServicesImpl.onClearCredential$lambda$1(cancellationSignal, executor, callback, (Boolean) obj);
            }
        }, 22)).addOnFailureListener(new ad.b(8, cancellationSignal, executor, callback)));
    }

    public void onCreateCredential(Context context, i3.b request, CancellationSignal cancellationSignal, Executor executor, f fVar) {
        m.f(context, "context");
        m.f(request, "request");
        throw null;
    }

    public void onGetCredential(Context context, p pendingGetCredentialHandle, CancellationSignal cancellationSignal, Executor executor, f callback) {
        m.f(context, "context");
        m.f(pendingGetCredentialHandle, "pendingGetCredentialHandle");
        m.f(executor, "executor");
        m.f(callback, "callback");
    }

    public void onPrepareCredential(n request, CancellationSignal cancellationSignal, Executor executor, f callback) {
        m.f(request, "request");
        m.f(executor, "executor");
        m.f(callback, "callback");
    }

    public void onSignalCredentialState(q request, Executor executor, f fVar) {
        m.f(request, "request");
        throw null;
    }

    public final void setGoogleApiAvailability(e eVar) {
        m.f(eVar, "<set-?>");
        this.googleApiAvailability = eVar;
    }

    public final boolean isAvailableOnDevice(int i4) {
        int iIsGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i4);
        boolean z2 = iIsGooglePlayServicesAvailable == 0;
        if (!z2) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new v8.b(iIsGooglePlayServicesAvailable, null, null));
        }
        return z2;
    }

    @Override // i3.h
    public void onGetCredential(Context context, n request, CancellationSignal cancellationSignal, Executor executor, f callback) {
        m.f(context, "context");
        m.f(request, "request");
        List<ca.a> list = request.f23627a;
        m.f(executor, "executor");
        m.f(callback, "callback");
        Companion.getClass();
        if (n3.h.a(cancellationSignal)) {
            return;
        }
        for (ca.a aVar : list) {
        }
        Companion.getClass();
        for (ca.a aVar2 : list) {
        }
        if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
            Companion.getClass();
            for (ca.a aVar3 : list) {
            }
            new p3.c(context).f(request, cancellationSignal, executor, callback);
            return;
        }
        r3.a aVar4 = new r3.a(context);
        aVar4.f31270h = cancellationSignal;
        aVar4.f31268f = callback;
        aVar4.f31269g = executor;
        Companion.getClass();
        if (n3.h.a(cancellationSignal)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
        for (ca.a aVar5 : list) {
            aVar5.getClass();
            arrayList.add(new h9.i("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", aVar5.f3077a, aVar5.f3078b, "", "", ""));
        }
        GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
        Context context2 = aVar4.f31267e;
        m.f(context2, "context");
        g gVar = new g(context2, g.H, com.google.android.gms.common.api.b.f5942l, com.google.android.gms.common.api.h.f5951c);
        com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
        mVarD.f6018a = new d[]{r9.b.f31514a};
        mVarD.f6021d = new j(getCredentialRequest, 22);
        mVarD.f6020c = 32701;
        Task taskC = gVar.c(0, mVarD.c());
        m.e(taskC, "doRead(...)");
        taskC.addOnSuccessListener(new b7.b(new pf(cancellationSignal, aVar4, executor, callback, 10), 29)).addOnFailureListener(new n3.c(request, aVar4, callback, executor, cancellationSignal));
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }
}
