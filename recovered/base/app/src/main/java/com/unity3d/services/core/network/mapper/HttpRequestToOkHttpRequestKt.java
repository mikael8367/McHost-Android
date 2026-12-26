package com.unity3d.services.core.network.mapper;

import com.unity3d.services.core.network.model.HttpRequest;
import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import sg.k;
import wf.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpRequestToOkHttpRequestKt {
    private static final String PROTOBUF_MEDIA_TYPE = "application/x-protobuf";

    private static final RequestBody generateOkHttpBody(Object obj) {
        if (obj instanceof byte[]) {
            MediaType.f28972c.getClass();
            MediaType mediaTypeB = MediaType.Companion.b("text/plain;charset=utf-8");
            byte[] bArr = (byte[]) obj;
            RequestBody.f29026a.getClass();
            return RequestBody.Companion.a(bArr.length, mediaTypeB, bArr);
        }
        if (!(obj instanceof String)) {
            MediaType.f28972c.getClass();
            return RequestBody.c("", MediaType.Companion.b("text/plain;charset=utf-8"));
        }
        MediaType.f28972c.getClass();
        return RequestBody.c((String) obj, MediaType.Companion.b("text/plain;charset=utf-8"));
    }

    private static final Headers generateOkHttpHeaders(HttpRequest httpRequest) {
        Headers.Builder builder = new Headers.Builder();
        for (Map.Entry<String, List<String>> entry : httpRequest.getHeaders().entrySet()) {
            builder.a(entry.getKey(), m.s0(entry.getValue(), ",", null, null, null, 62));
        }
        return builder.d();
    }

    private static final RequestBody generateOkHttpProtobufBody(Object obj, String str) {
        if (obj instanceof byte[]) {
            MediaType.f28972c.getClass();
            MediaType mediaTypeB = MediaType.Companion.b(str);
            byte[] bArr = (byte[]) obj;
            RequestBody.f29026a.getClass();
            return RequestBody.Companion.a(bArr.length, mediaTypeB, bArr);
        }
        if (!(obj instanceof String)) {
            MediaType.f28972c.getClass();
            return RequestBody.c("", MediaType.Companion.b(str));
        }
        MediaType.f28972c.getClass();
        return RequestBody.c((String) obj, MediaType.Companion.b(str));
    }

    public static /* synthetic */ RequestBody generateOkHttpProtobufBody$default(Object obj, String str, int i4, Object obj2) {
        if ((i4 & 2) != 0) {
            str = "application/x-protobuf";
        }
        return generateOkHttpProtobufBody(obj, str);
    }

    public static final Request toOkHttpProtoRequest(HttpRequest httpRequest) {
        RequestBody requestBodyGenerateOkHttpProtobufBody;
        kotlin.jvm.internal.m.f(httpRequest, "<this>");
        Request.Builder builder = new Request.Builder();
        builder.g(k.C0(k.W0(httpRequest.getBaseURL(), '/') + '/' + k.W0(httpRequest.getPath(), '/'), "/"));
        String string = httpRequest.getMethod().toString();
        Object body = httpRequest.getBody();
        if (body != null) {
            String contentType = httpRequest.getContentType();
            if (contentType == null) {
                contentType = "application/x-protobuf";
            }
            requestBodyGenerateOkHttpProtobufBody = generateOkHttpProtobufBody(body, contentType);
        } else {
            requestBodyGenerateOkHttpProtobufBody = null;
        }
        builder.e(string, requestBodyGenerateOkHttpProtobufBody);
        Headers headers = generateOkHttpHeaders(httpRequest);
        kotlin.jvm.internal.m.f(headers, "headers");
        builder.f29023c = headers.e();
        return builder.a();
    }

    public static final Request toOkHttpRequest(HttpRequest httpRequest) {
        kotlin.jvm.internal.m.f(httpRequest, "<this>");
        Request.Builder builder = new Request.Builder();
        builder.g(k.C0(k.W0(httpRequest.getBaseURL(), '/') + '/' + k.W0(httpRequest.getPath(), '/'), "/"));
        String string = httpRequest.getMethod().toString();
        Object body = httpRequest.getBody();
        builder.e(string, body != null ? generateOkHttpBody(body) : null);
        Headers headers = generateOkHttpHeaders(httpRequest);
        kotlin.jvm.internal.m.f(headers, "headers");
        builder.f29023c = headers.e();
        return builder.a();
    }
}
