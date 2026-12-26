package cf;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j6 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4040b;

    public /* synthetic */ j6(Object obj, int i4) {
        this.f4039a = i4;
        this.f4040b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4039a) {
            case 0:
                return ((Number) ((bf.b) this.f4040b).invoke(obj, obj2)).intValue();
            case 1:
                return ((Number) ((bf.b) this.f4040b).invoke(obj, obj2)).intValue();
            case 2:
                return ((Number) ((bf.b) this.f4040b).invoke(obj, obj2)).intValue();
            case 3:
                return ((Number) ((androidx.room.i0) this.f4040b).invoke(obj, obj2)).intValue();
            case 4:
                return ((Number) ((androidx.room.i0) this.f4040b).invoke(obj, obj2)).intValue();
            case 5:
                return ((Number) ((bf.b) this.f4040b).invoke(obj, obj2)).intValue();
            case 6:
                return ((Number) ((d0.s) this.f4040b).invoke(obj, obj2)).intValue();
            default:
                for (kg.c cVar : (kg.c[]) this.f4040b) {
                    int i4 = jg.i((Comparable) cVar.invoke(obj), (Comparable) cVar.invoke(obj2));
                    if (i4 != 0) {
                        return i4;
                    }
                }
                return 0;
        }
    }
}
