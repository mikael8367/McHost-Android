package w3;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f34603b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(x xVar, int i4) {
        super(0);
        this.f34602a = i4;
        this.f34603b = xVar;
    }

    @Override // kg.a
    public final Object invoke() throws IOException {
        switch (this.f34602a) {
            case 0:
                return ((e0) this.f34603b.j.getValue()).f34557c;
            default:
                b0 b0Var = this.f34603b.f34694a;
                File canonicalFile = ((File) b0Var.f34538c.invoke()).getCanonicalFile();
                synchronized (b0.f34535e) {
                    String path = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = b0.f34534d;
                    if (linkedHashSet.contains(path)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    kotlin.jvm.internal.m.e(path, "path");
                    linkedHashSet.add(path);
                }
                return new e0(canonicalFile, b0Var.f34536a, (i0) b0Var.f34537b.invoke(canonicalFile), new s1.f0(canonicalFile, 17));
        }
    }
}
