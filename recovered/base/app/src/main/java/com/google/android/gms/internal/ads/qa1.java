package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qa1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Logger f11970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f11971d;

    public qa1(Class cls, int i4) {
        this.f11968a = i4;
        switch (i4) {
            case 1:
                this.f11971d = new com.google.android.gms.internal.play_billing.r();
                this.f11969b = cls.getName();
                break;
            default:
                this.f11971d = new n51();
                this.f11969b = cls.getName();
                break;
        }
    }

    public final Logger a() {
        Logger logger;
        Logger logger2;
        switch (this.f11968a) {
            case 0:
                Logger logger3 = this.f11970c;
                if (logger3 != null) {
                    return logger3;
                }
                synchronized (((n51) this.f11971d)) {
                    try {
                        logger = this.f11970c;
                        if (logger == null) {
                            this.f11970c = Logger.getLogger(this.f11969b);
                            logger = this.f11970c;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return logger;
            default:
                Logger logger4 = this.f11970c;
                if (logger4 != null) {
                    return logger4;
                }
                synchronized (((com.google.android.gms.internal.play_billing.r) this.f11971d)) {
                    try {
                        logger2 = this.f11970c;
                        if (logger2 == null) {
                            logger2 = Logger.getLogger(this.f11969b);
                            this.f11970c = logger2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return logger2;
        }
    }
}
