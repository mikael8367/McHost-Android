package gf;

import cf.kj;
import cf.qk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h3 extends androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qk f22456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.room.m f22457b;

    public h3(kj servers, qk whitelist) {
        kotlin.jvm.internal.m.f(servers, "servers");
        kotlin.jvm.internal.m.f(whitelist, "whitelist");
        this.f22456a = whitelist;
        this.f22457b = new androidx.room.m(2, servers.b(), this);
    }
}
