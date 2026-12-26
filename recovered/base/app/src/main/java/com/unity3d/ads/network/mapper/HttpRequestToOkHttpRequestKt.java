package com.unity3d.ads.network.mapper;

import bb.m;
import com.unity3d.ads.network.model.HttpBody;
import com.unity3d.ads.network.model.HttpRequest;
import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import sg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpRequestToOkHttpRequestKt {
    private static final RequestBody generateOkHttpBody(HttpBody httpBody) {
        if (httpBody instanceof HttpBody.StringBody) {
            MediaType.f28972c.getClass();
            return RequestBody.c(((HttpBody.StringBody) httpBody).getContent(), MediaType.Companion.b("text/plain;charset=utf-8"));
        }
        if (!(httpBody instanceof HttpBody.ByteArrayBody)) {
            if (httpBody instanceof HttpBody.EmptyBody) {
                return null;
            }
            throw new m(false);
        }
        MediaType.f28972c.getClass();
        MediaType mediaTypeB = MediaType.Companion.b("text/plain;charset=utf-8");
        byte[] content = ((HttpBody.ByteArrayBody) httpBody).getContent();
        RequestBody.f29026a.getClass();
        kotlin.jvm.internal.m.f(content, "content");
        return RequestBody.Companion.a(content.length, mediaTypeB, content);
    }

    private static final Headers generateOkHttpHeaders(HttpRequest httpRequest) {
        Headers.Builder builder = new Headers.Builder();
        for (Map.Entry<String, List<String>> entry : httpRequest.getHeaders().entrySet()) {
            builder.a(entry.getKey(), wf.m.s0(entry.getValue(), ",", null, null, null, 62));
        }
        return builder.d();
    }

    public static final Request toOkHttpRequest(HttpRequest httpRequest) {
        kotlin.jvm.internal.m.f(httpRequest, "<this>");
        Request.Builder builder = new Request.Builder();
        builder.g(k.C0(k.W0(httpRequest.getBaseURL(), '/') + '/' + k.W0(httpRequest.getPath(), '/'), "/"));
        builder.e(httpRequest.getMethod().toString(), generateOkHttpBody(httpRequest.getBody()));
        Headers headers = generateOkHttpHeaders(httpRequest);
        kotlin.jvm.internal.m.f(headers, "headers");
        builder.f29023c = headers.e();
        return builder.a();
    }
}
