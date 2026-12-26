package androidx.room;

import bf.e2;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f1578b;

    public /* synthetic */ c0(int i4, kg.a aVar) {
        this.f1577a = i4;
        this.f1578b = aVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f1577a) {
            case 0:
                g5.a it = (g5.a) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return this.f1578b.invoke();
            case 1:
                ((Boolean) obj).booleanValue();
                this.f1578b.invoke();
                return vf.r.f34459a;
            case 2:
                Path path = (Path) obj;
                this.f1578b.invoke();
                if (Files.isSymbolicLink(path)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
                if (Files.isDirectory(path, linkOption) || Files.isRegularFile(path, linkOption)) {
                    return Boolean.valueOf(Files.isRegularFile(path, linkOption));
                }
                throw new IllegalArgumentException("Failed requirement.");
            case 3:
                String local = (String) obj;
                kotlin.jvm.internal.m.f(local, "local");
                xg.h1 h1Var = e2.f2424c;
                h1Var.getClass();
                h1Var.k(null, local);
                this.f1578b.invoke();
                return vf.r.f34459a;
            default:
                String id2 = (String) obj;
                kotlin.jvm.internal.m.f(id2, "id");
                xg.h1 h1Var2 = e2.f2423b;
                h1Var2.getClass();
                h1Var2.k(null, id2);
                this.f1578b.invoke();
                return vf.r.f34459a;
        }
    }
}
