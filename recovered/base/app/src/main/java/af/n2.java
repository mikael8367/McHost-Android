package af;

import android.util.LruCache;
import cf.kj;
import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n2 extends androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xg.s0 f710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xg.s0 f711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LruCache f712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f713e;

    public n2(x maps, kj servers) {
        kotlin.jvm.internal.m.f(maps, "maps");
        kotlin.jvm.internal.m.f(servers, "servers");
        this.f709a = maps;
        b5.l lVarB = servers.b();
        n4.a aVarJ = androidx.lifecycle.t0.j(this);
        xg.e1 e1VarA = xg.z0.a(2);
        wf.t tVar = wf.t.f35060a;
        this.f710b = xg.k.x(lVarB, aVarJ, e1VarA, tVar);
        this.f711c = xg.k.x(maps.f912d, androidx.lifecycle.t0.j(this), xg.z0.a(2), tVar);
        this.f712d = new LruCache(CodedOutputStream.DEFAULT_BUFFER_SIZE);
        this.f713e = "";
    }

    public final xg.s0 a() {
        return this.f710b;
    }

    public final xg.s0 b() {
        return this.f711c;
    }

    @Override // androidx.lifecycle.z0
    public final void onCleared() {
        this.f712d.evictAll();
        this.f713e = "";
    }
}
