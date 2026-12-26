package j6;

import android.webkit.MimeTypeMap;
import java.io.File;
import ph.n;
import ph.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f24848a;

    public h(File file) {
        this.f24848a = file;
    }

    @Override // j6.g
    public final Object a(ag.c cVar) {
        String str = y.f30042b;
        File file = this.f24848a;
        return new m(new g6.m(kj.e.n(file), n.f30022a, null, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(hg.l.v(file)), g6.f.f22072c);
    }
}
