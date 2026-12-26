package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface v8 extends AutoCloseable {
    n6 i();

    Object s(File file, kg.h hVar, ag.c cVar);

    Object v(File file, kg.f fVar, ag.c cVar);

    @Override // java.lang.AutoCloseable
    default void close() {
    }
}
