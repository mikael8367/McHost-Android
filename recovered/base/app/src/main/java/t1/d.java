package t1;

import com.google.android.gms.internal.ads.qi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends qi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d f32548d;

    @Override // com.google.android.gms.internal.ads.qi
    public final int[] a(int i4) {
        int length = e().length();
        if (length <= 0 || i4 >= length) {
            return null;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        while (i4 < length && e().charAt(i4) == '\n' && (e().charAt(i4) == '\n' || (i4 != 0 && e().charAt(i4 - 1) != '\n'))) {
            i4++;
        }
        if (i4 >= length) {
            return null;
        }
        int i10 = i4 + 1;
        while (i10 < length && !s(i10)) {
            i10++;
        }
        return b(i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.qi
    public final int[] g(int i4) {
        int length = e().length();
        if (length <= 0 || i4 <= 0) {
            return null;
        }
        if (i4 > length) {
            i4 = length;
        }
        while (i4 > 0 && e().charAt(i4 - 1) == '\n' && !s(i4)) {
            i4--;
        }
        if (i4 <= 0) {
            return null;
        }
        int i10 = i4 - 1;
        while (i10 > 0 && (e().charAt(i10) == '\n' || (i10 != 0 && e().charAt(i10 - 1) != '\n'))) {
            i10--;
        }
        return b(i10, i4);
    }

    public final boolean s(int i4) {
        if (i4 <= 0 || e().charAt(i4 - 1) == '\n') {
            return false;
        }
        return i4 == e().length() || e().charAt(i4) == '\n';
    }
}
