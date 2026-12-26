package rh;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class m extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f31665e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f31666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f31667d;

    static {
        m mVar = new m();
        mVar.f31677b = -1;
        f31665e = mVar;
    }

    public m(m mVar, int i4) {
        this.f31676a = mVar;
        this.f31677b = i4;
    }

    public final void b(vh.b bVar) {
        if (this.f31666c == null) {
            this.f31666c = new ArrayList();
        }
        this.f31666c.add(bVar);
    }

    public final m c(Class cls) {
        ArrayList arrayList = this.f31666c;
        vh.b bVar = null;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = this.f31666c;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                vh.b bVar2 = (vh.b) obj;
                if (cls.isInstance(bVar2)) {
                    bVar = (vh.b) cls.cast(bVar2);
                    break;
                }
            }
        }
        return (m) bVar;
    }
}
