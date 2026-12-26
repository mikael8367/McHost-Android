package q5;

import androidx.webkit.ProfileStore;
import java.lang.reflect.InvocationHandler;
import java.util.List;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements ProfileStore {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static g f30331b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProfileStoreBoundaryInterface f30332a;

    public g(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.f30332a = profileStoreBoundaryInterface;
    }

    @Override // androidx.webkit.ProfileStore
    public final boolean deleteProfile(String str) {
        if (n.f30349i.b()) {
            return this.f30332a.deleteProfile(str);
        }
        throw n.a();
    }

    @Override // androidx.webkit.ProfileStore
    public final List getAllProfileNames() {
        if (n.f30349i.b()) {
            return this.f30332a.getAllProfileNames();
        }
        throw n.a();
    }

    @Override // androidx.webkit.ProfileStore
    public final p5.a getOrCreateProfile(String str) {
        if (n.f30349i.b()) {
            return new oj.a((ProfileBoundaryInterface) we.c.g(ProfileBoundaryInterface.class, this.f30332a.getOrCreateProfile(str)), 2);
        }
        throw n.a();
    }

    @Override // androidx.webkit.ProfileStore
    public final p5.a getProfile(String str) {
        if (!n.f30349i.b()) {
            throw n.a();
        }
        InvocationHandler profile = this.f30332a.getProfile(str);
        if (profile != null) {
            return new oj.a((ProfileBoundaryInterface) we.c.g(ProfileBoundaryInterface.class, profile), 2);
        }
        return null;
    }
}
