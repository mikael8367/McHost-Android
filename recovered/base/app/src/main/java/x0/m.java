package x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface m extends o {
    @Override // x0.o
    default Object b(Object obj, kg.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // x0.o
    default boolean d(kg.c cVar) {
        return ((Boolean) cVar.invoke(this)).booleanValue();
    }
}
