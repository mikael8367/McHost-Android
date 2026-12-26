package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.reflection.CommunicatorSubscriberProxy;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MaxAdRevenueCommunicatorProxyFactory {
    private final Logger logger;

    public MaxAdRevenueCommunicatorProxyFactory(Logger logger) {
        m.f(logger, "logger");
        this.logger = logger;
    }

    public final CommunicatorSubscriberProxy create(String communicatorId, String topic, CommunicatorSubscriberProxy.CommunicatorMessageListener messageListener) {
        m.f(communicatorId, "communicatorId");
        m.f(topic, "topic");
        m.f(messageListener, "messageListener");
        return new CommunicatorSubscriberProxy(communicatorId, topic, messageListener, this.logger);
    }
}
