package nh;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f28474b;

    public /* synthetic */ a(String str, boolean z2) {
        this.f28473a = str;
        this.f28474b = z2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        byte[] bArr = Util.f29067a;
        String name = this.f28473a;
        m.f(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(this.f28474b);
        return thread;
    }
}
