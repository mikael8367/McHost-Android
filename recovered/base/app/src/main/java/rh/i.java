package rh;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31657f;

    public i(ni.a aVar, b bVar, int i4) {
        super(aVar, bVar, null);
        this.f31657f = i4;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    @Override // java.lang.Throwable
    public final String toString() {
        String string;
        int i4 = this.f31657f;
        if (i4 >= 0) {
            b bVar = (b) this.f31670c;
            if (i4 < bVar.f31633a) {
                String strB = bVar.b(uh.c.a(i4, i4));
                StringBuilder sb2 = new StringBuilder();
                for (char c10 : strB.toCharArray()) {
                    if (c10 == '\t') {
                        sb2.append("\\t");
                    } else if (c10 == '\n') {
                        sb2.append("\\n");
                    } else if (c10 == '\r') {
                        sb2.append("\\r");
                    } else {
                        sb2.append(c10);
                    }
                }
                string = sb2.toString();
            } else {
                string = "";
            }
        } else {
            string = "";
        }
        Locale.getDefault();
        return i.class.getSimpleName() + "('" + string + "')";
    }
}
