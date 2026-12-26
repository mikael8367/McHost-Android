package com.unity3d.services.core.reflection;

import android.os.Bundle;
import com.unity3d.ads.core.log.Logger;
import java.lang.reflect.Method;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CommunicatorSubscriberProxy extends GenericListenerProxy {
    public static final Companion Companion = new Companion(null);
    private static final String GET_COMMUNICATOR_ID = "getCommunicatorId";
    private static final String MESSAGE_CLASS = "com.applovin.communicator.AppLovinCommunicatorMessage";
    private static final String ON_MESSAGE_RECEIVED = "onMessageReceived";
    private static final String SUBSCRIBER_CLASS = "com.applovin.communicator.AppLovinCommunicatorSubscriber";
    private final String communicatorId;
    private final Logger logger;
    private final CommunicatorMessageListener messageListener;
    private final String topic;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface CommunicatorMessageListener {
        void onMessageReceived(Bundle bundle);
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    public CommunicatorSubscriberProxy(String communicatorId, String topic, CommunicatorMessageListener messageListener, Logger logger) {
        m.f(communicatorId, "communicatorId");
        m.f(topic, "topic");
        m.f(messageListener, "messageListener");
        m.f(logger, "logger");
        this.communicatorId = communicatorId;
        this.topic = topic;
        this.messageListener = messageListener;
        this.logger = logger;
    }

    private final void handleMessage(Object obj) {
        try {
            Class<?> cls = Class.forName(MESSAGE_CLASS);
            Object objInvoke = cls.getMethod("getTopic", null).invoke(obj, null);
            if (m.a(this.topic, objInvoke instanceof String ? (String) objInvoke : null)) {
                Object objInvoke2 = cls.getMethod("getMessageData", null).invoke(obj, null);
                if (objInvoke2 instanceof Bundle) {
                    this.messageListener.onMessageReceived((Bundle) objInvoke2);
                }
            }
        } catch (Exception e10) {
            this.logger.trace("Failed to handle proxy communicator message", e10);
        }
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy
    public Class<?> getProxyClass() {
        return Class.forName(SUBSCRIBER_CLASS);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.unity3d.services.core.reflection.GenericListenerProxy, java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method m8, Object[] objArr) {
        m.f(proxy, "proxy");
        m.f(m8, "m");
        String name = m8.getName();
        if (name != null) {
            boolean z2 = false;
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals("toString")) {
                        return c.m(new StringBuilder("CommunicatorSubscriber("), this.communicatorId, ')');
                    }
                    break;
                case -1437096151:
                    if (name.equals(ON_MESSAGE_RECEIVED) && objArr != null && objArr.length != 0) {
                        handleMessage(objArr[0]);
                    }
                    return null;
                case -1295482945:
                    if (name.equals("equals")) {
                        if (objArr != null && objArr.length == 1 && proxy == objArr[0]) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    }
                    break;
                case 147696667:
                    if (name.equals("hashCode")) {
                        return Integer.valueOf(System.identityHashCode(proxy));
                    }
                    break;
                case 1974057286:
                    if (name.equals(GET_COMMUNICATOR_ID)) {
                        return this.communicatorId;
                    }
                    break;
            }
        }
        return null;
    }
}
