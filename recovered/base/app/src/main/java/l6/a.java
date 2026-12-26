package l6;

import java.io.File;
import p6.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f26544a;

    public a(boolean z2) {
        this.f26544a = z2;
    }

    @Override // l6.b
    public final String a(Object obj, m mVar) {
        File file = (File) obj;
        if (!this.f26544a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
