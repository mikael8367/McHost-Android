package androidx.webkit;

import java.util.List;
import p5.a;
import q5.g;
import q5.n;
import q5.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface ProfileStore {
    static ProfileStore getInstance() {
        if (!n.f30349i.b()) {
            throw n.a();
        }
        if (g.f30331b == null) {
            g.f30331b = new g(p.f30351a.getProfileStore());
        }
        return g.f30331b;
    }

    boolean deleteProfile(String str);

    List<String> getAllProfileNames();

    a getOrCreateProfile(String str);

    a getProfile(String str);
}
