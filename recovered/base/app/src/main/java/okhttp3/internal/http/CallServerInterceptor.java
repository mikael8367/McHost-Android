package okhttp3.internal.http;

import cf.a5;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.m;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http2.ConnectionShutdownException;
import ph.a0;
import ph.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CallServerInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29188a;

    public CallServerInterceptor(boolean z2) {
        this.f29188a = z2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017f A[Catch: IOException -> 0x013e, TryCatch #12 {IOException -> 0x013e, blocks: (B:87:0x0129, B:91:0x0131, B:97:0x0167, B:99:0x0175, B:106:0x018e, B:108:0x0192, B:112:0x019f, B:114:0x01b2, B:116:0x01bc, B:117:0x01c6, B:101:0x017f, B:94:0x0141, B:96:0x0161, B:120:0x01c9, B:121:0x01cf, B:95:0x0145), top: B:151:0x0129, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x018a  */
    /* JADX WARN: Code duplicated, block: B:106:0x018e A[Catch: IOException -> 0x013e, TryCatch #12 {IOException -> 0x013e, blocks: (B:87:0x0129, B:91:0x0131, B:97:0x0167, B:99:0x0175, B:106:0x018e, B:108:0x0192, B:112:0x019f, B:114:0x01b2, B:116:0x01bc, B:117:0x01c6, B:101:0x017f, B:94:0x0141, B:96:0x0161, B:120:0x01c9, B:121:0x01cf, B:95:0x0145), top: B:151:0x0129, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0192 A[Catch: IOException -> 0x013e, TryCatch #12 {IOException -> 0x013e, blocks: (B:87:0x0129, B:91:0x0131, B:97:0x0167, B:99:0x0175, B:106:0x018e, B:108:0x0192, B:112:0x019f, B:114:0x01b2, B:116:0x01bc, B:117:0x01c6, B:101:0x017f, B:94:0x0141, B:96:0x0161, B:120:0x01c9, B:121:0x01cf, B:95:0x0145), top: B:151:0x0129, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0197  */
    /* JADX WARN: Code duplicated, block: B:112:0x019f A[Catch: IOException -> 0x013e, TryCatch #12 {IOException -> 0x013e, blocks: (B:87:0x0129, B:91:0x0131, B:97:0x0167, B:99:0x0175, B:106:0x018e, B:108:0x0192, B:112:0x019f, B:114:0x01b2, B:116:0x01bc, B:117:0x01c6, B:101:0x017f, B:94:0x0141, B:96:0x0161, B:120:0x01c9, B:121:0x01cf, B:95:0x0145), top: B:151:0x0129, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b2 A[Catch: IOException -> 0x013e, TryCatch #12 {IOException -> 0x013e, blocks: (B:87:0x0129, B:91:0x0131, B:97:0x0167, B:99:0x0175, B:106:0x018e, B:108:0x0192, B:112:0x019f, B:114:0x01b2, B:116:0x01bc, B:117:0x01c6, B:101:0x017f, B:94:0x0141, B:96:0x0161, B:120:0x01c9, B:121:0x01cf, B:95:0x0145), top: B:151:0x0129, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01da  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7 A[Catch: IOException -> 0x00dc, TryCatch #13 {IOException -> 0x00dc, blocks: (B:68:0x00ce, B:70:0x00d7, B:73:0x00e1, B:81:0x0104, B:83:0x010d, B:84:0x0110, B:85:0x0124), top: B:152:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:83:0x010d A[Catch: IOException -> 0x00dc, TryCatch #13 {IOException -> 0x00dc, blocks: (B:68:0x00ce, B:70:0x00d7, B:73:0x00e1, B:81:0x0104, B:83:0x010d, B:84:0x0110, B:85:0x0124), top: B:152:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:89:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0141 A[Catch: IOException -> 0x013e, TRY_LEAVE, TryCatch #12 {IOException -> 0x013e, blocks: (B:87:0x0129, B:91:0x0131, B:97:0x0167, B:99:0x0175, B:106:0x018e, B:108:0x0192, B:112:0x019f, B:114:0x01b2, B:116:0x01bc, B:117:0x01c6, B:101:0x017f, B:94:0x0141, B:96:0x0161, B:120:0x01c9, B:121:0x01cf, B:95:0x0145), top: B:151:0x0129, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0175 A[Catch: IOException -> 0x013e, TryCatch #12 {IOException -> 0x013e, blocks: (B:87:0x0129, B:91:0x0131, B:97:0x0167, B:99:0x0175, B:106:0x018e, B:108:0x0192, B:112:0x019f, B:114:0x01b2, B:116:0x01bc, B:117:0x01c6, B:101:0x017f, B:94:0x0141, B:96:0x0161, B:120:0x01c9, B:121:0x01cf, B:95:0x0145), top: B:151:0x0129, inners: #11 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v3, types: [okhttp3.Response$Builder] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) throws Throwable {
        Object obj;
        EventListener eventListener;
        ?? r7;
        Object obj2;
        boolean z2;
        ?? r12;
        Response responseA;
        int i4;
        Response responseA2;
        ResponseBody responseBody;
        long jQ;
        ResponseBody responseBody2;
        Object objValueOf;
        Response.Builder builderD;
        Response.Builder builder;
        boolean z8;
        Exchange exchange = realInterceptorChain.f29198d;
        m.c(exchange);
        RealCall realCall = exchange.f29111a;
        ExchangeCodec exchangeCodec = exchange.f29114d;
        RealConnection realConnection = exchange.f29116f;
        EventListener eventListener2 = exchange.f29112b;
        Request request = realInterceptorChain.f29199e;
        RequestBody requestBody = request.f29018d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z10 = true;
        try {
            try {
                eventListener2.getClass();
                exchangeCodec.b(request);
                try {
                    if (!HttpMethod.a(request.f29016b) || requestBody == null) {
                        eventListener = eventListener2;
                        eventListener2 = null;
                        realCall.g(exchange, true, false, null);
                        obj = null;
                    } else {
                        try {
                            try {
                                if ("100-continue".equalsIgnoreCase(request.f29017c.a("Expect"))) {
                                    try {
                                        exchangeCodec.f();
                                        Response.Builder builderD2 = exchange.d(true);
                                        try {
                                            eventListener2.getClass();
                                            builder = builderD2;
                                            z8 = false;
                                        } catch (IOException e10) {
                                            e = e10;
                                            eventListener = eventListener2;
                                            obj = builderD2;
                                            eventListener2 = null;
                                            if (!(e instanceof ConnectionShutdownException)) {
                                                throw e;
                                            }
                                            if (exchange.f29115e) {
                                                throw e;
                                            }
                                            r7 = e;
                                            obj2 = obj;
                                            z2 = z10;
                                            r12 = obj2;
                                            if (obj2 == null) {
                                                try {
                                                    builderD = exchange.d(false);
                                                    m.c(builderD);
                                                    r12 = builderD;
                                                    if (z2) {
                                                        eventListener.getClass();
                                                        z2 = false;
                                                        r12 = builderD;
                                                    }
                                                } catch (IOException e11) {
                                                    e = e11;
                                                    if (r7 != 0) {
                                                        throw e;
                                                    }
                                                    a5.f(r7, e);
                                                    throw r7;
                                                }
                                            }
                                            r12.f29038a = request;
                                            r12.f29042e = realConnection.f29150e;
                                            r12.f29047k = jCurrentTimeMillis;
                                            r12.f29048l = System.currentTimeMillis();
                                            responseA = r12.a();
                                            i4 = responseA.f29035d;
                                            if (i4 != 100) {
                                                Response.Builder builderD3 = exchange.d(false);
                                                m.c(builderD3);
                                                if (z2) {
                                                    eventListener.getClass();
                                                }
                                                builderD3.f29038a = request;
                                                builderD3.f29042e = realConnection.f29150e;
                                                builderD3.f29047k = jCurrentTimeMillis;
                                                builderD3.f29048l = System.currentTimeMillis();
                                                responseA = builderD3.a();
                                                i4 = responseA.f29035d;
                                            } else {
                                                Response.Builder builderD4 = exchange.d(false);
                                                m.c(builderD4);
                                                if (z2) {
                                                    eventListener.getClass();
                                                }
                                                builderD4.f29038a = request;
                                                builderD4.f29042e = realConnection.f29150e;
                                                builderD4.f29047k = jCurrentTimeMillis;
                                                builderD4.f29048l = System.currentTimeMillis();
                                                responseA = builderD4.a();
                                                i4 = responseA.f29035d;
                                            }
                                            eventListener.getClass();
                                            if (this.f29188a) {
                                                Response.Builder builderQ = responseA.Q();
                                                try {
                                                    String strK = Response.k("Content-Type", responseA);
                                                    long jG = exchangeCodec.g(responseA);
                                                    builderQ.f29044g = new RealResponseBody(strK, jG, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG)));
                                                    responseA2 = builderQ.a();
                                                } catch (IOException e12) {
                                                    eventListener.getClass();
                                                    exchange.e(e12);
                                                    throw e12;
                                                }
                                            } else {
                                                Response.Builder builderQ2 = responseA.Q();
                                                String strK2 = Response.k("Content-Type", responseA);
                                                long jG2 = exchangeCodec.g(responseA);
                                                builderQ2.f29044g = new RealResponseBody(strK2, jG2, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG2)));
                                                responseA2 = builderQ2.a();
                                            }
                                            if ("close".equalsIgnoreCase(responseA2.f29032a.f29017c.a("Connection"))) {
                                                exchangeCodec.e().k();
                                            } else {
                                                exchangeCodec.e().k();
                                            }
                                            if (i4 != 204) {
                                                responseBody = responseA2.C;
                                                if (responseBody != null) {
                                                    jQ = responseBody.Q();
                                                } else {
                                                    jQ = -1;
                                                }
                                                if (jQ > 0) {
                                                    StringBuilder sb2 = new StringBuilder("HTTP ");
                                                    sb2.append(i4);
                                                    sb2.append(" had non-zero Content-Length: ");
                                                    responseBody2 = responseA2.C;
                                                    if (responseBody2 != null) {
                                                        objValueOf = Long.valueOf(responseBody2.Q());
                                                    } else {
                                                        objValueOf = eventListener2;
                                                    }
                                                    sb2.append(objValueOf);
                                                    throw new ProtocolException(sb2.toString());
                                                }
                                            } else {
                                                responseBody = responseA2.C;
                                                if (responseBody != null) {
                                                    jQ = responseBody.Q();
                                                } else {
                                                    jQ = -1;
                                                }
                                                if (jQ > 0) {
                                                    StringBuilder sb3 = new StringBuilder("HTTP ");
                                                    sb3.append(i4);
                                                    sb3.append(" had non-zero Content-Length: ");
                                                    responseBody2 = responseA2.C;
                                                    if (responseBody2 != null) {
                                                        objValueOf = Long.valueOf(responseBody2.Q());
                                                    } else {
                                                        objValueOf = eventListener2;
                                                    }
                                                    sb3.append(objValueOf);
                                                    throw new ProtocolException(sb3.toString());
                                                }
                                            }
                                            return responseA2;
                                        }
                                    } catch (IOException e13) {
                                        eventListener2.getClass();
                                        exchange.e(e13);
                                        throw e13;
                                    }
                                } else {
                                    z8 = true;
                                    builder = null;
                                }
                                if (builder == null) {
                                    try {
                                        a0 a0VarB = b.b(exchange.b(request));
                                        requestBody.d(a0VarB);
                                        a0VarB.close();
                                        eventListener = eventListener2;
                                    } catch (IOException e14) {
                                        e = e14;
                                        eventListener = eventListener2;
                                        z10 = z8;
                                        obj = builder;
                                        eventListener2 = null;
                                        if (!(e instanceof ConnectionShutdownException)) {
                                            throw e;
                                        }
                                        if (exchange.f29115e) {
                                            throw e;
                                        }
                                        r7 = e;
                                        obj2 = obj;
                                        z2 = z10;
                                        r12 = obj2;
                                        if (obj2 == null) {
                                            builderD = exchange.d(false);
                                            m.c(builderD);
                                            r12 = builderD;
                                            if (z2) {
                                                eventListener.getClass();
                                                z2 = false;
                                                r12 = builderD;
                                            }
                                        }
                                        r12.f29038a = request;
                                        r12.f29042e = realConnection.f29150e;
                                        r12.f29047k = jCurrentTimeMillis;
                                        r12.f29048l = System.currentTimeMillis();
                                        responseA = r12.a();
                                        i4 = responseA.f29035d;
                                        if (i4 != 100) {
                                            Response.Builder builderD5 = exchange.d(false);
                                            m.c(builderD5);
                                            if (z2) {
                                                eventListener.getClass();
                                            }
                                            builderD5.f29038a = request;
                                            builderD5.f29042e = realConnection.f29150e;
                                            builderD5.f29047k = jCurrentTimeMillis;
                                            builderD5.f29048l = System.currentTimeMillis();
                                            responseA = builderD5.a();
                                            i4 = responseA.f29035d;
                                        } else {
                                            Response.Builder builderD6 = exchange.d(false);
                                            m.c(builderD6);
                                            if (z2) {
                                                eventListener.getClass();
                                            }
                                            builderD6.f29038a = request;
                                            builderD6.f29042e = realConnection.f29150e;
                                            builderD6.f29047k = jCurrentTimeMillis;
                                            builderD6.f29048l = System.currentTimeMillis();
                                            responseA = builderD6.a();
                                            i4 = responseA.f29035d;
                                        }
                                        eventListener.getClass();
                                        if (this.f29188a) {
                                            Response.Builder builderQ3 = responseA.Q();
                                            String strK3 = Response.k("Content-Type", responseA);
                                            long jG3 = exchangeCodec.g(responseA);
                                            builderQ3.f29044g = new RealResponseBody(strK3, jG3, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG3)));
                                            responseA2 = builderQ3.a();
                                        } else {
                                            Response.Builder builderQ4 = responseA.Q();
                                            String strK4 = Response.k("Content-Type", responseA);
                                            long jG4 = exchangeCodec.g(responseA);
                                            builderQ4.f29044g = new RealResponseBody(strK4, jG4, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG4)));
                                            responseA2 = builderQ4.a();
                                        }
                                        if ("close".equalsIgnoreCase(responseA2.f29032a.f29017c.a("Connection"))) {
                                            exchangeCodec.e().k();
                                        } else {
                                            exchangeCodec.e().k();
                                        }
                                        if (i4 != 204) {
                                            responseBody = responseA2.C;
                                            if (responseBody != null) {
                                                jQ = responseBody.Q();
                                            } else {
                                                jQ = -1;
                                            }
                                            if (jQ > 0) {
                                                StringBuilder sb4 = new StringBuilder("HTTP ");
                                                sb4.append(i4);
                                                sb4.append(" had non-zero Content-Length: ");
                                                responseBody2 = responseA2.C;
                                                if (responseBody2 != null) {
                                                    objValueOf = Long.valueOf(responseBody2.Q());
                                                } else {
                                                    objValueOf = eventListener2;
                                                }
                                                sb4.append(objValueOf);
                                                throw new ProtocolException(sb4.toString());
                                            }
                                        } else {
                                            responseBody = responseA2.C;
                                            if (responseBody != null) {
                                                jQ = responseBody.Q();
                                            } else {
                                                jQ = -1;
                                            }
                                            if (jQ > 0) {
                                                StringBuilder sb5 = new StringBuilder("HTTP ");
                                                sb5.append(i4);
                                                sb5.append(" had non-zero Content-Length: ");
                                                responseBody2 = responseA2.C;
                                                if (responseBody2 != null) {
                                                    objValueOf = Long.valueOf(responseBody2.Q());
                                                } else {
                                                    objValueOf = eventListener2;
                                                }
                                                sb5.append(objValueOf);
                                                throw new ProtocolException(sb5.toString());
                                            }
                                        }
                                        return responseA2;
                                    }
                                } else {
                                    eventListener = eventListener2;
                                    try {
                                        realCall.g(exchange, true, false, null);
                                        if (realConnection.f29152g == null) {
                                            z10 = false;
                                        }
                                        if (!z10) {
                                            exchangeCodec.e().k();
                                        }
                                    } catch (IOException e15) {
                                        e = e15;
                                        z10 = z8;
                                        obj = builder;
                                        eventListener2 = null;
                                        if (!(e instanceof ConnectionShutdownException)) {
                                            throw e;
                                        }
                                        if (exchange.f29115e) {
                                            throw e;
                                        }
                                        r7 = e;
                                        obj2 = obj;
                                        z2 = z10;
                                        r12 = obj2;
                                        if (obj2 == null) {
                                            builderD = exchange.d(false);
                                            m.c(builderD);
                                            r12 = builderD;
                                            if (z2) {
                                                eventListener.getClass();
                                                z2 = false;
                                                r12 = builderD;
                                            }
                                        }
                                        r12.f29038a = request;
                                        r12.f29042e = realConnection.f29150e;
                                        r12.f29047k = jCurrentTimeMillis;
                                        r12.f29048l = System.currentTimeMillis();
                                        responseA = r12.a();
                                        i4 = responseA.f29035d;
                                        if (i4 != 100) {
                                            Response.Builder builderD7 = exchange.d(false);
                                            m.c(builderD7);
                                            if (z2) {
                                                eventListener.getClass();
                                            }
                                            builderD7.f29038a = request;
                                            builderD7.f29042e = realConnection.f29150e;
                                            builderD7.f29047k = jCurrentTimeMillis;
                                            builderD7.f29048l = System.currentTimeMillis();
                                            responseA = builderD7.a();
                                            i4 = responseA.f29035d;
                                        } else {
                                            Response.Builder builderD8 = exchange.d(false);
                                            m.c(builderD8);
                                            if (z2) {
                                                eventListener.getClass();
                                            }
                                            builderD8.f29038a = request;
                                            builderD8.f29042e = realConnection.f29150e;
                                            builderD8.f29047k = jCurrentTimeMillis;
                                            builderD8.f29048l = System.currentTimeMillis();
                                            responseA = builderD8.a();
                                            i4 = responseA.f29035d;
                                        }
                                        eventListener.getClass();
                                        if (this.f29188a) {
                                            Response.Builder builderQ5 = responseA.Q();
                                            String strK5 = Response.k("Content-Type", responseA);
                                            long jG5 = exchangeCodec.g(responseA);
                                            builderQ5.f29044g = new RealResponseBody(strK5, jG5, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG5)));
                                            responseA2 = builderQ5.a();
                                        } else {
                                            Response.Builder builderQ6 = responseA.Q();
                                            String strK6 = Response.k("Content-Type", responseA);
                                            long jG6 = exchangeCodec.g(responseA);
                                            builderQ6.f29044g = new RealResponseBody(strK6, jG6, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG6)));
                                            responseA2 = builderQ6.a();
                                        }
                                        if ("close".equalsIgnoreCase(responseA2.f29032a.f29017c.a("Connection"))) {
                                            exchangeCodec.e().k();
                                        } else {
                                            exchangeCodec.e().k();
                                        }
                                        if (i4 != 204) {
                                            responseBody = responseA2.C;
                                            if (responseBody != null) {
                                                jQ = responseBody.Q();
                                            } else {
                                                jQ = -1;
                                            }
                                            if (jQ > 0) {
                                                StringBuilder sb6 = new StringBuilder("HTTP ");
                                                sb6.append(i4);
                                                sb6.append(" had non-zero Content-Length: ");
                                                responseBody2 = responseA2.C;
                                                if (responseBody2 != null) {
                                                    objValueOf = Long.valueOf(responseBody2.Q());
                                                } else {
                                                    objValueOf = eventListener2;
                                                }
                                                sb6.append(objValueOf);
                                                throw new ProtocolException(sb6.toString());
                                            }
                                        } else {
                                            responseBody = responseA2.C;
                                            if (responseBody != null) {
                                                jQ = responseBody.Q();
                                            } else {
                                                jQ = -1;
                                            }
                                            if (jQ > 0) {
                                                StringBuilder sb7 = new StringBuilder("HTTP ");
                                                sb7.append(i4);
                                                sb7.append(" had non-zero Content-Length: ");
                                                responseBody2 = responseA2.C;
                                                if (responseBody2 != null) {
                                                    objValueOf = Long.valueOf(responseBody2.Q());
                                                } else {
                                                    objValueOf = eventListener2;
                                                }
                                                sb7.append(objValueOf);
                                                throw new ProtocolException(sb7.toString());
                                            }
                                        }
                                        return responseA2;
                                    }
                                }
                                z10 = z8;
                                obj = builder;
                                eventListener2 = null;
                            } catch (IOException e16) {
                                e = e16;
                                eventListener = eventListener2;
                                eventListener2 = null;
                                obj = null;
                                if (!(e instanceof ConnectionShutdownException)) {
                                    throw e;
                                }
                                if (exchange.f29115e) {
                                    throw e;
                                }
                                r7 = e;
                                obj2 = obj;
                                z2 = z10;
                                r12 = obj2;
                                if (obj2 == null) {
                                    builderD = exchange.d(false);
                                    m.c(builderD);
                                    r12 = builderD;
                                    if (z2) {
                                        eventListener.getClass();
                                        z2 = false;
                                        r12 = builderD;
                                    }
                                }
                                r12.f29038a = request;
                                r12.f29042e = realConnection.f29150e;
                                r12.f29047k = jCurrentTimeMillis;
                                r12.f29048l = System.currentTimeMillis();
                                responseA = r12.a();
                                i4 = responseA.f29035d;
                                if (i4 != 100) {
                                    Response.Builder builderD9 = exchange.d(false);
                                    m.c(builderD9);
                                    if (z2) {
                                        eventListener.getClass();
                                    }
                                    builderD9.f29038a = request;
                                    builderD9.f29042e = realConnection.f29150e;
                                    builderD9.f29047k = jCurrentTimeMillis;
                                    builderD9.f29048l = System.currentTimeMillis();
                                    responseA = builderD9.a();
                                    i4 = responseA.f29035d;
                                } else {
                                    Response.Builder builderD10 = exchange.d(false);
                                    m.c(builderD10);
                                    if (z2) {
                                        eventListener.getClass();
                                    }
                                    builderD10.f29038a = request;
                                    builderD10.f29042e = realConnection.f29150e;
                                    builderD10.f29047k = jCurrentTimeMillis;
                                    builderD10.f29048l = System.currentTimeMillis();
                                    responseA = builderD10.a();
                                    i4 = responseA.f29035d;
                                }
                                eventListener.getClass();
                                if (this.f29188a) {
                                    Response.Builder builderQ7 = responseA.Q();
                                    String strK7 = Response.k("Content-Type", responseA);
                                    long jG7 = exchangeCodec.g(responseA);
                                    builderQ7.f29044g = new RealResponseBody(strK7, jG7, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG7)));
                                    responseA2 = builderQ7.a();
                                } else {
                                    Response.Builder builderQ8 = responseA.Q();
                                    String strK8 = Response.k("Content-Type", responseA);
                                    long jG8 = exchangeCodec.g(responseA);
                                    builderQ8.f29044g = new RealResponseBody(strK8, jG8, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG8)));
                                    responseA2 = builderQ8.a();
                                }
                                if ("close".equalsIgnoreCase(responseA2.f29032a.f29017c.a("Connection"))) {
                                    exchangeCodec.e().k();
                                } else {
                                    exchangeCodec.e().k();
                                }
                                if (i4 != 204) {
                                    responseBody = responseA2.C;
                                    if (responseBody != null) {
                                        jQ = responseBody.Q();
                                    } else {
                                        jQ = -1;
                                    }
                                    if (jQ > 0) {
                                        StringBuilder sb8 = new StringBuilder("HTTP ");
                                        sb8.append(i4);
                                        sb8.append(" had non-zero Content-Length: ");
                                        responseBody2 = responseA2.C;
                                        if (responseBody2 != null) {
                                            objValueOf = Long.valueOf(responseBody2.Q());
                                        } else {
                                            objValueOf = eventListener2;
                                        }
                                        sb8.append(objValueOf);
                                        throw new ProtocolException(sb8.toString());
                                    }
                                } else {
                                    responseBody = responseA2.C;
                                    if (responseBody != null) {
                                        jQ = responseBody.Q();
                                    } else {
                                        jQ = -1;
                                    }
                                    if (jQ > 0) {
                                        StringBuilder sb9 = new StringBuilder("HTTP ");
                                        sb9.append(i4);
                                        sb9.append(" had non-zero Content-Length: ");
                                        responseBody2 = responseA2.C;
                                        if (responseBody2 != null) {
                                            objValueOf = Long.valueOf(responseBody2.Q());
                                        } else {
                                            objValueOf = eventListener2;
                                        }
                                        sb9.append(objValueOf);
                                        throw new ProtocolException(sb9.toString());
                                    }
                                }
                                return responseA2;
                            }
                        } catch (IOException e17) {
                            e = e17;
                        }
                    }
                    try {
                        exchangeCodec.a();
                        r7 = eventListener2;
                        obj2 = obj;
                        z2 = z10;
                        r12 = obj2;
                        if (obj2 == null) {
                            builderD = exchange.d(false);
                            m.c(builderD);
                            r12 = builderD;
                            if (z2) {
                                eventListener.getClass();
                                z2 = false;
                                r12 = builderD;
                            }
                        }
                        r12.f29038a = request;
                        r12.f29042e = realConnection.f29150e;
                        r12.f29047k = jCurrentTimeMillis;
                        r12.f29048l = System.currentTimeMillis();
                        responseA = r12.a();
                        i4 = responseA.f29035d;
                        if (i4 != 100 || (102 <= i4 && i4 < 200)) {
                            Response.Builder builderD11 = exchange.d(false);
                            m.c(builderD11);
                            if (z2) {
                                eventListener.getClass();
                            }
                            builderD11.f29038a = request;
                            builderD11.f29042e = realConnection.f29150e;
                            builderD11.f29047k = jCurrentTimeMillis;
                            builderD11.f29048l = System.currentTimeMillis();
                            responseA = builderD11.a();
                            i4 = responseA.f29035d;
                        }
                        eventListener.getClass();
                        try {
                            if (this.f29188a || i4 != 101) {
                                Response.Builder builderQ9 = responseA.Q();
                                String strK9 = Response.k("Content-Type", responseA);
                                long jG9 = exchangeCodec.g(responseA);
                                builderQ9.f29044g = new RealResponseBody(strK9, jG9, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG9)));
                                responseA2 = builderQ9.a();
                            } else {
                                Response.Builder builderQ10 = responseA.Q();
                                builderQ10.f29044g = Util.f29069c;
                                responseA2 = builderQ10.a();
                            }
                            if ("close".equalsIgnoreCase(responseA2.f29032a.f29017c.a("Connection")) || "close".equalsIgnoreCase(Response.k("Connection", responseA2))) {
                                exchangeCodec.e().k();
                            }
                            if (i4 != 204 || i4 == 205) {
                                responseBody = responseA2.C;
                                if (responseBody != null) {
                                    jQ = responseBody.Q();
                                } else {
                                    jQ = -1;
                                }
                                if (jQ > 0) {
                                    StringBuilder sb10 = new StringBuilder("HTTP ");
                                    sb10.append(i4);
                                    sb10.append(" had non-zero Content-Length: ");
                                    responseBody2 = responseA2.C;
                                    if (responseBody2 != null) {
                                        objValueOf = Long.valueOf(responseBody2.Q());
                                    } else {
                                        objValueOf = eventListener2;
                                    }
                                    sb10.append(objValueOf);
                                    throw new ProtocolException(sb10.toString());
                                }
                            }
                            return responseA2;
                        } catch (IOException e18) {
                            e = e18;
                            if (r7 != 0) {
                                throw e;
                            }
                            a5.f(r7, e);
                            throw r7;
                        }
                    } catch (IOException e19) {
                        try {
                            exchange.e(e19);
                            throw e19;
                        } catch (IOException e20) {
                            e = e20;
                            if (!(e instanceof ConnectionShutdownException)) {
                                throw e;
                            }
                            if (exchange.f29115e) {
                                throw e;
                            }
                            r7 = e;
                            obj2 = obj;
                            z2 = z10;
                            r12 = obj2;
                            if (obj2 == null) {
                                builderD = exchange.d(false);
                                m.c(builderD);
                                r12 = builderD;
                                if (z2) {
                                    eventListener.getClass();
                                    z2 = false;
                                    r12 = builderD;
                                }
                            }
                            r12.f29038a = request;
                            r12.f29042e = realConnection.f29150e;
                            r12.f29047k = jCurrentTimeMillis;
                            r12.f29048l = System.currentTimeMillis();
                            responseA = r12.a();
                            i4 = responseA.f29035d;
                            if (i4 != 100) {
                                Response.Builder builderD12 = exchange.d(false);
                                m.c(builderD12);
                                if (z2) {
                                    eventListener.getClass();
                                }
                                builderD12.f29038a = request;
                                builderD12.f29042e = realConnection.f29150e;
                                builderD12.f29047k = jCurrentTimeMillis;
                                builderD12.f29048l = System.currentTimeMillis();
                                responseA = builderD12.a();
                                i4 = responseA.f29035d;
                            } else {
                                Response.Builder builderD13 = exchange.d(false);
                                m.c(builderD13);
                                if (z2) {
                                    eventListener.getClass();
                                }
                                builderD13.f29038a = request;
                                builderD13.f29042e = realConnection.f29150e;
                                builderD13.f29047k = jCurrentTimeMillis;
                                builderD13.f29048l = System.currentTimeMillis();
                                responseA = builderD13.a();
                                i4 = responseA.f29035d;
                            }
                            eventListener.getClass();
                            if (this.f29188a) {
                                Response.Builder builderQ11 = responseA.Q();
                                String strK10 = Response.k("Content-Type", responseA);
                                long jG10 = exchangeCodec.g(responseA);
                                builderQ11.f29044g = new RealResponseBody(strK10, jG10, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG10)));
                                responseA2 = builderQ11.a();
                            } else {
                                Response.Builder builderQ12 = responseA.Q();
                                String strK11 = Response.k("Content-Type", responseA);
                                long jG11 = exchangeCodec.g(responseA);
                                builderQ12.f29044g = new RealResponseBody(strK11, jG11, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG11)));
                                responseA2 = builderQ12.a();
                            }
                            if ("close".equalsIgnoreCase(responseA2.f29032a.f29017c.a("Connection"))) {
                                exchangeCodec.e().k();
                            } else {
                                exchangeCodec.e().k();
                            }
                            if (i4 != 204) {
                                responseBody = responseA2.C;
                                if (responseBody != null) {
                                    jQ = responseBody.Q();
                                } else {
                                    jQ = -1;
                                }
                                if (jQ > 0) {
                                    StringBuilder sb11 = new StringBuilder("HTTP ");
                                    sb11.append(i4);
                                    sb11.append(" had non-zero Content-Length: ");
                                    responseBody2 = responseA2.C;
                                    if (responseBody2 != null) {
                                        objValueOf = Long.valueOf(responseBody2.Q());
                                    } else {
                                        objValueOf = eventListener2;
                                    }
                                    sb11.append(objValueOf);
                                    throw new ProtocolException(sb11.toString());
                                }
                            } else {
                                responseBody = responseA2.C;
                                if (responseBody != null) {
                                    jQ = responseBody.Q();
                                } else {
                                    jQ = -1;
                                }
                                if (jQ > 0) {
                                    StringBuilder sb12 = new StringBuilder("HTTP ");
                                    sb12.append(i4);
                                    sb12.append(" had non-zero Content-Length: ");
                                    responseBody2 = responseA2.C;
                                    if (responseBody2 != null) {
                                        objValueOf = Long.valueOf(responseBody2.Q());
                                    } else {
                                        objValueOf = eventListener2;
                                    }
                                    sb12.append(objValueOf);
                                    throw new ProtocolException(sb12.toString());
                                }
                            }
                            return responseA2;
                        }
                    }
                } catch (IOException e21) {
                    e = e21;
                    eventListener = eventListener2;
                    eventListener2 = null;
                    obj = eventListener2;
                    if (!(e instanceof ConnectionShutdownException)) {
                        throw e;
                    }
                    if (exchange.f29115e) {
                        throw e;
                    }
                    r7 = e;
                    obj2 = obj;
                    z2 = z10;
                    r12 = obj2;
                    if (obj2 == null) {
                        builderD = exchange.d(false);
                        m.c(builderD);
                        r12 = builderD;
                        if (z2) {
                            eventListener.getClass();
                            z2 = false;
                            r12 = builderD;
                        }
                    }
                    r12.f29038a = request;
                    r12.f29042e = realConnection.f29150e;
                    r12.f29047k = jCurrentTimeMillis;
                    r12.f29048l = System.currentTimeMillis();
                    responseA = r12.a();
                    i4 = responseA.f29035d;
                    if (i4 != 100) {
                        Response.Builder builderD14 = exchange.d(false);
                        m.c(builderD14);
                        if (z2) {
                            eventListener.getClass();
                        }
                        builderD14.f29038a = request;
                        builderD14.f29042e = realConnection.f29150e;
                        builderD14.f29047k = jCurrentTimeMillis;
                        builderD14.f29048l = System.currentTimeMillis();
                        responseA = builderD14.a();
                        i4 = responseA.f29035d;
                    } else {
                        Response.Builder builderD15 = exchange.d(false);
                        m.c(builderD15);
                        if (z2) {
                            eventListener.getClass();
                        }
                        builderD15.f29038a = request;
                        builderD15.f29042e = realConnection.f29150e;
                        builderD15.f29047k = jCurrentTimeMillis;
                        builderD15.f29048l = System.currentTimeMillis();
                        responseA = builderD15.a();
                        i4 = responseA.f29035d;
                    }
                    eventListener.getClass();
                    if (this.f29188a) {
                        Response.Builder builderQ13 = responseA.Q();
                        String strK12 = Response.k("Content-Type", responseA);
                        long jG12 = exchangeCodec.g(responseA);
                        builderQ13.f29044g = new RealResponseBody(strK12, jG12, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG12)));
                        responseA2 = builderQ13.a();
                    } else {
                        Response.Builder builderQ14 = responseA.Q();
                        String strK13 = Response.k("Content-Type", responseA);
                        long jG13 = exchangeCodec.g(responseA);
                        builderQ14.f29044g = new RealResponseBody(strK13, jG13, b.c(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(responseA), jG13)));
                        responseA2 = builderQ14.a();
                    }
                    if ("close".equalsIgnoreCase(responseA2.f29032a.f29017c.a("Connection"))) {
                        exchangeCodec.e().k();
                    } else {
                        exchangeCodec.e().k();
                    }
                    if (i4 != 204) {
                        responseBody = responseA2.C;
                        if (responseBody != null) {
                            jQ = responseBody.Q();
                        } else {
                            jQ = -1;
                        }
                        if (jQ > 0) {
                            StringBuilder sb13 = new StringBuilder("HTTP ");
                            sb13.append(i4);
                            sb13.append(" had non-zero Content-Length: ");
                            responseBody2 = responseA2.C;
                            if (responseBody2 != null) {
                                objValueOf = Long.valueOf(responseBody2.Q());
                            } else {
                                objValueOf = eventListener2;
                            }
                            sb13.append(objValueOf);
                            throw new ProtocolException(sb13.toString());
                        }
                    } else {
                        responseBody = responseA2.C;
                        if (responseBody != null) {
                            jQ = responseBody.Q();
                        } else {
                            jQ = -1;
                        }
                        if (jQ > 0) {
                            StringBuilder sb14 = new StringBuilder("HTTP ");
                            sb14.append(i4);
                            sb14.append(" had non-zero Content-Length: ");
                            responseBody2 = responseA2.C;
                            if (responseBody2 != null) {
                                objValueOf = Long.valueOf(responseBody2.Q());
                            } else {
                                objValueOf = eventListener2;
                            }
                            sb14.append(objValueOf);
                            throw new ProtocolException(sb14.toString());
                        }
                    }
                    return responseA2;
                }
            } catch (IOException e22) {
                eventListener2.getClass();
                exchange.e(e22);
                throw e22;
            }
        } catch (IOException e23) {
            e = e23;
        }
    }
}
