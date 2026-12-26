package rh;

import cf.ii;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q implements vh.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f31676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31677b;

    @Override // vh.b
    public Object a(ii iiVar) {
        return iiVar.z(this);
    }

    @Override // vh.b
    public final String getText() {
        m mVar = (m) this;
        ArrayList arrayList = mVar.f31666c;
        if ((arrayList != null ? arrayList.size() : 0) == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int i4 = 0;
        while (true) {
            ArrayList arrayList2 = mVar.f31666c;
            if (i4 >= (arrayList2 != null ? arrayList2.size() : 0)) {
                return sb2.toString();
            }
            ArrayList arrayList3 = mVar.f31666c;
            sb2.append(((arrayList3 == null || i4 < 0 || i4 >= arrayList3.size()) ? null : (vh.b) mVar.f31666c.get(i4)).getText());
            i4++;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        q qVar = this;
        while (qVar != null) {
            m mVar = qVar.f31676a;
            int i4 = qVar.f31677b;
            if (i4 != -1) {
                sb2.append(i4);
            }
            if (mVar != null && mVar.f31677b != -1) {
                sb2.append(" ");
            }
            qVar = mVar;
        }
        sb2.append("]");
        return sb2.toString();
    }
}
