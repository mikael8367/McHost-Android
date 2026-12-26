package okhttp3.internal.http;

import java.util.ArrayList;
import kotlin.jvm.internal.m;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RealInterceptorChain implements Interceptor.Chain {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RealCall f29195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f29196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Exchange f29198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Request f29199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f29202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29203i;

    public RealInterceptorChain(RealCall realCall, ArrayList arrayList, int i4, Exchange exchange, Request request, int i10, int i11, int i12) {
        m.f(request, "request");
        this.f29195a = realCall;
        this.f29196b = arrayList;
        this.f29197c = i4;
        this.f29198d = exchange;
        this.f29199e = request;
        this.f29200f = i10;
        this.f29201g = i11;
        this.f29202h = i12;
    }

    public static RealInterceptorChain a(RealInterceptorChain realInterceptorChain, int i4, Exchange exchange, Request request, int i10) {
        if ((i10 & 1) != 0) {
            i4 = realInterceptorChain.f29197c;
        }
        int i11 = i4;
        if ((i10 & 2) != 0) {
            exchange = realInterceptorChain.f29198d;
        }
        Exchange exchange2 = exchange;
        if ((i10 & 4) != 0) {
            request = realInterceptorChain.f29199e;
        }
        Request request2 = request;
        int i12 = realInterceptorChain.f29200f;
        int i13 = realInterceptorChain.f29201g;
        int i14 = realInterceptorChain.f29202h;
        m.f(request2, "request");
        return new RealInterceptorChain(realInterceptorChain.f29195a, realInterceptorChain.f29196b, i11, exchange2, request2, i12, i13, i14);
    }

    public final Response b(Request request) {
        m.f(request, "request");
        ArrayList arrayList = this.f29196b;
        int size = arrayList.size();
        int i4 = this.f29197c;
        if (i4 >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.f29203i++;
        Exchange exchange = this.f29198d;
        if (exchange != null) {
            if (!exchange.f29113c.b(request.f29015a)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i4 - 1) + " must retain the same host and port").toString());
            }
            if (this.f29203i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i4 - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i10 = i4 + 1;
        RealInterceptorChain realInterceptorChainA = a(this, i10, null, request, 58);
        Interceptor interceptor = (Interceptor) arrayList.get(i4);
        Response responseA = interceptor.a(realInterceptorChainA);
        if (responseA == null) {
            throw new NullPointerException("interceptor " + interceptor + " returned null");
        }
        if (exchange != null && i10 < arrayList.size() && realInterceptorChainA.f29203i != 1) {
            throw new IllegalStateException(("network interceptor " + interceptor + " must call proceed() exactly once").toString());
        }
        if (responseA.C != null) {
            return responseA;
        }
        throw new IllegalStateException(("interceptor " + interceptor + " returned a response with no body").toString());
    }
}
