package com.unity3d.services.core.webview.bridge;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface IEventSender {
    boolean canSend();

    boolean sendEvent(Enum<?> r7, Enum<?> r10, Object... objArr);
}
