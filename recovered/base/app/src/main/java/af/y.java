package af;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.consent_sdk.b7;
import com.google.android.gms.internal.consent_sdk.e7;
import com.mcdroid.service.ServerService;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.core.data.datasource.AndroidAdQualityVersionDataSource;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataStoreProvider;
import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.AndroidMediationRepository;
import com.unity3d.ads.core.domain.adquality.AndroidInitializeAdQuality;
import com.unity3d.ads.core.domain.capability.AndroidGatherQuickCapabilities;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f938b;

    public /* synthetic */ y(Object obj, int i4) {
        this.f937a = i4;
        this.f938b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x012c  */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.Object, java.util.List] */
    @Override // kg.a
    public final Object invoke() throws InterruptedException {
        i5.g gVar;
        boolean z2;
        final int i4 = 2;
        boolean z8 = true;
        z = true;
        boolean z10 = true;
        final int i10 = 0;
        switch (this.f937a) {
            case 0:
                String string = ((n2) this.f938b).f709a.f913e.getString("selected", "");
                return l0.p.M(string != null ? string : "", l0.o0.f26392e);
            case 1:
                ((Runnable) this.f938b).run();
                return vf.r.f34459a;
            case 2:
                return ((Callable) this.f938b).call();
            case 3:
                androidx.room.w0 w0Var = (androidx.room.w0) this.f938b;
                return w0Var.f1762a.compileStatement(w0Var.b());
            case 4:
                return ((zu) this.f938b).d(":memory:");
            case 5:
                b5.t tVar = (b5.t) this.f938b;
                return tVar.f2104a.d(tVar.f2105b);
            case 6:
                ((bf.l0) this.f938b).f2537e.j(null);
                return vf.r.f34459a;
            case 7:
                List<File> listS = ((bf.x0) this.f938b).s("mods");
                ArrayList arrayList = new ArrayList();
                for (File file : listS) {
                    Set set = cf.t0.f4875a;
                    kotlin.jvm.internal.m.c(file);
                    cf.r0 r0VarB = cf.t0.b(file);
                    vf.g gVar2 = r0VarB != null ? new vf.g(file, r0VarB) : null;
                    if (gVar2 != null) {
                        arrayList.add(gVar2);
                    }
                }
                return wf.z.x0(arrayList);
            case 8:
                return AndroidFullscreenWebViewAdPlayer.adObject_delegate$lambda$1((AndroidFullscreenWebViewAdPlayer) this.f938b);
            case 9:
                return WebViewAdPlayer.sendOfferwallEvent$lambda$15((OfferwallEvent) this.f938b);
            case 10:
                return AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$1((NoClassDefFoundError) this.f938b);
            case 11:
                return AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$2((ClassNotFoundException) this.f938b);
            case 12:
                return AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$3((NoSuchMethodError) this.f938b);
            case 13:
                return AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4((AndroidAdQualityVersionDataSource) this.f938b);
            case 14:
                return AndroidGoogleAppIdDataSource.googleAppId_delegate$lambda$3((AndroidGoogleAppIdDataSource) this.f938b);
            case 15:
                return UniversalRequestDataStoreProvider.createDataStore$lambda$3((UniversalRequestDataStoreProvider) this.f938b);
            case 16:
                return AndroidDiagnosticEventRepository.configure$lambda$9((AndroidDiagnosticEventRepository) this.f938b);
            case 17:
                return AndroidMediationRepository._get_mediationProvider_$lambda$0((AndroidMediationRepository) this.f938b);
            case 18:
                return AndroidInitializeAdQuality.reportLoadFailure$lambda$3((Throwable) this.f938b);
            case 19:
                return AndroidGatherQuickCapabilities.capabilities_delegate$lambda$2((AndroidGatherQuickCapabilities) this.f938b);
            case 20:
                ((dd.l1) this.f938b).getClass();
                UUID uuidRandomUUID = UUID.randomUUID();
                kotlin.jvm.internal.m.e(uuidRandomUUID, "randomUUID(...)");
                String string2 = uuidRandomUUID.toString();
                kotlin.jvm.internal.m.e(string2, "toString(...)");
                return string2;
            case 21:
                SharedPreferences sharedPreferences = (SharedPreferences) this.f938b;
                List list = ServerService.f18777k0;
                return Boolean.valueOf(sharedPreferences.getBoolean("notified", false));
            case 22:
                ((ed.a) this.f938b).f20864a.await();
                return vf.r.f34459a;
            case 23:
                u.n1 n1Var = (u.n1) this.f938b;
                return Boolean.valueOf(n1Var.f33137d.h() != Integer.MAX_VALUE && n1Var.f33134a.h() < n1Var.f33137d.h());
            case 24:
                return l0.p.M(((ef.q1) this.f938b).j, l0.o0.f26392e);
            case 25:
                i5.h hVar = (i5.h) this.f938b;
                String str = hVar.f23654b;
                if (str == null || !hVar.f23656d) {
                    gVar = new i5.g(hVar.f23653a, hVar.f23654b, new q5.j(21), hVar.f23655c, hVar.f23657e);
                } else {
                    Context context = hVar.f23653a;
                    kotlin.jvm.internal.m.f(context, "context");
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    kotlin.jvm.internal.m.e(noBackupFilesDir, "getNoBackupFilesDir(...)");
                    gVar = new i5.g(hVar.f23653a, new File(noBackupFilesDir, str).getAbsolutePath(), new q5.j(21), hVar.f23655c, hVar.f23657e);
                }
                gVar.setWriteAheadLoggingEnabled(hVar.C);
                return gVar;
            case 26:
                return Float.valueOf(((Number) ((l0.h2) this.f938b).getValue()).floatValue());
            case 27:
                Activity activity = (Activity) this.f938b;
                if (activity != null && !qf.e.f30600e && !activity.isDestroyed() && !activity.isFinishing()) {
                    qf.e.f30600e = true;
                    xg.h1 h1Var = qf.e.f30596a;
                    Boolean bool = Boolean.FALSE;
                    h1Var.getClass();
                    h1Var.k(null, bool);
                    xg.h1 h1Var2 = qf.e.f30602g;
                    h1Var2.getClass();
                    h1Var2.k(null, bool);
                    final qf.d dVar = new qf.d(activity, i10);
                    com.google.android.gms.internal.consent_sdk.q qVar = (com.google.android.gms.internal.consent_sdk.q) ((b7) com.google.android.gms.internal.consent_sdk.d.f(activity).f15911e).zzb();
                    qVar.getClass();
                    com.google.android.gms.internal.consent_sdk.f0.a();
                    com.google.android.gms.internal.consent_sdk.z2 z2Var = (com.google.android.gms.internal.consent_sdk.z2) ((b7) com.google.android.gms.internal.consent_sdk.d.f(activity).f15914h).zzb();
                    if (z2Var == null) {
                        com.google.android.gms.internal.consent_sdk.f0.f15944a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.o
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i10) {
                                    case 0:
                                        dVar.a(new n1(1, "No consentInformation.").a());
                                        break;
                                    case 1:
                                        dVar.a(new n1(3, "No valid response received yet.").a());
                                        break;
                                    case 2:
                                        dVar.a(new n1(3, "Privacy options form is not required.").a());
                                        break;
                                    default:
                                        dVar.a(new n1(3, "Privacy options form is being loading. Please try again later.").a());
                                        break;
                                }
                            }
                        });
                    } else if (z2Var.f16162c.f16067c.get() == null && z2Var.b() != 2) {
                        Handler handler = com.google.android.gms.internal.consent_sdk.f0.f15944a;
                        final int i11 = z8 ? 1 : 0;
                        handler.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.o
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i11) {
                                    case 0:
                                        dVar.a(new n1(1, "No consentInformation.").a());
                                        break;
                                    case 1:
                                        dVar.a(new n1(3, "No valid response received yet.").a());
                                        break;
                                    case 2:
                                        dVar.a(new n1(3, "Privacy options form is not required.").a());
                                        break;
                                    default:
                                        dVar.a(new n1(3, "Privacy options form is being loading. Please try again later.").a());
                                        break;
                                }
                            }
                        });
                        if (z2Var.d()) {
                            synchronized (z2Var.f16164e) {
                                z2 = z2Var.f16167h;
                                break;
                            }
                            if (z2) {
                                boolean zD = z2Var.d();
                                synchronized (z2Var.f16164e) {
                                    boolean z11 = z2Var.f16167h;
                                    break;
                                }
                                Log.w("UserMessagingPlatform", "Retry request is not executed. consentInfoUpdateHasBeenCalled=" + zD + ", retryRequestIsInProgress=" + z11);
                            } else {
                                synchronized (z2Var.f16164e) {
                                    z2Var.f16167h = true;
                                    break;
                                }
                                com.google.android.gms.internal.consent_sdk.d dVar2 = z2Var.f16161b;
                                zb.d dVar3 = z2Var.f16168i;
                                com.google.android.gms.internal.consent_sdk.c2 c2Var = new com.google.android.gms.internal.consent_sdk.c2(z2Var);
                                com.google.android.gms.internal.consent_sdk.c2 c2Var2 = new com.google.android.gms.internal.consent_sdk.c2(z2Var);
                                dVar2.getClass();
                                ((Executor) dVar2.f15909c).execute(new e7(dVar2, activity, dVar3, c2Var, c2Var2, 0));
                            }
                        } else {
                            boolean zD2 = z2Var.d();
                            synchronized (z2Var.f16164e) {
                                boolean z12 = z2Var.f16167h;
                                Log.w("UserMessagingPlatform", "Retry request is not executed. consentInfoUpdateHasBeenCalled=" + zD2 + ", retryRequestIsInProgress=" + z12);
                            }
                        }
                    } else if (z2Var.b() == 2) {
                        com.google.android.gms.internal.consent_sdk.f0.f15944a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.o
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i4) {
                                    case 0:
                                        dVar.a(new n1(1, "No consentInformation.").a());
                                        break;
                                    case 1:
                                        dVar.a(new n1(3, "No valid response received yet.").a());
                                        break;
                                    case 2:
                                        dVar.a(new n1(3, "Privacy options form is not required.").a());
                                        break;
                                    default:
                                        dVar.a(new n1(3, "Privacy options form is being loading. Please try again later.").a());
                                        break;
                                }
                            }
                        });
                    } else {
                        com.google.android.gms.internal.consent_sdk.m mVar = (com.google.android.gms.internal.consent_sdk.m) qVar.f16068d.get();
                        if (mVar == null) {
                            final int i12 = 3;
                            com.google.android.gms.internal.consent_sdk.f0.f15944a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.o
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i12) {
                                        case 0:
                                            dVar.a(new n1(1, "No consentInformation.").a());
                                            break;
                                        case 1:
                                            dVar.a(new n1(3, "No valid response received yet.").a());
                                            break;
                                        case 2:
                                            dVar.a(new n1(3, "Privacy options form is not required.").a());
                                            break;
                                        default:
                                            dVar.a(new n1(3, "Privacy options form is being loading. Please try again later.").a());
                                            break;
                                    }
                                }
                            });
                        } else {
                            mVar.a(activity, dVar);
                            qVar.f16066b.execute(new com.google.android.gms.internal.consent_sdk.j(qVar, z8 ? 1 : 0));
                        }
                    }
                }
                return vf.r.f34459a;
            case 28:
                y.v vVar = (y.v) this.f938b;
                y.r rVar = (y.r) wf.m.u0(vVar.j().f36322g);
                if (rVar != null && rVar.f36327a < vVar.j().j - 2) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                Float f10 = (Float) this.f938b;
                return Float.valueOf(f10 != null ? f10.floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }
}
