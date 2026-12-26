package com.unity3d.ads.core.domain;

import android.content.Context;
import cf.hj;
import cf.n5;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.core.CronetClient;
import com.unity3d.services.core.network.core.CronetEngineBuilderFactory;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.core.OkHttp3Client;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.sync.Mutex;
import okhttp3.OkHttpClient;
import org.chromium.net.CronetEngine;
import sg.k;
import ug.e0;
import ug.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidHttpClientProvider implements HttpClientProvider {
    private HttpClient cachedClient;
    private final Context context;
    private final CronetEngineBuilderFactory cronetEngineBuilderFactory;
    private final ISDKDispatchers dispatchers;
    private final IsCronetFallbackAvailable isCronetFallbackAvailable;
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;
    private final Mutex mutex;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHttpClientProvider$createHttpClient$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHttpClientProvider", f = "AndroidHttpClientProvider.kt", l = {85}, m = "createHttpClient")
    public static final class AnonymousClass1 extends cg.c {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHttpClientProvider.this.createHttpClient(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHttpClientProvider$invoke$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHttpClientProvider", f = "AndroidHttpClientProvider.kt", l = {145, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE}, m = "invoke")
    public static final class C00641 extends cg.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00641(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHttpClientProvider.this.invoke(this);
        }
    }

    public AndroidHttpClientProvider(ISDKDispatchers dispatchers, SendDiagnosticEvent sendDiagnosticEvent, Context context, CronetEngineBuilderFactory cronetEngineBuilderFactory, MediationTraitsMetadataReader mediationTraitsMetadataReader, IsCronetFallbackAvailable isCronetFallbackAvailable) {
        m.f(dispatchers, "dispatchers");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(context, "context");
        m.f(cronetEngineBuilderFactory, "cronetEngineBuilderFactory");
        m.f(mediationTraitsMetadataReader, "mediationTraitsMetadataReader");
        m.f(isCronetFallbackAvailable, "isCronetFallbackAvailable");
        this.dispatchers = dispatchers;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.context = context;
        this.cronetEngineBuilderFactory = cronetEngineBuilderFactory;
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
        this.isCronetFallbackAvailable = isCronetFallbackAvailable;
        this.mutex = new dh.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object buildNetworkClient(final Context context, final ISDKDispatchers iSDKDispatchers, final HttpClientSelection httpClientSelection, ag.c cVar) {
        final ug.m mVar = new ug.m(1, hj.l(cVar));
        mVar.s();
        y9.a.a(context).addOnCompleteListener(e0.f(iSDKDispatchers.getIo()), new OnCompleteListener() { // from class: com.unity3d.ads.core.domain.AndroidHttpClientProvider$buildNetworkClient$2$1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task<Void> it) {
                String message;
                m.f(it, "it");
                String str = "Errored without message.";
                if (!it.isSuccessful()) {
                    SendDiagnosticEvent sendDiagnosticEvent = this.this$0.sendDiagnosticEvent;
                    Exception exception = it.getException();
                    if (exception != null && (message = exception.getMessage()) != null) {
                        str = message;
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_cronet_install_error", (Double) null, a4.a.m("reason", str), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
                    mVar.resumeWith(this.this$0.getOkHttp3Client());
                    return;
                }
                try {
                    CronetEngine.Builder builderCreateCronetEngineBuilder = this.this$0.cronetEngineBuilderFactory.createCronetEngineBuilder(context);
                    if (httpClientSelection == HttpClientSelection.CRONET_WITH_QUIC) {
                        builderCreateCronetEngineBuilder.enableQuic(true);
                        builderCreateCronetEngineBuilder.addQuicHint(ServiceProvider.GATEWAY_HOST, 443, 443);
                        builderCreateCronetEngineBuilder.addQuicHint(ServiceProvider.CDN_CREATIVES_HOST, 443, 443);
                    }
                    CronetEngine cronetEngineBuild = builderCreateCronetEngineBuilder.build();
                    l lVar = mVar;
                    m.c(cronetEngineBuild);
                    lVar.resumeWith(new CronetClient(cronetEngineBuild, iSDKDispatchers));
                } catch (Throwable th2) {
                    SendDiagnosticEvent sendDiagnosticEvent2 = this.this$0.sendDiagnosticEvent;
                    String message2 = th2.getMessage();
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, "native_cronet_engine_error", (Double) null, a4.a.m("reason", message2 != null ? message2 : "Errored without message."), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
                    mVar.resumeWith(this.this$0.getOkHttp3Client());
                }
            }
        });
        Object objR = mVar.r();
        bg.a aVar = bg.a.f2840a;
        return objR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object createHttpClient(ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        Object objI;
        HttpClientSelection httpClientSelection;
        long jLongValue;
        HttpClientSelection httpClientSelection2;
        long j;
        String str;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            n5.y(obj);
            String stringTrait = this.mediationTraitsMetadataReader.getStringTrait(MediationTraitsMetadataReader.USE_HTTP_CLIENT);
            if (stringTrait != null) {
                try {
                    String upperCase = stringTrait.toUpperCase(Locale.ROOT);
                    m.e(upperCase, "toUpperCase(...)");
                    objI = HttpClientSelection.valueOf(upperCase);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                httpClientSelection = (HttpClientSelection) objI;
                if (httpClientSelection == null) {
                    httpClientSelection = HttpClientSelection.CRONET_WITHOUT_QUIC;
                }
            } else {
                httpClientSelection = HttpClientSelection.CRONET_WITHOUT_QUIC;
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_cronet_fallback_available", (Double) null, a4.a.m("available", String.valueOf(this.isCronetFallbackAvailable.invoke())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            Long longTrait = this.mediationTraitsMetadataReader.getLongTrait(MediationTraitsMetadataReader.HTTP_CLIENT_FETCH_TIMEOUT_MS);
            if (longTrait == null) {
                jLongValue = 500;
            } else {
                if (longTrait.longValue() <= 0) {
                    longTrait = null;
                }
                if (longTrait != null) {
                    jLongValue = longTrait.longValue();
                } else {
                    jLongValue = 500;
                }
            }
            long jB = tg.d.b();
            AndroidHttpClientProvider$createHttpClient$client$1 androidHttpClientProvider$createHttpClient$client$1 = new AndroidHttpClientProvider$createHttpClient$client$1(httpClientSelection, this, null);
            anonymousClass1.L$0 = httpClientSelection;
            anonymousClass1.J$0 = jB;
            anonymousClass1.label = 1;
            Object objR = e0.R(jLongValue, androidHttpClientProvider$createHttpClient$client$1, anonymousClass1);
            if (objR == aVar) {
                return aVar;
            }
            httpClientSelection2 = httpClientSelection;
            obj = objR;
            j = jB;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = anonymousClass1.J$0;
            httpClientSelection2 = (HttpClientSelection) anonymousClass1.L$0;
            n5.y(obj);
        }
        HttpClient httpClient = (HttpClient) obj;
        double dG = tg.a.g(tg.f.b(j), tg.c.MILLISECONDS);
        if (k.e0(httpClientSelection2.name(), "CRONET", false)) {
            if (httpClient == null) {
                str = "native_cronet_timeout";
            } else {
                str = httpClient instanceof CronetClient ? "native_cronet_success_time" : "native_cronet_failure_time";
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, str, new Double(dG), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
        }
        return httpClient == null ? getOkHttp3Client() : httpClient;
    }

    public final OkHttp3Client getOkHttp3Client() {
        return new OkHttp3Client(this.dispatchers, new OkHttpClient());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.HttpClientProvider
    public Object invoke(ag.c cVar) throws Throwable {
        C00641 c00641;
        Mutex mutex;
        Mutex mutex2;
        Throwable th2;
        if (cVar instanceof C00641) {
            c00641 = (C00641) cVar;
            int i4 = c00641.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00641.label = i4 - Integer.MIN_VALUE;
            } else {
                c00641 = new C00641(cVar);
            }
        } else {
            c00641 = new C00641(cVar);
        }
        Object obj = c00641.result;
        Object obj2 = bg.a.f2840a;
        int i10 = c00641.label;
        try {
            if (i10 == 0) {
                n5.y(obj);
                mutex = this.mutex;
                c00641.L$0 = mutex;
                c00641.label = 1;
                if (mutex.I(c00641) != obj2) {
                }
                return obj2;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) c00641.L$0;
                try {
                    n5.y(obj);
                    HttpClient httpClient = (HttpClient) obj;
                    this.cachedClient = httpClient;
                    mutex2.Q(null);
                    return httpClient;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            Mutex mutex3 = (Mutex) c00641.L$0;
            n5.y(obj);
            mutex = mutex3;
            HttpClient httpClient2 = this.cachedClient;
            if (httpClient2 != null) {
                mutex.Q(null);
                return httpClient2;
            }
            c00641.L$0 = mutex;
            c00641.label = 2;
            Object objCreateHttpClient = createHttpClient(c00641);
            if (objCreateHttpClient != obj2) {
                mutex2 = mutex;
                obj = objCreateHttpClient;
                HttpClient httpClient3 = (HttpClient) obj;
                this.cachedClient = httpClient3;
                mutex2.Q(null);
                return httpClient3;
            }
            return obj2;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }
}
