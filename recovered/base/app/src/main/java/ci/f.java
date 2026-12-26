package ci;

import java.io.File;
import java.nio.channels.SeekableByteChannel;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5514a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f5514a) {
            case 0:
                return ((SeekableByteChannel) obj).isOpen();
            case 1:
                return ((Integer) obj).intValue() != 0;
            case 2:
                return ((File) obj).exists();
            default:
                xh.d dVar = (xh.d) obj;
                return dVar.f36242a > 0 || dVar.f36243b > 0;
        }
    }
}
