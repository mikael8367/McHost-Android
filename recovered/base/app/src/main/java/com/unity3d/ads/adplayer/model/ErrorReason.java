package com.unity3d.ads.adplayer.model;

import cf.j3;
import dg.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum ErrorReason {
    REASON_UNKNOWN(0),
    REASON_WEB_BLANK(1),
    REASON_WEB_ERROR_UNKNOWN(2),
    REASON_WEB_ERROR_HOST_LOOKUP(3),
    REASON_WEB_ERROR_UNSUPPORTED_AUTH_SCHEME(4),
    REASON_WEB_ERROR_AUTHENTICATION(5),
    REASON_WEB_ERROR_PROXY_AUTHENTICATION(6),
    REASON_WEB_ERROR_CONNECT(7),
    REASON_WEB_ERROR_IO(8),
    REASON_WEB_ERROR_TIMEOUT(9),
    REASON_WEB_ERROR_REDIRECT_LOOP(10),
    REASON_WEB_ERROR_UNSUPPORTED_SCHEME(11),
    REASON_WEB_ERROR_FAILED_SSL_HANDSHAKE(12),
    REASON_WEB_ERROR_BAD_URL(13),
    REASON_WEB_ERROR_FILE(14),
    REASON_WEB_ERROR_FILE_NOT_FOUND(15),
    REASON_WEB_ERROR_TOO_MANY_REQUESTS(16),
    REASON_WEB_ERROR_UNSAFE_RESOURCE(17),
    REASON_WEB_ERROR_RECEIVED_HTTP(18),
    REASON_WEBVIEW_RENDER_PROCESS_GONE(19);

    private static final /* synthetic */ a $ENTRIES = j3.h(values());
    private final int code;

    ErrorReason(int i4) {
        this.code = i4;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
