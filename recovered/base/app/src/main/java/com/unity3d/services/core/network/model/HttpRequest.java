package com.unity3d.services.core.network.model;

import com.google.android.recaptcha.internal.a;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.core.data.model.OperationType;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import l.c;
import s.f0;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpRequest {
    public static final Companion Companion = new Companion(null);
    public static final String DEFAULT_SCHEME = "https";
    public static final int DEFAULT_TIMEOUT = 30000;
    private final String baseURL;
    private final Object body;
    private final BodyType bodyType;
    private final int callTimeout;
    private final int connectTimeout;
    private final String contentType;
    private final File downloadDestination;
    private final Map<String, List<String>> headers;
    private final boolean isProtobuf;
    private final RequestType method;
    private final OperationType operationType;
    private final Map<String, String> parameters;
    private final String path;
    private final Integer port;
    private final int priority;
    private final int readTimeout;
    private final String scheme;
    private final int writeTimeout;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL) {
        this(baseURL, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262142, null);
        m.f(baseURL, "baseURL");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpRequest copy$default(HttpRequest httpRequest, String str, String str2, RequestType requestType, Object obj, Map map, Map map2, BodyType bodyType, String str3, String str4, Integer num, int i4, int i10, int i11, int i12, boolean z2, OperationType operationType, File file, int i13, int i14, Object obj2) {
        int i15;
        File file2;
        String str5 = (i14 & 1) != 0 ? httpRequest.baseURL : str;
        String str6 = (i14 & 2) != 0 ? httpRequest.path : str2;
        RequestType requestType2 = (i14 & 4) != 0 ? httpRequest.method : requestType;
        Object obj3 = (i14 & 8) != 0 ? httpRequest.body : obj;
        Map map3 = (i14 & 16) != 0 ? httpRequest.headers : map;
        Map map4 = (i14 & 32) != 0 ? httpRequest.parameters : map2;
        BodyType bodyType2 = (i14 & 64) != 0 ? httpRequest.bodyType : bodyType;
        String str7 = (i14 & 128) != 0 ? httpRequest.contentType : str3;
        String str8 = (i14 & 256) != 0 ? httpRequest.scheme : str4;
        Integer num2 = (i14 & 512) != 0 ? httpRequest.port : num;
        int i16 = (i14 & 1024) != 0 ? httpRequest.connectTimeout : i4;
        int i17 = (i14 & 2048) != 0 ? httpRequest.readTimeout : i10;
        int i18 = (i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? httpRequest.writeTimeout : i11;
        int i19 = (i14 & 8192) != 0 ? httpRequest.callTimeout : i12;
        String str9 = str5;
        boolean z8 = (i14 & 16384) != 0 ? httpRequest.isProtobuf : z2;
        OperationType operationType2 = (i14 & 32768) != 0 ? httpRequest.operationType : operationType;
        File file3 = (i14 & 65536) != 0 ? httpRequest.downloadDestination : file;
        if ((i14 & 131072) != 0) {
            file2 = file3;
            i15 = httpRequest.priority;
        } else {
            i15 = i13;
            file2 = file3;
        }
        return httpRequest.copy(str9, str6, requestType2, obj3, map3, map4, bodyType2, str7, str8, num2, i16, i17, i18, i19, z8, operationType2, file2, i15);
    }

    public final String component1() {
        return this.baseURL;
    }

    public final Integer component10() {
        return this.port;
    }

    public final int component11() {
        return this.connectTimeout;
    }

    public final int component12() {
        return this.readTimeout;
    }

    public final int component13() {
        return this.writeTimeout;
    }

    public final int component14() {
        return this.callTimeout;
    }

    public final boolean component15() {
        return this.isProtobuf;
    }

    public final OperationType component16() {
        return this.operationType;
    }

    public final File component17() {
        return this.downloadDestination;
    }

    public final int component18() {
        return this.priority;
    }

    public final String component2() {
        return this.path;
    }

    public final RequestType component3() {
        return this.method;
    }

    public final Object component4() {
        return this.body;
    }

    public final Map<String, List<String>> component5() {
        return this.headers;
    }

    public final Map<String, String> component6() {
        return this.parameters;
    }

    public final BodyType component7() {
        return this.bodyType;
    }

    public final String component8() {
        return this.contentType;
    }

    public final String component9() {
        return this.scheme;
    }

    public final HttpRequest copy(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme, Integer num, int i4, int i10, int i11, int i12, boolean z2, OperationType operationType, File file, int i13) {
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
        m.f(operationType, "operationType");
        return new HttpRequest(baseURL, path, method, obj, headers, parameters, bodyType, str, scheme, num, i4, i10, i11, i12, z2, operationType, file, i13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpRequest)) {
            return false;
        }
        HttpRequest httpRequest = (HttpRequest) obj;
        return m.a(this.baseURL, httpRequest.baseURL) && m.a(this.path, httpRequest.path) && this.method == httpRequest.method && m.a(this.body, httpRequest.body) && m.a(this.headers, httpRequest.headers) && m.a(this.parameters, httpRequest.parameters) && this.bodyType == httpRequest.bodyType && m.a(this.contentType, httpRequest.contentType) && m.a(this.scheme, httpRequest.scheme) && m.a(this.port, httpRequest.port) && this.connectTimeout == httpRequest.connectTimeout && this.readTimeout == httpRequest.readTimeout && this.writeTimeout == httpRequest.writeTimeout && this.callTimeout == httpRequest.callTimeout && this.isProtobuf == httpRequest.isProtobuf && this.operationType == httpRequest.operationType && m.a(this.downloadDestination, httpRequest.downloadDestination) && this.priority == httpRequest.priority;
    }

    public final String getBaseURL() {
        return this.baseURL;
    }

    public final Object getBody() {
        return this.body;
    }

    public final BodyType getBodyType() {
        return this.bodyType;
    }

    public final int getCallTimeout() {
        return this.callTimeout;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final File getDownloadDestination() {
        return this.downloadDestination;
    }

    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public final RequestType getMethod() {
        return this.method;
    }

    public final OperationType getOperationType() {
        return this.operationType;
    }

    public final Map<String, String> getParameters() {
        return this.parameters;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getPort() {
        return this.port;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public int hashCode() {
        int iHashCode = (this.method.hashCode() + a.d(this.baseURL.hashCode() * 31, 31, this.path)) * 31;
        Object obj = this.body;
        int iHashCode2 = (this.bodyType.hashCode() + c.c(c.c((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31, 31, this.headers), 31, this.parameters)) * 31;
        String str = this.contentType;
        int iD = a.d((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.scheme);
        Integer num = this.port;
        int iHashCode3 = (this.operationType.hashCode() + f0.f(a.u(this.callTimeout, a.u(this.writeTimeout, a.u(this.readTimeout, a.u(this.connectTimeout, (iD + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31), 31), 31, this.isProtobuf)) * 31;
        File file = this.downloadDestination;
        return Integer.hashCode(this.priority) + ((iHashCode3 + (file != null ? file.hashCode() : 0)) * 31);
    }

    public final boolean isProtobuf() {
        return this.isProtobuf;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HttpRequest(baseURL=");
        sb2.append(this.baseURL);
        sb2.append(", path=");
        sb2.append(this.path);
        sb2.append(", method=");
        sb2.append(this.method);
        sb2.append(", body=");
        sb2.append(this.body);
        sb2.append(", headers=");
        sb2.append(this.headers);
        sb2.append(", parameters=");
        sb2.append(this.parameters);
        sb2.append(", bodyType=");
        sb2.append(this.bodyType);
        sb2.append(", contentType=");
        sb2.append(this.contentType);
        sb2.append(", scheme=");
        sb2.append(this.scheme);
        sb2.append(", port=");
        sb2.append(this.port);
        sb2.append(", connectTimeout=");
        sb2.append(this.connectTimeout);
        sb2.append(", readTimeout=");
        sb2.append(this.readTimeout);
        sb2.append(", writeTimeout=");
        sb2.append(this.writeTimeout);
        sb2.append(", callTimeout=");
        sb2.append(this.callTimeout);
        sb2.append(", isProtobuf=");
        sb2.append(this.isProtobuf);
        sb2.append(", operationType=");
        sb2.append(this.operationType);
        sb2.append(", downloadDestination=");
        sb2.append(this.downloadDestination);
        sb2.append(", priority=");
        return a.n(sb2, this.priority, ')');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path) {
        this(baseURL, path, null, null, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262140, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method) {
        this(baseURL, path, method, null, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262136, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj) {
        this(baseURL, path, method, obj, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262128, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers) {
        this(baseURL, path, method, obj, headers, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262112, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters) {
        this(baseURL, path, method, obj, headers, parameters, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262080, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262016, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, str, null, null, 0, 0, 0, 0, false, null, null, 0, 261888, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, str, scheme, null, 0, 0, 0, 0, false, null, null, 0, 261632, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme, Integer num) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, str, scheme, num, 0, 0, 0, 0, false, null, null, 0, 261120, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme, Integer num, int i4) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, str, scheme, num, i4, 0, 0, 0, false, null, null, 0, 260096, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme, Integer num, int i4, int i10) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, str, scheme, num, i4, i10, 0, 0, false, null, null, 0, 258048, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme, Integer num, int i4, int i10, int i11) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, str, scheme, num, i4, i10, i11, 0, false, null, null, 0, 253952, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme, Integer num, int i4, int i10, int i11, int i12) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, str, scheme, num, i4, i10, i11, i12, false, null, null, 0, 245760, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme, Integer num, int i4, int i10, int i11, int i12, boolean z2) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, str, scheme, num, i4, i10, i11, i12, z2, null, null, 0, 229376, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme, Integer num, int i4, int i10, int i11, int i12, boolean z2, OperationType operationType) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, str, scheme, num, i4, i10, i11, i12, z2, operationType, null, 0, 196608, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
        m.f(operationType, "operationType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme, Integer num, int i4, int i10, int i11, int i12, boolean z2, OperationType operationType, File file) {
        this(baseURL, path, method, obj, headers, parameters, bodyType, str, scheme, num, i4, i10, i11, i12, z2, operationType, file, 0, 131072, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
        m.f(operationType, "operationType");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HttpRequest(String baseURL, String path, RequestType method, Object obj, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String str, String scheme, Integer num, int i4, int i10, int i11, int i12, boolean z2, OperationType operationType, File file, int i13) {
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(bodyType, "bodyType");
        m.f(scheme, "scheme");
        m.f(operationType, "operationType");
        this.baseURL = baseURL;
        this.path = path;
        this.method = method;
        this.body = obj;
        this.headers = headers;
        this.parameters = parameters;
        this.bodyType = bodyType;
        this.contentType = str;
        this.scheme = scheme;
        this.port = num;
        this.connectTimeout = i4;
        this.readTimeout = i10;
        this.writeTimeout = i11;
        this.callTimeout = i12;
        this.isProtobuf = z2;
        this.operationType = operationType;
        this.downloadDestination = file;
        this.priority = i13;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HttpRequest(String str, String str2, RequestType requestType, Object obj, Map map, Map map2, BodyType bodyType, String str3, String str4, Integer num, int i4, int i10, int i11, int i12, boolean z2, OperationType operationType, File file, int i13, int i14, g gVar) {
        String str5 = (i14 & 2) != 0 ? "" : str2;
        RequestType requestType2 = (i14 & 4) != 0 ? RequestType.GET : requestType;
        Object obj2 = (i14 & 8) != 0 ? null : obj;
        int i15 = i14 & 16;
        Map map3 = u.f35061a;
        this(str, str5, requestType2, obj2, i15 != 0 ? map3 : map, (i14 & 32) == 0 ? map2 : map3, (i14 & 64) != 0 ? BodyType.UNKNOWN : bodyType, (i14 & 128) != 0 ? null : str3, (i14 & 256) != 0 ? DEFAULT_SCHEME : str4, (i14 & 512) != 0 ? null : num, (i14 & 1024) != 0 ? 30000 : i4, (i14 & 2048) != 0 ? 30000 : i10, (i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? 30000 : i11, (i14 & 8192) == 0 ? i12 : 30000, (i14 & 16384) != 0 ? false : z2, (i14 & 32768) != 0 ? OperationType.UNKNOWN : operationType, (i14 & 65536) == 0 ? file : null, (i14 & 131072) != 0 ? 0 : i13);
    }
}
