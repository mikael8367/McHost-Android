package com.unity3d.services.core.network.core;

import bg.a;
import cf.hj;
import cf.n5;
import cg.c;
import cg.e;
import cg.i;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.mapper.HttpRequestToOkHttpRequestKt;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import ug.c0;
import ug.e0;
import ug.l;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class OkHttp3Client implements HttpClient {
    public static final Companion Companion = new Companion(null);
    public static final String MSG_CONNECTION_FAILED = "Network request failed";
    public static final String MSG_CONNECTION_TIMEOUT = "Network request timeout";
    public static final String NETWORK_CLIENT_OKHTTP = "refactored-okhttp";
    private final OkHttpClient client;
    private final ISDKDispatchers dispatchers;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.network.core.OkHttp3Client$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.core.network.core.OkHttp3Client", f = "OkHttp3Client.kt", l = {134}, m = "execute")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OkHttp3Client.this.execute(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.network.core.OkHttp3Client$executeBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.core.network.core.OkHttp3Client$executeBlocking$1", f = "OkHttp3Client.kt", l = {37}, m = "invokeSuspend")
    public static final class C01351 extends i implements kg.e {
        final /* synthetic */ HttpRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01351(HttpRequest httpRequest, ag.c cVar) {
            super(2, cVar);
            this.$request = httpRequest;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return OkHttp3Client.this.new C01351(this.$request, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2840a;
            int i4 = this.label;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return obj;
            }
            n5.y(obj);
            OkHttp3Client okHttp3Client = OkHttp3Client.this;
            HttpRequest httpRequest = this.$request;
            this.label = 1;
            Object objExecute$default = HttpClient.DefaultImpls.execute$default(okHttp3Client, httpRequest, false, this, 2, null);
            return objExecute$default == aVar ? aVar : objExecute$default;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C01351) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public OkHttp3Client(ISDKDispatchers dispatchers, OkHttpClient client) {
        m.f(dispatchers, "dispatchers");
        m.f(client, "client");
        this.dispatchers = dispatchers;
        this.client = client;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.services.core.network.core.HttpClient
    public Object execute(HttpRequest httpRequest, final boolean z2, ag.c cVar) throws UnityAdsNetworkException {
        AnonymousClass1 anonymousClass1;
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
        a aVar = a.f2840a;
        int i10 = anonymousClass1.label;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return obj;
            }
            n5.y(obj);
            Request okHttpProtoRequest = HttpRequestToOkHttpRequestKt.toOkHttpProtoRequest(httpRequest);
            OkHttpClient.Builder builderC = this.client.c();
            long connectTimeout = httpRequest.getConnectTimeout();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builderC.c(connectTimeout, timeUnit);
            builderC.d(httpRequest.getReadTimeout(), timeUnit);
            builderC.f29007y = Util.b(httpRequest.getWriteTimeout(), timeUnit);
            OkHttpClient okHttpClient = new OkHttpClient(builderC);
            anonymousClass1.L$0 = httpRequest;
            anonymousClass1.L$1 = okHttpProtoRequest;
            anonymousClass1.L$2 = okHttpClient;
            anonymousClass1.Z$0 = z2;
            anonymousClass1.label = 1;
            final ug.m mVar = new ug.m(1, hj.l(anonymousClass1));
            mVar.s();
            final RealCall realCallB = okHttpClient.b(okHttpProtoRequest);
            mVar.u(new kg.c() { // from class: com.unity3d.services.core.network.core.OkHttp3Client$execute$2$1
                @Override // kg.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Throwable) obj2);
                    return r.f34459a;
                }

                public final void invoke(Throwable th2) {
                    realCallB.cancel();
                }
            });
            realCallB.k(new Callback() { // from class: com.unity3d.services.core.network.core.OkHttp3Client$execute$2$2
                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException e10) {
                    m.f(call, "call");
                    m.f(e10, "e");
                    mVar.resumeWith(n5.i(e10));
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) {
                    Long lC0;
                    m.f(call, "call");
                    m.f(response, "response");
                    int i11 = response.f29035d;
                    ResponseBody responseBody = response.C;
                    if (responseBody == null) {
                        mVar.resumeWith(n5.i(new UnityAdsNetworkException("Empty response", null, Integer.valueOf(i11), null, null, null, OkHttp3Client.NETWORK_CLIENT_OKHTTP, 58, null)));
                        return;
                    }
                    if (!response.I()) {
                        responseBody.close();
                        mVar.resumeWith(n5.i(new UnityAdsNetworkException(l.c.e(i11, "Network request failed with code "), null, Integer.valueOf(i11), null, null, null, OkHttp3Client.NETWORK_CLIENT_OKHTTP, 58, null)));
                        return;
                    }
                    try {
                        Object objK = z2 ? responseBody.k() : responseBody.I();
                        l lVar = mVar;
                        int i12 = response.f29035d;
                        TreeMap treeMapF = response.f29037f.f();
                        String str = response.f29032a.f29015a.f28962i;
                        String str2 = response.f29033b.f29014a;
                        String strK = Response.k("Content-Length", response);
                        lVar.resumeWith(new HttpResponse(objK, i12, treeMapF, str, str2, OkHttp3Client.NETWORK_CLIENT_OKHTTP, (strK == null || (lC0 = sg.r.c0(strK)) == null) ? -1L : lC0.longValue()));
                    } catch (Exception e10) {
                        responseBody.close();
                        mVar.resumeWith(n5.i(e10));
                    }
                }
            });
            Object objR = mVar.r();
            return objR == aVar ? aVar : objR;
        } catch (SocketTimeoutException unused) {
            throw new NetworkTimeoutException(MSG_CONNECTION_TIMEOUT, null, null, httpRequest.getBaseURL(), null, null, NETWORK_CLIENT_OKHTTP, 54, null);
        } catch (IOException unused2) {
            throw new UnityAdsNetworkException(MSG_CONNECTION_FAILED, null, null, httpRequest.getBaseURL(), null, null, NETWORK_CLIENT_OKHTTP, 54, null);
        }
    }

    @Override // com.unity3d.services.core.network.core.HttpClient
    public HttpResponse executeBlocking(HttpRequest request) {
        m.f(request, "request");
        return (HttpResponse) e0.I(this.dispatchers.getIo(), new C01351(request, null));
    }
}
