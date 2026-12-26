package y0;

import android.view.ViewStructure;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f36383a = new c();

    public final int a(ViewStructure viewStructure, int i4) {
        return viewStructure.addChildCount(i4);
    }

    public final ViewStructure b(ViewStructure viewStructure, int i4) {
        return viewStructure.newChild(i4);
    }

    public final void c(ViewStructure viewStructure, int i4, int i10, int i11, int i12, int i13, int i14) {
        viewStructure.setDimens(i4, i10, i11, i12, i13, i14);
    }

    public final void d(ViewStructure viewStructure, int i4, String str, String str2, String str3) {
        viewStructure.setId(i4, str, str2, str3);
    }
}
